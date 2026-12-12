 
import java.awt.Color;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class Billing extends javax.swing.JFrame {
   
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Billing.class.getName());

    HashMap<String, String> patients = new HashMap<>();

    public Billing() {
        initComponents();
        startClock();
        addValidationListeners();//dds validation listeners totext fields
        loadPatientsFromFile();//calls method that ga read it patient infor sa file
        txtDiscount.setEditable(false);
        
        //JFrameMethods
        setSize(1100, 680);//width&height
        setLocationRelativeTo(null);//para mag appear yung window sa center it screen.
        setResizable(false);//naka false so that display cannot be resized.
        
    }
    
    //REGEX    
    private void validateFields() {
        String name = txtPatientName.getText();
        String diagnosis = txtDiagnosis.getText();
        String room = txtRoomRate.getText();
        String doctor = txtDoctorFee.getText();
        String pharmacy = txtPharmacyFee.getText();
        String philhealth = txtPhilHealthDeduction.getText();

            
        colorField(txtPatientName, name.isEmpty() || REGEX.validName(name));
        colorField(txtDiagnosis, diagnosis.isEmpty() || REGEX.validName(diagnosis));
        colorField(txtRoomRate, room.isEmpty() || REGEX.validNumber(room));
        colorField(txtDoctorFee, doctor.isEmpty() || REGEX.validNumber(doctor));
        colorField(txtPharmacyFee, pharmacy.isEmpty() || REGEX.validNumber(pharmacy));
        colorField(txtPhilHealthDeduction, philhealth.isEmpty() || REGEX.validPercent(philhealth));
    }

    //PART where it gives user visual feedback                        
    private void colorField(javax.swing.JTextField field, boolean valid) {
        if (valid) {
            field.setForeground(Color.BLACK);
        } else {
            field.setForeground(Color.RED);
        }
    }

    //TextListner Part
    private void addValidationListeners() {
       
        DocumentListener listener = new DocumentListener() {
           
            //when user add text, it validates the field
            
            @Override
            public void insertUpdate(DocumentEvent e) {
                validateFields();
            }
            
            //when user add text, it validates the field
            @Override
            public void removeUpdate(DocumentEvent e) {
                validateFields();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                validateFields();
            }
        };
        //This part attaches documentListner to each txtfield
        txtPatientName.getDocument().addDocumentListener(listener);
        txtDiagnosis.getDocument().addDocumentListener(listener);
        txtRoomRate.getDocument().addDocumentListener(listener);
        txtDoctorFee.getDocument().addDocumentListener(listener);
        txtPharmacyFee.getDocument().addDocumentListener(listener);
        txtPhilHealthDeduction.getDocument().addDocumentListener(listener);
    }


    private void loadPatientsFromFile() {//used only in billing class
    patients.clear();//remove du mga patient currently sa hashmap before loding the file, bcs it usually cause to add patient again

    try (BufferedReader br = new BufferedReader(new FileReader("patients.txt"))) {
       
        String line;
        String name = "";
        String diagnosis = "";
        String admitDate = "";
        String roomRate = "";
        String doctorFee = "";
        String pharmacyFee = "";
        
        
        while ((line = br.readLine()) != null) {
            
            if (line.startsWith("Patient Name:")) {
                name = line.replace("Patient Name:", "").trim();
            } else if (line.startsWith("Diagnosis:")) {
                diagnosis = line.replace("Diagnosis:", "").trim();
            } else if (line.startsWith("Admit Date:")) {
                admitDate = line.replace("Admit Date:", "").trim();
            } else if (line.startsWith("Room Rate:")) {
                roomRate = line.replace("Room Rate:", "").trim();
            } else if (line.startsWith("Doctor Fee:")) {
                doctorFee = line.replace("Doctor Fee:", "").trim();
            } else if (line.startsWith("Pharmacy Fee:")) {
                pharmacyFee = line.replace("Pharmacy Fee:", "").trim();
            } else if (line.startsWith("---")) {
            
                if (!name.isEmpty()) {
        
                    String details = diagnosis + "," + admitDate + "," + roomRate + "," + doctorFee + "," + pharmacyFee;
                    patients.put(name, details);//stores the key and value 
                }
                name = "";//resets name
            }
        }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading patients.");
        }
    }

    private void validateAmountKeyTyped(
            java.awt.event.KeyEvent evt,
            javax.swing.JTextField field) {

        char c = evt.getKeyChar();
        String text = field.getText();

        if (Character.isISOControl(c)) {
            return;
        }

        if (!Character.isDigit(c) && c != '.') {
            evt.consume();
            return;
        }

        int start = field.getSelectionStart();
        int end = field.getSelectionEnd();

        String updated = text.substring(0, start)
                + c + text.substring(end);

        if (!updated.matches("[0-9]*(\\.[0-9]{0,2})?")) {
            evt.consume();
        }
    }

    private void clearFields() {
        txtPatientName.setText("");
        txtDiagnosis.setText("");
        txtRoomRate.setText("");
        txtDoctorFee.setText("");
        txtPharmacyFee.setText("");
        txtPhilHealthDeduction.setText("");
        dcAdmitDate.setDate(null);
<<<<<<< HEAD
        
=======
>>>>>>> 66edfc948b38ca50ed7efba76c88aa5c6c8cd03a
    }

    private void startClock() {

        DateTimeFormatter formatter= DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");

        Timer timer = new Timer(1000, e -> {

            LocalDateTime now = LocalDateTime.now();
            lblDateTime.setText(now.format(formatter));

        });

        timer.setInitialDelay(0);
        timer.start();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField6 = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtPatientName = new javax.swing.JTextField();
        txtDoctorFee = new javax.swing.JTextField();
        txtRoomRate = new javax.swing.JTextField();
        txtDiagnosis = new javax.swing.JTextField();
        btnClearAll = new javax.swing.JButton();
        btnSavePatient = new javax.swing.JButton();
        txtPharmacyFee = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        dcAdmitDate = new com.toedter.calendar.JDateChooser();
        jPanel3 = new javax.swing.JPanel();
        btnComputeBill = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        txtPhilHealthDeduction = new javax.swing.JTextField();
        txtDiscount = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtTotal = new javax.swing.JTextArea();
        btnSaveReceipt = new javax.swing.JButton();
        dcDischargeDate = new com.toedter.calendar.JDateChooser();
        txtSearchPatient = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        btnPatientReport = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        lblDateTime = new javax.swing.JLabel();

        jTextField6.setBackground(new java.awt.Color(255, 255, 255));
        jTextField6.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        jTextField6.addActionListener(this::jTextField6ActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Patient Name");

        txtPatientName.setBackground(new java.awt.Color(255, 255, 255));
        txtPatientName.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtPatientName.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtPatientName.addActionListener(this::txtPatientNameActionPerformed);

        txtDoctorFee.setBackground(new java.awt.Color(255, 255, 255));
        txtDoctorFee.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtDoctorFee.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtDoctorFee.addActionListener(this::txtDoctorFeeActionPerformed);

        txtRoomRate.setBackground(new java.awt.Color(255, 255, 255));
        txtRoomRate.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtRoomRate.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtRoomRate.addActionListener(this::txtRoomRateActionPerformed);
        txtRoomRate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtRoomRateKeyTyped(evt);
            }
        });

        txtDiagnosis.setBackground(new java.awt.Color(255, 255, 255));
        txtDiagnosis.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtDiagnosis.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtDiagnosis.addActionListener(this::txtDiagnosisActionPerformed);

        btnClearAll.setBackground(new java.awt.Color(255, 255, 255));
        btnClearAll.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnClearAll.setForeground(new java.awt.Color(102, 102, 102));
        btnClearAll.setText("CLEAR ALL");
        btnClearAll.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnClearAll.setBorderPainted(false);
        btnClearAll.setFocusPainted(false);
        btnClearAll.setOpaque(true);
        btnClearAll.addActionListener(this::btnClearAllActionPerformed);

        btnSavePatient.setBackground(new java.awt.Color(0, 105, 255));
        btnSavePatient.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnSavePatient.setForeground(new java.awt.Color(255, 255, 255));
        btnSavePatient.setText("SAVE PATIENT");
        btnSavePatient.setBorder(null);
        btnSavePatient.addActionListener(this::btnSavePatientActionPerformed);

        txtPharmacyFee.setBackground(new java.awt.Color(255, 255, 255));
        txtPharmacyFee.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtPharmacyFee.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtPharmacyFee.addActionListener(this::txtPharmacyFeeActionPerformed);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Diagnosis");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Admit Date (MM/dd/yy)");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Room Rate/day");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Doctor Fee");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 102, 102));
        jLabel7.setText("Pharmacy Fee");

        dcAdmitDate.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtRoomRate, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel2))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDoctorFee, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(txtPharmacyFee, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(223, 223, 223)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtPatientName, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addComponent(txtDiagnosis, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dcAdmitDate, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnSavePatient, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(btnClearAll, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel4))
                .addGap(21, 21, 21))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtPatientName, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDiagnosis, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnClearAll, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSavePatient, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(dcAdmitDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(96, 96, 96)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRoomRate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDoctorFee, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPharmacyFee, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        btnComputeBill.setBackground(new java.awt.Color(0, 105, 255));
        btnComputeBill.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnComputeBill.setForeground(new java.awt.Color(255, 255, 255));
        btnComputeBill.setText("COMPUTE BILL");
        btnComputeBill.setBorder(null);
        btnComputeBill.addActionListener(this::btnComputeBillActionPerformed);

        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("SEARCH ADMITTED PATIENT");

        txtPhilHealthDeduction.setBackground(new java.awt.Color(255, 255, 255));
        txtPhilHealthDeduction.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtPhilHealthDeduction.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtPhilHealthDeduction.addActionListener(this::txtPhilHealthDeductionActionPerformed);
        txtPhilHealthDeduction.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPhilHealthDeductionKeyReleased(evt);
            }
        });

        txtDiscount.setBackground(new java.awt.Color(255, 255, 255));
        txtDiscount.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtDiscount.addActionListener(this::txtDiscountActionPerformed);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("DISCHARGE DATE (MM/dd/yy)");

        txtTotal.setBackground(new java.awt.Color(255, 255, 255));
        txtTotal.setColumns(20);
        txtTotal.setRows(5);
        txtTotal.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.lightGray, null));
        jScrollPane1.setViewportView(txtTotal);

        btnSaveReceipt.setBackground(new java.awt.Color(0, 105, 255));
        btnSaveReceipt.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnSaveReceipt.setForeground(new java.awt.Color(255, 255, 255));
        btnSaveReceipt.setText("SAVE RECEIPT");
        btnSaveReceipt.setBorder(null);
        btnSaveReceipt.addActionListener(this::btnSaveReceiptActionPerformed);

        dcDischargeDate.setBackground(new java.awt.Color(255, 255, 255));

        txtSearchPatient.setBackground(new java.awt.Color(255, 255, 255));
        txtSearchPatient.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtSearchPatient.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtSearchPatient.addActionListener(this::txtSearchPatientActionPerformed);
        txtSearchPatient.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchPatientKeyReleased(evt);
            }
        });

        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("PHILHEALTH (%)");

        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("AMOUNT");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(dcDischargeDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtSearchPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(95, 95, 95)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnComputeBill, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtPhilHealthDeduction))
                                .addGap(30, 30, 30)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel16)
                                    .addComponent(txtDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 115, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSaveReceipt, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel9)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtSearchPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel16)
                                    .addComponent(jLabel17)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtPhilHealthDeduction, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addGap(21, 21, 21)
                                .addComponent(dcDischargeDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnComputeBill, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(70, 70, 70))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSaveReceipt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11))))
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("PATIENT INFORMATION");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("DISCHARGE & BILLING COMPUTATION");

        btnPatientReport.setBackground(new java.awt.Color(255, 255, 255));
        btnPatientReport.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnPatientReport.setForeground(new java.awt.Color(0, 105, 255));
        btnPatientReport.setText("PATIENT REPORT");
        btnPatientReport.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, java.awt.Color.blue, java.awt.Color.blue));
        btnPatientReport.addActionListener(this::btnPatientReportActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addGap(666, 666, 666)
                            .addComponent(btnPatientReport, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE))
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(9, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnPatientReport)
                        .addGap(15, 15, 15))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(57, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(0, 51, 204));

        jLabel10.setBackground(new java.awt.Color(204, 204, 204));
        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("                                                                                                PATIENT BILL MONITORING SYSTEM ");
        jLabel10.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, null));

        lblDateTime.setBackground(new java.awt.Color(255, 255, 255));
        lblDateTime.setForeground(new java.awt.Color(255, 255, 255));
        lblDateTime.setText(" ");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(442, 442, 442)
                .addComponent(lblDateTime, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDateTime, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtDoctorFeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDoctorFeeActionPerformed

    }//GEN-LAST:event_txtDoctorFeeActionPerformed

    private void txtRoomRateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRoomRateActionPerformed
      
    }//GEN-LAST:event_txtRoomRateActionPerformed

    private void txtDiagnosisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDiagnosisActionPerformed
        
    }//GEN-LAST:event_txtDiagnosisActionPerformed

    private void jTextField6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField6ActionPerformed
        
    }//GEN-LAST:event_jTextField6ActionPerformed
    
    //SAVE PATIENT - BUTTON
    private void btnSavePatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSavePatientActionPerformed
  
        if (txtPatientName.getText().isEmpty()
                || txtDiagnosis.getText().isEmpty()
                || dcAdmitDate.getDate() == null
                || txtRoomRate.getText().isEmpty()
                || txtDoctorFee.getText().isEmpty()
                || txtPharmacyFee.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this,"Please fill out all fields.");
            return;
            
        }
        //REGEX part
         if (!REGEX.validName(txtPatientName.getText())
                || !REGEX.validName(txtDiagnosis.getText())
                || !REGEX.validNumber(txtRoomRate.getText())
                || !REGEX.validNumber(txtDoctorFee.getText())
                || !REGEX.validNumber(txtPharmacyFee.getText())) {

            JOptionPane.showMessageDialog(this, "Please correct the fields marked in red.");
            return;
        }
         
        try {
           String name = txtPatientName.getText().trim();
          
           String admitStr = "";
           
        if (dcAdmitDate.getDate() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
            admitStr = sdf.format(dcAdmitDate.getDate());
        } 
        
        //used hashmap method
        if (patients.containsKey(name)) {
                JOptionPane.showMessageDialog(this, "This patient already exists.");
                return;
            }
        //takes new patient user just entered and add hashmap
            String details = txtDiagnosis.getText() + "," + admitStr + "," + txtRoomRate.getText() + "," + txtDoctorFee.getText() + "," + txtPharmacyFee.getText();
            patients.put(name, details);
     
            FileWriter writer = new FileWriter("patients.txt", true);//without true the old data would be overwritten

            writer.write("Patient Name: " + txtPatientName.getText() + "\n");
            writer.write("Diagnosis: " + txtDiagnosis.getText() + "\n");
            writer.write("Admit Date: " + admitStr + "\n");
            writer.write("Room Rate: " + txtRoomRate.getText() + "\n");
            writer.write("Doctor Fee: " + txtDoctorFee.getText() + "\n");
            writer.write("Pharmacy Fee: " + txtPharmacyFee.getText() + "\n");
            writer.write("-----------------------------------\n");

            writer.close();
            loadPatientsFromFile();//reload the updated records into the HashMap.

            JOptionPane.showMessageDialog(this, "Patient record saved successfully.");
            clearFields();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file");

        }
    }//GEN-LAST:event_btnSavePatientActionPerformed

    private void txtPatientNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPatientNameActionPerformed
      
    }//GEN-LAST:event_txtPatientNameActionPerformed
    
    //CLEAR ALL BUTTON
    private void btnClearAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearAllActionPerformed
        txtPatientName.setText("");
        txtDiagnosis.setText("");
        dcAdmitDate.setDate(null);
        txtRoomRate.setText("");
        txtDoctorFee.setText("");
        txtPharmacyFee.setText("");
    }//GEN-LAST:event_btnClearAllActionPerformed

    private void txtPharmacyFeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPharmacyFeeActionPerformed
       
    }//GEN-LAST:event_txtPharmacyFeeActionPerformed
    
    //COMPUTE BILL - BUTTON
    private void btnComputeBillActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComputeBillActionPerformed

        if (txtRoomRate.getText().isEmpty()
                || txtDoctorFee.getText().isEmpty()
                || txtPharmacyFee.getText().isEmpty()
                || dcDischargeDate.getDate() == null
                || dcAdmitDate.getDate() == null 
                || txtPhilHealthDeduction.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, "Please enter all billing information.");
            return;
        } 
        //REGEX part
         if (!REGEX.validName(txtPatientName.getText())
                || !REGEX.validName(txtDiagnosis.getText())
                || !REGEX.validNumber(txtRoomRate.getText())
                || !REGEX.validNumber(txtDoctorFee.getText())
                || !REGEX.validNumber(txtPharmacyFee.getText())              
                || !REGEX.validPercent(txtPhilHealthDeduction.getText())) {
             
            JOptionPane.showMessageDialog(this, "Please correct the fields marked in red.");
            return;
        }
         
        try {

            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
            
            String admit = sdf.format(dcAdmitDate.getDate());
            String discharge = sdf.format(dcDischargeDate.getDate());
           
            LocalDate admitDate = LocalDate.parse(admit, formatter);
            
            LocalDate dischargeDate = LocalDate.parse(discharge, formatter);
            if (dischargeDate.isBefore(admitDate)) {
                JOptionPane.showMessageDialog(this, "Discharge date cannot be before the admit date.");
                return;
            }
            
            long daysStayed = Math.max(0, ChronoUnit.DAYS.between(admitDate, dischargeDate));
            long chargeDays = Math.max(1, daysStayed);
            
            double roomRate = Double.parseDouble(txtRoomRate.getText());
            double doctorFee = Double.parseDouble(txtDoctorFee.getText());
            double pharmacyFee = Double.parseDouble(txtPharmacyFee.getText());

            double roomTotal = roomRate * daysStayed;
            double doctorTotal = doctorFee * chargeDays;

            double total = roomTotal + doctorTotal + pharmacyFee;

            String percentText = txtPhilHealthDeduction.getText().replace("%", "");

            double percent = Double.parseDouble(percentText) / 100;

            double deduction = total * percent;

            double netAmount = total - deduction;


            txtDiscount.setText(String.format("Php%.2f", deduction));

            // Display the Bill Breakdown
            txtTotal.setText(
                    (" ")                   
                    +"\nBILL BREAKDOWN\n\n"                
                    + "Days Stayed: " + daysStayed
                            
                    + "\n\nRoom Rate (" + daysStayed + " days): Php" + String.format("%.2f", roomTotal)
                            
                    + "\nDoctor Fee (" + chargeDays + (chargeDays == 1 ? " day" : " days") + "): Php" + String.format("%.2f", doctorTotal)
                   
                    + "\nPharmacy Fee: Php" + String.format("%.2f", pharmacyFee)
                   
                    + "\n\nTotal: Php" + String.format("%.2f", total)
                    
                    + "\n\nPHILHEALTH DEDUCTION:\nPhp" + String.format("%.2f", deduction)
                            
                    + "\n\nNET AMOUNT DUE:\nPhp" + String.format("%.2f", netAmount)
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please correct the fields marked in red.");

        }
    }//GEN-LAST:event_btnComputeBillActionPerformed

    private void txtDiscountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDiscountActionPerformed
        
    }//GEN-LAST:event_txtDiscountActionPerformed

    private void btnSaveReceiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveReceiptActionPerformed
      
        if (txtTotal.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please compute the bill first.");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        //basically says if date exist it formt it and store, if not return N/A
        String admit = (dcAdmitDate.getDate() != null) ? sdf.format(dcAdmitDate.getDate()) : "N/A";
        String discharge = (dcDischargeDate.getDate() != null) ? sdf.format(dcDischargeDate.getDate()) : "N/A";

        try (FileWriter writer = new FileWriter("Receipt.txt", true)) {
            writer.write("PATIENT BILLING RECEIPT\n");
            writer.write("=================================\n");
            
            writer.write("Patient Name: " + txtPatientName.getText() + "\n");
            
            writer.write("Diagnosis: " + txtDiagnosis.getText() + "\n");
            
            writer.write("Admit Date: " + admit + "\n");
            
            writer.write("Discharge Date: " + discharge + "\n\n");
            
            writer.write("PhilHealth Deduction: " + txtPhilHealthDeduction.getText() + "\n");
            
            writer.write("Discount: " + txtDiscount.getText() + "\n\n");
            
            writer.write(txtTotal.getText() + "\n");
            writer.write("=================================\n\n");
            JOptionPane.showMessageDialog(this, "Receipt saved successfully.");
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving receipt.");
        }
    }//GEN-LAST:event_btnSaveReceiptActionPerformed

    private void txtSearchPatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchPatientActionPerformed

    }//GEN-LAST:event_txtSearchPatientActionPerformed

    private void txtSearchPatientKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchPatientKeyReleased
        String search = txtSearchPatient.getText().trim().toLowerCase();

        if (search.isEmpty()) {
            return;
        }
        //gets the keySet in hashmap
        for (String name : patients.keySet()) {
            if (name.toLowerCase().contains(search)) {
                
                String[] data = patients.get(name).split(",");//get patient record from hashmap and store it in string array of data   
               //get the value from array and display it in txtfields
                txtPatientName.setText(name);
                txtDiagnosis.setText(data.length > 0 ? data[0] : "");
                txtRoomRate.setText(data.length > 2 ? data[2] : "");
                txtDoctorFee.setText(data.length > 3 ? data[3] : "");
                txtPharmacyFee.setText(data.length > 4 ? data[4] : "");

                if (data.length > 1 && !data[1].isEmpty()) {
                    try {
                        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
                        dcAdmitDate.setDate(sdf.parse(data[1]));
                    } catch (java.text.ParseException ex) {
                        dcAdmitDate.setDate(null);
                    }
                }
                break;
            }
        }
    }//GEN-LAST:event_txtSearchPatientKeyReleased

    private void txtPhilHealthDeductionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPhilHealthDeductionActionPerformed

    }//GEN-LAST:event_txtPhilHealthDeductionActionPerformed
