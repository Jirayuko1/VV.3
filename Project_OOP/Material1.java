package Project_OOP;

import Project_OOP.JFrame_login;
import java.awt.BorderLayout;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class Material1 extends javax.swing.JFrame {
    
   private static final String DB_URL =
    "jdbc:sqlite:D:/Documents/Desktop/เรียน/เขียนโปรแกรม/JavaApplication/src/Project_OOP/mydata.db";

private JCheckBox[] materialChecks;
private JLabel[] sizeLabels;
private JLabel[] priceLabels;

private Connection open() throws SQLException {
    Connection conn = DriverManager.getConnection(DB_URL);
    try (Statement st = conn.createStatement()) {
        st.execute("PRAGMA journal_mode=WAL");     // อ่านได้พร้อมกับเขียน
        st.execute("PRAGMA synchronous=NORMAL");
        st.execute("PRAGMA foreign_keys=ON");
    }
    return conn;
}

      public Material1(String username) {
        initComponents();
    jLabel42.setText(username); // แสดง username ที่ส่งมา
    startDateTimeLabel();       // เริ่มแสดงวัน+เวลา
    afterInit();
    jLabel46.setText("");
    jLabel42.setText(username); // แสดง username ที่ส่งมา
    startDateTimeLabel();
    afterInit();
    jLabel46.setText("");
    
    jTable3.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

// อัปเดตช่องข้อความเมื่อมีการเปลี่ยนแถวที่ถูกเลือก (รองรับทั้งคลิกเมาส์และคีย์บอร์ด)
jTable3.getSelectionModel().addListSelectionListener(e -> {
    if (e.getValueIsAdjusting()) return;  // กันการยิงซ้ำระหว่างลากเมาส์

    int viewRow = jTable3.getSelectedRow();
    if (viewRow < 0) return; // ยังไม่ได้เลือกแถว

    // ถ้ามีการ sort/filter ใช้ convertRowIndexToModel ให้ชี้ไปยังแถวจริงใน model
    int modelRow = jTable3.convertRowIndexToModel(viewRow);
    javax.swing.table.TableModel tm = jTable3.getModel();

    // ระบุคอลัมน์: 0 = ID, 1 = Username, 2 = Project_Name
    Object idVal = tm.getValueAt(modelRow, 0);
    Object projVal = tm.getValueAt(modelRow, 2);

    jTextField7.setText(idVal == null ? "" : idVal.toString());
    jTextField9.setText(projVal == null ? "" : projVal.toString());
});

    // โหลด bill ของผู้ใช้คนนี้
    SwingUtilities.invokeLater(this::loadBillsForCurrentUser);
   
}

// Constructor เปล่า (ถ้ายังต้องใช้ NetBeans preview)
public Material1() {
    initComponents(); 
        startDateTimeLabel();
        afterInit();
        jLabel46.setText("");
        
        
        // โหลดข้อมูลใส่ JTable ทันทีเมื่อเปิดหน้าต่าง
    javax.swing.SwingUtilities.invokeLater(this::loadOrderData);
        
        setLayout(new BorderLayout());  // ใช้ BorderLayout เป็นเลย์เอาต์หลักของ JFrame

setExtendedState(java.awt.Frame.MAXIMIZED_BOTH); // เปิดหน้าต่างแบบเต็มจอ

// ---------- จัดรูปแบบหัวข้อ/ป้าย ----------
jLabel31.setHorizontalAlignment(SwingConstants.CENTER);
jLabel31.setVerticalAlignment(SwingConstants.CENTER);
jLabel31.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));

jLabel40.setHorizontalAlignment(SwingConstants.CENTER);
jLabel40.setVerticalAlignment(SwingConstants.CENTER);
jLabel40.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 30));
        
jLabel41.setHorizontalAlignment(SwingConstants.CENTER);
jLabel41.setVerticalAlignment(SwingConstants.CENTER);
jLabel41.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 18));

jLabel42.setHorizontalAlignment(SwingConstants.CENTER);
jLabel42.setVerticalAlignment(SwingConstants.CENTER);
jLabel42.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 18));

jLabel50.setHorizontalAlignment(SwingConstants.CENTER);
jLabel50.setVerticalAlignment(SwingConstants.CENTER);

        // ตั้งอาเรย์คอมโพเนนต์ครั้งเดียว
materialChecks = new JCheckBox[]{
    jCheckBox1, jCheckBox2, jCheckBox3, jCheckBox4, jCheckBox5,
    jCheckBox6, jCheckBox7, jCheckBox8, jCheckBox9, jCheckBox10,
    jCheckBox11, jCheckBox12, jCheckBox13, jCheckBox14, jCheckBox15
};
sizeLabels = new JLabel[]{
    jLabel1, jLabel2, jLabel3, jLabel4, jLabel5,
    jLabel6, jLabel7, jLabel8, jLabel9, jLabel10,
    jLabel11, jLabel12, jLabel13, jLabel14, jLabel15
};
priceLabels = new JLabel[]{
    jLabel16, jLabel17, jLabel18, jLabel19, jLabel20,
    jLabel21, jLabel22, jLabel23, jLabel24, jLabel25,
    jLabel26, jLabel27, jLabel28, jLabel29, jLabel30
};

