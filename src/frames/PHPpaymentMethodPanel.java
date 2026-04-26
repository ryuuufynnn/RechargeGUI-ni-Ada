/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package frames;

import javax.swing.SwingUtilities;

public class PHPpaymentMethodPanel extends javax.swing.JPanel {

    private RechargeFrameTwo rechargeFrame;
private double total;
private String accountname;
    /**
     * Creates new form PHPpaymentMethodPanel
     */
    public PHPpaymentMethodPanel(double total, String accountname) {
        initComponents();
        //this.rechargeFrame = rechargeFrame;
        this.total = total;
        this.accountname = accountname;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGcash = new javax.swing.JButton();
        btnMaya = new javax.swing.JButton();
        tntBtn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        backBtn = new javax.swing.JButton();

        setBackground(new java.awt.Color(102, 204, 255));

        btnGcash.setBackground(new java.awt.Color(51, 51, 255));
        btnGcash.setFont(new java.awt.Font("Malgun Gothic", 1, 14)); // NOI18N
        btnGcash.setForeground(new java.awt.Color(255, 255, 255));
        btnGcash.setText("G-CASH");
        btnGcash.addActionListener(this::btnGcashActionPerformed);

        btnMaya.setBackground(new java.awt.Color(0, 0, 0));
        btnMaya.setFont(new java.awt.Font("Malgun Gothic", 1, 14)); // NOI18N
        btnMaya.setForeground(new java.awt.Color(0, 255, 102));
        btnMaya.setText("MAYA");
        btnMaya.addActionListener(this::btnMayaActionPerformed);

        tntBtn.setBackground(new java.awt.Color(255, 102, 0));
        tntBtn.setFont(new java.awt.Font("Nirmala UI", 1, 14)); // NOI18N
        tntBtn.setForeground(new java.awt.Color(255, 255, 102));
        tntBtn.setText("TNT");
        tntBtn.addActionListener(this::tntBtnActionPerformed);

        jPanel1.setBackground(new java.awt.Color(0, 102, 204));

        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("SELECT A PAYMENT METHOD");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        backBtn.setBackground(new java.awt.Color(204, 204, 255));
        backBtn.setText("Balik sa nakaraan");
        backBtn.addActionListener(this::backBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(54, Short.MAX_VALUE)
                .addComponent(btnGcash)
                .addGap(35, 35, 35)
                .addComponent(btnMaya, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(tntBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(75, 75, 75))
            .addGroup(layout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(backBtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGcash, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMaya, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tntBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addComponent(backBtn)
                .addContainerGap(96, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnMayaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMayaActionPerformed
        // TODO add your handling code here:
        RechargeFrame frame = (RechargeFrame) SwingUtilities.getWindowAncestor(this);
        frame.showPanel(new MayaFormPanel(total, accountname));
    }//GEN-LAST:event_btnMayaActionPerformed

    private void btnGcashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGcashActionPerformed
        // TODO add your handling code here:
        RechargeFrame frames = (RechargeFrame) SwingUtilities.getWindowAncestor(this);
    
    frames.showPanel(new GcashFormPanel(total, accountname));

    }//GEN-LAST:event_btnGcashActionPerformed

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backBtnActionPerformed

        RechargeFrameTwo frame = new RechargeFrameTwo(accountname);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        java.awt.Window window = javax.swing.SwingUtilities.getWindowAncestor(this);
        window.dispose();


    }//GEN-LAST:event_backBtnActionPerformed

    private void tntBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tntBtnActionPerformed
        // TODO add your handling code here:
        RechargeFrame frame = (RechargeFrame) SwingUtilities.getWindowAncestor(this);
        frame.showPanel(new TNTformPanel(total, accountname));

    }//GEN-LAST:event_tntBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backBtn;
    private javax.swing.JButton btnGcash;
    private javax.swing.JButton btnMaya;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton tntBtn;
    // End of variables declaration//GEN-END:variables
}