//EVENT HANDLER that calls updatePhilhealthDeducion evrytime key is realese while typing
    private void txtPhilHealthDeductionKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPhilHealthDeductionKeyReleased
      //^Is the trigger
      updatePhilHealthDeduction();
    }

    //is the worker
    private void updatePhilHealthDeduction() {
        String percentText = txtPhilHealthDeduction.getText().trim();


        try {
            double percent = Double.parseDouble(percentText) / 100.0;
                                                              //condition ? valueIfTrue : valueIfFalse
            double roomRate = txtRoomRate.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtRoomRate.getText().trim());
            double doctorFee = txtDoctorFee.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtDoctorFee.getText().trim());
            double pharmacyFee = txtPharmacyFee.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtPharmacyFee.getText().trim());
            
            //deafult to make sure atleast a day is charge
             long daysStayed = 1;
            if (dcAdmitDate.getDate() != null && dcDischargeDate.getDate() != null) {
                
                //format the date from jdatechhooser into string
                SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
                //defines the fromat of string date
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                
                //converts string date into localdate.prase so that chronnounit can calculate daysstayes
                LocalDate admitDate = LocalDate.parse(sdf.format(dcAdmitDate.getDate()), formatter);
                LocalDate dischargeDate = LocalDate.parse(sdf.format(dcDischargeDate.getDate()), formatter);
                
                daysStayed = ChronoUnit.DAYS.between(admitDate, dischargeDate);
            }

            double total = (roomRate * daysStayed) + (doctorFee * Math.max(1, daysStayed)) + pharmacyFee;
            double deduction = total * percent;

            txtDiscount.setText(String.format("Php%.2f", deduction));
            
        } catch (NumberFormatException ex) {
            txtDiscount.setText("");
        }

    }//GEN-LAST:event_txtPhilHealthDeductionKeyReleased

    private void btnPatientReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPatientReportActionPerformed
        PatientReport report = new PatientReport();
        report.setVisible(true);

        this.dispose(); // closes Billing window
            
    }//GEN-LAST:event_btnPatientReportActionPerformed

    private void txtRoomRateKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRoomRateKeyTyped
        char c = evt.getKeyChar();
        String text = txtRoomRate.getText();

        if (!Character.isDigit(c) && c != '.' && !Character.isISOControl(c)) {
            evt.consume();
            return;
        }

        if (c == '.' && text.contains(".")) {
            evt.consume();
            return;
        }

        if (Character.isDigit(c) && text.contains(".")) {
            int decimalPosition = text.indexOf('.');
            int selectionStart = txtRoomRate.getSelectionStart();
            int selectionEnd = txtRoomRate.getSelectionEnd();

            if (selectionStart == selectionEnd
                    && selectionStart > decimalPosition
                    && text.substring(decimalPosition + 1).length() >= 2) {
                evt.consume();
            }
        }
    }//GEN-LAST:event_txtRoomRateKeyTyped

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
        java.awt.EventQueue.invokeLater(() -> new Billing().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClearAll;
    private javax.swing.JButton btnComputeBill;
    private javax.swing.JButton btnPatientReport;
    private javax.swing.JButton btnSavePatient;
    private javax.swing.JButton btnSaveReceipt;
    private com.toedter.calendar.JDateChooser dcAdmitDate;
    private com.toedter.calendar.JDateChooser dcDischargeDate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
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
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JLabel lblDateTime;
    private javax.swing.JTextField txtDiagnosis;
    private javax.swing.JTextField txtDiscount;
    private javax.swing.JTextField txtDoctorFee;
    private javax.swing.JTextField txtPatientName;
    private javax.swing.JTextField txtPharmacyFee;
    private javax.swing.JTextField txtPhilHealthDeduction;
    private javax.swing.JTextField txtRoomRate;
    private javax.swing.JTextField txtSearchPatient;
    private javax.swing.JTextArea txtTotal;
    // End of variables declaration//GEN-END:variables
}
