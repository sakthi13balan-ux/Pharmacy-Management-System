package dataBase;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SupplierForm {

    private JFrame frame;
    private JTextField textFieldId;
    private JTextField textFieldName;
    private JTextField textFieldMedicineName;
    private JTextField textFieldMedicinePrice;
    private JButton submitButton;
    private JTable medicineTable;
    private DefaultTableModel tableModel;

    public SupplierForm() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(25, 25, 112));
        frame.setBounds(100, 100, 907, 541);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));

        JLabel lblId = new JLabel("Supplier ID:");
        lblId.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblId.setForeground(new Color(255, 255, 255));
        lblId.setBounds(13, 95, 124, 30);
        frame.getContentPane().add(lblId);

        textFieldId = new JTextField();
        textFieldId.setBounds(147, 99, 200, 29);
        frame.getContentPane().add(textFieldId);
        textFieldId.setColumns(10);

        JLabel lblName = new JLabel("Name:");
        lblName.setForeground(new Color(255, 255, 255));
        lblName.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblName.setBounds(34, 178, 100, 22);
        frame.getContentPane().add(lblName);

        textFieldName = new JTextField();
        textFieldName.setBounds(147, 178, 200, 30);
        frame.getContentPane().add(textFieldName);
        textFieldName.setColumns(10);

        JLabel lblMedicineName = new JLabel("Contact Info:");
        lblMedicineName.setForeground(new Color(255, 255, 255));
        lblMedicineName.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblMedicineName.setBounds(412, 95, 158, 30);
        frame.getContentPane().add(lblMedicineName);

        textFieldMedicineName = new JTextField();
        textFieldMedicineName.setBounds(596, 95, 200, 30);
        frame.getContentPane().add(textFieldMedicineName);
        textFieldMedicineName.setColumns(10);

        JLabel lblMedicinePrice = new JLabel("Medicine Supplied:");
        lblMedicinePrice.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblMedicinePrice.setForeground(new Color(255, 255, 255));
        lblMedicinePrice.setBackground(new Color(255, 255, 255));
        lblMedicinePrice.setBounds(415, 174, 158, 30);
        frame.getContentPane().add(lblMedicinePrice);

        textFieldMedicinePrice = new JTextField();
        textFieldMedicinePrice.setBounds(596, 174, 200, 27);
        frame.getContentPane().add(textFieldMedicinePrice);
        textFieldMedicinePrice.setColumns(10);

        submitButton = new JButton("Submit");
        submitButton.setForeground(new Color(0, 0, 128));
        submitButton.setBackground(new Color(255, 255, 255));
        submitButton.setBounds(400, 451, 100, 30);
        frame.getContentPane().add(submitButton);

        String[] columnNames = {"Medicine Name", "Medicine Price", "Medicine Quantity"};
        tableModel = new DefaultTableModel(columnNames, 0);
        medicineTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(medicineTable);
        scrollPane.setBounds(118, 286, 656, 142);
        frame.getContentPane().add(scrollPane);

        JLabel lblSupplier = new JLabel("SUPPLIER");
        lblSupplier.setForeground(Color.WHITE);
        lblSupplier.setFont(new Font("Tahoma", Font.BOLD, 30));
        lblSupplier.setBounds(349, 27, 199, 43);
        frame.getContentPane().add(lblSupplier);

        frame.setVisible(true);
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String supplierId = textFieldId.getText();
                try {
                    int id = Integer.parseInt(supplierId);
                    fetchRecord(id);  // Fetch the supplier and medicines based on the ID
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid Supplier ID", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
    
    private void fetchRecord(int id) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {

            String supplierSql = "SELECT * FROM SUPPLIER_DETAILS WHERE supplier_id = ?";
            PreparedStatement pstmt = con.prepareStatement(supplierSql);
            pstmt.setInt(1, id);
            ResultSet Rs = pstmt.executeQuery();
            if (Rs.next()) {
                textFieldName.setText(Rs.getString("supplier_name")); 
                textFieldMedicineName.setText(Rs.getString("contact_info"));
            } else {
                JOptionPane.showMessageDialog(frame, "Supplier not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(id==1) {
                String medicineSql = "SELECT *FROM MEDICINE WHERE company=?";
                pstmt = con.prepareStatement(medicineSql);
                pstmt.setString(1,"COMPANY 1");
                ResultSet medicineRs = pstmt.executeQuery();
                tableModel.setRowCount(0); 
                int count=0;
                boolean hasResults = false;
                while (medicineRs.next()) {
                	hasResults = true;
                	++count;
                	String medicineName = medicineRs.getString("Medicine_name");
                	double medicinePrice = medicineRs.getDouble("price");
                	int medicineQuantity = medicineRs.getInt("Quantity");
                	tableModel.addRow(new Object[]{medicineName, medicinePrice, medicineQuantity});
                }
                if (!hasResults) {
                	JOptionPane.showMessageDialog(frame, "No medicines found for this supplier!", "Error", JOptionPane.ERROR_MESSAGE);
                }   
                textFieldMedicinePrice.setText(String.valueOf(count));
            }
            else if(id==2) {
                String medicineSql = "SELECT *FROM MEDICINE WHERE company=?";
                pstmt = con.prepareStatement(medicineSql);
                pstmt.setString(1,"COMPANY 2");
                ResultSet medicineRs = pstmt.executeQuery();
                tableModel.setRowCount(0); 
                int count=0;
                boolean hasResults = false;
                while (medicineRs.next()) {
                	hasResults = true;
                	++count;
                	String medicineName = medicineRs.getString("Medicine_name");
                	double medicinePrice = medicineRs.getDouble("price");
                	int medicineQuantity = medicineRs.getInt("Quantity");
                	tableModel.addRow(new Object[]{medicineName, medicinePrice, medicineQuantity});
                }
                if (!hasResults) {
                	JOptionPane.showMessageDialog(frame, "No medicines found for this supplier!", "Error", JOptionPane.ERROR_MESSAGE);
                }   
                textFieldMedicinePrice.setText(String.valueOf(count));
            }
            else if(id==3) {
                String medicineSql = "SELECT *FROM MEDICINE WHERE company=?";
                pstmt = con.prepareStatement(medicineSql);
                pstmt.setString(1,"COMPANY 3");
                ResultSet medicineRs = pstmt.executeQuery();
                tableModel.setRowCount(0); 
                int count=0;
                boolean hasResults = false;
                while (medicineRs.next()) {
                	hasResults = true;
                	++count;
                	String medicineName = medicineRs.getString("Medicine_name");
                	double medicinePrice = medicineRs.getDouble("price");
                	int medicineQuantity = medicineRs.getInt("Quantity");
                	tableModel.addRow(new Object[]{medicineName, medicinePrice, medicineQuantity});
                }
                if (!hasResults) {
                	JOptionPane.showMessageDialog(frame, "No medicines found for this supplier!", "Error", JOptionPane.ERROR_MESSAGE);
                }
                textFieldMedicinePrice.setText(String.valueOf(count));
            }
            else if(id==4) {
                String medicineSql = "SELECT *FROM MEDICINE WHERE company=?";
                pstmt = con.prepareStatement(medicineSql);
                pstmt.setString(1,"COMPANY 4");
                ResultSet medicineRs = pstmt.executeQuery();
                tableModel.setRowCount(0); 
                int count=0;
                boolean hasResults = false;
                while (medicineRs.next()) {
                	hasResults = true;
                	++count;
                	String medicineName = medicineRs.getString("Medicine_name");
                	double medicinePrice = medicineRs.getDouble("price");
                	int medicineQuantity = medicineRs.getInt("Quantity");
                	tableModel.addRow(new Object[]{medicineName, medicinePrice, medicineQuantity});
                }
                if (!hasResults) {
                	JOptionPane.showMessageDialog(frame, "No medicines found for this supplier!", "Error", JOptionPane.ERROR_MESSAGE);
                }
                textFieldMedicinePrice.setText(String.valueOf(count));
            }
            else {
            	JOptionPane.showMessageDialog(frame, "No supplier id is found!", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } 
        catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error fetching supplier and medicine details!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public static void main(String[] args) {
        new SupplierForm();
    }
}
