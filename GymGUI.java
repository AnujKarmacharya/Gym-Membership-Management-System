/**
 * Professional Graphical User Interface for the Gym Management System.
 * Features an unrestricted, hyper-detailed  Data Dashboard for file reading,
 * complete with live search filtering, KPI analytics, and full data column exposure.
 *
 * @author Anuj Karmacharya
 * @version 26.0.1
 */

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.*;

public class GymGUI {
    
    private JFrame frame;
    private JPanel panel1, sub_panel1, sub_panel2, sub_panel3;
    private JLabel membershipTitleLabel1, idLabel1, nameLabel1, LocationLabel1, PhoneLabel1, EmailLabel1, genderLabel1, DOBLabel1, MembershipStartDateLabel1, ReferralSourceLabel, RemovalReasonLabel, id_label, planLabel, priceLabel, changeplanidLabel, changeplanLabel, planpriceLabel;
    private JTextField idField1, nameField1, locationField1, phoneField1, emailField1, referralSourceField, id_field, planField, priceField, removalreasonField, changeplanidField, planpriceField;
    private JComboBox<String> dobYearBox, dobMonthBox, dobDayBox, msdYearBox, msdMonthBox, msdDayBox, planComboBox;
    private JButton RMadd, markAttendanceButton1, activateButton, revertButton, deactivateButton, changePlanButton, clearButton, displayButton;
    private JRadioButton maleRadio, femaleRadio;
    private ButtonGroup genderGroup;
    
    private JPanel panel2, sub_panel4, sub_panel5, sub_panel6;
    private JLabel membershipTitleLabel2, idLabel2, nameLabel2, LocationLabel2, PhoneLabel2, EmailLabel2, genderLabel2, DOBLabel2, MembershipStartDateLabel2, TrainerName, RemovalReasonLabel2, id_label2, premiumchargeLabel, paymentidLabel, paymentamountLabel, remainingamountLabel;
    private JTextField idField2, nameField2, locationField2, phoneField2, emailField2, trainernameField, id_field2, premiumchargeField, removalreasonField2, paymentidField, paymentamountField, remainingamountField;
    private JComboBox<String> dobYearBox2, dobMonthBox2, dobDayBox2, msdYearBox2, msdMonthBox2, msdDayBox2;
    private JButton PMadd, markAttendanceButton2, activateButton2, revertButton2, deactivateButton2, changePlanButton2, calcdiscount, paydueammountButton, clearButton2, displayButton2;
    private JRadioButton maleRadio2, femaleRadio2;
    private ButtonGroup genderGroup2;
    
    private JPanel panel3;
    private JButton savetofileButton, readfromfileButtom;
    
    private final ArrayList<GymMember> membersList = new ArrayList<>();
    
    public void Gui() {
        String[] years = new String[100];
        for (int i = 0; i < 100; i++) years[i] = Integer.toString(2026 - i);

        String[] months = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };

        String[] days = new String[31];
        for (int i = 0; i < 31; i++) days[i] = Integer.toString(i + 1);

        Font mainFont = new Font("SansSerif", Font.BOLD, 25);
        Font subFont = new Font("SansSerif", Font.BOLD, 20);
        
