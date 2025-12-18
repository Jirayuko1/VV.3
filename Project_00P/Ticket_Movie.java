package Project_00P;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;

public class Ticket_Movie extends javax.swing.JFrame {

    private javax.swing.JCheckBox[] timeChecks;

    private static final String DB_URI
            = "jdbc:mysql://localhost:3306/ticket_movie"
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Bangkok";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";
    
    
    
    private String currentUser;
    
    public Ticket_Movie(String username) {
        initComponents();
        this.currentUser = username;
         postInit();  

        // สมมติคุณมี jLabel2 อยู่ในฟอร์ม Ticket_Movie
        jLabel2.setText("User: " + username);
    }

    public Ticket_Movie() {
        initComponents();
        
         postInit();  
        setupTimeSingleSelect();
        setCheckBoxVisible(false);
     
        

        jTextField1.setText("");
        jTextField2.setText("");
        jTextField1.setEditable(false);
        jTextField2.setEditable(false);

        // บังคับให้มีความกว้าง -> จะได้ไม่โดนบีบหายไป
        jTextField1.setColumns(28);
        jTextField2.setColumns(16);
        jTextField1.setPreferredSize(
                new java.awt.Dimension(260, jTextField1.getPreferredSize().height));
        jTextField2.setPreferredSize(
                new java.awt.Dimension(160, jTextField2.getPreferredSize().height));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jCheckBox1 = new javax.swing.JCheckBox();
        jCheckBox2 = new javax.swing.JCheckBox();
        jCheckBox3 = new javax.swing.JCheckBox();
        jCheckBox4 = new javax.swing.JCheckBox();
        jCheckBox5 = new javax.swing.JCheckBox();
        jSpinner1 = new javax.swing.JSpinner();
        jButton11 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton8.setText("Teacher's Diary");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton5.setText("Tee Yod");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton3.setText("Saranae Hao Hiao");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton7.setText("Tom Yum Goong 2");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton10.setText("Sab Sanit");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        jButton9.setText("Brother of the Year");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton2.setText("Everything Everywhere All At Once  ");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton1.setText("Parasite  ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton6.setText("Crazy Little Thing Called Love");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton4.setText("The Amazing Spider-Man");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jCheckBox1.setText("jCheckBox1");

        jCheckBox2.setText("jCheckBox2");

        jCheckBox3.setText("jCheckBox3");

        jCheckBox4.setText("jCheckBox4");

        jCheckBox5.setText("jCheckBox5");

        jButton11.setText("jButton11");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });

        jTextField1.setText("jTextField1");

        jTextField2.setText("jTextField2");

