/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bookshop.frame;

import bookshop.database.MySQL;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import java.util.regex.Pattern;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Saminda Madhusanka
 */
public class Customer extends javax.swing.JFrame {

    bookshop.main.Invoice i;
    bookshop.form.Quotation q;
    bookshop.frame.QuotationView qua;
    bookshop.form.SO s;
    bookshop.frame.SoView so;

    /**
     * Creates new form Customer
     */
    public Customer() {
        initComponents();
        loadCustomer();
        loadCities();
        loadGender();
        loadCustomerTypes();
        loadSearchCustomerTypes();
        generateCustomerID();
    }

    public Customer(bookshop.main.Invoice i) {
        initComponents();
        loadCustomer();
        loadCities();
        loadGender();
        loadCustomerTypes();
        loadSearchCustomerTypes();
        generateCustomerID();
        this.i = i;
    }

    public Customer(bookshop.form.Quotation q) {
        initComponents();
        loadCustomer();
        loadCities();
        loadGender();
        loadCustomerTypes();
        loadSearchCustomerTypes();
        generateCustomerID();
        this.q = q;
    }
    
    public Customer(bookshop.frame.QuotationView qua) {
        initComponents();
        loadCustomer();
        loadCities();
        loadGender();
        loadCustomerTypes();
        loadSearchCustomerTypes();
        generateCustomerID();
        this.qua = qua;
    }
    
    public Customer(bookshop.form.SO s) {
        initComponents();
        loadCustomer();
        loadCities();
        loadGender();
        loadCustomerTypes();
        loadSearchCustomerTypes();
        generateCustomerID();
        this.s = s;
    }
    
    public Customer(bookshop.frame.SoView so) {
        initComponents();
        loadCustomer();
        loadCities();
        loadGender();
        loadCustomerTypes();
        loadSearchCustomerTypes();
        generateCustomerID();
        this.so = so;
    }