// เริ่มต้นซ่อน/ล้าง
resetMaterialArea();
    clearFormFields();
    addAutoFillListener();
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jButton7 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel31 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel39 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jLabel50 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jButton11 = new javax.swing.JButton();
        jTextField6 = new javax.swing.JTextField();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jButton12 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jCheckBox1 = new javax.swing.JCheckBox();
        jCheckBox2 = new javax.swing.JCheckBox();
        jCheckBox8 = new javax.swing.JCheckBox();
        jCheckBox9 = new javax.swing.JCheckBox();
        jCheckBox10 = new javax.swing.JCheckBox();
        jCheckBox11 = new javax.swing.JCheckBox();
        jCheckBox12 = new javax.swing.JCheckBox();
        jCheckBox13 = new javax.swing.JCheckBox();
        jCheckBox14 = new javax.swing.JCheckBox();
        jCheckBox15 = new javax.swing.JCheckBox();
        jCheckBox3 = new javax.swing.JCheckBox();
        jCheckBox4 = new javax.swing.JCheckBox();
        jCheckBox5 = new javax.swing.JCheckBox();
        jCheckBox6 = new javax.swing.JCheckBox();
        jCheckBox7 = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        jTextField7 = new javax.swing.JTextField();
        jLabel47 = new javax.swing.JLabel();
        jButton13 = new javax.swing.JButton();
        jLabel49 = new javax.swing.JLabel();
        jTextField9 = new javax.swing.JTextField();
        jLabel48 = new javax.swing.JLabel();
        jButton14 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton7.setText("HMR_White");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton5.setText("Frame Wood");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setText("Plywood_Core");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton3.setText("Plywood_Black");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton9.setText("Pine_Wood");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton8.setText("Rubber_Wood ");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton4.setText("MDF");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton2.setText("HMR");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel31.setText("Material");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton8, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButton7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton7)
                .addContainerGap(126, Short.MAX_VALUE))
        );

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        jLabel35.setText("Material");

        jLabel36.setText("Size");

        jLabel37.setText("Price");

        jLabel38.setText("Quantity");

        jButton1.setText("Add ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel39.setText("Total price");

        jTextField5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel35, javax.swing.GroupLayout.DEFAULT_SIZE, 72, Short.MAX_VALUE))
                        .addGap(139, 139, 139))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(2, 2, 2))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel39)
                                .addGap(47, 47, 47))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel35)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel39, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel36)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel37)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel38)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 12, Short.MAX_VALUE))
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel41.setText("Hello");

        jLabel42.setText("Username");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel41, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(93, 93, 93))
            .addComponent(jLabel42, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel41)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel42)
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 21, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 253, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 22, Short.MAX_VALUE)
        );

        jLabel50.setText("jLabel50");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "No", "Material", "Size", "Price", "Quantity", "Total"
            }
        ));
        jTable1.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jTable1AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jButton11.setText("Delete");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });

        jLabel43.setText("Project Name");

        jLabel44.setText("Date_Time");

        jLabel45.setText("ID Project");

        jLabel46.setText("jLabel46");

        jButton12.setText("Export");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });

        jButton10.setText("Save");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel45)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 123, Short.MAX_VALUE)
                        .addComponent(jButton11)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel45)
                    .addComponent(jLabel46)
                    .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel43)
                    .addComponent(jLabel44))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton10))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jCheckBox1.setText("jCheckBox1");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });

        jCheckBox2.setText("jCheckBox1");
        jCheckBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox2ActionPerformed(evt);
            }
        });

        jCheckBox8.setText("jCheckBox1");

        jCheckBox9.setText("jCheckBox1");

        jCheckBox10.setText("jCheckBox1");

        jCheckBox11.setText("jCheckBox1");

        jCheckBox12.setText("jCheckBox1");

        jCheckBox13.setText("jCheckBox1");

        jCheckBox14.setText("jCheckBox1");

        jCheckBox15.setText("jCheckBox1");

        jCheckBox3.setText("jCheckBox1");
        jCheckBox3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox3ActionPerformed(evt);
            }
        });

        jCheckBox4.setText("jCheckBox1");
        jCheckBox4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox4ActionPerformed(evt);
            }
        });

        jCheckBox5.setText("jCheckBox1");

        jCheckBox6.setText("jCheckBox1");

        jCheckBox7.setText("jCheckBox1");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("jLabel1");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("jLabel1");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("jLabel1");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel16.setText("jLabel1");

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel17.setText("jLabel1");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel18.setText("jLabel1");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("jLabel1");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel19.setText("jLabel1");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("jLabel1");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("jLabel1");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("jLabel1");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("jLabel1");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel20.setText("jLabel1");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel21.setText("jLabel1");

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel22.setText("jLabel1");

        jLabel23.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel23.setText("jLabel1");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("jLabel1");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setText("jLabel1");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("jLabel1");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel12.setText("jLabel1");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel13.setText("jLabel1");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setText("jLabel1");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel15.setText("jLabel1");

        jLabel27.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel27.setText("jLabel1");

        jLabel28.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel28.setText("jLabel1");

        jLabel29.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel29.setText("jLabel1");

        jLabel30.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel30.setText("jLabel1");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel24.setText("jLabel1");

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel25.setText("jLabel1");

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel26.setText("jLabel1");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jCheckBox3)
                    .addComponent(jCheckBox1)
                    .addComponent(jCheckBox2)
                    .addComponent(jCheckBox4)
                    .addComponent(jCheckBox5)
                    .addComponent(jCheckBox6)
                    .addComponent(jCheckBox7)
                    .addComponent(jCheckBox8)
                    .addComponent(jCheckBox10)
                    .addComponent(jCheckBox9)
                    .addComponent(jCheckBox11)
                    .addComponent(jCheckBox12)
                    .addComponent(jCheckBox13)
                    .addComponent(jCheckBox14)
                    .addComponent(jCheckBox15))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 77, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel19))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel18))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel16))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel17))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jLabel13))
                                            .addComponent(jLabel14)))
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel20, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel21, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel22, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel23, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel24)
                                        .addComponent(jLabel25))))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel26, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel27, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel28, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel29, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel30, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jCheckBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jCheckBox3)
                    .addComponent(jLabel17))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jCheckBox2)
                    .addComponent(jLabel18))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jCheckBox4)
                    .addComponent(jLabel19))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox5)
                    .addComponent(jLabel5)
                    .addComponent(jLabel20))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox6)
                    .addComponent(jLabel6)
                    .addComponent(jLabel21))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox7)
                    .addComponent(jLabel7)
                    .addComponent(jLabel22))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox8)
                    .addComponent(jLabel8)
                    .addComponent(jLabel23))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jCheckBox9)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jCheckBox10))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel24)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel25)
                            .addComponent(jLabel10))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox11)
                    .addComponent(jLabel11)
                    .addComponent(jLabel26))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox12)
                    .addComponent(jLabel12)
                    .addComponent(jLabel27))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox13)
                    .addComponent(jLabel13)
                    .addComponent(jLabel28))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox14)
                    .addComponent(jLabel14)
                    .addComponent(jLabel29))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox15)
                    .addComponent(jLabel15)
                    .addComponent(jLabel30))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel40.setText("Sgyver Material");

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", "Username", "P_name"
            }
        ));
        jScrollPane3.setViewportView(jTable3);
        if (jTable3.getColumnModel().getColumnCount() > 0) {
            jTable3.getColumnModel().getColumn(0).setResizable(false);
        }

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Material", "Size", "Price", "Quantity"
            }
        ));
        jScrollPane2.setViewportView(jTable2);
        if (jTable2.getColumnModel().getColumnCount() > 0) {
            jTable2.getColumnModel().getColumn(1).setResizable(false);
        }

        jLabel47.setText("ID");

        jButton13.setText("Find");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });

        jLabel49.setText("Project_name");

        jLabel48.setText("Find bill");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel48, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel47)
                            .addComponent(jLabel49))
                        .addGap(1, 1, 1)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextField9, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                            .addComponent(jTextField7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                        .addComponent(jButton13)))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addComponent(jLabel48)
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel47))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel49)
                            .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );

        jButton14.setText("Exit");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(1076, 1076, 1076)
                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(12, 12, 12)
                                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 417, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(54, 54, 54)
                                            .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGap(28, 28, 28)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(2, 2, 2)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(290, 290, 290)
                                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(39, 39, 39)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(218, 218, 218)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jButton14)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(35, 35, 35))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

  
    
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
 loadCategory("HMR"); 
 showImageOnLabel(jLabel50, "HMR.jpg");
// TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
loadCategory("Plywood_Black");
showImageOnLabel(jLabel50, "Plywood_Black.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
loadCategory("MDF");
showImageOnLabel(jLabel50, "MDF.jpg");
// TODO add your handling code here:         
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
loadCategory("Frame_wood");
showImageOnLabel(jLabel50, "Frame wood.jpg");
// TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
loadCategory("Plywood_Core");
showImageOnLabel(jLabel50, "Plywood_Core.jpg");
// TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
loadCategory("HMR_White");
showImageOnLabel(jLabel50, "HMR_White.png");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
loadCategory("Rubber_Wood");
showImageOnLabel(jLabel50, "Rubber_Wood.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
loadCategory("Pine_Wood");
showImageOnLabel(jLabel50, "Pine_Wood.jpg");
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed


        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
saveOrder();
// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed
    
     
    private void jTable1AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jTable1AncestorAdded
       // TODO add your handling code here:
    }//GEN-LAST:event_jTable1AncestorAdded

    private void jTextField5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
int ok = JOptionPane.showConfirmDialog(
            this,
            "Delete all data in the table. [Order] ?",
            "Confirm deletion",
            JOptionPane.YES_NO_OPTION
    );
    if (ok != JOptionPane.YES_OPTION) return;

    final String url = "jdbc:sqlite:D:/Documents/Desktop/เรียน/เขียนโปรแกรม/JavaApplication/src/Project_OOP/mydata.db";

    try (java.sql.Connection conn = java.sql.DriverManager.getConnection(url);
         java.sql.PreparedStatement ps = conn.prepareStatement("DELETE FROM [Order]")) {

        ps.executeUpdate();         // ลบทุกแถวในตาราง
        loadOrderData();            // รีเฟรช JTable ให้ว่างทันที
        jTextField5.setText("");    // เคลียร์ total

        JOptionPane.showMessageDialog(this, "Delete all successfully");
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Delete failed: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }

        // TODO add your handling code here:
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jCheckBox4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox4ActionPerformed

    private void jCheckBox3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox3ActionPerformed

    private void jCheckBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox2ActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
exportTableToCSV(jTable1);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
  int ok = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Ordering steps must be recorded at the builder level.?",
        "Confirm save",
        javax.swing.JOptionPane.YES_NO_OPTION
    );
    if (ok != javax.swing.JOptionPane.YES_OPTION) return;

    final String username = jLabel42.getText().trim();
    final String project  = jTextField6.getText().trim();

    final String dt = jLabel44.getText().trim(); // dd/MM/yyyy HH:mm:ss
    String date, time;
    int sp = dt.indexOf(' ');
    if (sp > 0) { date = dt.substring(0, sp); time = dt.substring(sp + 1); }
    else { date = dt; time = ""; }

    try {
        String billId = resolveBillId(date, time);
        jLabel46.setText(billId); // โชว์บนจอด้วย

        final String SELECT_ORDER =
            "SELECT Material, Size, Price, Quantity FROM [Order]";
        final String INSERT_BILL =
            "INSERT INTO bill (ID, Username, Project_Name, Date, Time, Material, Size, Price, Quantity) " +
            "VALUES (?,?,?,?,?,?,?,?,?)";
        final String CLEAR_ORDER = "DELETE FROM [Order]";

        try (java.sql.Connection con = java.sql.DriverManager.getConnection(DB_URL)) {
            con.setAutoCommit(false);

            try (java.sql.PreparedStatement sel = con.prepareStatement(SELECT_ORDER);
                 java.sql.ResultSet rs = sel.executeQuery();
                 java.sql.PreparedStatement ins = con.prepareStatement(INSERT_BILL)) {

                boolean hasRow = false;
                while (rs.next()) {
                    hasRow = true;
                    ins.setString(1, billId);
                    ins.setString(2, username);
                    ins.setString(3, project.isEmpty() ? null : project); // บันทึก Project_Name
                    ins.setString(4, date);
                    ins.setString(5, time);
                    ins.setString(6, rs.getString("Material"));
                    ins.setInt(7,    rs.getInt("Size"));
                    ins.setInt(8,    rs.getInt("Price"));
                    ins.setInt(9,    rs.getInt("Quantity"));
                    ins.addBatch();
                }

                if (!hasRow) {
                    con.rollback();
                    javax.swing.JOptionPane.showMessageDialog(this, "There is no data in the Order to save.");
                    return;
                }

                ins.executeBatch();

                try (java.sql.PreparedStatement clr = con.prepareStatement(CLEAR_ORDER)) {
                    clr.executeUpdate();
                }
                con.commit();

            } catch (java.sql.SQLException ex) {
                con.rollback();
                throw ex;
            }

            javax.swing.JOptionPane.showMessageDialog(
                this, "Successfully recorded into bill(ID: " + billId + ") And clear the order."
            );

            // รีเฟรชฝั่ง Order
            loadOrderData();
            jTextField5.setText("");

            // ✅ รีเฟรช jTable3 ให้เห็นรายการ bill ล่าสุดของ user นี้ “ทันที”
            //   ใช้ invokeLater ให้ UI อัปเดตก่อนค่อยใส่ selection/scroll
            javax.swing.SwingUtilities.invokeLater(() -> {
                loadBillsForCurrentUser();            // <-- เพิ่มบรรทัดนี้
                // (ทางเลือก) เลื่อนขึ้นบนสุดและเลือกแถวแรก
                if (jTable3.getRowCount() > 0) {
                    jTable3.setRowSelectionInterval(0, 0);
                    jTable3.scrollRectToVisible(jTable3.getCellRect(0, 0, true));
                }
            });

            // ค่อยล้าง Project Name หลังบันทึกเสร็จ
            jTextField6.setText("");
            jTextField6.requestFocus();
        }
    } catch (java.sql.SQLException e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Save failed: " + e.getMessage(),
                "DB Error", javax.swing.JOptionPane.ERROR_MESSAGE);
    }

        // TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
 String id = jTextField7.getText().trim();
    String project = jTextField9.getText().trim();

    if (id.isEmpty() && project.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter at least 1 ID or Project_Name field.");
        return;
    }

    loadBillDetails(id.isEmpty() ? null : id, project.isEmpty() ? null : project);

        // TODO add your handling code here:
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
 int confirm = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Do you want to log out??",
            "Confirm logout",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.QUESTION_MESSAGE
    );
    
    if (confirm == javax.swing.JOptionPane.YES_OPTION) {
        // ปิดหน้าปัจจุบัน
        this.dispose();
        
        System.exit(0);
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton14ActionPerformed
   
   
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
            java.util.logging.Logger.getLogger(Material1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Material1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Material1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Material1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
               new Material1().setVisible(true);
                    
            }
        });
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JCheckBox jCheckBox10;
    private javax.swing.JCheckBox jCheckBox11;
    private javax.swing.JCheckBox jCheckBox12;
    private javax.swing.JCheckBox jCheckBox13;
    private javax.swing.JCheckBox jCheckBox14;
    private javax.swing.JCheckBox jCheckBox15;
    private javax.swing.JCheckBox jCheckBox2;
    private javax.swing.JCheckBox jCheckBox3;
    private javax.swing.JCheckBox jCheckBox4;
    private javax.swing.JCheckBox jCheckBox5;
    private javax.swing.JCheckBox jCheckBox6;
    private javax.swing.JCheckBox jCheckBox7;
    private javax.swing.JCheckBox jCheckBox8;
    private javax.swing.JCheckBox jCheckBox9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField9;
    // End of variables declaration//GEN-END:variables

    private void resetMaterialArea() {
   // วนให้ครบทุกตำแหน่งของอาเรย์ checkbox
    for (int i = 0; i < materialChecks.length; i++) {
        JCheckBox cb = materialChecks[i];   // อ้างถึง checkbox ตัวที่ i

        cb.setSelected(false);              // เอาติ๊กออก (ไม่ให้เลือกค้าง)
        cb.setVisible(false);               // ซ่อนไว้ก่อน (จะแสดงเฉพาะตัวที่มีข้อมูลจริง)
        cb.setText("");                     // ล้างข้อความชื่อวัสดุเดิม

        // กันเหตุ “ยิงซ้ำ” เวลาโหลดหมวดใหม่: ลบ ItemListener เดิมทั้งหมดออกก่อน
        for (java.awt.event.ItemListener il : cb.getItemListeners()) {
            cb.removeItemListener(il);
        }

        sizeLabels[i].setText("");          // ล้างข้อความ Size ตำแหน่งเดียวกัน
        priceLabels[i].setText("");         // ล้างข้อความ Price ตำแหน่งเดียวกัน
    }
}

