
import java.io.BufferedReader;
import java.io.FileReader;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.GroupLayout;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextPane;



public class PatientReport extends javax.swing.JFrame { //INHERITANCE, NAGMANA SI PATIENT REPORT KAY JFRAME, KAYA MAY WINDOW TITLE BAR, AT CLOSE BTN NAN AGAD SYA KAHIT DI NA NATIN E CODE 
    private javax.swing.JLabel lblSelectedPatient;// OOP CONCEPT: ENCAPSULATION - naka-private para hindi basta-basta ma-access o mabago sa labas ng class na to, dito lang sa PatientReport pwede galawin
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PatientReport.class.getName());

    public PatientReport() {// OOP CONCEPT: CONSTRUCTOR - tumatakbo agad pag gumawa ng bagong PatientReport object, dito sina-set yung size, position, at yung mga listeners
        initComponents();
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setResizable(false);
    tblBillingHistory.setSelectionBackground(java.awt.Color.BLUE);
    tblBillingHistory.setSelectionForeground(java.awt.Color.WHITE);       
        tblBillingHistory.setFillsViewportHeight(true);//
        tblBillingHistory.addMouseListener(new java.awt.event.MouseAdapter() {
        	public void mouseClicked(java.awt.event.MouseEvent evt) {// OOP CONCEPT: POLYMORPHISM (OVERRIDING) - yung mouseClicked galing kay MouseAdapter, pero in-overide natin para pag ni-click, tayo yung magdi-display ng patient, hindi yung default
        		showSelectedPatient();
        	}
        });
        showAllPatients();
        txtPatientInitial.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filterByInitial(); }// OOP CONCEPT: POLYMORPHISM - pare-parehong DocumentListener pero iba-iba yung trigger: insert, remove, at change, pero lahat sila tatawag ng filterByInitial()
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filterByInitial(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filterByInitial(); }
        });
        
    }
    
    private void showSelectedPatient() {// OOP CONCEPT: ENCAPSULATION - naka-private yung method, dito lang sa class na to siya pwedeng tawagin | // OOP CONCEPT: ABSTRACTION - isang tawag lang, siya na bahala maghanap ng Diagnosis at Admission Count sa patients.txt
        int row = tblBillingHistory.getSelectedRow();
        if (row == -1) return;

        String name = tblBillingHistory.getValueAt(row, 0).toString();
        String admit = tblBillingHistory.getValueAt(row, 1).toString();

        String diagnosis = "Not Found";
        int admissionCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("patients.txt"))) {
            String line;
            boolean foundPatient = false;

            while ((line = br.readLine()) != null) {
                if (line.startsWith("Patient Name:")) {
                    String fileName = line.replace("Patient Name:", "").trim();
                    if (fileName.equals(name)) {
                        foundPatient = true;
                        admissionCount++;
                    } else {
                        foundPatient = false;
                    }
                } else if (foundPatient && line.startsWith("Diagnosis:")) {
                    diagnosis = line.replace("Diagnosis:", "").trim();
                }
            }
        } catch (Exception e) {
        }

        lblSelectedPatient.setText("<html>Patient Name: &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + name + "<br>Diagnosis:  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + diagnosis + "<br>Admitted: &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + admit + "<br>Admission Count: &nbsp;&nbsp;&nbsp;" + admissionCount + "</html>");
    }
 
    private void showAllPatients() {// OOP CONCEPT: ABSTRACTION - tinago natin yung komplikadong pagbasa ng file dito sa loob, sa labas ang alam lang, tawagin lang yung method na to at lalabas na yung patients
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblBillingHistory.getModel();
        model.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader("Receipt.txt"))) {
            String line;
            String patientName = "";
            String admit = "";
            String discharge = "";
            String roomRate = "";
            String doctorFee = "";
            String pharmacy = "";
            String discount = "";
            String netAmountDue = "";
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Patient Name:")) patientName = line.replace("Patient Name:", "").trim();
                else if (line.startsWith("Admit Date:")) admit = line.replace("Admit Date:", "").trim();
                else if (line.startsWith("Discharge Date:")) discharge = line.replace("Discharge Date:", "").trim();
                else if (line.startsWith("Room Rate")) roomRate = line.substring(line.lastIndexOf("Php") + 3).trim();
                else if (line.startsWith("Doctor Fee")) doctorFee = line.substring(line.lastIndexOf("Php") + 3).trim();
                else if (line.startsWith("Pharmacy Fee")) pharmacy = line.substring(line.lastIndexOf("Php") + 3).trim();
                else if (line.startsWith("Discount:")) discount = line.substring(line.lastIndexOf("Php") + 3).trim();
                else if (line.startsWith("NET AMOUNT DUE:")) {
                    netAmountDue = br.readLine().trim();
                    model.addRow(new Object[]{patientName, admit, discharge, roomRate, doctorFee, pharmacy, discount, netAmountDue});
                }
            }
        } catch (Exception e) {}
    }

    private void filterByInitial() {// OOP CONCEPT: ABSTRACTION - hindi na kailangan alamin ng ibang code kung paano mag-filter, tawagin lang to
        String initial = txtPatientInitial.getText().trim().toUpperCase();
        if (initial.isEmpty()) {
            showAllPatients();
            return;
        }
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblBillingHistory.getModel();
        model.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader("Receipt.txt"))) {
            String line;
            String patientName = "";
            String admit = "";
            String discharge = "";
            String roomRate = "";
            String doctorFee = "";
            String pharmacy = "";
            String discount = "";
            String netAmountDue = "";
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Patient Name:")) patientName = line.replace("Patient Name:", "").trim();
                else if (line.startsWith("Admit Date:")) admit = line.replace("Admit Date:", "").trim();
                else if (line.startsWith("Discharge Date:")) discharge = line.replace("Discharge Date:", "").trim();
                else if (line.startsWith("Room Rate")) roomRate = line.substring(line.lastIndexOf("Php") + 3).trim();
                else if (line.startsWith("Doctor Fee")) doctorFee = line.substring(line.lastIndexOf("Php") + 3).trim();
                else if (line.startsWith("Pharmacy Fee")) pharmacy = line.substring(line.lastIndexOf("Php") + 3).trim();
                else if (line.startsWith("Discount:")) discount = line.substring(line.lastIndexOf("Php") + 3).trim();
                else if (line.startsWith("NET AMOUNT DUE:")) {
                    netAmountDue = br.readLine().trim();
                    if (patientName.toUpperCase().startsWith(initial)) {
                        model.addRow(new Object[]{patientName, admit, discharge, roomRate, doctorFee, pharmacy, discount, netAmountDue});
                    }
                }
            }
        } catch (Exception e) {}
    }
    
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        txtPatientInitial = new javax.swing.JTextField();
        lblPatientInitial = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        btnClearAll = new javax.swing.JButton();
        btnPatientReport = new javax.swing.JButton();
        lblBillingHistory = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblBillingHistory = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();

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
                    .addComponent(lblPatientInitial)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtPatientInitial, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnClearAll, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(31, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPatientInitial)
                .addGap(2, 2, 2)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPatientInitial, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClearAll, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        btnPatientReport.setBackground(new java.awt.Color(255, 255, 255));
        btnPatientReport.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnPatientReport.setForeground(new java.awt.Color(0, 105, 255));
        btnPatientReport.setText("BACK TO BILLING");
        btnPatientReport.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.blue, java.awt.Color.blue));
        btnPatientReport.addActionListener(this::btnPatientReportActionPerformed);

        lblBillingHistory.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblBillingHistory.setForeground(new java.awt.Color(102, 102, 102));
        lblBillingHistory.setText("PATIENT INFORMATION & BILLING HISTORY\n");

        tblBillingHistory.setAutoCreateRowSorter(true);
        tblBillingHistory.setBackground(new java.awt.Color(255, 255, 255));
        tblBillingHistory.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));
        tblBillingHistory.setFont(new Font("Dialog", Font.BOLD, 12)); // NOI18N
        tblBillingHistory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Patient Name", "Admit", "Discharge", "Room Rate/Day", "Doctor Fee", "Pharmacy ", "Discount", "Total Amount Due"
            }
        ));
        tblBillingHistory.setToolTipText("");
        tblBillingHistory.setGridColor(new java.awt.Color(255, 255, 255));
        tblBillingHistory.setRowHeight(30);
        tblBillingHistory.setSelectionBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setViewportView(tblBillingHistory);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("PATIENT REPORT");
        
        lblSelectedPatient = new JLabel("Select a patient from the table to see details");// OOP CONCEPT: OBJECT - gumagawa tayo ng bagong JLabel object para sa selected patient display
        lblSelectedPatient.setForeground(Color.GRAY);
        lblSelectedPatient.setFont(new Font("Dialog", Font.BOLD, 12));
        
        JTextPane textPane = new JTextPane();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1Layout.setHorizontalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGap(62)
        			.addComponent(jScrollPane2, GroupLayout.PREFERRED_SIZE, 749, GroupLayout.PREFERRED_SIZE)
        			.addContainerGap(227, Short.MAX_VALUE))
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGap(66)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        				.addGroup(Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
        					.addComponent(lblSelectedPatient)
        					.addPreferredGap(ComponentPlacement.UNRELATED)
        					.addComponent(textPane, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        					.addGap(754))
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addComponent(jLabel1)
        					.addPreferredGap(ComponentPlacement.RELATED, 627, Short.MAX_VALUE)
        					.addComponent(btnPatientReport, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE)
        					.addGap(122))
        				.addComponent(jPanel2, GroupLayout.PREFERRED_SIZE, 550, GroupLayout.PREFERRED_SIZE)
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addComponent(lblBillingHistory)
        					.addContainerGap(612, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGap(31)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(jLabel1)
        				.addComponent(btnPatientReport))
        			.addPreferredGap(ComponentPlacement.RELATED)
        			.addComponent(jPanel2, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
        			.addPreferredGap(ComponentPlacement.RELATED)
        			.addComponent(lblBillingHistory)
        			.addPreferredGap(ComponentPlacement.RELATED)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        				.addComponent(textPane, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        				.addComponent(lblSelectedPatient))
        			.addGap(53)
        			.addComponent(jScrollPane2, GroupLayout.PREFERRED_SIZE, 252, GroupLayout.PREFERRED_SIZE)
        			.addContainerGap(99, Short.MAX_VALUE))
        );
        jPanel1.setLayout(jPanel1Layout);

        jPanel3.setBackground(new java.awt.Color(0, 102, 255));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 38, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        layout.setHorizontalGroup(
        	layout.createParallelGroup(Alignment.LEADING)
        		.addComponent(jPanel3, GroupLayout.DEFAULT_SIZE, 1050, Short.MAX_VALUE)
        		.addGroup(layout.createSequentialGroup()
        			.addGap(6)
        			.addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, 1038, GroupLayout.PREFERRED_SIZE)
        			.addGap(6))
        );
        layout.setVerticalGroup(
        	layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(layout.createSequentialGroup()
        			.addComponent(jPanel3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        			.addPreferredGap(ComponentPlacement.RELATED)
        			.addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, 604, Short.MAX_VALUE)
        			.addContainerGap())
        );
        getContentPane().setLayout(layout);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPatientReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPatientReportActionPerformed
        Billing report = new Billing();
        report.setVisible(true);

        this.dispose(); // closes Billing window
    }//GEN-LAST:event_btnPatientReportActionPerformed

    private void btnClearAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearAllActionPerformed
        txtPatientInitial.setText("");
        showAllPatients();
    }//GEN-LAST:event_btnClearAllActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        if (txtPatientInitial.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill out all fields.");
            return;
        }

        String initial = txtPatientInitial.getText().trim().toUpperCase();
   
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblBillingHistory.getModel();
        model.setRowCount(0);

        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader("Receipt.txt"))){

            //used as containers or storage
            String line;
            String patientName = "";
            String roomRate = "";
            String admit = "";
            String discharge = "";
            String doctorFee = "";
            String pharmacy = "";
            String discount = "";
            String netAmountDue = "";

            while ((line = br.readLine()) != null) {

                if (line.startsWith("Patient Name:")) {
                    patientName = line.replace("Patient Name:", "").trim();

                } else if (line.startsWith("Admit Date:")) {
                    admit = line.replace("Admit Date:", "").trim();

                } else if (line.startsWith("Discharge Date:")) {
                    discharge = line.replace("Discharge Date:", "").trim();

                } else if (line.startsWith("Room Rate")) {
                    roomRate = line.substring(line.lastIndexOf("Php") + 3).trim();

                } else if (line.startsWith("Doctor Fee")) {
                    doctorFee = line.substring(line.lastIndexOf("Php") + 3).trim();

                } else if (line.startsWith("Pharmacy Fee")) {
                    pharmacy = line.substring(line.lastIndexOf("Php") + 3).trim();

                } else if (line.startsWith("Discount:")) {
                    discount = line.substring(line.lastIndexOf("Php") + 3).trim();

                } else if (line.startsWith("NET AMOUNT DUE:")) {
                    netAmountDue = br.readLine().trim();

                    if (patientName.toUpperCase().startsWith(initial.toUpperCase())) {

                        found = true;
                        model.addRow(new Object[]{patientName, admit, discharge, roomRate, doctorFee, pharmacy, discount, netAmountDue});

                    }
                }
            }

            br.close();
            if (!found) {
                JOptionPane.showMessageDialog(this, "No matching patient record found.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error reading receipt file!");
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void txtPatientInitialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPatientInitialActionPerformed

    }//GEN-LAST:event_txtPatientInitialActionPerformed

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
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBillingHistory;
    private javax.swing.JLabel lblPatientInitial;
    private javax.swing.JTable tblBillingHistory;
    private javax.swing.JTextField txtPatientInitial;
    private javax.swing.JList<String> lstPatients;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.DefaultListModel<String> patientListModel;
}
