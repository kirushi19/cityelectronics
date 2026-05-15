/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.util.ArrayList;
import java.io.*;
import java.util.Arrays;
import javax.swing.JOptionPane;

public class Signuppage extends javax.swing.JFrame {
     public static final String ADMIN_FILE = "admin_data.ser";
    public static final String CUSTOMER_FILE = "customer_data.ser";  
    
    
    public static ArrayList<String> adminNames = new ArrayList<>();
    public static ArrayList<String> adminPasswords = new ArrayList<>();
    public static ArrayList<String> adminGenders = new ArrayList<>();
    public static ArrayList<String> adminPhones = new ArrayList<>();
    public static ArrayList<String> adminEmails = new ArrayList<>();
    
    
    public static ArrayList<String> customerNames = new ArrayList<>();
    public static ArrayList<String> customerPasswords = new ArrayList<>();
    public static ArrayList<String> customerGenders = new ArrayList<>();
    public static ArrayList<String> customerPhones = new ArrayList<>();
    public static ArrayList<String> customerEmails = new ArrayList<>();
    
    /**
     * Creates new form Signuppage
     */   // Store user credentials
 static {
        loadAllData();
    }
 
public static synchronized void loadAllData() { 
        loadAdminData();
        loadCustomerData();
    }
    
  public static synchronized void loadAdminData() {
    try {
        File file = new File(ADMIN_FILE);
        if (file.exists() && file.length() > 0) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                
                ArrayList<String> loadedNames = (ArrayList<String>) ois.readObject();
                ArrayList<String> loadedPasswords = (ArrayList<String>) ois.readObject();
                ArrayList<String> loadedGenders = (ArrayList<String>) ois.readObject();
                ArrayList<String> loadedPhones = (ArrayList<String>) ois.readObject();
                ArrayList<String> loadedEmails = (ArrayList<String>) ois.readObject();
                
                adminNames.addAll(loadedNames);
                adminPasswords.addAll(loadedPasswords);
                adminGenders.addAll(loadedGenders);
                adminPhones.addAll(loadedPhones);
                adminEmails.addAll(loadedEmails);
            }
        } else {
            initializeAdminData();
        }
    } catch (Exception e) {
        System.err.println("Admin data load error: "+e.getMessage());
       initializeAdminData();
    }
}
 public static synchronized void loadCustomerData() {
        try {
            File file = new File(CUSTOMER_FILE);
            if (file.exists() && file.length() > 0) {
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                    ArrayList<String> loadedNames = (ArrayList<String>) ois.readObject();
                    ArrayList<String> loadedPasswords = (ArrayList<String>) ois.readObject();
                    ArrayList<String> loadedGenders = (ArrayList<String>) ois.readObject();
                    ArrayList<String> loadedPhones = (ArrayList<String>) ois.readObject();
                    ArrayList<String> loadedEmails = (ArrayList<String>) ois.readObject();
                    
                    customerNames = new ArrayList<>(loadedNames);
                    customerPasswords = new ArrayList<>(loadedPasswords);
                    customerGenders = new ArrayList<>(loadedGenders);
                    customerPhones = new ArrayList<>(loadedPhones);
                    customerEmails = new ArrayList<>(loadedEmails);
                }
            } else {
                initializeCustomerData();
            }
        } catch (Exception e) {
            System.err.println("Customer data load error: "+e.getMessage());
            initializeCustomerData();
        }
    }

    public static synchronized void saveAdminData() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ADMIN_FILE));
            oos.writeObject(adminNames);
            oos.writeObject(adminPasswords);
            oos.writeObject(adminGenders);
            oos.writeObject(adminPhones);
            oos.writeObject(adminEmails);
            oos.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Admin data save error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static synchronized void saveCustomerData() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(CUSTOMER_FILE));
            oos.writeObject(customerNames);
            oos.writeObject(customerPasswords);
            oos.writeObject(customerGenders);
            oos.writeObject(customerPhones);
            oos.writeObject(customerEmails);
            oos.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Customer data save error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private static void initializeAdminData() {
        adminNames = new ArrayList<>();
        adminPasswords = new ArrayList<>();
        adminGenders = new ArrayList<>();
        adminPhones = new ArrayList<>();
        adminEmails = new ArrayList<>();
    }

    private static void initializeCustomerData() {
        customerNames = new ArrayList<>();
        customerPasswords = new ArrayList<>();
        customerGenders = new ArrayList<>();
        customerPhones = new ArrayList<>();
        customerEmails = new ArrayList<>();
    }

 

    private boolean validateInput(String username, String password, String confirm, 
                            String gender, String phone, String email) {
    if (username.isEmpty() || password.isEmpty() || confirm.isEmpty() || 
        gender.isEmpty() || phone.isEmpty() || email.isEmpty()) {
        JOptionPane.showMessageDialog(this, "All fields are required", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }
    
    if (!password.equals(confirm)) {
        JOptionPane.showMessageDialog(this, "Passwords do not match", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }
    
    if (!phone.matches("\\d{10}")) {
        JOptionPane.showMessageDialog(this, "Phone number must be 10 digits", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }
    
    if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
        JOptionPane.showMessageDialog(this, "Invalid email format", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }
      if (password.length() < 4) {
            JOptionPane.showMessageDialog(this,"Password must be at least 4 characters long", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
              String role = (String) txtbox.getSelectedItem();
        if (role.equalsIgnoreCase("admin") && adminNames.contains(username)) {
            JOptionPane.showMessageDialog(this, 
               "This admin username is already in use", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        } else if (role.equalsIgnoreCase("customer") && customerNames.contains(username)) {
            JOptionPane.showMessageDialog(this, 
                "This customer username is already in use", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    return true;
}

public Signuppage() {
    initComponents();
    }
    
public Signuppage(String text1) {
    initComponents();
    btnback.setText(text1);
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnback = new javax.swing.JButton();
        btnShowpassword = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtUserName = new javax.swing.JTextField();
        btnfinish = new javax.swing.JButton();
        txtConfirm = new javax.swing.JPasswordField();
        txtPassword = new javax.swing.JPasswordField();
        txtbox = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtno = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtmail = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 204, 255));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel1.setText("create the new account");

        jLabel2.setText("USER ROLE");

        jLabel3.setText("USER NAME");

        jLabel4.setText("PASSWORD");

        jLabel5.setText("CONFIRM PASSWORD");

        btnback.setText("BACK");
        btnback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbackActionPerformed(evt);
            }
        });

        btnShowpassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowpasswordActionPerformed(evt);
            }
        });

        jLabel6.setText("SHOW PASSWORD");

        btnfinish.setText("FINISH");
        btnfinish.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnfinishActionPerformed(evt);
            }
        });

        txtConfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtConfirmActionPerformed(evt);
            }
        });

        txtbox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Customer" }));
        txtbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtboxActionPerformed(evt);
            }
        });

        jLabel7.setText("GENDER");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "MALE", "FEMALE", "OTHER" }));

        jLabel8.setText("PHONE-NO");

        jLabel9.setText("EMAIL");

        txtmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmailActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(193, 193, 193))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(11, 303, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(jLabel3)
                                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 76, Short.MAX_VALUE)
                                                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(57, 57, 57)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txtConfirm, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                                            .addComponent(txtPassword)
                                            .addComponent(txtUserName, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                                            .addComponent(txtbox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(txtno)
                                            .addComponent(txtmail)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(180, 180, 180)
                                        .addComponent(btnShowpassword, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnback)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnfinish)
                                .addGap(78, 78, 78))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(89, 89, 89))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel1)
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtbox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtUserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(txtmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtConfirm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(btnShowpassword, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel6))
                .addGap(42, 42, 42)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnback)
                    .addComponent(btnfinish))
                .addContainerGap(39, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
        // TODO add your handling code here:
        this.dispose();
        new Loginpage().setVisible(true);
    }//GEN-LAST:event_btnbackActionPerformed

    private void btnfinishActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnfinishActionPerformed
        // TODO add your handling code here:
        String role = (String) txtbox.getSelectedItem();
        String username = txtUserName.getText().trim();
        String gender = (String) jComboBox1.getSelectedItem();
        String phone = txtno.getText().trim();
        String email = txtmail.getText().trim();
        String password = new String(txtPassword.getPassword());
        String confirm = new String(txtConfirm.getPassword());

        if (!validateInput(username, password, confirm, gender, phone, email)) {
            return;
        }
        try {
            if (role.equalsIgnoreCase("admin")) {
               
                adminNames.add(username);
                adminPasswords.add(password);
                adminGenders.add(gender);
                adminPhones.add(phone);
                adminEmails.add(email);
                saveAdminData();
                JOptionPane.showMessageDialog(this,"Admin account created successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                new Admin("Logout", username).setVisible(true);
            } else {
                customerNames.add(username);
                customerPasswords.add(password);
                customerGenders.add(gender);
                customerPhones.add(phone);
                customerEmails.add(email);
                saveCustomerData();
                JOptionPane.showMessageDialog(this, "Customer account created successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                new Cart("Back", username).setVisible(true);
            }
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error in account creation: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnfinishActionPerformed

    private void txtConfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtConfirmActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtConfirmActionPerformed

    private void btnShowpasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowpasswordActionPerformed
        // TODO add your handling code here:
if (txtPassword.getEchoChar() == 0) {
    txtPassword.setEchoChar('•');
    txtConfirm.setEchoChar('•');
    btnShowpassword.setText("SHOW PASSWORD");}
else {
    txtPassword.setEchoChar((char) 0);
    txtConfirm.setEchoChar((char) 0);
    btnShowpassword.setText("HIDE PASSWORD");}
    }//GEN-LAST:event_btnShowpasswordActionPerformed

    private void txtboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtboxActionPerformed

    private void txtmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmailActionPerformed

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
            java.util.logging.Logger.getLogger(Signuppage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Signuppage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Signuppage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Signuppage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Signuppage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnShowpassword;
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnfinish;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txtConfirm;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUserName;
    private javax.swing.JComboBox<String> txtbox;
    private javax.swing.JTextField txtmail;
    private javax.swing.JTextField txtno;
    // End of variables declaration//GEN-END:variables
}
