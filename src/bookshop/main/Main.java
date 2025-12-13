/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bookshop.main;

import bookshop.component.Header;
import bookshop.component.Menu;
import bookshop.event.EventMenuSelected;
import bookshop.event.EventShowPopupMenu;
import bookshop.form.AddProduct;
import bookshop.form.CardIssue;
import bookshop.form.CardNumberGenerate;
import bookshop.form.CardType;
import bookshop.form.Category;
import bookshop.form.Charts;
import bookshop.form.Customer;
import bookshop.form.Department;
import bookshop.form.Employee;
import bookshop.form.UserType;
import bookshop.form.GRN;
import bookshop.form.GiftVoucherBookCodeGenerate;
import bookshop.form.GiftVoucherGroup;
import bookshop.form.Home;
import bookshop.form.LoyaltyCustomer;
import bookshop.form.MainForm;
import bookshop.form.ManualPointAdd;
import bookshop.form.PO;
import bookshop.form.GrnReturnNote;
import bookshop.form.PaymentTerms;
import bookshop.form.SRN;
import bookshop.form.Stock;
import bookshop.form.SubCategory;
import bookshop.form.Supplier;
import bookshop.form.Brand;
import bookshop.form.CompanyRegistartion;
import bookshop.form.BranchRegistration;
import bookshop.form.PaymentMethod;
import bookshop.form.DiscountType;
import bookshop.form.Quotation;
import bookshop.form.SO;
import bookshop.form.Barcode;
import bookshop.swing.MenuItem;
import bookshop.swing.PopupMenu;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import net.miginfocom.swing.MigLayout;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;

/**
 *
 * @author Saminda
 */
public class Main extends javax.swing.JFrame {

    private MigLayout layout;
    private Menu menu;
    private Header header;
    private MainForm main;
    private Animator animator;

    /**
     * Creates new form Main
     */
    public Main() {
        initComponents();
        init();
        setExtendedState(JFrame.MAXIMIZED_BOTH);

    }

    private void init() {
        layout = new MigLayout("fill", "0[]0[100%, fill]0", "0[fill, top]0");
        bg.setLayout(layout);
        menu = new Menu();
        header = new Header();
        main = new MainForm();
        menu.addEvent(new EventMenuSelected() {
            @Override
            public void menuSelected(int menuIndex, int subMenuIndex) {
                System.out.println("Menu Index : " + menuIndex + "SubMenu Index " + subMenuIndex);
                if (menuIndex == 0) {
                    if (subMenuIndex == 0) {
                        main.showForm(new Home());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new Charts());
                    }
                } else if (menuIndex == 1) {
                    if (subMenuIndex == 0) {
                        main.showForm(new AddProduct());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new Brand());
                    } else if (subMenuIndex == 2) {
                        main.showForm(new Category());
                    } else if (subMenuIndex == 3) {
                        main.showForm(new SubCategory());
                    }
                } else if (menuIndex == 2) {
                    main.showForm(new Stock());
                } else if (menuIndex == 3) {
                    main.showForm(new GRN());
                } else if (menuIndex == 4) {
                    main.showForm(new PO());
                } else if (menuIndex == 5) {
                    if (subMenuIndex == 0) {
                        main.showForm(new GrnReturnNote());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new SRN());
                    }
                } else if (menuIndex == 6) {
                    if (subMenuIndex == 0) {
                        main.showForm(new Supplier());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new CompanyRegistartion());
                    } else if (subMenuIndex == 2) {
                        main.showForm(new BranchRegistration());
                    }
                } else if (menuIndex == 7) {
                    if (subMenuIndex == 0) {
                        main.showForm(new Customer());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new LoyaltyCustomer());
                    }
                } else if (menuIndex == 8) {
                    if (subMenuIndex == 0) {
                        main.showForm(new Employee());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new UserType());
                    }
                } else if (menuIndex == 9) {
                    if (subMenuIndex == 0) {
                        main.showForm(new CardType());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new CardNumberGenerate());
                    } else if (subMenuIndex == 2) {
                        main.showForm(new CardIssue());
                    } else if (subMenuIndex == 3) {
                        main.showForm(new ManualPointAdd());
                    }
                } else if (menuIndex == 10) {
                    if (subMenuIndex == 0) {
                        main.showForm(new GiftVoucherGroup());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new GiftVoucherBookCodeGenerate());
                    }
                } else if (menuIndex == 11) {
                    main.showForm(new Quotation());
                } else if (menuIndex == 12) {
                    main.showForm(new SO());
                } else if (menuIndex == 13) {
                    if (subMenuIndex == 0) {
                        main.showForm(new PaymentMethod());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new PaymentTerms());
                    } else if (subMenuIndex == 2) {
                        main.showForm(new DiscountType());
                    }
                } else if (menuIndex == 15) {
                    main.showForm(new Barcode());
                } 
            }
        });
        menu.addEventShowPopup(new EventShowPopupMenu() {
            @Override
            public void showPopup(Component com) {
                MenuItem item = (MenuItem) com;
                PopupMenu popup = new PopupMenu(Main.this, item.getIndex(), item.getEventSelected(), item.getMenu().getSubMenu());
                int x = Main.this.getX() + 52;
                int y = Main.this.getY() + com.getY() + 130;
                popup.setLocation(x, y);
                popup.setVisible(true);
            }
        });
        menu.initMenuItem();
        bg.add(menu, "w 230!, spany 2");
        bg.add(header, "h 50!, wrap");
        bg.add(main, "w 100%, h 100%");
        TimingTarget target = new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                double width;
                if (menu.isShowMenu()) {
                    width = 75 + (170 * (1f - fraction));
                } else {
                    width = 75 + (170 * fraction);
                }
                layout.setComponentConstraints(menu, "w " + width + "!, spany2");
                menu.revalidate();
            }

            @Override
            public void end() {
                menu.setShowMenu(!menu.isShowMenu());
                menu.setEnableMenu(true);
            }
        };
        animator = new Animator(500, target);
        animator.setResolution(0);
        animator.setDeceleration(0.5f);
        animator.setAcceleration(0.5f);
        header.addMenuEvent(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!animator.isRunning()) {
                    animator.start();
                }
                menu.setEnableMenu(false);
                if (menu.isShowMenu()) {
                    menu.hideallMenu();
                }
            }
        });
        main.showForm(new Home());
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JLayeredPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        bg.setBackground(new java.awt.Color(255, 255, 255));
        bg.setOpaque(true);

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1239, Short.MAX_VALUE)
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 789, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Main().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane bg;
    // End of variables declaration//GEN-END:variables
}
