/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.text.DecimalFormat;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
//import java.io.Serializable; 
import java.util.Date;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.*;
import java.io.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Cart extends javax.swing.JFrame {
    private List<Product> cartItems = new ArrayList<>();
    private ArrayList<Bill> allBills = new ArrayList<>();
    private DecimalFormat currencyFormat = new DecimalFormat("#,##0.00");
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
    private List<Product> allProducts = new ArrayList<>();
    private JPanel productsPanel;
    private JScrollPane scrollPane;
    private String currentUsername;
    private static Cart instance;
   
public void setCurrentUsername(String username) {
        this.currentUsername = username;
    }

public static Cart getInstance(String text, String username) {
    if (instance == null || !instance.isDisplayable()) {
        instance = new Cart(text, username);
    }
    instance.setCurrentUsername(username);
    return instance;
}
    
/*
        /images/mouse.jpg
        /images/keyboard.jpg
        /images/speaker.jpg
        /images/laptop.jpg
        /images/camera.jpg
        /images/fan.jpg
        /images/printer.jpg
        /images/phone.jpg
        /images/ac.png
        /images/smart watch.jpg
        /images/iron box.jpg
        /images/rice cooker.jpg
        /images/tv.png
        /images/kettle.jpeg
        /images/ironbox.jpg
    */

// background color set panrathukku
private void setBackgroundColor() {       
    jPanel1.setBackground(new Color(0, 102, 102));
    jPanel1.setOpaque(true);
    if (scrollPane != null) {
        scrollPane.getViewport().getView().setBackground(new Color(0, 102, 102));
        productsPanel.setBackground(new Color(0, 102, 102));
        productsPanel.setOpaque(true);
        }
        jTextArea1.setBackground(new Color(200, 220, 220));
        jTextArea1.setOpaque(true);
        }

    /**
     * Creates new form Cart
     */
public Cart() {
    initComponents();
   // init();
    loadProductsFromFile();
    displayProducts();}

public Cart(String text, String username) {
    initComponents();
    this.currentUsername = username;
    setTitle("customer page - " + username);
    btnback.setText(text);
   // init();
    loadProductsFromFile();
    displayProducts();}

         
private void loadProductsFromFile() {
    File file = new File("products.txt");
    allProducts.clear();      
    if (file.exists()) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine();
            reader.readLine(); 
               
            while ((line = reader.readLine()) != null) {
              if (line.trim().isEmpty()) continue;       
                    String[] parts = line.split("\t");
                if (parts.length >= 4) {
                    String name = parts[0].trim();
                    double price = Double.parseDouble(parts[2].trim());
                    int quantity = Integer.parseInt(parts[1].trim());
                    String imagePath = parts[3].trim();
                        allProducts.add(new Product(name, price, quantity, imagePath));
                    }
                }
            } catch (IOException | NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Error loading products: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
    }

private void displayProducts() {
    JPanel mainContainer = new JPanel(new BorderLayout(10, 10)); 
    productsPanel = new JPanel();
    productsPanel.setLayout(new GridLayout(0, 4, 10, 10));
    productsPanel.setBackground(new Color(0, 102, 102));
    productsPanel.setOpaque(true);  
    for (Product product : allProducts) {    
         productsPanel.add(createProductPanel(product));
        }
        scrollPane = new JScrollPane(productsPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setPreferredSize(new Dimension(800, 600));
        jTextArea1.setEditable(false);
        jTextArea1.setFont(new Font("Arial Unicode MS", Font.PLAIN, 14));
        jTextArea1.setRows(20);
        jTextArea1.setColumns(40);
        jScrollPane1.setViewportView(jTextArea1);
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(jScrollPane1, BorderLayout.EAST); 

        
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        bottomPanel.add(btnback);
        
//        bottomPanel.add(btnaccount);
        bottomPanel.add(new JLabel("PAYMENT METHOD:"));
        bottomPanel.add(btnbox);
        bottomPanel.add(btnpay);
       
        jPanel1.removeAll();
        jPanel1.setLayout(new BorderLayout());
        jPanel1.add(mainPanel, BorderLayout.CENTER);
        jPanel1.add(bottomPanel, BorderLayout.SOUTH);
        
        jPanel1.revalidate();
        jPanel1.repaint();
       
    }
private JPanel createProductPanel(Product product) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Product Image
        JLabel imageLabel = new JLabel();
        setProductImage(imageLabel, product.getImagePath());
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Product Name
        JLabel nameLabel = new JLabel(product.getName());
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Product Price
        JLabel priceLabel = new JLabel("price: Rs. " + currencyFormat.format(product.getPrice()));
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Quantity Panel
        JPanel quantityPanel = new JPanel();
        quantityPanel.add(new JLabel("quantity:"));
        JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(0, 0, product.getQuantity(), 1));
        quantityPanel.add(quantitySpinner);
        quantityPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Buy Button
        JButton buyButton = new JButton("buy");
        buyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        buyButton.addActionListener(new ActionListener() {
            @Override
                    public void actionPerformed(ActionEvent e) {
        
    int quantity = (int) quantitySpinner.getValue();
    if (quantity > 0) {
        boolean exists = false;
        for (Product item : cartItems) {
            if (item.getName().equals(product.getName())) {
                item.setQuantity(quantity);
                exists = true;
                break;
            }
        }
        if (!exists) {
            cartItems.add(new Product(product.getName(), product.getPrice(), quantity, product.getImagePath()));
        }
        updateTextArea();
        JOptionPane.showMessageDialog(Cart.this, "Your order has been confirmed!", "success", JOptionPane.INFORMATION_MESSAGE);
    } else {
       JOptionPane.showMessageDialog(Cart.this, "Please select a quantity > 0 ", "Error", JOptionPane.ERROR_MESSAGE);
    }
};      
        });
        panel.add(imageLabel);
        panel.add(nameLabel);
        panel.add(priceLabel);
        panel.add(quantityPanel);
        panel.add(buyButton);
        return panel;}

