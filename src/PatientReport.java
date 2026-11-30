
import java.awt.Color;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class PatientReport extends javax.swing.JFrame {
    public static ArrayList<String> patients = new ArrayList<>();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PatientReport.class.getName());

    public PatientReport() {
        initComponents();
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setResizable(false);       

    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        txtPatientInitial = new javax.swing.JTextField();
        lblPatientInitial = new javax.swing.JLabel();
        txtFrom = new javax.swing.JTextField();
        txtTo = new javax.swing.JTextField();
        lblAdmissionDate = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        btnClearAll = new javax.swing.JButton();
        lblBillingTitle = new javax.swing.JLabel();
        btnPatientReport = new javax.swing.JButton();
        lblBillingHistory = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblBillingHistory = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(896, 173));

        txtPatientInitial.setBackground(new java.awt.Color(255, 255, 255));
        txtPatientInitial.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtPatientInitial.addActionListener(this::txtPatientInitialActionPerformed);

        lblPatientInitial.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblPatientInitial.setForeground(new java.awt.Color(102, 102, 102));
        lblPatientInitial.setText("Patient Initial");

        txtFrom.setBackground(new java.awt.Color(255, 255, 255));
        txtFrom.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtFrom.addActionListener(this::txtFromActionPerformed);

        txtTo.setBackground(new java.awt.Color(255, 255, 255));
        txtTo.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtTo.addActionListener(this::txtToActionPerformed);

        lblAdmissionDate.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblAdmissionDate.setForeground(new java.awt.Color(102, 102, 102));
        lblAdmissionDate.setText("Admission Date");

        btnSearch.setBackground(new java.awt.Color(0, 105, 255));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(255, 255, 255));
        btnSearch.setText("SEARCH");
        btnSearch.setBorder(null);
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnClearAll.setBackground(new java.awt.Color(255, 255, 255));
        btnClearAll.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnClearAll.setForeground(new java.awt.Color(102, 102, 102));
        btnClearAll.setText("CLEAR ALL");
        btnClearAll.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnClearAll.setBorderPainted(false);
        btnClearAll.setFocusPainted(false);
        btnClearAll.setOpaque(true);
        btnClearAll.addActionListener(this::btnClearAllActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPatientInitial, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPatientInitial)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(55, 55, 55)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAdmissionDate))
                        .addGap(28, 28, 28)
                        .addComponent(txtTo, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnClearAll, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPatientInitial)
                    .addComponent(lblAdmissionDate))
                .addGap(5, 5, 5)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPatientInitial, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClearAll, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17))
        );

        lblBillingTitle.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        lblBillingTitle.setForeground(new java.awt.Color(102, 102, 102));
        lblBillingTitle.setText("BILLING");

        btnPatientReport.setBackground(new java.awt.Color(255, 255, 255));
        btnPatientReport.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnPatientReport.setForeground(new java.awt.Color(0, 105, 255));
        btnPatientReport.setText("PATIENT REPORT");
        btnPatientReport.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.blue, java.awt.Color.blue));
        btnPatientReport.addActionListener(this::btnPatientReportActionPerformed);

        lblBillingHistory.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblBillingHistory.setForeground(new java.awt.Color(102, 102, 102));
        lblBillingHistory.setText("PATIENT INFORMATION & BILLING HISTORY ");

        jTextArea1.setBackground(new java.awt.Color(255, 255, 255));
        jTextArea1.setColumns(20);
        jTextArea1.setForeground(new java.awt.Color(255, 255, 255));
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        tblBillingHistory.setAutoCreateRowSorter(true);
        tblBillingHistory.setBackground(new java.awt.Color(255, 255, 255));
        tblBillingHistory.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));
        tblBillingHistory.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        tblBillingHistory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Patient Name", "Admit", "Discharge", "Room", "Doctor Fee", "Pharmacy", "Discount", "Total"
            }
        ));
        tblBillingHistory.setToolTipText("");
        tblBillingHistory.setGridColor(new java.awt.Color(255, 255, 255));
        tblBillingHistory.setRowHeight(30);
        tblBillingHistory.setSelectionBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setViewportView(tblBillingHistory);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblBillingHistory)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(lblBillingTitle)
                        .addGap(657, 657, 657)
                        .addComponent(btnPatientReport, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 905, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(0, 52, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBillingTitle)
                    .addComponent(btnPatientReport, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblBillingHistory)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addGap(112, 112, 112)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57))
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
    }// </editor-fold>//GEN-END:initComponents

    private void txtPatientInitialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPatientInitialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPatientInitialActionPerformed

    private void txtFromActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFromActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFromActionPerformed

    private void txtToActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtToActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtToActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        if (txtPatientInitial.getText().isEmpty()
                || txtFrom.getText().isEmpty()
                || txtTo.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill out all fields.");
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader("patients.txt"));
            
            String line;
            DefaultTableModel model = (DefaultTableModel) tblBillingHistory.getModel();

            model.setRowCount(0);

            String initial = txtPatientInitial.getText().trim().toLowerCase();
            
            String patientName = "";
            String admitDate = "";
            String dischargeDate = "";
            String roomRate = "";
            String doctorFee = "";
            String pharmacyFee = "";
            String discount = "";
            String total = "";

            while ((line = reader.readLine()) != null) {

                if (line.startsWith("Patient Name:")) {
                    patientName = line.replace("Patient Name:", "").trim();
                }

                if (line.startsWith("Admit Date:")) {
                    admitDate = line.replace("Admit Date:", "").trim();
                }

                if (line.startsWith("Room Rate:")) {
                    roomRate = line.replace("Room Rate:", "").trim();
                }

                if (line.startsWith("Doctor Fee:")) {
                    doctorFee = line.replace("Doctor Fee:", "").trim();
                }

                if (line.startsWith("Pharmacy Fee:")) {
                    pharmacyFee = line.replace("Pharmacy Fee:", "").trim();
                }
                
                if (line.startsWith("Discharge:")) {
                    dischargeDate = line.replace("Discharge Date:", "").trim();
                }
                
               if (line.startsWith("Total:")) {
                    total = line.replace("Total:", "").trim();

                }

                if (patientName.toLowerCase().startsWith(initial)) {
                    model.addRow(new Object[]{
                        patientName,
                        admitDate,
                        dischargeDate,
                        roomRate,
                        doctorFee,
                        pharmacyFee,
                        discount,
                        total
                    });
                    model.addRow(new Object[]{patientName,admitDate, dischargeDate, roomRate, doctorFee,pharmacyFee,});
                    
                }
            }

            reader.close();

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this,"No matching patient found.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnClearAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearAllActionPerformed
        txtPatientInitial.setText("");
        txtFrom.setText("");
        txtTo.setText("");

    }//GEN-LAST:event_btnClearAllActionPerformed

    private void btnPatientReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPatientReportActionPerformed
        Billing report = new Billing();
        report.setVisible(true);

        this.dispose(); // closes Billing window
    }//GEN-LAST:event_btnPatientReportActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new PatientReport().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClearAll;
    private javax.swing.JButton btnPatientReport;
    private javax.swing.JButton btnSearch;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel lblAdmissionDate;
    private javax.swing.JLabel lblBillingHistory;
    private javax.swing.JLabel lblBillingTitle;
    private javax.swing.JLabel lblPatientInitial;
    private javax.swing.JTable tblBillingHistory;
    private javax.swing.JTextField txtFrom;
    private javax.swing.JTextField txtPatientInitial;
    private javax.swing.JTextField txtTo;
    // End of variables declaration//GEN-END:variables
}