    public void loadCustomer() {
        try {

            ResultSet rs = MySQL.search("SELECT `customer`.`id`,`customer`.`name`,`customer`.`age`,`gender`.`name`,`customer`.`dob`,`customer`.`email`,`customer`.`contact_number`,CONCAT(`customer_address`.`line_1`+','+`customer_address`.`line_2`+','+`city`.`name`) AS `address`,`customer_status`.`name` AS `customer_status`,`customer_type`.`name` AS `customer_type` FROM `customer` INNER JOIN `customer_address`  ON `customer`.`customer_address_id`=`customer_address`.`id` INNER JOIN `city`  ON `customer_address`.`city_id`=`city`.`id` INNER JOIN `customer_type` ON `customer`.`customer_type_id`=`customer_type`.`id` INNER JOIN `customer_status` ON `customer`.`customer_status_id`=`customer_status`.`id` INNER JOIN `gender` ON `customer`.`gender_id`=`gender`.`id`");

            DefaultTableModel dtm = (DefaultTableModel) jTable1.getModel();
            dtm.setRowCount(0);

            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString("id"));
                v.add(rs.getString("name"));
                v.add(rs.getString("age"));
                v.add(rs.getString("gender.name"));
                v.add(rs.getString("dob"));
                v.add(rs.getString("email"));
                v.add(rs.getString("contact_number"));
                v.add(rs.getString("address"));
                v.add(rs.getString("customer_type"));
                v.add(rs.getString("customer_status"));
                dtm.addRow(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadGender() {
        try {
            ResultSet rs = MySQL.search("SELECT * FROM `gender`");
            Vector v = new Vector();
            v.add("Select");
            while (rs.next()) {
                v.add(rs.getString("name"));
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(v);
            combo_gender.setModel(dcm);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadCities() {
        try {
            ResultSet rs = MySQL.search("SELECT * FROM `city`");
            Vector v = new Vector();
            v.add("Select");
            while (rs.next()) {
                v.add(rs.getString("name"));
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(v);
            combo_city.setModel(dcm);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadCustomerTypes() {
        try {
            ResultSet rs = MySQL.search("SELECT * FROM `customer_type`");
            Vector v = new Vector();
            v.add("Select");
            while (rs.next()) {
                v.add(rs.getString("name"));
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(v);
            combo_customer_type.setModel(dcm);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadSearchCustomerTypes() {
        try {
            ResultSet rs = MySQL.search("SELECT * FROM `customer_type`");
            Vector v = new Vector();
            v.add("Select");
            while (rs.next()) {
                v.add(rs.getString("name"));
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(v);
            combo_customer_type_search.setModel(dcm);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchCustomers() {
        try {
            String type = combo_customer_type_search.getSelectedItem().toString();

            Vector queryVector = new Vector();

            if (type.equals("Select")) {

            } else {
                queryVector.add("`customer_type`.`name`='" + type + "'");
            }

            String wherequery = "WHERE";

            for (int i = 0; i < queryVector.size(); i++) {
                wherequery += "";
                wherequery += queryVector.get(i);
                wherequery += "";
            }

            ResultSet rs = MySQL.search("SELECT `customer`.`id`,`customer`.`name`,`customer`.`age`,`gender`.`name`,`customer`.`dob`,`customer`.`email`,`customer`.`contact_number`,CONCAT(`customer_address`.`line_1`+','+`customer_address`.`line_2`+','+`city`.`name`) AS `address`,`customer_status`.`name` AS `customer_status`,`customer_type`.`name` AS `customer_type` FROM `customer` INNER JOIN `customer_address`  ON `customer`.`customer_address_id`=`customer_address`.`id` INNER JOIN `city`  ON `customer_address`.`city_id`=`city`.`id` INNER JOIN `customer_type` ON `customer`.`customer_type_id`=`customer_type`.`id` INNER JOIN `customer_status` ON `customer`.`customer_status_id`=`customer_status`.`id` INNER JOIN `gender` ON `customer`.`gender_id`=`gender`.`id` " + wherequery + " ");

            DefaultTableModel dtm = (DefaultTableModel) jTable1.getModel();
            dtm.setRowCount(0);

            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString("id"));
                v.add(rs.getString("name"));
                v.add(rs.getString("age"));
                v.add(rs.getString("gender"));
                v.add(rs.getString("dob"));
                v.add(rs.getString("email"));
                v.add(rs.getString("contact_number"));
                v.add(rs.getString("address"));
                v.add(rs.getString("customer_type"));
                v.add(rs.getString("customer_status"));
                dtm.addRow(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void resetFields() {
        txt_name.setText("");
        txt_age.setText("");
        txt_email.setText("");
        txt_contactnum.setText("");
        txt_address_1.setText("");
        txt_address_2.setText("");
        combo_city.setSelectedIndex(0);
        combo_customer_type.setSelectedIndex(0);
        combo_gender.setSelectedIndex(0);
        jDateChooser1.setDate(null);
        txt_name.grabFocus();
    }

    private void generateCustomerID() {
        try {
            ResultSet rs = MySQL.search("select count(*) as cus_count from customer");
            if (rs.next()) {
                int count = rs.getInt("cus_count");
                String cus_id = "CUS_" + (++count);
                lbl_id.setText(cus_id);
            }
        } catch (Exception e) {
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

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        Name = new javax.swing.JLabel();
        txt_name = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txt_age = new javax.swing.JTextField();
        Gender = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txt_contactnum = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txt_address_1 = new javax.swing.JTextField();
        txt_address_2 = new javax.swing.JTextField();
        combo_city = new javax.swing.JComboBox<>();
        combo_customer_type = new javax.swing.JComboBox<>();
        button2 = new bookshop.swing.Button();
        jLabel2 = new javax.swing.JLabel();
        lbl_id = new javax.swing.JLabel();
        combo_gender = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jLabel12 = new javax.swing.JLabel();
        txt_email = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        txt_search = new javax.swing.JTextField();
        button3 = new bookshop.swing.Button();
        jLabel11 = new javax.swing.JLabel();
        combo_customer_type_search = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        Name.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        Name.setText("Name");

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel3.setText("Age");

        txt_age.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ageActionPerformed(evt);
            }
        });

        Gender.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        Gender.setText("Gender");

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel5.setText("Contact Number");

        txt_contactnum.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txt_contactnumKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txt_contactnumKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_contactnumKeyTyped(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel6.setText("Address Line 1");

        jLabel7.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel7.setText("Address Line 2");

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel8.setText("City");

        jLabel9.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel9.setText("Customer Type");

        button2.setBackground(new java.awt.Color(153, 204, 255));
        button2.setForeground(new java.awt.Color(255, 255, 255));
        button2.setText("Add");
        button2.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        button2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button2ActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel2.setText("ID");

        lbl_id.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        lbl_id.setText("None");

        combo_gender.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel4.setText("Date Of Birth");

        jLabel12.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel12.setText("Email");

        txt_email.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_contactnum)
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.DEFAULT_SIZE, 126, Short.MAX_VALUE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(106, 106, 106)
                        .addComponent(lbl_id, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel12)
                    .addComponent(Name))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txt_address_1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
                    .addComponent(txt_name, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_email))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel9)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(combo_customer_type, 0, 161, Short.MAX_VALUE)
                    .addComponent(txt_address_2)
                    .addComponent(txt_age))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(38, 38, 38)
                        .addComponent(combo_city, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(Gender)
                        .addGap(18, 18, 18)
                        .addComponent(combo_gender, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(button2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Gender)
                    .addComponent(jLabel3)
                    .addComponent(txt_name, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(lbl_id)
                    .addComponent(combo_gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Name)
                    .addComponent(txt_age, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txt_contactnum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_address_1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(txt_address_2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(combo_city, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel9)
                        .addComponent(jLabel4)
                        .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel12))
                    .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(combo_customer_type, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(button2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel10.setText("Search Customer");

        txt_search.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        txt_search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txt_searchKeyReleased(evt);
            }
        });

        button3.setBackground(new java.awt.Color(255, 153, 51));
        button3.setForeground(new java.awt.Color(255, 255, 255));
        button3.setText("Change Status");
        button3.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        button3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button3ActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel11.setText("Select User Type");

        combo_customer_type_search.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                combo_customer_type_searchItemStateChanged(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txt_search, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addComponent(combo_customer_type_search, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 156, Short.MAX_VALUE)
                .addComponent(button3, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_search, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(combo_customer_type_search, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Age", "Gender", "Date of Birth", "Email", "Contatct Number", "Address", "Customer Type", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 331, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txt_contactnumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_contactnumKeyPressed

    }//GEN-LAST:event_txt_contactnumKeyPressed

    private void txt_contactnumKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_contactnumKeyReleased
        if (txt_contactnum.getText().length() == 10) {
            txt_contactnum.setEditable(false);
        }
    }//GEN-LAST:event_txt_contactnumKeyReleased

    private void txt_contactnumKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_contactnumKeyTyped
        String mobile = txt_contactnum.getText();
        String text = mobile + evt.getKeyChar();

        if (text.length() == 1) {
            if (!text.equals("0")) {
                evt.consume();
            }
        } else if (text.length() == 2) {
            if (!text.equals("07")) {
                evt.consume();
            }
        } else if (text.length() == 3) {
            if (!Pattern.compile("07[01245678]").matcher(text).matches()) {
                evt.consume();
            }
        } else if (text.length() <= 10) {
            if (!Pattern.compile("07[01245678][0-9]{0,7}").matcher(text).matches()) {
                evt.consume();
            }
        } else {
            evt.consume();
        }
    }//GEN-LAST:event_txt_contactnumKeyTyped

    private void button2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button2ActionPerformed
        String id = lbl_id.getText();
        String name = txt_name.getText();
        String age = txt_age.getText();
        String gender = combo_gender.getSelectedItem().toString();
        String mobile = txt_contactnum.getText();
        String address_1 = txt_address_1.getText();
        String address_2 = txt_address_2.getText();
        String customer_type = combo_customer_type.getSelectedItem().toString();
        String city = combo_city.getSelectedItem().toString();
        Date dob = jDateChooser1.getDate();
        String email = txt_email.getText();

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = dateFormat.format(dob);

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter name", "Waring", JOptionPane.WARNING_MESSAGE);
        } else if (!Pattern.compile("^(0?[1-9]|[1-9][0-9]|[1][1-9][1-9]|200)$").matcher(age).matches()) {
            JOptionPane.showMessageDialog(this, "Please enter age", "Waring", JOptionPane.WARNING_MESSAGE);
        } else if (gender.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please select gender", "Waring", JOptionPane.WARNING_MESSAGE);
        } else if (!Pattern.compile("07[01245678][0-9]{7}").matcher(mobile).matches()) {
            JOptionPane.showMessageDialog(this, "Invalid mobile number", "Waring", JOptionPane.WARNING_MESSAGE);
        } else if (address_1.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter address line 1", "Waring", JOptionPane.WARNING_MESSAGE);
        } else if (address_2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter address line 2", "Waring", JOptionPane.WARNING_MESSAGE);
        } else if (city.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please select city", "Waring", JOptionPane.WARNING_MESSAGE);
        } else if (customer_type.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please select user type", "Waring", JOptionPane.WARNING_MESSAGE);
        } else if (dob == null) {
            JOptionPane.showMessageDialog(this, "Invalid Date of Birth", "Waring", JOptionPane.WARNING_MESSAGE);
        } else if (!Pattern.compile("^[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,6}$").matcher(email).matches()) {
            JOptionPane.showMessageDialog(this, "Invalid email address", "Waring", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                ResultSet rs1 = MySQL.search("SELECT `id` FROM `city` WHERE `name`='" + city + "'");
                rs1.next();
                String city_id = rs1.getString("id");

                ResultSet rsx = MySQL.search("SELECT `id` FROM `gender` WHERE `name`='" + gender + "'");
                rsx.next();
                String gender_id = rsx.getString("id");

                ResultSet rs2 = MySQL.search("SELECT `id` FROM `customer_type` WHERE `name`='" + customer_type + "'");
                rs2.next();
                String customer_type_id = rs2.getString("id");

                ResultSet rs3 = MySQL.search("SELECT `id` FROM `customer_address` WHERE `line_1`='" + address_1 + "' AND `line_1`='" + address_2 + "' AND `city_id`='" + city_id + "'");
                rs3.next();
                //                String address = rs3.getString("id");
                //                ResultSet rsx = MySQL.search("SELECT * FROM `user_address` WHERE `line_1`='" + address_1 + "' AND `line_2`='" + address_2 + "' AND `city_id`='" + city_id + "'");
                //                rsx.next();
                //                String address_id = rsx.getString("id");
                System.out.println(dob);
                if (rs3.next()) {
                    JOptionPane.showMessageDialog(this, "Address already used", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {

                    MySQL.iud("INSERT INTO `customer_address`(`line_1`,`line_2`,`city_id`) VALUES('" + address_1 + "','" + address_2 + "','" + city_id + "')");

                    ResultSet rs = MySQL.search("SELECT LAST_INSERT_ID()");
                    rs.next();
                    String address_id = rs.getString(1);
                    //                    System.out.println(id);

                    MySQL.iud("INSERT INTO `customer` (`id`, `name`, `age`, `gender_id`, `contact_number`, `dob`, `email`, `customer_address_id`, `customer_type_id`) VALUES ('" + id + "','" + name + "','" + age + "','" + gender_id + "','" + mobile + "','" + formattedDate + "','" + email + "'," + Integer.parseInt(address_id) + ",'" + Integer.parseInt(customer_type_id) + "')");

                    loadCustomer();
                    resetFields();
                    generateCustomerID();

                    JOptionPane.showMessageDialog(this, "New Customer account created", "Success", JOptionPane.INFORMATION_MESSAGE);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_button2ActionPerformed

    private void txt_ageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ageActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_ageActionPerformed

    private void txt_searchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_searchKeyReleased

        String text = txt_search.getText();
        //        loadusers(text);
    }//GEN-LAST:event_txt_searchKeyReleased

    private void button3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button3ActionPerformed
        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a customer", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            String id = jTable1.getValueAt(selectedRow, 0).toString();
            String currentStatus = jTable1.getValueAt(selectedRow, 7).toString();

            int status;

            if (currentStatus.equals("Active")) {
                status = 2;
            } else {
                status = 1;
            }
            MySQL.iud("UPDATE `customer` SET `customer_status_id`=" + status + " WHERE `id`='" + id + "'");
            loadCustomer();
            JOptionPane.showMessageDialog(this, "Customer status updated", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_button3ActionPerformed

    private void combo_customer_type_searchItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_combo_customer_type_searchItemStateChanged
        searchCustomers();
    }//GEN-LAST:event_combo_customer_type_searchItemStateChanged

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if (evt.getClickCount() == 2) {
            int r = jTable1.getSelectedRow();

            if (r == -1) {
                JOptionPane.showMessageDialog(this, "Please select a customer", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {

                if (i != null) {

                    i.lbl_customer_id.setText(jTable1.getValueAt(r, 0).toString());
                    i.lbl_customer_name.setText(jTable1.getValueAt(r, 1).toString());
                    i.lbl_customer_contact_number.setText(jTable1.getValueAt(r, 6).toString());
                    i.lbl_customer_type.setText(jTable1.getValueAt(r, 8).toString());

                    this.dispose();

                } else if (q != null) {

                    q.lbl_customer_id.setText(jTable1.getValueAt(r, 0).toString());
                    q.lbl_customer_name.setText(jTable1.getValueAt(r, 1).toString());
                    q.lbl_customer_contact_number.setText(jTable1.getValueAt(r, 6).toString());
                    q.lbl_customer_type.setText(jTable1.getValueAt(r, 8).toString());

                    this.dispose();

                }else if (qua != null) {

                    qua.txt_customer.setText(jTable1.getValueAt(r, 0).toString());

                    this.dispose();

                } else if (s != null) {

                    s.lbl_customer_id.setText(jTable1.getValueAt(r, 0).toString());
                    s.lbl_customer_name.setText(jTable1.getValueAt(r, 1).toString());
                    s.lbl_customer_contact_number.setText(jTable1.getValueAt(r, 6).toString());
                    s.lbl_customer_type.setText(jTable1.getValueAt(r, 8).toString());

                    this.dispose();

                } else if (so != null) {

                    so.txt_customer.setText(jTable1.getValueAt(r, 0).toString());

                    this.dispose();

                }
            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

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
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Customer().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Gender;
    private javax.swing.JLabel Name;
    private bookshop.swing.Button button2;
    private bookshop.swing.Button button3;
    private javax.swing.JComboBox<String> combo_city;
    private javax.swing.JComboBox<String> combo_customer_type;
    private javax.swing.JComboBox<String> combo_customer_type_search;
    private javax.swing.JComboBox<String> combo_gender;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lbl_id;
    private javax.swing.JTextField txt_address_1;
    private javax.swing.JTextField txt_address_2;
    private javax.swing.JTextField txt_age;
    private javax.swing.JTextField txt_contactnum;
    private javax.swing.JTextField txt_email;
    private javax.swing.JTextField txt_name;
    private javax.swing.JTextField txt_search;
    // End of variables declaration//GEN-END:variables
}