        jLabel2.setText("jLabel2");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 246, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jCheckBox1)
                                    .addComponent(jCheckBox2)
                                    .addComponent(jCheckBox4)
                                    .addComponent(jCheckBox3))
                                .addGap(90, 90, 90)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jCheckBox5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 410, Short.MAX_VALUE)
                                .addComponent(jButton11))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(168, 168, 168)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 407, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(236, 236, 236))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(243, 243, 243)
                .addComponent(jCheckBox1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jCheckBox2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jCheckBox3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jCheckBox4, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckBox5)
                .addContainerGap(74, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton8))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton10))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(63, 63, 63))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        jTextField1.setText("Teacher's Diary");
        loadMovieTime("time_on3");
        showImageOnLabel(jLabel1, "j9.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        jTextField1.setText("Tee Yod");
        loadMovieTime("time_on5");
        showImageOnLabel(jLabel1, "j4.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        jTextField1.setText("Saranae Hao Hiao");
        loadMovieTime("time_on3");
        showImageOnLabel(jLabel1, "j7.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        jTextField1.setText("Tom Yum Goong 2");
        loadMovieTime("time_on2");
        showImageOnLabel(jLabel1, "j5.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        jTextField1.setText("Sab Sanit");
        loadMovieTime("time_on5");
        showImageOnLabel(jLabel1, "j6.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        jTextField1.setText("Brother of the Year");
        loadMovieTime("time_on4");
        showImageOnLabel(jLabel1, "j10.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        jTextField1.setText("Everything Everywhere All At Once");
        loadMovieTime("time_on2");
        showImageOnLabel(jLabel1, "j1.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        jTextField1.setText("Parasite");
        loadMovieTime("time_on1");
        showImageOnLabel(jLabel1, "j2.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        jTextField1.setText("Crazy Little Thing Called Love");
        loadMovieTime("time_on1");
        showImageOnLabel(jLabel1, "j8.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        jTextField1.setText("The Amazing Spider-Man");
        loadMovieTime("time_on4");
        showImageOnLabel(jLabel1, "j3.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
   javax.swing.Icon posterIcon = jLabel1.getIcon();
    String movieName  = jTextField1.getText();
    String showTime   = jTextField2.getText();         // << ได้เวลาจากช่องนี้
    int seatCount     = (Integer) jSpinner1.getValue();
//    int movieIndex    = getMovieIndexByName(movieName); // << 1..10
    int movieIndex = getMovieIndexByName(movieName); // 1..10

    if (movieName.isEmpty() || showTime.isEmpty()) {
        JOptionPane.showMessageDialog(this, "กรุณาเลือกหนังและเวลาให้ครบก่อน");
        return;
    }
    if (movieIndex < 1) {
        JOptionPane.showMessageDialog(this, "ไม่รู้จักชื่อหนังนี้ ตรวจ mapping Movie1..Movie10");
        return;
    }

Chair chair = new Chair(posterIcon, currentUser, movieName, showTime, seatCount, movieIndex);
//    Chair chair = new Chair(posterIcon, currentUser, movieName, showTime, seatCount, movieIndex);
    chair.setLocationRelativeTo(this);
    chair.setVisible(true);
    this.dispose();
// ถ้าต้องการปิดหน้า Ticket_Movie
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton11ActionPerformed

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
            java.util.logging.Logger.getLogger(Ticket_Movie.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Ticket_Movie.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Ticket_Movie.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ticket_Movie.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ticket_Movie().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JCheckBox jCheckBox2;
    private javax.swing.JCheckBox jCheckBox3;
    private javax.swing.JCheckBox jCheckBox4;
    private javax.swing.JCheckBox jCheckBox5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
private void showImageOnLabel(javax.swing.JLabel label, String fileName) {
        try {
            java.net.URL url = getClass().getResource("/Project_00P/Image/" + fileName);
            if (url == null) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "ไม่พบไฟล์รูป: " + fileName + "\nตรวจพาธ /Project_00P/Image/",
                        "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }

            javax.swing.ImageIcon icon = new javax.swing.ImageIcon(url);
            java.awt.Image img = icon.getImage();

            // ปรับสเกลให้พอดีกับขนาด label ตอนนี้
            int w = label.getWidth();
            int h = label.getHeight();
            if (w <= 0 || h <= 0) { // กันกรณียังไม่ได้ layout
                w = 400;
                h = 300;   // ค่าเผื่อชั่วคราว
            }
            java.awt.Image scaled = img.getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH);
            label.setIcon(new javax.swing.ImageIcon(scaled));
            label.setText(null); // เอาข้อความ "jLabel50" ออก
        } catch (Exception ex) {
            ex.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "แสดงรูปไม่สำเร็จ: " + ex.getMessage());
        }
    }

    private void setCheckBoxVisible(boolean visible) {

        if (timeChecks == null) {
            return;     // กันกรณีถูกเรียกก่อน setup
        }
        for (javax.swing.JCheckBox cb : timeChecks) {
            cb.setVisible(visible);
        }
    }

    private void loadMovieTime(String t1) {

        System.out.printf("Loaded times = [%s, %s, %s, %s, %s]%n",
                jCheckBox1.getText(), jCheckBox2.getText(), jCheckBox3.getText(), jCheckBox4.getText(), jCheckBox5.getText());
        revalidate();
        repaint();

        final String sql = "SELECT time1,time2,time3,time4,time5 FROM time_on1 WHERE t1=? LIMIT 1";

        setCheckBoxVisible(false);
        clearTimeChecks();

        try (Connection con = DriverManager.getConnection(DB_URI, DB_USER, DB_PASS); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, t1);     // เช่น "time_on1"
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    jCheckBox1.setText(rs.getString("time1"));
                    jCheckBox2.setText(rs.getString("time2"));
                    jCheckBox3.setText(rs.getString("time3"));
                    jCheckBox4.setText(rs.getString("time4"));
                    jCheckBox5.setText(rs.getString("time5"));
                    setCheckBoxVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "ไม่พบรอบฉายสำหรับ: " + t1);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "DB error: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void setupTimeSingleSelect() {
        timeChecks = new javax.swing.JCheckBox[]{ jCheckBox1, jCheckBox2, jCheckBox3, jCheckBox4, jCheckBox5 };

    for (javax.swing.JCheckBox cb : timeChecks) {
        final javax.swing.JCheckBox thisCb = cb;
        thisCb.addActionListener(e -> {
            if (thisCb.isSelected()) {
                for (javax.swing.JCheckBox other : timeChecks)
                    if (other != thisCb) other.setSelected(false);
                jTextField2.setText(thisCb.getText());   // โชว์เวลาใน jTextField2
            } else {
                boolean any = false;
                for (javax.swing.JCheckBox other : timeChecks) if (other.isSelected()) { any = true; break; }
                if (!any) jTextField2.setText("");
                    }
                
            });
        }
    }

    private void clearTimeChecks() {
        if (timeChecks == null) {
            return;
        }
        for (javax.swing.JCheckBox cb : timeChecks) {
            cb.setSelected(false);
            cb.setText("");
        }
        jTextField2.setText("");  // เคลียร์เวลาทุกครั้งที่โหลดรอบใหม่
    }

    private void postInit() {
     setupTimeSingleSelect();         // ให้ checkbox เลือกได้ทีละอัน + อัปเดต jTextField2
        setCheckBoxVisible(false);

        jTextField1.setText("");
        jTextField2.setText("");
        jTextField1.setEditable(false);
        jTextField2.setEditable(false);

        jTextField1.setColumns(28);
        jTextField2.setColumns(16);
        jTextField1.setPreferredSize(
            new java.awt.Dimension(260, jTextField1.getPreferredSize().height));
        jTextField2.setPreferredSize(
            new java.awt.Dimension(160, jTextField2.getPreferredSize().height));
    }
private int getMovieIndexByName(String name) {
    // กำหนด mapping ให้ตรงกับ "Movie1..Movie10" ที่คุณตั้งใจ
    // *** ตรวจให้ชัวร์อีกที: ชื่อที่ set ใน jTextField1 แต่ละปุ่ม ***
    switch (name) {
        case "Parasite": return 1; // Movie1
        case "Everything Everywhere All At Once": return 2; // Movie2
        case "Saranae Hao Hiao": return 3; // Movie3
        case "The Amazing Spider-Man": return 4; // Movie4
        case "Tee Yod": return 5; // Movie5
        case "Crazy Little Thing Called Love": return 6; // Movie6
        case "Tom Yum Goong 2": return 7; // Movie7
        case "Teacher's Diary": return 8; // Movie8
        case "Brother of the Year": return 9; // Movie9
        case "Sab Sanit": return 10; // Movie10
        default: return -1;
    }
}

}
