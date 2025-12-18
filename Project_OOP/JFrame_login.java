package Project_OOP;

import Login.*;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;
public class JFrame_login extends javax.swing.JFrame {
    public JFrame_login() {
        initComponents();
        
jLabel3.setHorizontalAlignment(SwingConstants.CENTER);
jLabel3.setVerticalAlignment(SwingConstants.CENTER);
jLabel3.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));

}
            
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        t1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        d1 = new javax.swing.JButton();
        l1 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        d2 = new javax.swing.JButton();
        d4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Username : ");

        jLabel2.setText("Password : ");

        t1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t1ActionPerformed(evt);
            }
        });

        jLabel3.setText("Login");

        jLabel4.setText("Status : ");

        d1.setText("OK");
        d1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d1ActionPerformed(evt);
            }
        });

        jPasswordField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jPasswordField1ActionPerformed(evt);
            }
        });

        d2.setText("Cancel");
        d2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d2ActionPerformed(evt);
            }
        });

        d4.setText("Register");
        d4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel1))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(d1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(d2))
                                    .addComponent(jPasswordField1, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                                    .addComponent(d4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(l1, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(t1, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel3)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(t1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(d1)
                    .addComponent(d2))
                .addGap(18, 18, 18)
                .addComponent(d4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(l1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // ตำแหน่งไฟล์ SQLite (แก้ได้ครั้งเดียว ใช้ทั้งคลาส)
private static final String DB_URL =
    "jdbc:sqlite:D:/Documents/Desktop/เรียน/เขียนโปรแกรม/JavaApplication/src/Project_OOP/mydata.db";


    
    private boolean authenticate(String username, String password) {
       // ถ้ามีแถวไหนตรงเงื่อนไข ก็จะมีผลลัพธ์กลับมา 1 แถว
    final String sql = "SELECT 1 FROM Pass WHERE Username = ? AND Password = ? LIMIT 1";
    try (java.sql.Connection conn = java.sql.DriverManager.getConnection(DB_URL);
         java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {

        // ผูกพารามิเตอร์อย่างปลอดภัย (กัน SQL injection)
        ps.setString(1, username.trim());
        ps.setString(2, password.trim());

         java.sql.ResultSet rs = ps.executeQuery(); 
            // ถ้ามีอย่างน้อย 1 แถว = ล็อกอินผ่าน
            return rs.next();
//            if(username.equalsIgnoreCase("administrator") ){
//            new Data().setVisible(true);
//            }

       
        
    } catch (java.sql.SQLException ex) {
        ex.printStackTrace();
        // แจ้งผู้ใช้เมื่อ DB มีปัญหา (ไฟล์หาย/ตารางไม่มี/สิทธิ์ไม่พอ ฯลฯ)
        javax.swing.JOptionPane.showMessageDialog(
            this, "Database error: " + ex.getMessage(), "Error",
            javax.swing.JOptionPane.ERROR_MESSAGE
        );
        return false;
    }
}
    
     private static void clearOrderTableAtStartup() {
    final String sqlDelete = "DELETE FROM [Order]"; // ลบทุกแถว
    final String sqlReset  = "DELETE FROM sqlite_sequence WHERE name='Order'"; // รีเซ็ตลำดับ id (ถ้ามี AUTOINCREMENT)

    try (java.sql.Connection con = java.sql.DriverManager.getConnection(DB_URL);
         java.sql.Statement st = con.createStatement()) {

        st.executeUpdate(sqlDelete);
        st.executeUpdate(sqlReset); // ไม่เป็นไรถ้าไม่มี sqlite_sequence

        System.out.println("[Startup] Cleared table [Order].");
    } catch (java.sql.SQLException e) {
        e.printStackTrace();
        // ไม่บังคับให้แครช แค่แจ้งเตือน
        javax.swing.JOptionPane.showMessageDialog(
            null, "Clear [Order] on startup failed: " + e.getMessage(),
            "Warning", javax.swing.JOptionPane.WARNING_MESSAGE
        );
    }
}

    
    private void d1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d1ActionPerformed
    String username = t1.getText().trim();
    char[] passChars = jPasswordField1.getPassword();
    String password = new String(passChars).trim();

    if (authenticate(username, password)) {
        try {
            // เปิดหน้าใหม่ก่อน
          
            if (username.equalsIgnoreCase("administrator")) {
            new Data().setVisible(true);  

            }else{
              Material1 materialPage = new Material1(username);   // ⬅ ส่ง username
            materialPage.setLocationRelativeTo(null);
            materialPage.setVisible(true);
            }

            // แล้วค่อยปิดหน้า login
            this.dispose();

        } catch (Throwable t) {
            // โชว์สาเหตุจริง
            Throwable root = t; while (root.getCause() != null) root = root.getCause();
            root.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(
                this, "Can't open page:\n" + root, "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Username or password is incorrect.");
    }

// เคลียร์ค่า password ใน memory
java.util.Arrays.fill(passChars, '\0');
     
    }//GEN-LAST:event_d1ActionPerformed



    private void t1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t1ActionPerformed
   
        // TODO add your handling code here:
    }//GEN-LAST:event_t1ActionPerformed

    private void jPasswordField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPasswordField1ActionPerformed
        
// TODO add your handling code here:
    }//GEN-LAST:event_jPasswordField1ActionPerformed

    private void d2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_d2ActionPerformed

    private void d4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d4ActionPerformed
Project_OOP.Register regForm = new Project_OOP.Register();
    regForm.setVisible(true);
    regForm.setLocationRelativeTo(null); // จัดให้อยู่กึ่งกลางจอ
    
    // ปิดหน้า Login
    this.dispose();


        // TODO add your handling code here:
    }//GEN-LAST:event_d4ActionPerformed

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
            java.util.logging.Logger.getLogger(JFrame_login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JFrame_login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JFrame_login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JFrame_login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        
         // ... โค้ดตั้งค่า Look & Feel เดิม ...

    // ล้างตาราง [Order] ทุกครั้งที่เปิดโปรแกรมใหม่
    clearOrderTableAtStartup();   //  << ต้องมีบรรทัดนี้

        /* Create and display the form */
     java.awt.EventQueue.invokeLater(() -> {
    JFrame_login login = new JFrame_login();
    login.setLocationRelativeTo(null);
    login.setVisible(true);
});
            }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton d1;
    private javax.swing.JButton d2;
    private javax.swing.JButton d4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JLabel l1;
    private javax.swing.JTextField t1;
    // End of variables declaration//GEN-END:variables

    
   
    
    }