// เคลียร์ช่องกรอกฟอร์ม (Material / Size / Price / Quantity)
private void clearFormFields() {
    jTextField1.setText("");  // เคลียร์ Material
    jTextField2.setText("");  // เคลียร์ Size
    jTextField3.setText("");  // เคลียร์ Price
    jTextField4.setText("");  // เคลียร์ Quantity
}

// โหลดสินค้าตามชื่อ table (หมวด) แล้วผูกเข้ากับ Checkbox/Label ทีละแถว
private void loadCategory(String tableName) {
    clearFormFields();    // เคลียร์ค่าฟอร์มก่อน
    resetMaterialArea();  // รีเซ็ตโซนแสดงรายการก่อนเติมข้อมูลใหม่

    // สร้างคำสั่ง SQL ตามชื่อ table ที่ส่งเข้ามา (เช่น "HMR", "MDF", ...)
    String sql = "SELECT Material, Size, Price FROM " + tableName;

    // เปิดการเชื่อมต่อฐานข้อมูล + เตรียม statement + รันคำสั่ง แล้วได้ผลลัพธ์เป็น ResultSet
    try (java.sql.Connection conn = java.sql.DriverManager.getConnection(DB_URL);
         java.sql.PreparedStatement ps = conn.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        int index = 0; // ชี้ตำแหน่งในอาเรย์ checkbox/label ที่จะใส่ข้อมูล
        // วนอ่านผลลัพธ์จากฐานข้อมูลทีละแถว จนกว่าจะหมด หรือครบ 15 ช่อง
        while (rs.next() && index < materialChecks.length) {
            // ดึงค่าคอลัมน์จากแถวปัจจุบัน
            final String m = rs.getString("Material"); // ชื่อวัสดุ
            final String s = rs.getString("Size");     // ขนาด
            final String p = rs.getString("Price");    // ราคา

            // อ้างถึง checkbox ตำแหน่งที่จะใส่ข้อมูล
            final JCheckBox cb = materialChecks[index];

            cb.setText(m);         // ใส่ชื่อวัสดุลง checkbox
            cb.setVisible(true);   // แสดง checkbox ตัวนี้ เพราะมีข้อมูลจริง
            sizeLabels[index].setText(s); // โชว์ขนาดที่ label คู่กัน
            priceLabels[index].setText(p); // โชว์ราคาใน label คู่กัน

            // ผูกพฤติกรรมเมื่อมีการ "ติ๊ก" checkbox ตัวนี้
            cb.addItemListener(e -> {
                // ถ้า checkbox นี้ถูกเลือก
                if (cb.isSelected()) {
                    // ยกเลิกการเลือก checkbox ตัวอื่นทั้งหมด (ทำให้เลือกได้ทีละตัว)
                    for (JCheckBox other : materialChecks) {
                        if (other != cb) other.setSelected(false);
                    }
                    // กรอกค่ารายการที่เลือกลงในช่องกรอกด้านล่างอัตโนมัติ
                    jTextField1.setText(m); // Material
                    jTextField2.setText(s); // Size
                    jTextField3.setText(p); // Price
                }
            });

            index++; // ขยับไปตำแหน่งถัดไป
        }

        // ถ้าข้อมูลน้อยกว่าจำนวนช่องที่มี ให้ซ่อนช่องที่เหลือ
        for (int i = index; i < materialChecks.length; i++) {
            materialChecks[i].setVisible(false); // ซ่อน checkbox ที่ไม่มีข้อมูล
            sizeLabels[i].setText("");           // ล้าง label size
            priceLabels[i].setText("");          // ล้าง label price
        }

    } catch (java.sql.SQLException ex) {
        ex.printStackTrace();
        // แจ้งผู้ใช้เมื่อโหลดข้อมูลล้มเหลว
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Load data " + tableName + " fail: " + ex.getMessage(),
            "Error",
            javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}

    private void saveOrder() {
   String material  = jTextField1.getText().trim();
    String size      = jTextField2.getText().trim();
    String priceText = jTextField3.getText().trim();
    String qtyText   = jTextField4.getText().trim();

    if (material.isEmpty() || size.isEmpty() || priceText.isEmpty() || qtyText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in all information.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    double price; int qty;
    try {
        price = Double.parseDouble(priceText.replace(",", ""));
        qty   = Integer.parseInt(qtyText.replace(",", ""));
    } catch (NumberFormatException nfe) {
        JOptionPane.showMessageDialog(this, "Price/Quantity must be numeric", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    final String checkSql  = "SELECT Quantity FROM [Order] WHERE Material=? AND Size=?";
    final String updateSql = "UPDATE [Order] SET Quantity=?, Price=? WHERE Material=? AND Size=?";
    final String insertSql = "INSERT INTO [Order] (Material, Size, Price, Quantity) VALUES (?,?,?,?)";

    try (Connection conn = open()) {
        conn.setAutoCommit(false); // เริ่มทรานแซกชัน

        try (PreparedStatement chk = conn.prepareStatement(checkSql)) {
            chk.setString(1, material);
            chk.setString(2, size);
            try (ResultSet rs = chk.executeQuery()) {
                if (rs.next()) {
                    int newQty = rs.getInt(1) + qty;
                    try (PreparedStatement up = conn.prepareStatement(updateSql)) {
                        up.setInt(1, newQty);
                        up.setDouble(2, price);
                        up.setString(3, material);
                        up.setString(4, size);
                        up.executeUpdate();
                    }
                } else {
                    try (PreparedStatement ins = conn.prepareStatement(insertSql)) {
                        ins.setString(1, material);
                        ins.setString(2, size);
                        ins.setDouble(3, price);
                        ins.setInt(4, qty);
                        ins.executeUpdate();
                    }
                }
            }
        }

        conn.commit(); // จบทรานแซกชัน
        
        showProjectIdIfEmpty();  // ให้ jLabel46 โผล่ Bill ID ตั้งแต่มีรายการแรกใน Order
        
//        JOptionPane.showMessageDialog(this, "Save complete");
        loadOrderData();     // รีเฟรชตารางทันที
        clearSelectionOnly();// ล้างฟอร์ม/ติ๊ก

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Save failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
private void clearSelectionOnly() {
    // เคลียร์ช่องกรอก
    jTextField1.setText("");
    jTextField2.setText("");
    jTextField3.setText("");
    jTextField4.setText("");
    // ยกเลิกการเลือก checkbox ทั้งหมด แต่ไม่ซ่อน ไม่ลบข้อความ
    if (materialChecks != null) {
        for (javax.swing.JCheckBox cb : materialChecks) {
            cb.setSelected(false);
        }
    }
}

    private void loadOrderData() {
 SwingUtilities.invokeLater(() -> {
        final String sql = "SELECT Material, Size, Price, Quantity FROM [Order]";
        try (Connection conn = open();
     PreparedStatement ps = conn.prepareStatement(sql);
     ResultSet rs = ps.executeQuery()) {


            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);
            double grandTotal = 0.0;
            int no = 1;

            while (rs.next()) {
                double price = rs.getDouble("Price");
                int qty = rs.getInt("Quantity");
                double total = price * qty;
                grandTotal += total;

                model.addRow(new Object[]{ no++, rs.getString("Material"), rs.getString("Size"), price, qty, total });
            }
            jTextField5.setText(String.format("%,.2f", grandTotal));
            jTable1.revalidate();
            jTable1.repaint();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Data loading failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });
 
}

    private void addAutoFillListener() {
    jTextField1.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
        private void updateField() {
            String text = jTextField1.getText().trim();
            if (!text.isEmpty()) {
                jTextField4.setText("1");
            } else {
                jTextField4.setText("");
            }
        }

        @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { updateField(); }
        @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { updateField(); }
        @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { updateField(); }
    });}

    private void startDateTimeLabel() {
      javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        java.time.format.DateTimeFormatter formatter =
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        jLabel44.setText(now.format(formatter)); // แสดงใน jLabel44
    });
    timer.start();
    }

    private void afterInit() {
    startDateTimeLabel();

    // ถ้าต้องการโหลดข้อมูลตอนเปิดหน้าจอ
    javax.swing.SwingUtilities.invokeLater(this::loadOrderData);

    setLayout(new java.awt.BorderLayout());
    setExtendedState(java.awt.Frame.MAXIMIZED_BOTH);

    // หัวข้อ/ป้าย
    jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabel31.setVerticalAlignment(javax.swing.SwingConstants.CENTER);
    jLabel31.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));

    jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabel40.setVerticalAlignment(javax.swing.SwingConstants.CENTER);
    jLabel40.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 30));

    jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabel41.setVerticalAlignment(javax.swing.SwingConstants.CENTER);
    jLabel41.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 18));

    jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabel42.setVerticalAlignment(javax.swing.SwingConstants.CENTER);
    jLabel42.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 18));

    // เตรียมอาเรย์คอมโพเนนต์ (สำคัญ! ใช้ใน loadCategory)
    materialChecks = new javax.swing.JCheckBox[]{
        jCheckBox1, jCheckBox2, jCheckBox3, jCheckBox4, jCheckBox5,
        jCheckBox6, jCheckBox7, jCheckBox8, jCheckBox9, jCheckBox10,
        jCheckBox11, jCheckBox12, jCheckBox13, jCheckBox14, jCheckBox15
    };
    sizeLabels = new javax.swing.JLabel[]{
        jLabel1, jLabel2, jLabel3, jLabel4, jLabel5,
        jLabel6, jLabel7, jLabel8, jLabel9, jLabel10,
        jLabel11, jLabel12, jLabel13, jLabel14, jLabel15
    };
    priceLabels = new javax.swing.JLabel[]{
        jLabel16, jLabel17, jLabel18, jLabel19, jLabel20,
        jLabel21, jLabel22, jLabel23, jLabel24, jLabel25,
        jLabel26, jLabel27, jLabel28, jLabel29, jLabel30
    };

    resetMaterialArea();
    clearFormFields();
    addAutoFillListener();
}

    /** DDMMYY โดย YY เป็นปี พ.ศ. 2 หลัก */
