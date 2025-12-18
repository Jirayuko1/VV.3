package Project_00P;

import Project_00P.JFrame_login;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

public class Register extends javax.swing.JFrame {

    // ===================== MySQL CONFIG =====================
    private static final String DB_URL  =
        "jdbc:mysql://localhost:3306/ticket_movie"
      + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Bangkok";
    private static final String DB_USER = "root"; // TODO: แก้ให้ตรงกับเครื่องคุณ
    private static final String DB_PASS = "";     // TODO: แก้ให้ตรงกับเครื่องคุณ
    // ========================================================

    static {
        // โหลดไดรเวอร์ MySQL
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL Driver not found. Add mysql-connector-j to classpath.", e);
        }
    }

    public Register() {
        initComponents();
        addPasswordMatchListener();
        ensureTableExists();        // ✅ สร้างตารางถ้ายังไม่มี (ชื่อ data)
        jLabel4.setText("");
        jLabel6.setText("");
        addUsernameCheckListener();

        jLabel7.setHorizontalAlignment(SwingConstants.CENTER);
        jLabel7.setVerticalAlignment(SwingConstants.CENTER);
        jLabel7.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {
        jTextField1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPasswordField2 = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTextField1.addActionListener(evt -> jTextField1ActionPerformed(evt));
        jLabel1.setText("Username :");
        jLabel2.setText("Pass :");
        jTextField3.addActionListener(evt -> jTextField3ActionPerformed(evt));
        jLabel3.setText("Mail :");

        jButton1.setText("Register");
        jButton1.addActionListener(evt -> jButton1ActionPerformed(evt));

        jButton2.setText("Clear");
        jButton2.addActionListener(evt -> jButton2ActionPerformed(evt));

        jLabel4.setText("jLabel4");
        jLabel5.setText("Again-Pass :");
        jLabel6.setText("Label6");

        jButton3.setText("Login");
        jButton3.addActionListener(evt -> jButton3ActionPerformed(evt));

        jButton4.setText("Exit");
        jButton4.addActionListener(evt -> jButton4ActionPerformed(evt));

        jLabel7.setText("Register");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(61, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1)
                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING))
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextField3, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jPasswordField1, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jPasswordField2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton2))
                            .addComponent(jButton3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 112, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jPasswordField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4)
                .addContainerGap())
        );

        pack();
    }
    // </editor-fold>

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) { }
    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) { }

    private void addPasswordMatchListener() {
        javax.swing.event.DocumentListener docListener = new javax.swing.event.DocumentListener() {
            private void checkPasswords() {
                String pass1 = new String(jPasswordField1.getPassword());
                String pass2 = new String(jPasswordField2.getPassword());

                if (pass1.isEmpty() && pass2.isEmpty()) {
                    jLabel4.setText("");
                    jLabel4.setForeground(java.awt.Color.BLACK);
                    jButton1.setEnabled(false);
                    return;
                }
                if (pass1.equals(pass2)) {
                    jLabel4.setText("Pass");
                    jLabel4.setForeground(java.awt.Color.GREEN);
                    jButton1.setEnabled(true);
                } else {
                    jLabel4.setText("Fail");
                    jLabel4.setForeground(java.awt.Color.RED);
                    jButton1.setEnabled(false);
                }
            }
            @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { checkPasswords(); }
            @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { checkPasswords(); }
            @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { checkPasswords(); }
        };
        jPasswordField1.getDocument().addDocumentListener(docListener);
        jPasswordField2.getDocument().addDocumentListener(docListener);
        String p1 = new String(jPasswordField1.getPassword());
        String p2 = new String(jPasswordField2.getPassword());
        jButton1.setEnabled(!p1.isEmpty() && p1.equals(p2));
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String username = jTextField1.getText().trim();
        String pass1    = new String(jPasswordField1.getPassword());
        String pass2    = new String(jPasswordField2.getPassword());
        String mail     = jTextField3.getText().trim();

        if (username.isEmpty() || pass1.isEmpty() || pass2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all the information first.");
            return;
        }
        if (!pass1.equals(pass2)) {
            JOptionPane.showMessageDialog(this, "The two passwords do not match.");
            return;
        }

        final String INSERT_SQL = "INSERT INTO data (username, password, mail) VALUES (?, ?, ?)";

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setString(1, username);
            ps.setString(2, pass1);                 // *แนะนำ*: ควรเก็บแบบ hash ในโปรดักชัน
            ps.setString(3, mail.isEmpty() ? null : mail);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Register Success ✅");

            this.dispose();
            JFrame_login loginForm = new JFrame_login();
            loginForm.setLocationRelativeTo(null);
            loginForm.setVisible(true);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        jTextField1.setText("");
        jPasswordField1.setText("");
        jPasswordField2.setText("");
        jTextField3.setText("");
        jLabel4.setText("");
        jTextField1.requestFocus();
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
        JFrame_login loginForm = new JFrame_login();
        loginForm.setLocationRelativeTo(null);
        loginForm.setVisible(true);
    }

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) { System.exit(0); }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignore) {}
        java.awt.EventQueue.invokeLater(() -> new Register().setVisible(true));
    }

    // Variables declaration - do not modify
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration

    /** สร้างตาราง data ถ้ายังไม่มี (ปลอดภัยถ้ามีอยู่แล้ว) */
    private void ensureTableExists() {
        final String sql =
            "CREATE TABLE IF NOT EXISTS data ("
          + "  id INT NOT NULL AUTO_INCREMENT,"
          + "  username VARCHAR(100) NOT NULL,"
          + "  password VARCHAR(255) NOT NULL,"
          + "  mail VARCHAR(255),"
          + "  PRIMARY KEY (id),"
          + "  UNIQUE KEY uq_username (username)"
          + ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4";

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             Statement st = con.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Create table failed: " + e.getMessage(),
                "DB Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** ตรวจ username ซ้ำในตาราง data แบบเรียลไทม์ */
    private void addUsernameCheckListener() {
        jTextField1.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private void checkUsername() {
                String username = jTextField1.getText().trim();
                if (username.isEmpty()) {
                    jLabel6.setText("");
                    jLabel6.setForeground(java.awt.Color.BLACK);
                    return;
                }

                String sql = "SELECT COUNT(*) FROM data WHERE username = ?";
                try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                     PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, username);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next() && rs.getInt(1) > 0) {
                            jLabel6.setText("Fail");
                            jLabel6.setForeground(java.awt.Color.RED);
                        } else {
                            jLabel6.setText("Pass");
                            jLabel6.setForeground(java.awt.Color.GREEN);
                        }
                    }
                } catch (SQLException e) {
                    jLabel6.setText("Error");
                    jLabel6.setForeground(java.awt.Color.ORANGE);
                }
            }
            @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { checkUsername(); }
            @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { checkUsername(); }
            @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { checkUsername(); }
        });
    }
}
