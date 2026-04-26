package frames;

import javax.swing.SwingUtilities;
import data.AppData;
import static data.AppData.total;
import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JTextField;

/**
 *
 * @author bscpe
 */
public class RechargeFrameTwo extends javax.swing.JFrame {

    // public static JTextField totalTxtH = txtTotal;
    private static RechargeFrameTwo rechargeFrame;
    private static String accountname;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RechargeFrameTwo.class.getName());

    public RechargeFrameTwo(String accountname) {
        initComponents();
        removeScroll();

        this.accountname = accountname;
//        this.rechargeFrame = rechargeFrame;
//        this.total = total;
        this.setLocationRelativeTo(null);
        pricetxt11.setText("₱10.6");
        pricetxt55.setText("₱50");
        pricetxt112.setText("₱100");
        pricetxt257.setText("₱240");
        pricetxt565.setText("₱550");
        pricetxt1095.setText("₱1080");
        txtTotal.setEditable(false);

        setPlaceholder(ID, "  " + "(Enter Account ID)");
        setPlaceholder(server, "  " +  "(Server)");
        setPlaceholder(txtTotal, "  " +  "Total");

    }

    public RechargeFrameTwo getRechargeFrameTwo() {
        return this;
    }

    public double getAllTotal() {
        return allTotal();
    }

    public double allTotal() {
        // Assuming updateTotal() and updateTotal55() both return int
        double qty = updateTotal() + updateTotal112() + updateTotal257() + updateTotal565() + updateTotal1095() + updateTotal55();
        updateTotalDisplay(qty); 
        return qty;

    }

    private double updateTotal55() {
        try {
            String text = qtytxt55.getText();
            if (text.isEmpty()) {
                return 0;
            }

            int qty = Integer.parseInt(text);

            String priceText = pricetxt55.getText()
                    .replace("₱", "")
                    .replace("$", "")
                    .trim();

            double price = Double.parseDouble(priceText);

            return qty * price;

        } catch (Exception e) {
            return 0;
        }

    }

    private double updateTotal() {
        try {
            String text = qtytxt11.getText();
            if (text.isEmpty()) {
                return 0;
            }

            int qty = Integer.parseInt(text);

            String priceText = pricetxt11.getText()
                    .replace("₱", "")
                    .replace("$", "")
                    .trim();

            double price = Double.parseDouble(priceText);

            return qty * price;

        } catch (Exception e) {
            return 0;
        }
    }

    private double updateTotal112() {
        try {
            String text = qtytxt112.getText();
            if (text.isEmpty()) {
                return 0;
            }

            int qty = Integer.parseInt(text);

            String priceText = pricetxt112.getText()
                    .replace("₱", "")
                    .replace("$", "")
                    .trim();

            double price = Double.parseDouble(priceText);

            return qty * price;

        } catch (Exception e) {
            return 0;
        }
    }

    private double updateTotal257() {
        try {
            String text = qtytxt257.getText();
            if (text.isEmpty()) {
                return 0;
            }

            int qty = Integer.parseInt(text);

            String priceText = pricetxt257.getText()
                    .replace("₱", "")
                    .replace("$", "")
                    .trim();

            double price = Double.parseDouble(priceText);

            return qty * price;

        } catch (Exception e) {
            return 0;
        }
    }

    private double updateTotal565() {
        try {
            String text = qtytxt565.getText();
            if (text.isEmpty()) {
                return 0;
            }

            int qty = Integer.parseInt(text);

            String priceText = pricetxt565.getText()
                    .replace("₱", "")
                    .replace("$", "")
                    .trim();

            double price = Double.parseDouble(priceText);

            return qty * price;

        } catch (Exception e) {
            return 0;
        }
    }

    private double updateTotal1095() {
        try {
            String text = qtytxt1095.getText();
            if (text.isEmpty()) {
                return 0;
            }

            int qty = Integer.parseInt(text);

            String priceText = pricetxt1095.getText()
                    .replace("₱", "")
                    .replace("$", "")
                    .trim();

            double price = Double.parseDouble(priceText);

            return qty * price;

        } catch (Exception e) {
            return 0;
        }
    }

    // quantity getter methods;
    public int getQty11() {
        try {
            String text = qtytxt11.getText().trim();
            return text.isEmpty() ? 0 : Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public int getQty55() {
        try {
            String text = qtytxt55.getText().trim();
            return text.isEmpty() ? 0 : Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public int getQty112() {
        try {
            String text = qtytxt112.getText().trim();
            return text.isEmpty() ? 0 : Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public int getQty257() {
        try {
            String text = qtytxt257.getText().trim();
            return text.isEmpty() ? 0 : Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public int getQty565() {
        try {
            String text = qtytxt565.getText().trim();
            return text.isEmpty() ? 0 : Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public int getQty1095() {
        try {
            String text = qtytxt1095.getText().trim();
            return text.isEmpty() ? 0 : Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void setPlaceholder(JTextField field, String text) {
        field.setText(text);
        field.setForeground(Color.GRAY);

        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(text)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(text);
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

    public void removeScroll() {
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setBorder(null);
    }
    
    private void updateTotalDisplay(double total) {
    String selectedRegion = region.getSelectedItem().toString();

    if (selectedRegion.equals("Philippines")) {
        txtTotal.setText(String.format("    " + "₱%.2f", total));
    } else {
        txtTotal.setText(String.format("    " + "$%.2f", total));
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        region = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel3 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        qtytxt55 = new javax.swing.JTextField();
        pricetxt55 = new javax.swing.JTextField();
        jPanel9 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        qtytxt11 = new javax.swing.JTextField();
        pricetxt11 = new javax.swing.JTextField();
        jPanel10 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        qtytxt112 = new javax.swing.JTextField();
        pricetxt112 = new javax.swing.JTextField();
        jPanel11 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        qtytxt565 = new javax.swing.JTextField();
        pricetxt565 = new javax.swing.JTextField();
        jPanel12 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        qtytxt257 = new javax.swing.JTextField();
        pricetxt257 = new javax.swing.JTextField();
        jPanel15 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        qtytxt1095 = new javax.swing.JTextField();
        pricetxt1095 = new javax.swing.JTextField();
        payNowBtn = new javax.swing.JButton();
        txtTotal = new javax.swing.JTextField();
        ID = new javax.swing.JTextField();
        server = new javax.swing.JTextField();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(500, 500));

        jPanel2.setBackground(new java.awt.Color(0, 102, 204));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("SELECT RECHARGE");

        region.setBackground(new java.awt.Color(102, 153, 255));
        region.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        region.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Philippines", "United States" }));
        region.addActionListener(this::regionActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(region, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(region, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(15, 15, 15))
        );

        jPanel8.setBackground(new java.awt.Color(102, 102, 255));

        jLabel5.setForeground(new java.awt.Color(153, 255, 255));
        jLabel5.setText("💎 55 Diamonds");

        qtytxt55.addActionListener(this::qtytxt55ActionPerformed);
        qtytxt55.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                qtytxt55KeyReleased(evt);
            }
        });

        pricetxt55.setEditable(false);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel5)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(qtytxt55, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(pricetxt55, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(qtytxt55, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pricetxt55, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel9.setBackground(new java.awt.Color(102, 102, 255));

        jLabel6.setForeground(new java.awt.Color(153, 255, 255));
        jLabel6.setText("💎 11 Diamonds");

        qtytxt11.addActionListener(this::qtytxt11ActionPerformed);
        qtytxt11.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                qtytxt11KeyReleased(evt);
            }
        });

        pricetxt11.addActionListener(this::pricetxt11ActionPerformed);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel6)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(qtytxt11, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(pricetxt11, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(qtytxt11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pricetxt11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel10.setBackground(new java.awt.Color(102, 102, 255));

        jLabel7.setForeground(new java.awt.Color(153, 255, 255));
        jLabel7.setText("💎 112 Diamonds");

        qtytxt112.addActionListener(this::qtytxt112ActionPerformed);
        qtytxt112.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                qtytxt112KeyReleased(evt);
            }
        });

        pricetxt112.setEditable(false);

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel7)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(qtytxt112, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(pricetxt112, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(qtytxt112, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pricetxt112, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel11.setBackground(new java.awt.Color(0, 0, 255));

        jLabel8.setForeground(new java.awt.Color(153, 255, 255));
        jLabel8.setText("💎 565 Diamonds");

        qtytxt565.addActionListener(this::qtytxt565ActionPerformed);
        qtytxt565.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                qtytxt565KeyReleased(evt);
            }
        });

        pricetxt565.setEditable(false);

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel8)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(qtytxt565, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(pricetxt565, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(qtytxt565, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pricetxt565, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel12.setBackground(new java.awt.Color(0, 0, 255));

        jLabel9.setForeground(new java.awt.Color(153, 255, 255));
        jLabel9.setText("💎 257 Diamonds");

        qtytxt257.addActionListener(this::qtytxt257ActionPerformed);
        qtytxt257.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                qtytxt257KeyReleased(evt);
            }
        });

        pricetxt257.setEditable(false);

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel9)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(qtytxt257, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(pricetxt257, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(qtytxt257, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pricetxt257, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel15.setBackground(new java.awt.Color(0, 0, 255));

        jLabel12.setForeground(new java.awt.Color(153, 255, 255));
        jLabel12.setText("💎 1095 Diamonds");

        qtytxt1095.addActionListener(this::qtytxt1095ActionPerformed);
        qtytxt1095.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                qtytxt1095KeyReleased(evt);
            }
        });

        pricetxt1095.setEditable(false);

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel12)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(qtytxt1095, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(pricetxt1095, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(qtytxt1095, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pricetxt1095, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        payNowBtn.setBackground(new java.awt.Color(0, 0, 204));
        payNowBtn.setFont(new java.awt.Font("Malgun Gothic", 1, 14)); // NOI18N
        payNowBtn.setForeground(new java.awt.Color(255, 255, 0));
        payNowBtn.setText("PAY NOW");
        payNowBtn.addActionListener(this::payNowBtnActionPerformed);

        txtTotal.setBorder(null);
        txtTotal.setPreferredSize(new java.awt.Dimension(64, 24));
        txtTotal.addActionListener(this::txtTotalActionPerformed);

        ID.setText("   ");
        ID.setBorder(null);
        ID.setPreferredSize(new java.awt.Dimension(64, 24));
        ID.addActionListener(this::IDActionPerformed);

        server.setText("   ");
        server.setBorder(null);
        server.setMinimumSize(new java.awt.Dimension(64, 16));
        server.setPreferredSize(new java.awt.Dimension(64, 24));
        server.addActionListener(this::serverActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(ID, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(37, 37, 37)
                                .addComponent(payNowBtn))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(server, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(27, 27, 27)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(server, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(payNowBtn)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel3);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 419, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void qtytxt55ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qtytxt55ActionPerformed
        int qty = Integer.parseInt(qtytxt565.getText());

// alisin currency symbol muna
        String priceText = pricetxt565.getText().replace("₱", "").replace("$", "").trim();
        double price = Double.parseDouble(priceText);

        double total = qty * price;

// txtTotal.setText(String.format("%.2f", total));
        String ada = region.getSelectedItem().toString();

        // txtTotal.setText(ada);

    }//GEN-LAST:event_qtytxt55ActionPerformed

    private void payNowBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payNowBtnActionPerformed

        String helloRegion = region.getSelectedItem().toString();

        double total = getAllTotal(); // ✔ gamitin mo sarili mo

        
        RechargeFrame frame = new RechargeFrame(accountname);
frame.setVisible(true);
frame.setLocationRelativeTo(null);

        if (helloRegion.equals("Philippines")) {
            frame.showPanel(new PHPpaymentMethodPanel(total, accountname));
        } else {
            frame.showPanel(new USDpaymentMethodPanel(total, this.accountname));
        }

        

        AppData.orders.clear(); // reset

//    AppData.accountname = txtAccountName.getText();
        int q1 = getQty11();
        int q2 = getQty55();
        int q3 = getQty112();
        int q4 = getQty257();
        int q5 = getQty565();
        int q6 = getQty1095();

        if (q1 > 0) {
            AppData.orders.add(q1 + "x - 11 Diamonds (₱10.6)");
        }
        if (q2 > 0) {
            AppData.orders.add(q2 + "x - 55 Diamonds (₱50)");
        }
        if (q3 > 0) {
            AppData.orders.add(q3 + "x - 112 Diamonds (₱100)");
        }
        if (q4 > 0) {
            AppData.orders.add(q4 + "x - 257 Diamonds (₱240)");
        }
        if (q5 > 0) {
            AppData.orders.add(q5 + "x - 565 Diamonds (₱550)");
        }
        if (q6 > 0) {
            AppData.orders.add(q6 + "x - 1095 Diamonds (₱1080)");
        }

        AppData.userID = ID.getText();
        AppData.server = server.getText();

       
        this.dispose();
    }//GEN-LAST:event_payNowBtnActionPerformed

    private void pricetxt11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pricetxt11ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pricetxt11ActionPerformed

    private void regionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regionActionPerformed
        // TODO add your handling code here:
        String ada = region.getSelectedItem().toString();

        if (ada.equals("Philippines")) {
            pricetxt11.setText("₱10");
            pricetxt55.setText("₱50");
            pricetxt112.setText("₱100");
            pricetxt257.setText("₱240");
            pricetxt565.setText("₱550");
            pricetxt1095.setText("₱1080");

        } else if (ada.equals("United States")) {
            pricetxt11.setText("$0.18");
            pricetxt55.setText("$0.90");
            pricetxt112.setText("$1.84");
            pricetxt257.setText("$4.21");
            pricetxt565.setText("$9.31");
            pricetxt1095.setText("$18.04");
        }
    }//GEN-LAST:event_regionActionPerformed

    private void qtytxt11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qtytxt11ActionPerformed
        // TODO add your handling code here:
        int qty = Integer.parseInt(qtytxt11.getText());

// alisin currency symbol muna
        String priceText = pricetxt11.getText().replace("₱", "").replace("$", "").trim();
        double price = Double.parseDouble(priceText);

        double total = qty * price;

        String ada = region.getSelectedItem().toString();
    }//GEN-LAST:event_qtytxt11ActionPerformed

    private void qtytxt11KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_qtytxt11KeyReleased
        // TODO add your handling code here:
        //updateTotal();
        allTotal();

    }//GEN-LAST:event_qtytxt11KeyReleased

    private void txtTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalActionPerformed
        // TODO add your handling code here
        
    }//GEN-LAST:event_txtTotalActionPerformed

    private void qtytxt55KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_qtytxt55KeyReleased
        // TODO add your handling code here:
        allTotal();
    }//GEN-LAST:event_qtytxt55KeyReleased

    private void qtytxt112ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qtytxt112ActionPerformed
        // TODO add your handling code here:
        int qty = Integer.parseInt(qtytxt112.getText());

// alisin currency symbol muna
        String priceText = pricetxt112.getText().replace("₱", "").replace("$", "").trim();
        double price = Double.parseDouble(priceText);

        double total = qty * price;

// txtTotal.setText(String.format("%.2f", total));
        String ada = region.getSelectedItem().toString();
    }//GEN-LAST:event_qtytxt112ActionPerformed

    private void qtytxt112KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_qtytxt112KeyReleased
        // TODO add your handling code here:
        allTotal();
    }//GEN-LAST:event_qtytxt112KeyReleased

    private void qtytxt257ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qtytxt257ActionPerformed
        // TODO add your handling code here:
        int qty = Integer.parseInt(qtytxt112.getText());

// alisin currency symbol muna
        String priceText = pricetxt112.getText().replace("₱", "").replace("$", "").trim();
        double price = Double.parseDouble(priceText);

        double total = qty * price;

// txtTotal.setText(String.format("%.2f", total));
        String ada = region.getSelectedItem().toString();
    }//GEN-LAST:event_qtytxt257ActionPerformed

    private void qtytxt257KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_qtytxt257KeyReleased
        // TODO add your handling code here:
        allTotal();
    }//GEN-LAST:event_qtytxt257KeyReleased

    private void qtytxt565ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qtytxt565ActionPerformed
        // TODO add your handling code here:
        int qty = Integer.parseInt(qtytxt565.getText());