private String thaiDDMMYY(java.time.LocalDate date) {
    int buddhistYear = date.getYear() + 543;
    int yy = buddhistYear % 100;
    return String.format("%02d%02d%02d", date.getDayOfMonth(), date.getMonthValue(), yy);
}

/** หา/สร้าง Bill ID จากตาราง bill: วันเดียวกัน + “เวลาเดียวกัน” = บิลเดียวกัน */
private String resolveBillId(String date, String time) throws java.sql.SQLException {
    // 1) ถ้ามีบิลวัน+เวลาเดียวกันอยู่แล้ว → ใช้ ID เดิม
    try (java.sql.Connection con = java.sql.DriverManager.getConnection(DB_URL);
         java.sql.PreparedStatement ps = con.prepareStatement(
                 "SELECT ID FROM bill WHERE Date=? AND Time=? LIMIT 1")) {
        ps.setString(1, date);
        ps.setString(2, time);
        try (java.sql.ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getString(1);
        }
    }

    // 2) ไม่มีบิลเวลาเดียวกัน → คิดเลขรันจากจำนวนเวลาที่มีในวันนั้น
    java.time.format.DateTimeFormatter f = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
    java.time.LocalDate d = java.time.LocalDate.parse(date, f);
    String prefix = thaiDDMMYY(d); // เช่น 160868

    int countDistinctTime = 0;
    try (java.sql.Connection con = java.sql.DriverManager.getConnection(DB_URL);
         java.sql.PreparedStatement ps = con.prepareStatement(
                 "SELECT COUNT(DISTINCT Time) FROM bill WHERE Date=?")) {
        ps.setString(1, date);
        try (java.sql.ResultSet rs = ps.executeQuery()) {
            if (rs.next()) countDistinctTime = rs.getInt(1);
        }
    }
    int seq = countDistinctTime + 1;  // เริ่ม 0001
    return prefix + String.format("%04d", seq); // เช่น 1608680001
}

