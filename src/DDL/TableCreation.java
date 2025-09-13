/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DDL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author user
 */
public class TableCreation extends javax.swing.JPanel {

    /**
     * Creates new form TableCreation
     */
    public TableCreation() {
        initComponents();
        lbl1.setVisible(false);
        txt1.setVisible(false);
        cbo1.setVisible(false);
        chk1.setVisible(false);
        chkP1.setVisible(false);
        
        
        lbl2.setVisible(false);
        txt2.setVisible(false);
        cbo2.setVisible(false);
        chk2.setVisible(false);
        chkP2.setVisible(false);
        
        lbl3.setVisible(false);
        txt3.setVisible(false);
        cbo3.setVisible(false);
        chk3.setVisible(false);
        chkP3.setVisible(false);
        
        lbl4.setVisible(false);
        txt4.setVisible(false);
        cbo4.setVisible(false);
        chk4.setVisible(false);
        chkP4.setVisible(false); 
        
        lbl5.setVisible(false);
        txt5.setVisible(false);
        cbo5.setVisible(false);
        chk5.setVisible(false);
        chkP5.setVisible(false);
        
        lbl6.setVisible(false);
        txt6.setVisible(false);
        cbo6.setVisible(false);
        chk6.setVisible(false);
        chkP6.setVisible(false);
       
    }
    public String[] Data1()
    {
        String cName = txt1.getText();
        String dType = cbo1.getSelectedItem().toString();
        String st;
        String pKey;
        if(chk1.isSelected()){
            st = "Null";
        }else{
            st = "Not Null";
        }
        if(chkP1.isSelected()){
           pKey = "Primary Key"; 
        }else{
            pKey ="";
        }
        String [] result = {cName,dType,st,pKey};
        return result;
    }
    public String[] Data2(){
        String cName = txt2.getText();
        String dType = cbo2.getSelectedItem().toString();
        String st;
        String pKey;
        if(chk2.isSelected()){
            st = "Null";
        }else{
            st = "Not Null";
        }
        if(chkP2.isSelected()){
           pKey = "Primary Key";
        }else{
            pKey ="";
        }
        String[] previousData = Data1();
        String[] currentData = {cName,dType,st,pKey};
        String[] resultData = new String[previousData.length+currentData.length];
        System.arraycopy(previousData, 0, resultData, 0,previousData.length);
        System.arraycopy(currentData, 0, resultData, 4,currentData.length);
        return resultData;
    }
    public String[] Data3(){
        String cName = txt3.getText();
        String dType = cbo3.getSelectedItem().toString();
        String st;
        String pKey;
        if(chk3.isSelected()){
            st = "Null";
        }else{
            st = "Not Null";
        }
        if(chkP3.isSelected()){
           pKey = "Primary Key"; 
        }else{
            pKey ="";
        }
        String[] previousData = Data2();
        String[] currentData = {cName,dType,st,pKey};
        String[] resultData = new String[previousData.length+currentData.length];
        System.arraycopy(previousData, 0, resultData, 0,previousData.length);
        System.arraycopy(currentData, 0, resultData, 8,currentData.length);
        return resultData;
    }
    public String[] Data4(){
        String cName = txt4.getText();
        String dType = cbo4.getSelectedItem().toString();
        String st;
        String pKey;
        if(chk4.isSelected()){
            st = "Null"; 
        }else{
            st = "Not Null";
        }
        if(chkP4.isSelected()){
           pKey = "Primary Key"; 
        }else{
            pKey ="";
        }
        String[] previousData = Data3();
        String[] currentData = {cName,dType,st,pKey};
        String[] resultData = new String[previousData.length+currentData.length];
        System.arraycopy(previousData, 0, resultData, 0,previousData.length);
        System.arraycopy(currentData, 0, resultData, 12,currentData.length);
        return resultData;
    }
    public String[] Data5(){
        String cName = txt5.getText();
        String dType = cbo5.getSelectedItem().toString();
        String st;
        String pKey;
        if(chk5.isSelected()){
            st = "Null";
        }else{
            st = "Not Null";
        }
        if(chkP5.isSelected()){
           pKey = "Primary Key";
        }else{
            pKey ="";
        }
        String[] previousData = Data4();
        String[] currentData = {cName,dType,st,pKey};
        String[] resultData = new String[previousData.length+currentData.length];
        System.arraycopy(previousData, 0, resultData, 0,previousData.length);
        System.arraycopy(currentData, 0, resultData, 16,currentData.length);
        return resultData;
    }
    public String[] Data6(){
        String cName = txt6.getText();
        String dType = cbo6.getSelectedItem().toString();
        String st;
        String pKey;
        if(chk6.isSelected()){
            st = "Null";  
        }else{
            st = "Not Null";
        }
        if(chkP6.isSelected()){
           pKey = "Primary Key";
        }else{
            pKey ="";
        }
        String[] previousData = Data5();
        String[] currentData = {cName,dType,st,pKey};
        String[] resultData = new String[previousData.length+currentData.length];
        System.arraycopy(previousData, 0, resultData, 0,previousData.length);
        System.arraycopy(currentData, 0, resultData, 20,currentData.length);
        return resultData;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        CreationPanel = new javax.swing.JPanel();
        txtName = new javax.swing.JTextField();
        txt1 = new javax.swing.JTextField();
        txt2 = new javax.swing.JTextField();
        txt3 = new javax.swing.JTextField();
        txt4 = new javax.swing.JTextField();
        txt5 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        lbl5 = new javax.swing.JLabel();
        lbl1 = new javax.swing.JLabel();
        lbl2 = new javax.swing.JLabel();
        lbl3 = new javax.swing.JLabel();
        lbl4 = new javax.swing.JLabel();
        lbl6 = new javax.swing.JLabel();
        txt6 = new javax.swing.JTextField();
        cbo2 = new javax.swing.JComboBox();
        cbo1 = new javax.swing.JComboBox();
        cbo4 = new javax.swing.JComboBox();
        cbo5 = new javax.swing.JComboBox();
        cbo6 = new javax.swing.JComboBox();
        cbo3 = new javax.swing.JComboBox();
        chk1 = new javax.swing.JCheckBox();
        chk2 = new javax.swing.JCheckBox();
        chk3 = new javax.swing.JCheckBox();
        chk4 = new javax.swing.JCheckBox();
        chk5 = new javax.swing.JCheckBox();
        chk6 = new javax.swing.JCheckBox();
        chkP1 = new javax.swing.JCheckBox();
        chkP2 = new javax.swing.JCheckBox();
        chkP3 = new javax.swing.JCheckBox();
        chkP4 = new javax.swing.JCheckBox();
        chkP5 = new javax.swing.JCheckBox();
        chkP6 = new javax.swing.JCheckBox();
        btnCreate = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        cboColumn = new javax.swing.JComboBox();
        jLabel1 = new javax.swing.JLabel();

        setLayout(new java.awt.BorderLayout());

        CreationPanel.setBackground(new java.awt.Color(102, 102, 102));
        CreationPanel.setForeground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("TABLE NAME :");

        lbl5.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        lbl5.setForeground(new java.awt.Color(255, 255, 255));
        lbl5.setText("COLUMN 5 :");

        lbl1.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        lbl1.setForeground(new java.awt.Color(255, 255, 255));
        lbl1.setText("COLUMN 1 :");

        lbl2.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        lbl2.setForeground(new java.awt.Color(255, 255, 255));
        lbl2.setText("COLUMN 2 :");

        lbl3.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        lbl3.setForeground(new java.awt.Color(255, 255, 255));
        lbl3.setText("COLUMN 3 :");

        lbl4.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        lbl4.setForeground(new java.awt.Color(255, 255, 255));
        lbl4.setText("COLUMN 4 :");

        lbl6.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        lbl6.setForeground(new java.awt.Color(255, 255, 255));
        lbl6.setText("COLUMN 6 :");

        cbo2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Select", "int", "char", "float", "double", "varchar(5)", "varchar(10)", "varchar(15)", "varchar(20)" }));

        cbo1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Select", "int", "char", "float", "double", "varchar(5)", "varchar(10)", "varchar(15)", "varchar(20)" }));

        cbo4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Select", "int", "char", "float", "double", "varchar(5)", "varchar(10)", "varchar(15)", "varchar(20)" }));

        cbo5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Select", "int", "char", "float", "double", "varchar(5)", "varchar(10)", "varchar(15)", "varchar(20)" }));

        cbo6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Select", "int", "char", "float", "double", "varchar(5)", "varchar(10)", "varchar(15)", "varchar(20)" }));

        cbo3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Select", "int", "char", "float", "double", "varchar(5)", "varchar(10)", "varchar(15)", "varchar(20)" }));

        chk1.setBackground(new java.awt.Color(102, 102, 102));
        chk1.setForeground(new java.awt.Color(255, 255, 255));
        chk1.setText("NULL");

        chk2.setBackground(new java.awt.Color(102, 102, 102));
        chk2.setForeground(new java.awt.Color(255, 255, 255));
        chk2.setText("NULL");

        chk3.setBackground(new java.awt.Color(102, 102, 102));
        chk3.setForeground(new java.awt.Color(255, 255, 255));
        chk3.setText("NULL");

        chk4.setBackground(new java.awt.Color(102, 102, 102));
        chk4.setForeground(new java.awt.Color(255, 255, 255));
        chk4.setText("NULL");

        chk5.setBackground(new java.awt.Color(102, 102, 102));
        chk5.setForeground(new java.awt.Color(255, 255, 255));
        chk5.setText("NULL");

        chk6.setBackground(new java.awt.Color(102, 102, 102));
        chk6.setForeground(new java.awt.Color(255, 255, 255));
        chk6.setText("NULL");

        chkP1.setBackground(new java.awt.Color(102, 102, 102));
        chkP1.setForeground(new java.awt.Color(255, 255, 255));
        chkP1.setText("PRIMARY KEY");

        chkP2.setBackground(new java.awt.Color(102, 102, 102));
        chkP2.setForeground(new java.awt.Color(255, 255, 255));
        chkP2.setText("PRIMARY KEY");

        chkP3.setBackground(new java.awt.Color(102, 102, 102));
        chkP3.setForeground(new java.awt.Color(255, 255, 255));
        chkP3.setText("PRIMARY KEY");

        chkP4.setBackground(new java.awt.Color(102, 102, 102));
        chkP4.setForeground(new java.awt.Color(255, 255, 255));
        chkP4.setText("PRIMARY KEY");

        chkP5.setBackground(new java.awt.Color(102, 102, 102));
        chkP5.setForeground(new java.awt.Color(255, 255, 255));
        chkP5.setText("PRIMARY KEY");

        chkP6.setBackground(new java.awt.Color(102, 102, 102));
        chkP6.setForeground(new java.awt.Color(255, 255, 255));
        chkP6.setText("PRIMARY KEY");

        btnCreate.setBackground(new java.awt.Color(255, 255, 255));
        btnCreate.setText("CREATE TABLE");
        btnCreate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Number Of Columns : ");

        cboColumn.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Select..", "2", "3", "4", "5", "6" }));
        cboColumn.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cboColumnItemStateChanged(evt);
            }
        });
        cboColumn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cboColumnMouseClicked(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("TABLE CREATION");

        javax.swing.GroupLayout CreationPanelLayout = new javax.swing.GroupLayout(CreationPanel);
        CreationPanel.setLayout(CreationPanelLayout);
        CreationPanelLayout.setHorizontalGroup(
            CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CreationPanelLayout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(CreationPanelLayout.createSequentialGroup()
                        .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(lbl3)
                            .addComponent(lbl4)
                            .addComponent(lbl5)
                            .addComponent(lbl6)
                            .addComponent(lbl2)
                            .addComponent(lbl1))
                        .addGap(33, 33, 33)
                        .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(CreationPanelLayout.createSequentialGroup()
                                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt3, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt5, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt6, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt4, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(39, 39, 39)
                                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbo2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo5, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(CreationPanelLayout.createSequentialGroup()
                        .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(chk5)
                            .addComponent(chk4)
                            .addComponent(chk3)
                            .addComponent(chk2)
                            .addComponent(chk1)
                            .addComponent(chk6))
                        .addGap(140, 140, 140)
                        .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(chkP1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(chkP2, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(chkP3, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(chkP4, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(chkP5, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(chkP6, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(CreationPanelLayout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addGap(18, 18, 18)
                        .addComponent(cboColumn, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(CreationPanelLayout.createSequentialGroup()
                        .addGap(197, 197, 197)
                        .addComponent(btnCreate)))
                .addContainerGap(49, Short.MAX_VALUE))
        );
        CreationPanelLayout.setVerticalGroup(
            CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, CreationPanelLayout.createSequentialGroup()
                .addGap(96, 96, 96)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel13)
                    .addComponent(cboColumn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(chk1)
                            .addComponent(chkP1))
                        .addComponent(lbl1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(cbo1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(chkP2)
                    .addComponent(lbl2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chk2))
                .addGap(32, 32, 32)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chk3)
                    .addComponent(chkP3))
                .addGap(37, 37, 37)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl4, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chk4)
                    .addComponent(chkP4))
                .addGap(29, 29, 29)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbl5, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbo5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(chk5)
                        .addComponent(chkP5)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbl6, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbo6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(chk6)
                        .addComponent(chkP6)))
                .addGap(28, 28, 28)
                .addGroup(CreationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnCreate, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(38, 38, 38))
        );

        add(CreationPanel, java.awt.BorderLayout.LINE_START);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed
        // TODO add your handling code here:
        String tName = txtName.getText();
        if(cboColumn.getSelectedItem().equals("Select")){
            JOptionPane.showMessageDialog(this,"Please select no of column");
        }
        else if(cboColumn.getSelectedItem().equals("2")){
            try {
                String[]data = Data2();
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/TestDB","root","root");
                String sql = "create table "+tName+"("
                + ""+data[0]+" "+data[1]+" "+data[2]+" "+data[3]+","
                + ""+data[4]+" "+data[5]+" "+data[6]+" "+data[7]+""
                + ")";
                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.execute();
                JOptionPane.showMessageDialog(this, "2 Columns Table is successfully created!!!");
            } catch (SQLException ex) {
                Logger.getLogger(TableCreation.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        else if(cboColumn.getSelectedItem().equals("3")){
            try {
                String[]data = Data3();
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/TestDB","root","root");
                String sql = "create table "+tName+"("
                + ""+data[0]+" "+data[1]+" "+data[2]+" "+data[3]+","
                + ""+data[4]+" "+data[5]+" "+data[6]+" "+data[7]+","
                + ""+data[8]+" "+data[9]+" "+data[10]+" "+data[11]+""
                + ")";
                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.execute();
                JOptionPane.showMessageDialog(this, "3 Columns Table is successfully created!!!");
            } catch (SQLException ex) {
                Logger.getLogger(TableCreation.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        else if(cboColumn.getSelectedItem().equals("4")){
            try {
                String[]data = Data4();
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/TestDB","root","root");
                String sql = "create table "+tName+"("
                + ""+data[0]+" "+data[1]+" "+data[2]+" "+data[3]+","
                + ""+data[4]+" "+data[5]+" "+data[6]+" "+data[7]+","
                + ""+data[8]+" "+data[9]+" "+data[10]+" "+data[11]+","
                + ""+data[12]+" "+data[13]+" "+data[14]+" "+data[15]+""
                + ")";
                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.execute();
                JOptionPane.showMessageDialog(this, "4 Columns Table is successfully created!!!");
            } catch (SQLException ex) {
                Logger.getLogger(TableCreation.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        else if(cboColumn.getSelectedItem().equals("5")){
            try {
                String[]data = Data5();
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/TestDB","root","root");
                String sql = "create table "+tName+"("
                + ""+data[0]+" "+data[1]+" "+data[2]+" "+data[3]+","
                + ""+data[4]+" "+data[5]+" "+data[6]+" "+data[7]+","
                + ""+data[8]+" "+data[9]+" "+data[10]+" "+data[11]+","
                + ""+data[12]+" "+data[13]+" "+data[14]+" "+data[15]+","
                + ""+data[16]+" "+data[17]+" "+data[18]+" "+data[19]+""
                + ")";
                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.execute();
                JOptionPane.showMessageDialog(this, "5 Columns Table is successfully created!!!");
            } catch (SQLException ex) {
                Logger.getLogger(TableCreation.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        else if(cboColumn.getSelectedItem().equals("6")){
            try {
                String[]data = Data6();
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/TestDB","root","root");
                String sql = "create table "+tName+"("
                + ""+data[0]+" "+data[1]+" "+data[2]+" "+data[3]+","
                + ""+data[4]+" "+data[5]+" "+data[6]+" "+data[7]+","
                + ""+data[8]+" "+data[9]+" "+data[10]+" "+data[11]+","
                + ""+data[12]+" "+data[13]+" "+data[14]+" "+data[15]+","
                + ""+data[16]+" "+data[17]+" "+data[18]+" "+data[19]+","
                + ""+data[20]+" "+data[21]+" "+data[22]+" "+data[23]+""
                + ")";
                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.execute();
                JOptionPane.showMessageDialog(this, "6 Columns Table is successfully created!!!");
            } catch (SQLException ex) {
                Logger.getLogger(TableCreation.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_btnCreateActionPerformed

    private void cboColumnItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cboColumnItemStateChanged
        // TODO add your handling code here:
        if(cboColumn.getSelectedItem().equals("Select..")){
            JOptionPane.showMessageDialog(this,"Please choose no of column");
        }
        else if(cboColumn.getSelectedItem().equals("2")){
            lbl1.setVisible(true);
            txt1.setVisible(true);
            cbo1.setVisible(true);
            chk1.setVisible(true);
            chkP1.setVisible(true);

            lbl2.setVisible(true);
            txt2.setVisible(true);
            cbo2.setVisible(true);
            chk2.setVisible(true);
            chkP2.setVisible(true);

            lbl3.setVisible(false);
            txt3.setVisible(false);
            cbo3.setVisible(false);
            chk3.setVisible(false);
            chkP3.setVisible(false);

            lbl4.setVisible(false);
            txt4.setVisible(false);
            cbo4.setVisible(false);
            chk4.setVisible(false);
            chkP4.setVisible(false);

            lbl5.setVisible(false);
            txt5.setVisible(false);
            cbo5.setVisible(false);
            chk5.setVisible(false);
            chkP5.setVisible(false);

            lbl6.setVisible(false);
            txt6.setVisible(false);
            cbo6.setVisible(false);
            chk6.setVisible(false);
            chkP6.setVisible(false);
        }else if(cboColumn.getSelectedItem().equals("3")){
            lbl1.setVisible(true);
            txt1.setVisible(true);
            cbo1.setVisible(true);
            chk1.setVisible(true);
            chkP1.setVisible(true);

            lbl2.setVisible(true);
            txt2.setVisible(true);
            cbo2.setVisible(true);
            chk2.setVisible(true);
            chkP2.setVisible(true);

            lbl3.setVisible(true);
            txt3.setVisible(true);
            cbo3.setVisible(true);
            chk3.setVisible(true);
            chkP3.setVisible(true);

            lbl4.setVisible(false);
            txt4.setVisible(false);
            cbo4.setVisible(false);
            chk4.setVisible(false);
            chkP4.setVisible(false);

            lbl5.setVisible(false);
            txt5.setVisible(false);
            cbo5.setVisible(false);
            chk5.setVisible(false);
            chkP5.setVisible(false);

            lbl6.setVisible(false);
            txt6.setVisible(false);
            cbo6.setVisible(false);
            chk6.setVisible(false);
            chkP6.setVisible(false);
        }else if(cboColumn.getSelectedItem().equals("4")){
            lbl1.setVisible(true);
            txt1.setVisible(true);
            cbo1.setVisible(true);
            chk1.setVisible(true);
            chkP1.setVisible(true);

            lbl2.setVisible(true);
            txt2.setVisible(true);
            cbo2.setVisible(true);
            chk2.setVisible(true);
            chkP2.setVisible(true);

            lbl3.setVisible(true);
            txt3.setVisible(true);
            cbo3.setVisible(true);
            chk3.setVisible(true);
            chkP3.setVisible(true);

            lbl4.setVisible(true);
            txt4.setVisible(true);
            cbo4.setVisible(true);
            chk4.setVisible(true);
            chkP4.setVisible(true);

            lbl5.setVisible(false);
            txt5.setVisible(false);
            cbo5.setVisible(false);
            chk5.setVisible(false);
            chkP5.setVisible(false);

            lbl6.setVisible(false);
            txt6.setVisible(false);
            cbo6.setVisible(false);
            chk6.setVisible(false);
            chkP6.setVisible(false);
        }else if(cboColumn.getSelectedItem().equals("5")){
            lbl1.setVisible(true);
            txt1.setVisible(true);
            cbo1.setVisible(true);
            chk1.setVisible(true);
            chkP1.setVisible(true);
            lbl2.setVisible(true);
            txt2.setVisible(true);
            cbo2.setVisible(true);
            chk2.setVisible(true);
            chkP2.setVisible(true);

            lbl3.setVisible(true);
            txt3.setVisible(true);
            cbo3.setVisible(true);
            chk3.setVisible(true);
            chkP3.setVisible(true);

            lbl4.setVisible(true);
            txt4.setVisible(true);
            cbo4.setVisible(true);
            chk4.setVisible(true);
            chkP4.setVisible(true);

            lbl5.setVisible(true);
            txt5.setVisible(true);
            cbo5.setVisible(true);
            chk5.setVisible(true);
            chkP5.setVisible(true);

            lbl6.setVisible(false);
            txt6.setVisible(false);
            cbo6.setVisible(false);
            chk6.setVisible(false);
            chkP6.setVisible(false);
        }else if(cboColumn.getSelectedItem().equals("6")){
            lbl1.setVisible(true);
            txt1.setVisible(true);
            cbo1.setVisible(true);
            chk1.setVisible(true);
            chkP1.setVisible(true);

            lbl2.setVisible(true);
            txt2.setVisible(true);
            cbo2.setVisible(true);
            chk2.setVisible(true);
            chkP2.setVisible(true);

            lbl3.setVisible(true);
            txt3.setVisible(true);
            cbo3.setVisible(true);
            chk3.setVisible(true);
            chkP3.setVisible(true);

            lbl4.setVisible(true);
            txt4.setVisible(true);
            cbo4.setVisible(true);
            chk4.setVisible(true);
            chkP4.setVisible(true);

            lbl5.setVisible(true);
            txt5.setVisible(true);
            cbo5.setVisible(true);
            chk5.setVisible(true);
            chkP5.setVisible(true);

            lbl6.setVisible(true);
            txt6.setVisible(true);
            cbo6.setVisible(true);
            chk6.setVisible(true);
            chkP6.setVisible(true);
        }
    }//GEN-LAST:event_cboColumnItemStateChanged

    private void cboColumnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cboColumnMouseClicked
        // TODO add your handling code here:

    }//GEN-LAST:event_cboColumnMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel CreationPanel;
    private javax.swing.JButton btnCreate;
    private javax.swing.JComboBox cbo1;
    private javax.swing.JComboBox cbo2;
    private javax.swing.JComboBox cbo3;
    private javax.swing.JComboBox cbo4;
    private javax.swing.JComboBox cbo5;
    private javax.swing.JComboBox cbo6;
    private javax.swing.JComboBox cboColumn;
    private javax.swing.JCheckBox chk1;
    private javax.swing.JCheckBox chk2;
    private javax.swing.JCheckBox chk3;
    private javax.swing.JCheckBox chk4;
    private javax.swing.JCheckBox chk5;
    private javax.swing.JCheckBox chk6;
    private javax.swing.JCheckBox chkP1;
    private javax.swing.JCheckBox chkP2;
    private javax.swing.JCheckBox chkP3;
    private javax.swing.JCheckBox chkP4;
    private javax.swing.JCheckBox chkP5;
    private javax.swing.JCheckBox chkP6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lbl2;
    private javax.swing.JLabel lbl3;
    private javax.swing.JLabel lbl4;
    private javax.swing.JLabel lbl5;
    private javax.swing.JLabel lbl6;
    private javax.swing.JTextField txt1;
    private javax.swing.JTextField txt2;
    private javax.swing.JTextField txt3;
    private javax.swing.JTextField txt4;
    private javax.swing.JTextField txt5;
    private javax.swing.JTextField txt6;
    private javax.swing.JTextField txtName;
    // End of variables declaration//GEN-END:variables
}