        frame = new JFrame("GYM Management System");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // --- BORDERS ---
        TitledBorder mainRMborder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 3), "Regular Member", TitledBorder.CENTER, TitledBorder.TOP, mainFont, Color.DARK_GRAY);
        TitledBorder RMborder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 3), "New Regular Member", TitledBorder.CENTER, TitledBorder.TOP, subFont, Color.DARK_GRAY);
        TitledBorder RMplanChangeborder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 3), "Change Plan", TitledBorder.CENTER, TitledBorder.TOP, subFont, Color.DARK_GRAY);
        TitledBorder RMactivityborder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 3), "Member Activity", TitledBorder.CENTER, TitledBorder.TOP, subFont, Color.DARK_GRAY);
        
        // ==========================================
        // TOP HALF: REGULAR MEMBERSHIP PANEL
        // ==========================================
        panel1 = new JPanel(null);
        panel1.setBounds(2, 2, 1535, 447);
        panel1.setBackground(new Color(173, 216, 230));
        panel1.setBorder(mainRMborder);
        
        sub_panel1 = new JPanel(null);
        sub_panel1.setBounds(50, 30, 800, 400);
        sub_panel1.setBorder(RMborder);
        panel1.add(sub_panel1);
        
        idLabel1 = new JLabel("ID:"); idLabel1.setBounds(30, 40, 100, 30); sub_panel1.add(idLabel1);
        idField1 = new JTextField(); idField1.setBounds(160, 40, 180, 30); sub_panel1.add(idField1);

        nameLabel1 = new JLabel("Name:"); nameLabel1.setBounds(30, 90, 100, 30); sub_panel1.add(nameLabel1);
        nameField1 = new JTextField(); nameField1.setBounds(160, 90, 180, 30); sub_panel1.add(nameField1);

        LocationLabel1 = new JLabel("Location:"); LocationLabel1.setBounds(30, 140, 100, 30); sub_panel1.add(LocationLabel1);
        locationField1 = new JTextField(); locationField1.setBounds(160, 140, 180, 30); sub_panel1.add(locationField1);

        PhoneLabel1 = new JLabel("Phone:"); PhoneLabel1.setBounds(30, 190, 100, 30); sub_panel1.add(PhoneLabel1);
        phoneField1 = new JTextField(); phoneField1.setBounds(160, 190, 180, 30); sub_panel1.add(phoneField1);

        EmailLabel1 = new JLabel("Email:"); EmailLabel1.setBounds(30, 240, 100, 30); sub_panel1.add(EmailLabel1);
        emailField1 = new JTextField(); emailField1.setBounds(160, 240, 180, 30); sub_panel1.add(emailField1);
        
        genderLabel1 = new JLabel("Gender:"); genderLabel1.setBounds(400, 40, 100, 30); sub_panel1.add(genderLabel1);
        maleRadio = new JRadioButton("Male"); maleRadio.setBounds(490, 40, 60, 30); maleRadio.setOpaque(false); maleRadio.setSelected(true);
        femaleRadio = new JRadioButton("Female"); femaleRadio.setBounds(560, 40, 80, 30); femaleRadio.setOpaque(false);
        genderGroup = new ButtonGroup(); genderGroup.add(maleRadio); genderGroup.add(femaleRadio);
        sub_panel1.add(maleRadio); sub_panel1.add(femaleRadio);
        
        DOBLabel1 = new JLabel("DOB:"); DOBLabel1.setBounds(400, 90, 130, 30); sub_panel1.add(DOBLabel1);
        dobYearBox = new JComboBox<>(years); dobYearBox.setBounds(490, 86, 70, 30); sub_panel1.add(dobYearBox);
        dobMonthBox = new JComboBox<>(months); dobMonthBox.setBounds(565, 86, 90, 30); sub_panel1.add(dobMonthBox);
        dobDayBox = new JComboBox<>(days); dobDayBox.setBounds(660, 86, 60, 30); sub_panel1.add(dobDayBox);

        MembershipStartDateLabel1 = new JLabel("Membership Start Date:"); MembershipStartDateLabel1.setBounds(400, 140, 180, 30); sub_panel1.add(MembershipStartDateLabel1);
        msdYearBox = new JComboBox<>(years); msdYearBox.setBounds(545, 143, 70, 30); sub_panel1.add(msdYearBox);
        msdMonthBox = new JComboBox<>(months); msdMonthBox.setBounds(625, 143, 90, 30); sub_panel1.add(msdMonthBox);
        msdDayBox = new JComboBox<>(days); msdDayBox.setBounds(720, 143, 60, 30); sub_panel1.add(msdDayBox);

        ReferralSourceLabel = new JLabel("Referral Source:"); ReferralSourceLabel.setBounds(400, 190, 130, 30); sub_panel1.add(ReferralSourceLabel);
        referralSourceField = new JTextField(); referralSourceField.setBounds(510, 190, 180, 30); sub_panel1.add(referralSourceField);
        
        planLabel = new JLabel("Plan:"); planLabel.setBounds(400, 240, 80, 25); sub_panel1.add(planLabel);
        planField = new JTextField("Basic"); planField.setEditable(false); planField.setBounds(450, 240, 100, 25); sub_panel1.add(planField);
        
        priceLabel = new JLabel("Price:"); priceLabel.setBounds(580, 240, 80, 25); sub_panel1.add(priceLabel);
        priceField = new JTextField("6500"); priceField.setEditable(false); priceField.setBounds(630, 240, 100, 25); sub_panel1.add(priceField);

        RMadd = new JButton("Add Regular Member"); RMadd.setBounds(320, 320, 220, 40); sub_panel1.add(RMadd);
        
        sub_panel2 = new JPanel(null);
        sub_panel2.setBounds(880, 30, 350, 400);
        sub_panel2.setBorder(RMactivityborder);
        panel1.add(sub_panel2);
        
        id_label = new JLabel("ID:"); id_label.setBounds(50, 40, 100, 25); sub_panel2.add(id_label);
        id_field = new JTextField(); id_field.setBounds(80, 40, 150, 25); sub_panel2.add(id_field);
        
        markAttendanceButton1 = new JButton("Mark Attendance"); markAttendanceButton1.setBounds(50, 90, 180, 25); sub_panel2.add(markAttendanceButton1);
        activateButton = new JButton("Activate Member"); activateButton.setBounds(50, 140, 180, 25); sub_panel2.add(activateButton);
        deactivateButton = new JButton("Deactivate Member"); deactivateButton.setBounds(50, 190, 180, 25); sub_panel2.add(deactivateButton);
        revertButton = new JButton("Revert Member"); revertButton.setBounds(50, 240, 180, 25); sub_panel2.add(revertButton);
        
        RemovalReasonLabel = new JLabel("Removal Reason:"); RemovalReasonLabel.setBounds(50, 290, 100, 25); sub_panel2.add(RemovalReasonLabel);
        removalreasonField = new JTextField(); removalreasonField.setBounds(160, 290, 150, 25); sub_panel2.add(removalreasonField);
        
        sub_panel3 = new JPanel(null);
        sub_panel3.setBounds(1250, 30, 270, 200);
        sub_panel3.setBorder(RMplanChangeborder);
        panel1.add(sub_panel3);
        
        changeplanidLabel = new JLabel("ID:"); changeplanidLabel.setBounds(10, 30, 100, 25); sub_panel3.add(changeplanidLabel);
        changeplanidField = new JTextField(); changeplanidField.setBounds(120, 30, 100, 25); sub_panel3.add(changeplanidField);
        changeplanLabel = new JLabel("Select Plan:"); changeplanLabel.setBounds(10, 65, 100, 25); sub_panel3.add(changeplanLabel);

        planComboBox = new JComboBox<>(new String[]{"Basic", "Standard", "Deluxe"});
        planComboBox.setBounds(120, 65, 100, 25);
        sub_panel3.add(planComboBox);

        planpriceLabel = new JLabel("Price:"); planpriceLabel.setBounds(10, 100, 100, 25); sub_panel3.add(planpriceLabel);
        planpriceField = new JTextField("6500"); planpriceField.setBounds(120, 100, 100, 25); planpriceField.setEditable(false); sub_panel3.add(planpriceField);

        changePlanButton = new JButton("Change Plan"); changePlanButton.setBounds(50, 135, 130, 30); sub_panel3.add(changePlanButton);

        planComboBox.addActionListener(e -> {
            switch ((String) planComboBox.getSelectedItem()) {
                case "Basic" -> planpriceField.setText("6500");
                case "Standard" -> planpriceField.setText("12500");
                case "Deluxe" -> planpriceField.setText("18500");
            }
        });
        
        displayButton = new JButton("Display"); displayButton.setBounds(1270, 240, 100, 30); panel1.add(displayButton);
        clearButton = new JButton("Clear"); clearButton.setBounds(1405, 240, 100, 30); panel1.add(clearButton);
        
        membershipTitleLabel1 = new JLabel("Regular"); membershipTitleLabel1.setFont(new Font("Arial", Font.BOLD, 40)); membershipTitleLabel1.setBounds(1320, 280, 200, 50); panel1.add(membershipTitleLabel1);
        JLabel rmSubLabel = new JLabel("Membership"); rmSubLabel.setFont(new Font("Arial", Font.BOLD, 40)); rmSubLabel.setBounds(1270, 340, 300, 50); panel1.add(rmSubLabel);
        
        // ==========================================
        // BOTTOM HALF: PREMIUM MEMBERSHIP PANEL
        // ==========================================
        TitledBorder mainPMborder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 3), "Premium Member", TitledBorder.CENTER, TitledBorder.TOP, mainFont, Color.DARK_GRAY);
        TitledBorder PMborder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 3), "New Premium Member", TitledBorder.CENTER, TitledBorder.TOP, subFont, Color.DARK_GRAY);
        TitledBorder PMpaymentborder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 3), "Payment", TitledBorder.CENTER, TitledBorder.TOP, subFont, Color.DARK_GRAY);
        TitledBorder PMactivityborder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 3), "Member Activity", TitledBorder.CENTER, TitledBorder.TOP, subFont, Color.DARK_GRAY);
        
        panel2 = new JPanel(null);
        panel2.setBounds(2, 455, 1535, 447);
        panel2.setBackground(new Color(255, 255, 153));
        panel2.setBorder(mainPMborder);
        
        sub_panel4 = new JPanel(null);
        sub_panel4.setBounds(50, 30, 800, 400);
        sub_panel4.setBorder(PMborder);
        panel2.add(sub_panel4);
        
        idLabel2 = new JLabel("ID:"); idLabel2.setBounds(30, 40, 100, 30); sub_panel4.add(idLabel2);
        idField2 = new JTextField(); idField2.setBounds(160, 40, 180, 30); sub_panel4.add(idField2);

        nameLabel2 = new JLabel("Name:"); nameLabel2.setBounds(30, 90, 100, 30); sub_panel4.add(nameLabel2);
        nameField2 = new JTextField(); nameField2.setBounds(160, 90, 180, 30); sub_panel4.add(nameField2);

        LocationLabel2 = new JLabel("Location:"); LocationLabel2.setBounds(30, 140, 100, 30); sub_panel4.add(LocationLabel2);
        locationField2 = new JTextField(); locationField2.setBounds(160, 140, 180, 30); sub_panel4.add(locationField2);

        PhoneLabel2 = new JLabel("Phone:"); PhoneLabel2.setBounds(30, 190, 100, 30); sub_panel4.add(PhoneLabel2);
        phoneField2 = new JTextField(); phoneField2.setBounds(160, 190, 180, 30); sub_panel4.add(phoneField2);

        EmailLabel2 = new JLabel("Email:"); EmailLabel2.setBounds(30, 240, 100, 30); sub_panel4.add(EmailLabel2);
        emailField2 = new JTextField(); emailField2.setBounds(160, 240, 180, 30); sub_panel4.add(emailField2);
        
        genderLabel2 = new JLabel("Gender:"); genderLabel2.setBounds(400, 40, 100, 30); sub_panel4.add(genderLabel2);
        maleRadio2 = new JRadioButton("Male"); maleRadio2.setBounds(490, 40, 60, 30); maleRadio2.setOpaque(false); maleRadio2.setSelected(true);
        femaleRadio2 = new JRadioButton("Female"); femaleRadio2.setBounds(560, 40, 80, 30); femaleRadio2.setOpaque(false);
        genderGroup2 = new ButtonGroup(); genderGroup2.add(maleRadio2); genderGroup2.add(femaleRadio2);
        sub_panel4.add(maleRadio2); sub_panel4.add(femaleRadio2);
        
        DOBLabel2 = new JLabel("DOB:"); DOBLabel2.setBounds(400, 90, 130, 30); sub_panel4.add(DOBLabel2);
        dobYearBox2 = new JComboBox<>(years); dobYearBox2.setBounds(490, 86, 70, 30); sub_panel4.add(dobYearBox2);
        dobMonthBox2 = new JComboBox<>(months); dobMonthBox2.setBounds(565, 86, 90, 30); sub_panel4.add(dobMonthBox2);
        dobDayBox2 = new JComboBox<>(days); dobDayBox2.setBounds(660, 86, 60, 30); sub_panel4.add(dobDayBox2);

        MembershipStartDateLabel2 = new JLabel("Membership Start Date:"); MembershipStartDateLabel2.setBounds(400, 140, 180, 30); sub_panel4.add(MembershipStartDateLabel2);
        msdYearBox2 = new JComboBox<>(years); msdYearBox2.setBounds(545, 143, 70, 30); sub_panel4.add(msdYearBox2);
        msdMonthBox2 = new JComboBox<>(months); msdMonthBox2.setBounds(625, 143, 70, 30); sub_panel4.add(msdMonthBox2);
        msdDayBox2 = new JComboBox<>(days); msdDayBox2.setBounds(700, 143, 60, 30); sub_panel4.add(msdDayBox2);

        TrainerName = new JLabel("Trainer's Name:"); TrainerName.setBounds(400, 190, 130, 30); sub_panel4.add(TrainerName);
        trainernameField = new JTextField(); trainernameField.setBounds(500, 190, 180, 30); sub_panel4.add(trainernameField);
        
        premiumchargeLabel = new JLabel("Premium Plan Charge:"); premiumchargeLabel.setBounds(400, 240, 150, 25); sub_panel4.add(premiumchargeLabel);
        premiumchargeField = new JTextField("50000"); premiumchargeField.setEditable(false); premiumchargeField.setBounds(540, 240, 100, 25); sub_panel4.add(premiumchargeField);

        PMadd = new JButton("Add Premium Member"); PMadd.setBounds(320, 320, 220, 40); sub_panel4.add(PMadd);
        
        sub_panel5 = new JPanel(null);
        sub_panel5.setBounds(880, 30, 350, 400);
        sub_panel5.setBorder(PMactivityborder);
        panel2.add(sub_panel5);
        
        id_label2 = new JLabel("ID:"); id_label2.setBounds(50, 40, 100, 25); sub_panel5.add(id_label2);
        id_field2 = new JTextField(); id_field2.setBounds(100, 40, 150, 25); sub_panel5.add(id_field2);
        
        markAttendanceButton2 = new JButton("Mark Attendance"); markAttendanceButton2.setBounds(50, 90, 180, 25); sub_panel5.add(markAttendanceButton2);
        activateButton2 = new JButton("Activate Member"); activateButton2.setBounds(50, 140, 180, 25); sub_panel5.add(activateButton2);
        deactivateButton2 = new JButton("Deactivate Member"); deactivateButton2.setBounds(50, 190, 180, 25); sub_panel5.add(deactivateButton2);
        calcdiscount = new JButton("Calculate Discount"); calcdiscount.setBounds(50, 240, 180, 25); sub_panel5.add(calcdiscount);
        revertButton2 = new JButton("Revert Member"); revertButton2.setBounds(50, 290, 180, 25); sub_panel5.add(revertButton2);
        
        RemovalReasonLabel2 = new JLabel("Removal Reason:"); RemovalReasonLabel2.setBounds(50, 340, 100, 25); sub_panel5.add(RemovalReasonLabel2);
        removalreasonField2 = new JTextField(); removalreasonField2.setBounds(160, 340, 150, 25); sub_panel5.add(removalreasonField2);
        
        sub_panel6 = new JPanel(null);
        sub_panel6.setBounds(1250, 30, 270, 200);
        sub_panel6.setBorder(PMpaymentborder);
        panel2.add(sub_panel6);
        
        paymentidLabel = new JLabel("ID:"); paymentidLabel.setBounds(10, 30, 100, 25); sub_panel6.add(paymentidLabel);
        paymentidField = new JTextField(); paymentidField.setBounds(120, 30, 100, 25); sub_panel6.add(paymentidField);
        paymentamountLabel = new JLabel("Pay Due Amount:"); paymentamountLabel.setBounds(10, 70, 100, 25); sub_panel6.add(paymentamountLabel);
        paymentamountField = new JTextField(); paymentamountField.setBounds(120, 70, 100, 25); sub_panel6.add(paymentamountField);
        
        remainingamountLabel = new JLabel("Remaining Amount"); remainingamountLabel.setBounds(10, 110, 140, 25); sub_panel6.add(remainingamountLabel);
        remainingamountField = new JTextField("50000"); remainingamountField.setBounds(150, 110, 100, 25); remainingamountField.setEditable(false); sub_panel6.add(remainingamountField);
        paydueammountButton = new JButton("Pay Due Amount"); paydueammountButton.setBounds(70, 150, 150, 25); sub_panel6.add(paydueammountButton);
        
        paymentidField.addActionListener(e -> {
            PremiumMember pm = findPremiumMemberById(paymentidField.getText().trim());
            if (pm != null) {
                remainingamountField.setText(String.valueOf(pm.getPremiumCharge() - pm.getPaidAmount()));
            }
        });

        displayButton2 = new JButton("Display"); displayButton2.setBounds(1270, 240, 100, 30); panel2.add(displayButton2);
        clearButton2 = new JButton("Clear"); clearButton2.setBounds(1405, 240, 100, 30); panel2.add(clearButton2);
        
        membershipTitleLabel2 = new JLabel("Premium"); membershipTitleLabel2.setFont(new Font("Arial", Font.BOLD, 40)); membershipTitleLabel2.setBounds(1300, 280, 200, 50); panel2.add(membershipTitleLabel2);
        JLabel pmSubLabel = new JLabel("Membership"); pmSubLabel.setFont(new Font("Arial", Font.BOLD, 40)); pmSubLabel.setBounds(1270, 340, 300, 50); panel2.add(pmSubLabel);
        
        panel3 = new JPanel(null);
        panel3.setBounds(2, 902, 1535, 80);
        savetofileButton = new JButton("Save To File"); savetofileButton.setBounds(700, 2, 150, 25); panel3.add(savetofileButton);
        readfromfileButtom = new JButton("Read From File"); readfromfileButtom.setBounds(900, 2, 150, 25); panel3.add(readfromfileButtom);
        
        frame.add(panel1);
        frame.add(panel2);
        frame.add(panel3);
        
        RMadd.addActionListener(e -> {
            if (!validateRequiredFields(idField1, nameField1, locationField1, phoneField1, emailField1)) return;
            try {
                int id = Integer.parseInt(idField1.getText().trim());
                if (isIdTaken(id)) return;
                
                String gender = maleRadio.isSelected() ? "Male" : "Female";
                String dob = dobYearBox.getSelectedItem() + "/" + dobMonthBox.getSelectedItem() + "/" + dobDayBox.getSelectedItem();
                String startDate = msdYearBox.getSelectedItem() + "/" + msdMonthBox.getSelectedItem() + "/" + msdDayBox.getSelectedItem();
                
                membersList.add(new RegularMember(id, nameField1.getText().trim(), locationField1.getText().trim(), phoneField1.getText().trim(), emailField1.getText().trim(), gender, dob, startDate, referralSourceField.getText().trim()));
                JOptionPane.showMessageDialog(frame, "Regular Member successfully registered!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearRegularFields();
            } catch (NumberFormatException ex) {
                showError("Invalid ID format! Please enter a numeric value.");
            }
        });
    
        displayButton.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            membersList.stream().filter(m -> m instanceof RegularMember).forEach(m -> {
                RegularMember rm = (RegularMember) m;
                sb.append(String.format("ID: %d | Name: %s | Phone: %s | Plan: %s (NPR %.2f) | Attendance: %s\n", rm.getId(), rm.getName(), rm.getPhone(), rm.getPlan(), rm.getPrice(), rm.isActiveStatus() ? "Active" : "Inactive"));
            });
            if (sb.length() == 0) sb.append("No Regular Members found in system.");
            showScrollableDialog("Regular Members Directory", sb.toString());
        });
    
        clearButton.addActionListener(e -> clearRegularFields());
        
        markAttendanceButton1.addActionListener(e -> { 
            RegularMember rm = findRegularMemberById(id_field.getText().trim());
            if (rm != null) {
                if (rm.isActiveStatus()) {
                    rm.markAttendance();
                    if (rm.getAttendance() == rm.getAttendanceLimit()) {
                        JOptionPane.showMessageDialog(frame, "Congratulations! Member " + rm.getName() + " is now eligible for a plan upgrade!", "Upgrade Unlocked", JOptionPane.INFORMATION_MESSAGE);
                    }
                    JOptionPane.showMessageDialog(frame, "Attendance marked. Total attendance: " + rm.getAttendance(), "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    showError("Cannot mark attendance. Membership ID " + rm.getId() + " is currently inactive!");
                }
            }
        });
        
        activateButton.addActionListener(e -> {
            RegularMember rm = findRegularMemberById(id_field.getText().trim());
            if (rm != null) JOptionPane.showMessageDialog(frame, rm.activateMembership(), "Status Update", JOptionPane.INFORMATION_MESSAGE);
        });
        
        deactivateButton.addActionListener(e -> {
            RegularMember rm = findRegularMemberById(id_field.getText().trim());
            if (rm != null) JOptionPane.showMessageDialog(frame, rm.deactivateMembership(), "Status Update", JOptionPane.INFORMATION_MESSAGE);
        });
        
        revertButton.addActionListener(e -> {
            RegularMember rm = findRegularMemberById(id_field.getText().trim());
            if (rm != null) {
                String reason = removalreasonField.getText().trim();
                if (reason.isEmpty()) { showError("Please provide a removal reason before reverting membership."); return; }
                rm.revertRegularMember(reason);
                JOptionPane.showMessageDialog(frame, "Member ID " + rm.getId() + " has been reset to defaults.", "Reverted", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        changePlanButton.addActionListener(e -> {
            RegularMember rm = findRegularMemberById(changeplanidField.getText().trim());
            if (rm != null) {
                String result = rm.upgradePlan((String) planComboBox.getSelectedItem());
                JOptionPane.showMessageDialog(frame, result, "Plan Upgrade", result.startsWith("Success") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
            }
        });
        
        PMadd.addActionListener(e -> {
            if (!validateRequiredFields(idField2, nameField2, locationField2, phoneField2, emailField2) || trainernameField.getText().trim().isEmpty()) {
                showError("Please fill out all mandatory fields including Personal Trainer!");
                return;
            }
            try {
                int id = Integer.parseInt(idField2.getText().trim());
                if (isIdTaken(id)) return;
                
                String gender = maleRadio2.isSelected() ? "Male" : "Female";
                String dob = dobYearBox2.getSelectedItem() + "/" + dobMonthBox2.getSelectedItem() + "/" + dobDayBox2.getSelectedItem();
                String startDate = msdYearBox2.getSelectedItem() + "/" + msdMonthBox2.getSelectedItem() + "/" + msdDayBox2.getSelectedItem();
                
                membersList.add(new PremiumMember(id, nameField2.getText().trim(), locationField2.getText().trim(), phoneField2.getText().trim(), emailField2.getText().trim(), gender, dob, startDate, trainernameField.getText().trim()));
                JOptionPane.showMessageDialog(frame, "Premium VIP Member registered successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearPremiumFields();
            } catch (NumberFormatException ex) {
                showError("Invalid ID format! Please enter a numeric value.");
            }
        });
        
        markAttendanceButton2.addActionListener(e -> { 
            PremiumMember pm = findPremiumMemberById(id_field2.getText().trim());
            if (pm != null) {
                if (pm.isActiveStatus()) {
                    pm.markAttendance();
                    JOptionPane.showMessageDialog(frame, "VIP Attendance marked. Total points: " + pm.getLoyaltyPoints(), "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    showError("Cannot mark attendance. Membership ID " + pm.getId() + " is currently inactive!");
                }
            }
        });
        
        activateButton2.addActionListener(e -> {
            PremiumMember pm = findPremiumMemberById(id_field2.getText().trim());
            if (pm != null) JOptionPane.showMessageDialog(frame, pm.activateMembership(), "Status Update", JOptionPane.INFORMATION_MESSAGE);
        });
        
        deactivateButton2.addActionListener(e -> {
            PremiumMember pm = findPremiumMemberById(id_field2.getText().trim());
            if (pm != null) JOptionPane.showMessageDialog(frame, pm.deactivateMembership(), "Status Update", JOptionPane.INFORMATION_MESSAGE);
        });
        
        revertButton2.addActionListener(e -> {
            PremiumMember pm = findPremiumMemberById(id_field2.getText().trim());
            if (pm != null) {
                if (removalreasonField2.getText().trim().isEmpty()) { showError("Please specify a reason for reverting this account."); return; }
                pm.revertPremiumMember();
                JOptionPane.showMessageDialog(frame, "Premium Account ID " + pm.getId() + " reset successfully.", "Reverted", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        displayButton2.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            membersList.stream().filter(m -> m instanceof PremiumMember).forEach(m -> {
                PremiumMember pm = (PremiumMember) m;
                sb.append(String.format("ID: %d | Name: %s | Trainer: %s | Paid: NPR %.2f/%.2f | Attendance: %s\n", pm.getId(), pm.getName(), pm.getPersonalTrainer(), pm.getPaidAmount(), pm.getPremiumCharge(), pm.isActiveStatus() ? "Active" : "Inactive"));
            });
            if (sb.length() == 0) sb.append("No Premium Members found in system.");
            showScrollableDialog("Premium VIP Directory", sb.toString());
        });
        
        paydueammountButton.addActionListener(e -> {
            PremiumMember pm = findPremiumMemberById(paymentidField.getText().trim());
            if (pm != null) {
                try {
                    double amount = Double.parseDouble(paymentamountField.getText().trim());
                    String result = pm.payDueAmount(amount);
                    remainingamountField.setText(String.valueOf(pm.getPremiumCharge() - pm.getPaidAmount()));
                    paymentamountField.setText("");
                    JOptionPane.showMessageDialog(frame, result, "Transaction Result", result.startsWith("Success") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
                } catch (NumberFormatException ex) {
                    showError("Invalid payment amount entered!");
                }
            }
        });
        
        calcdiscount.addActionListener(e -> {
            PremiumMember pm = findPremiumMemberById(id_field2.getText().trim());
            if (pm != null) {
                if (!pm.isFullPayment()) {
                    showError("Discount unavailable. Account has an outstanding balance of NPR " + (pm.getPremiumCharge() - pm.getPaidAmount()));
                    return;
                }
                double discount = pm.calculateDiscount();
                JOptionPane.showMessageDialog(frame, String.format("VIP Discount Entitlement:\nTotal Plan: NPR %.2f\nDiscount (10%%): NPR %.2f\nNet Cost: NPR %.2f", pm.getPremiumCharge(), discount, pm.getPremiumCharge() - discount), "VIP Benefits", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        clearButton2.addActionListener(e -> clearPremiumFields());
        
        savetofileButton.addActionListener(e -> {
            if (membersList.isEmpty()) { showError("No member records exist in memory to save."); return; }
            try (PrintWriter pw = new PrintWriter(new FileWriter("gym_members.csv"))) {
                pw.println("Type,ID,Name,Location,Phone,Email,Gender,DOB,StartDate,ExtraInfo,Attendance");
                // Inside your save action listener:
                for (GymMember m : membersList) {
                    String type = (m instanceof RegularMember) ? "Regular" : "Premium";
                    String extra = (m instanceof RegularMember) ? "Plan: " + ((RegularMember) m).getPlan() : "Trainer: " + ((PremiumMember) m).getPersonalTrainer();
                    
                    // ADDED: m.getAttendance() to the CSV string
                    pw.printf("%s,%d,%s,%s,%s,%s,%s,%s,%s,%s,%d,%s\n", 
                            type, m.getId(), m.getName(), m.getLocation(), m.getPhone(), 
                            m.getEmail(), m.getGender(), m.getDOB(), m.getMembershipStartDate(), 
                            extra, m.getAttendance(), m.isActiveStatus() ? "Active" : "Inactive");
                }
                JOptionPane.showMessageDialog(frame, "System database successfully exported to 'gym_members.csv'!", "Export Complete", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                showError("Fatal I/O error occurred during file export: " + ex.getMessage());
            }
        });
        
        // --- ULTIMATE: UNRESTRICTED DETAILED SPREADSHEET DASHBOARD ---
        readfromfileButtom.addActionListener(e -> {
            File file = new File("gym_members.csv");
            if (!file.exists()) { 
                showError("Database file 'gym_members.csv' not found. Save records first."); 
                return; 
            }
            
            // 1. All 11 Detailed Columns Exposed
            String[] columns = {"Tier", "ID", "Full Name", "Gender", "DOB", "Phone", "Email", "Location", "Start Date", "Tier Details", "Attendance"};
            DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int col) { return false; } // Read-only dashboard
            };
            
            int totalCount = 0, activeCount = 0, regCount = 0, premCount = 0;
            
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line; boolean first = true;
                while ((line = br.readLine()) != null) {
                    if (first) { first = false; continue; }
                    if (line.trim().isEmpty()) continue;
                    
                    String[] d = line.split(",");
                    if (d.length >= 11) {
                        tableModel.addRow(new Object[]{d[0], d[1], d[2], d[6], d[7], d[4], d[5], d[3], d[8], d[9], d[10]});
                        totalCount++;
                        if (d[10].equalsIgnoreCase("Active")) activeCount++;
                        if (d[0].equalsIgnoreCase("Regular")) regCount++;
                        else if (d[0].equalsIgnoreCase("Premium")) premCount++;
                    }
                }
            } catch (IOException ex) {
                showError("Error accessing database file: " + ex.getMessage());
                return;
            }
            
            if (totalCount == 0) {
                showError("The exported file is empty. Please register members and save again.");
                return;
            }

            // 2. Build the UI Component Hierarchy
            JTable table = new JTable(tableModel);
            table.setRowHeight(28);
            table.setFont(new Font("SansSerif", Font.PLAIN, 13));
            table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
            table.getTableHeader().setBackground(new Color(230, 240, 250));
            table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // Allows horizontal scrolling for all 11 columns!
            
            // Set Professional Column Widths & Alignments
            int[] widths = {80, 60, 160, 80, 100, 120, 180, 120, 100, 150, 90};
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            
            for (int i = 0; i < widths.length; i++) {
                TableColumn col = table.getColumnModel().getColumn(i);
                col.setPreferredWidth(widths[i]);
                if (i == 0 || i == 1 || i == 3 || i == 4 || i == 8 || i == 10) {
                    col.setCellRenderer(centerRenderer); // Center badges, IDs, and dates
                }
            }
            
            // 3. Real-Time Search / Filter Integration
            TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
            table.setRowSorter(sorter);
            
            JPanel topPanel = new JPanel(new BorderLayout(10, 10));
            topPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
            
            // KPI Analytics Banner
            JPanel kpiPanel = new JPanel(new GridLayout(1, 4, 10, 0));
            kpiPanel.add(createKpiCard("Total Members", String.valueOf(totalCount), new Color(220, 235, 252)));
            kpiPanel.add(createKpiCard("Active Status", String.valueOf(activeCount), new Color(225, 250, 230)));
            kpiPanel.add(createKpiCard("Regular Tiers", String.valueOf(regCount), new Color(255, 245, 220)));
            kpiPanel.add(createKpiCard("Premium VIPs", String.valueOf(premCount), new Color(250, 230, 250)));
            
            // Live Search Bar
            JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
            JLabel searchLabel = new JLabel("🔍 Live Search / Filter: ");
            searchLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
            JTextField searchField = new JTextField();
            searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
            searchField.setToolTipText("Type name, ID, phone, or location to filter instantly...");
            
            searchField.addKeyListener(new KeyAdapter() {
                @Override
                public void keyReleased(KeyEvent e) {
                    String text = searchField.getText().trim();
                    if (text.isEmpty()) sorter.setRowFilter(null);
                    else sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            });
            
            searchPanel.add(searchLabel, BorderLayout.WEST);
            searchPanel.add(searchField, BorderLayout.CENTER);
            
            topPanel.add(kpiPanel, BorderLayout.NORTH);
            topPanel.add(searchPanel, BorderLayout.SOUTH);
            
            // 4. Interactive Row Double-Click Inspector
            table.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        int row = table.getSelectedRow();
                        if (row != -1) {
                            int modelRow = table.convertRowIndexToModel(row);
                            StringBuilder details = new StringBuilder();
                            details.append("=== DETAILED MEMBER PROFILE ===\n\n");
                            for (int i = 0; i < columns.length; i++) {
                                details.append(String.format("%-15s : %s\n", columns[i], tableModel.getValueAt(modelRow, i)));
                            }
                            showScrollableDialog("Member Inspector [ID: " + tableModel.getValueAt(modelRow, 1) + "]", details.toString());
                        }
                    }
                }
            });

            // 5. Assemble Main Dialog Layout
            JPanel mainDashboard = new JPanel(new BorderLayout(10, 10));
            mainDashboard.setPreferredSize(new Dimension(1150, 550));
            mainDashboard.add(topPanel, BorderLayout.NORTH);
            mainDashboard.add(new JScrollPane(table), BorderLayout.CENTER);
            
            JLabel hintLabel = new JLabel("💡 Tip: Double-click any row to inspect full member profile. Click column headers to sort.");
            hintLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));
            hintLabel.setForeground(Color.DARK_GRAY);
            mainDashboard.add(hintLabel, BorderLayout.SOUTH);

            JOptionPane.showMessageDialog(frame, mainDashboard, "Member Directory", JOptionPane.PLAIN_MESSAGE);
        });
    }   
    
    
    private JPanel createKpiCard(String title, String value, Color bg) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(bg);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        JLabel tLabel = new JLabel(title, JLabel.CENTER);
        tLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tLabel.setForeground(Color.DARK_GRAY);
        JLabel vLabel = new JLabel(value, JLabel.CENTER);
        vLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        card.add(tLabel, BorderLayout.NORTH);
        card.add(vLabel, BorderLayout.CENTER);
        return card;
    }

    private boolean validateRequiredFields(JTextField... fields) {
        for (JTextField f : fields) {
            if (f.getText().trim().isEmpty()) {
                showError("Please complete all required fields before proceeding.");
                return false;
            }
        }
        return true;
    }
    
    private boolean isIdTaken(int id) {
        for (GymMember m : membersList) {
            if (m.getId() == id) {
                showError("A member with ID [" + id + "] already exists in the system!");
                return true;
            }
        }
        return false;
    }
    
    private RegularMember findRegularMemberById(String idStr) {
        try {
            int id = Integer.parseInt(idStr);
            for (GymMember m : membersList) {
                if (m.getId() == id && m instanceof RegularMember) return (RegularMember) m;
            }
            showError("Regular Member with ID [" + idStr + "] not found.");
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric Member ID.");
        }
        return null;
    }
    
    private PremiumMember findPremiumMemberById(String idStr) {
        try {
            int id = Integer.parseInt(idStr);
            for (GymMember m : membersList) {
                if (m.getId() == id && m instanceof PremiumMember) return (PremiumMember) m;
            }
            showError("Premium VIP Member with ID [" + idStr + "] not found.");
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric Member ID.");
        }
        return null;
    }
    
    private void clearRegularFields() {
        idField1.setText(""); nameField1.setText(""); locationField1.setText("");
        phoneField1.setText(""); emailField1.setText(""); referralSourceField.setText("");
    }
    
    private void clearPremiumFields() {
        idField2.setText(""); nameField2.setText(""); locationField2.setText("");
        phoneField2.setText(""); emailField2.setText(""); trainernameField.setText("");
        paymentidField.setText("");
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(frame, message, "System Notice", JOptionPane.ERROR_MESSAGE);
    }
    
    private void showScrollableDialog(String title, String content) {
        JTextArea ta = new JTextArea(content, 15, 50);
        ta.setEditable(false);
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setMargin(new Insets(10, 10, 10, 10));
        JOptionPane.showMessageDialog(frame, new JScrollPane(ta), title, JOptionPane.PLAIN_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GymGUI().Gui());
    }
}