/** สร้าง/แสดง Bill ID บน jLabel46 “ครั้งแรก” ที่มีการเพิ่มรายการเข้า Order */
private void showProjectIdIfEmpty() {
    String cur = jLabel46.getText();
    // ถ้าเป็นค่าว่างหรือ placeholder ให้ไปสร้าง Bill ID
    if (cur != null) {
        String t = cur.trim();
        if (!t.isEmpty() && !t.equals("jLabel46")) return;
    }

    String dt = jLabel44.getText().trim(); // dd/MM/yyyy HH:mm:ss
    if (dt.isEmpty()) return;

    String date, time;
    int sp = dt.indexOf(' ');
    if (sp > 0) { date = dt.substring(0, sp); time = dt.substring(sp + 1); }
    else { date = dt; time = ""; }

    // ถ้าจะรวมเป็นบิลระดับ "นาที" ให้เปิดบรรทัดนี้
    // if (time.length() >= 5) time = time.substring(0, 5); // HH:mm

    try {
        String billId = resolveBillId(date, time);
        jLabel46.setText(billId);
    } catch (java.sql.SQLException ex) {
        ex.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this,
            "Bill number calculation failed: " + ex.getMessage(),
            "DB Error", javax.swing.JOptionPane.ERROR_MESSAGE);
    }
}