// alisin currency symbol muna
        String priceText = pricetxt565.getText().replace("₱", "").replace("$", "").trim();
        double price = Double.parseDouble(priceText);

        double total = qty * price;

// txtTotal.setText(String.format("%.2f", total));
        String ada = region.getSelectedItem().toString();
    }//GEN-LAST:event_qtytxt565ActionPerformed

    private void qtytxt565KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_qtytxt565KeyReleased
        // TODO add your handling code here:
        allTotal();
    }//GEN-LAST:event_qtytxt565KeyReleased

    private void qtytxt1095ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qtytxt1095ActionPerformed
        // TODO add your handling code here:
        int qty = Integer.parseInt(qtytxt1095.getText());

// alisin currency symbol muna
        String priceText = pricetxt1095.getText().replace("₱", "").replace("$", "").trim();
        double price = Double.parseDouble(priceText);

        double total = qty * price;

// txtTotal.setText(String.format("%.2f", total));
        String ada = region.getSelectedItem().toString();
    }//GEN-LAST:event_qtytxt1095ActionPerformed

    private void qtytxt1095KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_qtytxt1095KeyReleased
        // TODO add your handling code here:
        allTotal();
    }//GEN-LAST:event_qtytxt1095KeyReleased

    private void IDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IDActionPerformed

    private void serverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_serverActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_serverActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new RechargeFrameTwo(accountname).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ID;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JButton payNowBtn;
    private javax.swing.JTextField pricetxt1095;
    private javax.swing.JTextField pricetxt11;
    private javax.swing.JTextField pricetxt112;
    private javax.swing.JTextField pricetxt257;
    private javax.swing.JTextField pricetxt55;
    private javax.swing.JTextField pricetxt565;
    private javax.swing.JTextField qtytxt1095;
    private javax.swing.JTextField qtytxt11;
    private javax.swing.JTextField qtytxt112;
    private javax.swing.JTextField qtytxt257;
    private javax.swing.JTextField qtytxt55;
    private javax.swing.JTextField qtytxt565;
    private javax.swing.JComboBox<String> region;
    private javax.swing.JTextField server;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables
}