private void setProductImage(JLabel label, String imagePath) {
    try {
        if (!imagePath.startsWith("/")) {
            imagePath = "/" + imagePath;
        }
        java.net.URL imgURL = getClass().getResource(imagePath);
        
        if (imgURL != null) {
            ImageIcon originalIcon = new ImageIcon(imgURL);
            Image image = originalIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(image));
            label.setText("");
        } else {
            label.setText("Image not found");
            System.err.println("Couldn't find image: " + imagePath);
            
            java.net.URL defaultImgURL = getClass().getResource("/images/default.jpg");
            if (defaultImgURL != null) {
                ImageIcon defaultIcon = new ImageIcon(defaultImgURL);
                Image image = defaultIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(image));
            }
        }
    } catch (Exception e) {
        label.setText("Image load error");
        e.printStackTrace();
    }
}
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jButton13 = new javax.swing.JButton();
        jSpinner4 = new javax.swing.JSpinner();
        jPanel7 = new javax.swing.JPanel();
        jButton16 = new javax.swing.JButton();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jSpinner7 = new javax.swing.JSpinner();
        jPanel1 = new javax.swing.JPanel();
        btnpay = new javax.swing.JButton();
        btnback = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        btnbox = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();

        jLabel36.setText("price- Rs. 6500.00");

        jLabel35.setText("bluetooth speaker ");

        jLabel37.setText("quantity");

        jButton13.setText("buy");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton13)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel35)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                            .addComponent(jLabel37)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jSpinner4, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel35)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel36)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel37)
                    .addComponent(jSpinner4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(1, 1, 1)
                .addComponent(jButton13))
        );

        jButton16.setText("buy");
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });

        jLabel44.setText("camera");

        jLabel45.setText("quantity");

        jLabel46.setText("price- Rs. 50000.00");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jButton16)
                        .addGroup(jPanel7Layout.createSequentialGroup()
                            .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(6, 6, 6))
                        .addComponent(jLabel46, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel45)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinner7, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel44)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel46)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel45)
                    .addComponent(jSpinner7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(1, 1, 1)
                .addComponent(jButton16))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 204));

        btnpay.setText("PAY NOW");
        btnpay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnpayActionPerformed(evt);
            }
        });

        btnback.setText("BACK");
        btnback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbackActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jTextArea1.setEnabled(false);
        jScrollPane1.setViewportView(jTextArea1);

        btnbox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "CASH", "CARD" }));
        btnbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnboxActionPerformed(evt);
            }
        });

        jLabel5.setText("PAYMENT METHOD");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnback)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(btnbox, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(btnpay)
                        .addGap(187, 187, 187))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(834, 834, 834)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 119, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 494, Short.MAX_VALUE)
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnpay)
                    .addComponent(btnback)
                    .addComponent(btnbox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(21, 21, 21))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 12, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
        // TODO add your handling code here:
    this.dispose();
    new Loginpage().setVisible(true);
    }//GEN-LAST:event_btnbackActionPerformed
public static class Product implements Serializable{
private static final long serialVersionUID = 1L;
private String name;
private double price;
private int quantity;
private String imagePath;

public Product(String name, double price, int quantity,String imagePath) {
    this.name = name;
    this.price = price;
    this.quantity = quantity;
    this.imagePath = imagePath;
    }

public String getImagePath() {return imagePath;}
public String getName() { return name; }
public double getPrice() { return price; }
public int getQuantity() { return quantity; }
public double getTotal() { return price * quantity; }
public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    private void btnpayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpayActionPerformed
        // TODO add your handling code here:
    if (cartItems.isEmpty())         {
        JOptionPane.showMessageDialog(this, "Please select items quantity first!", "Error", JOptionPane.ERROR_MESSAGE);
        return;
        }
        double total = calculateTotal();
        String paymentMethod = (String) btnbox.getSelectedItem();
        String date = dateFormat.format(new Date());
        String time = timeFormat.format(new Date());
         