private void showImageOnLabel(javax.swing.JLabel label, String fileName) {
    try {
        java.net.URL url = getClass().getResource("/Project_OOP/Image/" + fileName);
        if (url == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Image file not found: " + fileName + "\nตรวจพาธ /Project_OOP/Image/",
                    "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        javax.swing.ImageIcon icon = new javax.swing.ImageIcon(url);
        java.awt.Image img = icon.getImage();

        // ปรับสเกลให้พอดีกับขนาด label ตอนนี้
        int w = label.getWidth();
        int h = label.getHeight();
        if (w <= 0 || h <= 0) { // กันกรณียังไม่ได้ layout
            w = 400; h = 300;   // ค่าเผื่อชั่วคราว
        }
        java.awt.Image scaled = img.getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH);
        label.setIcon(new javax.swing.ImageIcon(scaled));
        label.setText(null); // เอาข้อความ "jLabel50" ออก
    } catch (Exception ex) {
        ex.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Failed to display image: " + ex.getMessage());
    }
}
private void loadBillsForCurrentUser() {
    String currentUser = (jLabel42.getText() == null) ? "" : jLabel42.getText().trim();
    if (currentUser.isEmpty() || currentUser.equalsIgnoreCase("Username")) return;

    DefaultTableModel model = new DefaultTableModel(
        new Object[]{"ID", "Username", "Project_Name"}, 0
    ) { @Override public boolean isCellEditable(int r, int c) { return false; } };

    // ✅ ใช้ DISTINCT กันซ้ำ
    String sql = "SELECT DISTINCT ID, Username, Project_Name " +
                 "FROM bill WHERE Username = ? " +
                 "ORDER BY CAST(ID AS INTEGER) DESC";

    try (Connection conn = open();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, currentUser);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("ID"),
                    rs.getString("Username"),
                    rs.getString("Project_Name")
                });
            }
        }
        jTable3.setModel(model);
        jTable3.setDefaultEditor(Object.class, null);
        jTable3.setAutoCreateRowSorter(true);

        jTable3.getColumnModel().getColumn(0).setPreferredWidth(90);
        jTable3.getColumnModel().getColumn(1).setPreferredWidth(120);
        jTable3.getColumnModel().getColumn(2).setPreferredWidth(220);

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this,
            "Bill loading failed: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}

private javax.swing.Timer billTimer;

private void startBillAutoRefresh() {
    // รีเฟรชทุก 1 วินาที (1000 ms)
    billTimer = new javax.swing.Timer(1000, e -> {
        loadBillsForCurrentUser(); // โหลดข้อมูลใหม่ใส่ jTable3
    });
    billTimer.start();
    
}

