/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bookshop.form;

import bookshop.chart.ModelChart;
import bookshop.database.MySQL;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;


/**
 *
 * @author Saminda
 */
public class Home extends javax.swing.JPanel {

    public String time_period;

    /**
     * Creates new form Home
     */
    public Home() {
        initComponents();
        setOpaque(false);
//        init();
        String time = "";
        changeDateFormat(time);
    }

//    private void init() {
//
//        button1.addActionListener(buttonListener);
//        button2.addActionListener(buttonListener);
//        button3.addActionListener(buttonListener);
//        button4.addActionListener(buttonListener);
//        button5.addActionListener(buttonListener);
//
//        try {
//            progress1.start();
//            ResultSet rs;
//            String month = null;
//            double netTotal = 0;
//
//            String time = null;
//            int tim = jComboBox1.getSelectedIndex();
//
//            if (tim == 0) {
//                time = "'%D'";
//            } else if (tim == 1) {
//                time = "'%M'";
//            } else if (tim == 2) {
//                time = "'%Y'";
//            }
//
////            if (time_period == "hourly") {
////                time = "";
////            } else if (time_period == "weekly") {
////                time = "";
////            } else if (time_period == "1Y") {
////                System.out.println(time_period + " came");
////                time = "'%M'";
//////                rs = MySQL.search("SELECT DATE_FORMAT(invoice.date_time, '%M' ) AS month, SUM(invoice_payment.net_total) AS monthly_total FROM invoice INNER JOIN invoice_payment ON invoice.id = invoice_payment.invoice_id GROUP BY month ORDER BY month DESC");
////
////            } else if (time_period == "All") {
////                time = "'%Y'";
////            }
//            rs = MySQL.search("SELECT DATE_FORMAT(invoice.date_time, " + time + " ) AS month, SUM(invoice_payment.net_total) AS monthly_total FROM invoice INNER JOIN invoice_payment ON invoice.id = invoice_payment.invoice_id GROUP BY month ORDER BY month DESC");
//            double sum = 0.0;
//
//            while (rs.next()) {
//                netTotal = rs.getDouble("monthly_total");
//                month = rs.getString("month");
//                chart1.addData(new ModelChart(month, new double[]{netTotal}));
//                lineChart1.addData(new ModelChart(month, new double[]{netTotal}));
////                sum += netTotal;
//            }
//            double present = sum / 100;
//            System.out.println(sum);
//            progress1.setValue((int) present);
//
//            chart1.addLegend("Income", new Color(12, 84, 175), new Color(0, 108, 247));
//
//            chart1.start();
//
//            lineChart1.addLegend("Income", new Color(12, 84, 175), new Color(0, 108, 247));
//
//            lineChart1.start();
//
//        } catch (Exception ex) {
//            Logger.getLogger(Home.class.getName()).log(Level.SEVERE, null, ex);
//        }
//
//    }
    public void changeDateFormat(String time) {

        ResultSet rs;
        String month = null;
        double netTotal = 0;
        try {
            
            if (time == "") {
                    rs = MySQL.search("SELECT DATE_FORMAT(invoice.date_time, '%M' ) AS month, SUM(invoice_payment.net_total) AS monthly_total FROM invoice INNER JOIN invoice_payment ON invoice.id = invoice_payment.invoice_id GROUP BY month ORDER BY month DESC");

            } else {
                chart1.clear();
                lineChart1.clear();
                rs = MySQL.search(time);              
            }
            
             double sum = 0.0;

                while (rs.next()) {
                    netTotal = rs.getDouble("monthly_total");
                    month = rs.getString("month");
                    chart1.addData(new ModelChart(month, new double[]{netTotal}));
                    lineChart1.addData(new ModelChart(month, new double[]{netTotal}));
                    sum += netTotal;
                }
                
                double present = sum / 100;
                System.out.println(sum);
                progress1.setValue((int) present);

                chart1.addLegend("Income", new Color(12, 84, 175), new Color(0, 108, 247));

                chart1.start();

                lineChart1.addLegend("Income", new Color(12, 84, 175), new Color(0, 108, 247));

                lineChart1.start();

        } catch (Exception ex) {
            Logger.getLogger(Home.class.getName()).log(Level.SEVERE, null, ex);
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
        roundPanel1 = new bookshop.swing.RoundPanel();
        jPanel2 = new javax.swing.JPanel();
        progress1 = new bookshop.swing.progress.Progress();
        jLabel1 = new javax.swing.JLabel();
        roundPanel2 = new bookshop.swing.RoundPanel();
        chart1 = new bookshop.chart.Chart();
        roundPanel3 = new bookshop.swing.RoundPanel();
        lineChart1 = new bookshop.chart.LineChart();
        jPanel4 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        button1 = new bookshop.swing.Button();
        button2 = new bookshop.swing.Button();
        button3 = new bookshop.swing.Button();
        button4 = new bookshop.swing.Button();
        button5 = new bookshop.swing.Button();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setOpaque(false);

        progress1.setBackground(new java.awt.Color(35, 220, 53));
        progress1.setForeground(new java.awt.Color(23, 156, 28));
        progress1.setValue(60);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Total Income");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(progress1, javax.swing.GroupLayout.DEFAULT_SIZE, 219, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addComponent(progress1, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout roundPanel1Layout = new javax.swing.GroupLayout(roundPanel1);
        roundPanel1.setLayout(roundPanel1Layout);
        roundPanel1Layout.setHorizontalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(434, Short.MAX_VALUE))
        );
        roundPanel1Layout.setVerticalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout roundPanel2Layout = new javax.swing.GroupLayout(roundPanel2);
        roundPanel2.setLayout(roundPanel2Layout);
        roundPanel2Layout.setHorizontalGroup(
            roundPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(chart1, javax.swing.GroupLayout.DEFAULT_SIZE, 924, Short.MAX_VALUE)
                .addContainerGap())
        );
        roundPanel2Layout.setVerticalGroup(
            roundPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(chart1, javax.swing.GroupLayout.DEFAULT_SIZE, 342, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout roundPanel3Layout = new javax.swing.GroupLayout(roundPanel3);
        roundPanel3.setLayout(roundPanel3Layout);
        roundPanel3Layout.setHorizontalGroup(
            roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lineChart1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        roundPanel3Layout.setVerticalGroup(
            roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lineChart1, javax.swing.GroupLayout.PREFERRED_SIZE, 505, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(56, Short.MAX_VALUE))
        );

        button1.setText("1D");
        button1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button1ActionPerformed(evt);
            }
        });

        button2.setText("7D");
        button2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button2ActionPerformed(evt);
            }
        });

        button3.setText("1M");
        button3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button3ActionPerformed(evt);
            }
        });

        button4.setText("1Y");
        button4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                button4ItemStateChanged(evt);
            }
        });
        button4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button4ActionPerformed(evt);
            }
        });

        button5.setText("All");
        button5.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                button5ItemStateChanged(evt);
            }
        });
        button5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(button1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(button2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(button3, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(button4, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(button5, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(button1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(188, 188, 188))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(roundPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(roundPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(11, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(roundPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(roundPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(roundPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void button1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button1ActionPerformed
        String query;
        query = "SELECT DATE_FORMAT(invoice.date_time, '%D' ) AS month, SUM(invoice_payment.net_total) AS monthly_total FROM invoice INNER JOIN invoice_payment ON invoice.id = invoice_payment.invoice_id GROUP BY month ORDER BY month DESC";
        String query2 = "SELECT DATE_FORMAT(grn.date_time, '%D' ) AS month, SUM(grn_payment.net_total) AS monthly_total FROM grn INNER JOIN grn_payment ON grn.id = grn_payment.grn_id GROUP BY month ORDER BY month DESC";
        
        changeDateFormat(query);
    }//GEN-LAST:event_button1ActionPerformed

    private void button2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button2ActionPerformed
        String query;
        query = "SELECT DATE_FORMAT(invoice.date_time, '%M' ) AS month, SUM(invoice_payment.net_total) AS monthly_total FROM invoice INNER JOIN invoice_payment ON invoice.id = invoice_payment.invoice_id GROUP BY month ORDER BY month DESC";
        String query2 = "SELECT DATE_FORMAT(grn.date_time, '%M' ) AS month, SUM(grn_payment.net_total) AS monthly_total FROM grn INNER JOIN grn_payment ON grn.id = grn_payment.grn_id GROUP BY month ORDER BY month DESC";

                
        changeDateFormat(query);
    }//GEN-LAST:event_button2ActionPerformed

    private void button5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button5ActionPerformed
//        time_period = "yearly";
//        changeDateFormat(time_period);
//        init();
//System.out.println("awaAAAAAAAAAAA");
//        btn_yearly.addItemListener(new ItemListener() {
//            @Override
//            public void itemStateChanged(ItemEvent e) {
//                try {
//                    System.out.println("awa");
//                    time_period = "yearly";
//
//                } catch (Exception ex) {
//                    ex.printStackTrace();
//                }
//            }
//        });
    }//GEN-LAST:event_button5ActionPerformed

    private void button5ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_button5ItemStateChanged
//        System.out.println("awa");
//        btn_yearly.addItemListener(new ItemListener() {
//            @Override
//            public void itemStateChanged(ItemEvent e) {
//                try {
//                    time_period = "yearly";
//
//                } catch (Exception ex) {
//                    ex.printStackTrace();
//                }
//            }
//        });
    }//GEN-LAST:event_button5ItemStateChanged

    private void button4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_button4ItemStateChanged
        button4.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try {
                    System.out.println("awa");
                    time_period = "monthly";

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        button4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("awa");
            }
        });
    }//GEN-LAST:event_button4ItemStateChanged

    private void button4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button4ActionPerformed
        String time_periods = "monthly";
    }//GEN-LAST:event_button4ActionPerformed

    private void button3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button3ActionPerformed
        String query;
        query = "SELECT DATE_FORMAT(invoice.date_time, '%Y' ) AS month, SUM(invoice_payment.net_total) AS monthly_total FROM invoice INNER JOIN invoice_payment ON invoice.id = invoice_payment.invoice_id GROUP BY month ORDER BY month DESC";
        String query2 = "SELECT DATE_FORMAT(grn.date_time, '%Y' ) AS month, SUM(grn_payment.net_total) AS monthly_total FROM grn INNER JOIN grn_payment ON grn.id = grn_payment.grn_id GROUP BY month ORDER BY month DESC";

                
        changeDateFormat(query);
    }//GEN-LAST:event_button3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private bookshop.swing.Button button1;
    private bookshop.swing.Button button2;
    private bookshop.swing.Button button3;
    private bookshop.swing.Button button4;
    private bookshop.swing.Button button5;
    private bookshop.chart.Chart chart1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private bookshop.chart.LineChart lineChart1;
    private bookshop.swing.progress.Progress progress1;
    private bookshop.swing.RoundPanel roundPanel1;
    private bookshop.swing.RoundPanel roundPanel2;
    private bookshop.swing.RoundPanel roundPanel3;
    // End of variables declaration//GEN-END:variables
}