  List<Product> purchasedItems = new ArrayList<>();
    for (Product item : cartItems) {
        if (item.getQuantity() > 0) {
           purchasedItems.add(item);
        }
    }
        JOptionPane.showMessageDialog(this, "Payment Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
        new Bill(paymentMethod,currencyFormat.format(total), date, time,purchasedItems).setVisible(true);
        this.dispose();   
    }//GEN-LAST:event_btnpayActionPerformed
 
private double calculateTotal() {
        double total = 0;
    for (Product item : cartItems) {
    if (item.getQuantity() > 0) {
        total += item.getTotal();}
        }
        return total;
    }
    
private String getProductList() {
    StringBuilder sb = new StringBuilder();
    for (Product item : cartItems) {
    if (item.getQuantity() > 0) {
        sb.append(item.getName()).append(",");}
    }
    return sb.length() > 0 ? sb.substring(0, sb.length()-1) : "";
    }
    
private String getQuantities() {
    StringBuilder sb = new StringBuilder();
    for (Product item : cartItems) {
    if (item.getQuantity() > 0) {
        sb.append(item.getQuantity()).append(",");}
    }
    return sb.length() > 0 ? sb.substring(0, sb.length()-1) : "";
    }

private void updateCart(String name, double price, int quantity, String imagePath) {
    if (quantity > 0) {
        boolean exists = false;
        for (Product item : cartItems) {
            if (item.getName().equals(name)) {
                item.setQuantity(quantity);
                exists = true;
                break;
            }
        }
        if (!exists) {
            cartItems.add(new Product(name, price, quantity, imagePath));
        }
        updateTextArea();
    }
}

private void updateTextArea() {
    StringBuilder sb = new StringBuilder();
    sb.append(String.format("%40s\n", "INVOICE RECEIPT"));
    sb.append("============================================\n");
    sb.append(String.format("Date: %s    Time: %s\n", 
        dateFormat.format(new Date()), 
        timeFormat.format(new Date())));
    sb.append("============================================\n\n");
    sb.append(String.format("%-20s %12s %6s %12s\n", 
        "Item", "Unit Price", "Qty", "Total"));
    sb.append("--------------------------------------------------------------------------------\n");
    
    double grandTotal = 0;
    for (Product item : cartItems) {
        if (item.getQuantity() > 0) {
            double total = item.getPrice() * item.getQuantity();
            grandTotal += total;
            sb.append(String.format("%-20s %12s %6d %12s\n",
                item.getName(),
                "Rs." + currencyFormat.format(item.getPrice()),
                item.getQuantity(),
                "Rs." + currencyFormat.format(total)));
        }
    }
    
    sb.append("============================================\n");
    sb.append(String.format("%42s: %s\n", "PAYMENT METHOD", btnbox.getSelectedItem()));
    sb.append(String.format("%42s: Rs.%s\n", "TOTAL", currencyFormat.format(grandTotal)));
    
    jTextArea1.setText(sb.toString());
}
      String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton16ActionPerformed

  private void updateProductQuantity(String productName, int purchasedQuantity) {
    for (Product product : allProducts) {
        if (product.getName().equalsIgnoreCase(productName)) {
            int currentQty = product.getQuantity();
            if (currentQty >= purchasedQuantity) {
                product.setQuantity(currentQty - purchasedQuantity);
                saveProductsToFile();
                displayProducts(); 
            }
            break;
        }
    }
}
   private void saveProductsToFile() {
    try (PrintWriter writer = new PrintWriter(new FileWriter("products.txt"))) {
        writer.println("Product\tQuantity\tPrice"); // Header
        writer.println("-----------------------------");
        for (Product product : allProducts) {
            writer.println(product.getName() + "\t" + 
                          product.getQuantity() + "\t" + 
                          product.getPrice());
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, 
            "Error saving products: " + e.getMessage(), 
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}  
    private void btnboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnboxActionPerformed

private void updatePayTab() {
    if (cartItems.isEmpty()) {
        JOptionPane.showMessageDialog(this, "enter the product quantity!", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }    
        double total = 0;
        StringBuilder itemsData = new StringBuilder();     
    for (Product item : cartItems) {
        double itemTotal = item.getPrice() * item.getQuantity();
        total += itemTotal;
        itemsData.append(item.getName()).append(",")
        .append(String.format("%.2f", item.getPrice())).append(",")
        .append(item.getQuantity()).append(",")
        .append(String.format("%.2f", itemTotal)).append(";");         
        }   
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Cart.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Cart.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Cart.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Cart.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Cart().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnback;
    private javax.swing.JComboBox<String> btnbox;
    private javax.swing.JButton btnpay;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton16;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner jSpinner4;
    private javax.swing.JSpinner jSpinner7;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