private void loadBillDetails(String idOrNull, String projectOrNull) {
    String username = (jLabel42.getText() == null) ? "" : jLabel42.getText().trim();
    if (username.isEmpty()) return;

    DefaultTableModel model = new DefaultTableModel(
        new Object[]{"Material", "Size", "Price", "Quantity"}, 0
    ) { @Override public boolean isCellEditable(int r, int c) { return false; } };

    StringBuilder sql = new StringBuilder(
        "SELECT Material, Size, Price, Quantity FROM bill WHERE Username = ?"
    );
    java.util.List<Object> params = new java.util.ArrayList<>();
    params.add(username);

    if (idOrNull != null && !idOrNull.isEmpty()) {
        sql.append(" AND ID = ?");
        params.add(idOrNull);
    }
    if (projectOrNull != null && !projectOrNull.isEmpty()) {
        sql.append(" AND Project_Name LIKE ?");
        params.add("%" + projectOrNull + "%"); // ค้นหาแบบบางส่วน
    }

    sql.append(" ORDER BY rowid"); // ตามลำดับที่บันทึก

    try (Connection conn = open();
         PreparedStatement ps = conn.prepareStatement(sql.toString())) {
        for (int i = 0; i < params.size(); i++) ps.setObject(i + 1, params.get(i));

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("Material"),
                    rs.getInt("Size"),
                    rs.getInt("Price"),
                    rs.getInt("Quantity")
                });
            }
        }

        jTable2.setModel(model);
        jTable2.setDefaultEditor(Object.class, null);
        jTable2.getColumnModel().getColumn(0).setPreferredWidth(180);
        jTable2.getColumnModel().getColumn(1).setPreferredWidth(60);
        jTable2.getColumnModel().getColumn(2).setPreferredWidth(80);
        jTable2.getColumnModel().getColumn(3).setPreferredWidth(80);

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Bill details loading failed: " + ex.getMessage(),
                "DB Error", JOptionPane.ERROR_MESSAGE);
    }
}

private void exportToCSV(JTable table) {
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setDialogTitle("Save as CSV");
    fileChooser.setSelectedFile(new File("export.csv"));

    int userSelection = fileChooser.showSaveDialog(this);
    if (userSelection == JFileChooser.APPROVE_OPTION) {
        File fileToSave = fileChooser.getSelectedFile();
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileToSave))) {
            TableModel model = table.getModel();

            // เขียน header
            for (int i = 0; i < model.getColumnCount(); i++) {
                pw.print(model.getColumnName(i));
                if (i < model.getColumnCount() - 1) pw.print(",");
            }
            pw.println();

            // เขียนข้อมูล
            for (int r = 0; r < model.getRowCount(); r++) {
                for (int c = 0; c < model.getColumnCount(); c++) {
                    Object value = model.getValueAt(r, c);
                    pw.print(value != null ? value.toString() : "");
                    if (c < model.getColumnCount() - 1) pw.print(",");
                }
                pw.println();
            }

            javax.swing.JOptionPane.showMessageDialog(this,
                "บันทึก CSV สำเร็จ:\n" + fileToSave.getAbsolutePath());

        } catch (Exception ex) {
            ex.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this,
                "Error: " + ex.getMessage(),
                "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
}

private static String toCsvCell(Object v) {
    if (v == null) return "";
    String s = v.toString();
    boolean needQuote = s.contains(",") || s.contains("\"") || s.contains("\n") || s.contains("\r");
    s = s.replace("\"", "\"\""); // escape double quote
    return needQuote ? "\"" + s + "\"" : s;
}

private void exportTableToCSV(JTable table) {
    javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
    // ตั้งชื่อไฟล์เริ่มต้น (เช่นจากเวลา ณ ตอนนี้)
    String defaultName = "table_export_" +
            new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date()) +
            ".csv";
    fc.setSelectedFile(new java.io.File(defaultName));
    fc.setDialogTitle("Save as CSV");

    int res = fc.showSaveDialog(this);
    if (res != javax.swing.JFileChooser.APPROVE_OPTION) return;

    java.io.File file = fc.getSelectedFile();
    // บังคับนามสกุล .csv หากผู้ใช้ไม่ใส่
    if (!file.getName().toLowerCase().endsWith(".csv")) {
        file = new java.io.File(file.getParentFile(), file.getName() + ".csv");
    }

    javax.swing.table.TableModel model = table.getModel();

    try (java.io.FileOutputStream fos = new java.io.FileOutputStream(file);
         java.io.OutputStreamWriter osw = new java.io.OutputStreamWriter(fos, java.nio.charset.StandardCharsets.UTF_8);
         java.io.BufferedWriter bw = new java.io.BufferedWriter(osw)) {

        // เขียน BOM เพื่อให้ Excel รู้ว่าเป็น UTF-8 (สำคัญกับภาษาไทย)
        bw.write('\uFEFF');

        // Header
        for (int c = 0; c < model.getColumnCount(); c++) {
            if (c > 0) bw.write(',');
            bw.write(toCsvCell(model.getColumnName(c)));
        }
        bw.write("\r\n");

        // Rows
        for (int r = 0; r < model.getRowCount(); r++) {
            for (int c = 0; c < model.getColumnCount(); c++) {
                if (c > 0) bw.write(',');
                Object value = model.getValueAt(r, c);
                bw.write(toCsvCell(value));
            }
            bw.write("\r\n");
        }

        bw.flush();
        javax.swing.JOptionPane.showMessageDialog(this,
            "บันทึก CSV สำเร็จ:\n" + file.getAbsolutePath());

    } catch (Exception ex) {
        ex.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this,
            "An error occurred while saving.: " + ex.getMessage(),
            "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
    }
}

}




     
      
