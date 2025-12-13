/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bookshop.component;

import bookshop.event.EventMenu;
import bookshop.event.EventMenuSelected;
import bookshop.event.EventShowPopupMenu;
import bookshop.model.ModelMenu;
import bookshop.swing.MenuAnimation;
import bookshop.swing.MenuItem;
import bookshop.swing.scrollbar.ScrollBarCustom;
import java.awt.Color;
import java.awt.Component;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.ImageIcon;
import net.miginfocom.swing.MigLayout;

/**
 *
 * @author Saminda
 */
public class Menu extends javax.swing.JPanel {

    /**
     * Creates new form Menu
     */
    
    public boolean isShowMenu() {
        return showMenu;
    }

    public void addEvent(EventMenuSelected event) {
        this.event = event;
    }

    public void setEnableMenu(boolean enableMenu) {
        this.enableMenu = enableMenu;
    }

    public void setShowMenu(boolean showMenu) {
        this.showMenu = showMenu;
    }

    public void addEventShowPopup(EventShowPopupMenu eventShowPopup) {
        this.eventShowPopup = eventShowPopup;
    }

    private final MigLayout layout;
    private EventMenuSelected event;
    private EventShowPopupMenu eventShowPopup;
    private boolean enableMenu = true;
    private boolean showMenu = true;

    
    public Menu() {
        initComponents();
        setOpaque(false);
        sp.getViewport().setOpaque(false);
        sp.setVerticalScrollBar(new ScrollBarCustom());
        layout = new MigLayout("wrap, fillx, insets 0","[fill]" ,"[]0[]");
        panel.setLayout(layout);
    }
    
    public void initMenuItem(){
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/home.png")), "Dashboard", "Home", "Charts"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/product.png")), "Product", "Add Product", "Brand", "Category", "Sub-category"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/stock.png")), "Stock"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/grn.png")), "GRN"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/po.png")), "PO"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/preturn.png")), "Return Note", "Purchase Return Note", "Sales Return Note"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/supplier.png")), "Supplier", "Supplier Registration", "Company Registration", "Branch Registration"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/customer.png")), "Customer", "Customer Registration", "Loyalty Customer"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/employee.png")), "Employee", "Employee Registration", "User Type"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/gift_card.png")), "Gift Card", "Card Type", "Card Number Generate", "Card Issue", "Manual Points Add"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/gift_voucher.png")), "Gift Voucher", "Gift Voucher Group", "Gift Voucher Code Generate"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/quatation.png")), "Quatation"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/so.png")), "SO"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/payment.png")), "Payment","Payment Method", "Payment Terms", "Discount Type"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/report.png")), "Report", "Income", "Expense", "Profit"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/barcode.png")), "Barcode"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/settings.png")), "Settings", "User Privileges", "User Settings"));
        addMenu(new ModelMenu(new ImageIcon(getClass().getResource("/bookshop/icon/logout.png")), "LogOut"));
    }
    
    private void addMenu(ModelMenu menu ){
        panel.add(new MenuItem(menu, getEventMenu(), event, panel.getComponentCount()), "h 50!");
    }
    
    private EventMenu getEventMenu(){
        return new EventMenu() {
            @Override
            public boolean menuPressed(Component com, boolean open) {
                if (enableMenu){
                    if(showMenu){
                        if(open){
                            new MenuAnimation(layout, com).openMenu();
                        }else{
                            new MenuAnimation(layout, com).closeMenu();
                        }
                        return true;
                    }else{
                        eventShowPopup.showPopup(com);
                    }
                }
                return false;
            }
        };
    }
    
    public void hideallMenu(){
        for(Component com:panel.getComponents()){
            MenuItem item = (MenuItem)com;
            if(item.isOpen()){
                new MenuAnimation(layout, com , 500).closeMenu();
                item.setOpen(false);
            }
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
        sp1 = new javax.swing.JScrollPane();
        panel1 = new javax.swing.JPanel();
        sp = new javax.swing.JScrollPane();
        panel = new javax.swing.JPanel();
        profile2 = new bookshop.component.profile();

        sp1.setBorder(null);
        sp1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        sp1.setOpaque(false);

        panel1.setOpaque(false);

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 226, Short.MAX_VALUE)
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 611, Short.MAX_VALUE)
        );

        sp1.setViewportView(panel1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sp1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 90, Short.MAX_VALUE)
                .addComponent(sp1, javax.swing.GroupLayout.PREFERRED_SIZE, 381, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        setOpaque(false);

        sp.setBorder(null);
        sp.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panel.setOpaque(false);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 403, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );

        sp.setViewportView(panel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sp, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addComponent(profile2, javax.swing.GroupLayout.PREFERRED_SIZE, 230, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(profile2, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sp, javax.swing.GroupLayout.DEFAULT_SIZE, 507, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    protected void paintComponent(Graphics graphics){
        Graphics2D g2 = (Graphics2D) graphics;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        GradientPaint gra = new GradientPaint(0, 0, new Color(44,82,140), getWidth(), 0, new Color(65,105,225));
        g2.setPaint(gra);
        g2.fillRect(0, 0, getWidth(), getHeight());
        super.paintComponent(graphics);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel panel;
    private javax.swing.JPanel panel1;
    private bookshop.component.profile profile2;
    private javax.swing.JScrollPane sp;
    private javax.swing.JScrollPane sp1;
    // End of variables declaration//GEN-END:variables
}
