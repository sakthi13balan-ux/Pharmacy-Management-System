package dataBase;
import java.awt.*;
import java.awt.Font;
import java.awt.event.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.text.SimpleDateFormat;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

public class PaymentForm {

    JFrame frame;
    private JTable table;
    private JTextField textFieldTotalPrice;
    private DefaultTableModel tableModel;

    public class DatabaseHelper {
        private static final String URL = "jdbc:mysql://localhost/PHARMACY1";
        private static final String USER = "sakthibalan";
        private static final String PASSWORD = "Sakthi*13";
        
        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
        public ResultSet getPaymentDetails() throws SQLException {
            Connection conn = getConnection();
            String sql = "SELECT * FROM pays"; 
            PreparedStatement stmt = conn.prepareStatement(sql);
            return stmt.executeQuery();
        }
    }

    public PaymentForm() {
        frame = new JFrame();
        frame.setBounds(100, 20, 1291, 873);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        frame.getContentPane().add(panel, BorderLayout.CENTER);
        panel.setLayout(null);

        JPanel panelMain = new JPanel();
        panelMain.setBackground(new Color(0, 0, 139));
        panelMain.setBounds(0, 10, 1314, 836);
        panel.add(panelMain);
        panelMain.setLayout(null);

        JPanel panelForm = new JPanel();
        panelForm.setBounds(199, 25, 1057, 779);
        panelMain.add(panelForm);
        panelForm.setLayout(null);

        JLabel lblTitle = new JLabel("PAYMENT MANAGEMENT");
        lblTitle.setForeground(Color.BLUE);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 28));
        lblTitle.setBounds(285, 41, 375, 34);
        panelForm.add(lblTitle);
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(52, 100, 865, 236);
        panelForm.add(scrollPane);

        tableModel = new DefaultTableModel(new Object[][]{}, new String[]{"Customer Name", "Price", "Phone", "Sale Date", "Payment Status"});
        table = new JTable(tableModel);
        scrollPane.setViewportView(table);
        
        JLabel lblTotalPrice = new JLabel("Total Pending:");
        lblTotalPrice.setForeground(Color.BLUE);
        lblTotalPrice.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTotalPrice.setBounds(52, 360, 150, 28);
        panelForm.add(lblTotalPrice);

        textFieldTotalPrice = new JTextField();
        textFieldTotalPrice.setBounds(196, 360, 231, 34);
        panelForm.add(textFieldTotalPrice);
        textFieldTotalPrice.setEditable(false); 
        
        JButton btnProcessPayment = new JButton("PROCESS PAYMENT");
        btnProcessPayment.setBounds(63, 467, 180, 34);
        panelForm.add(btnProcessPayment);

        JButton btnGenerateReceipt = new JButton("GENERATE RECEIPT");
        btnGenerateReceipt.setBounds(231, 467, 180, 34);
        panelForm.add(btnGenerateReceipt);

        JButton btnDisplayReceipt = new JButton("DISPLAY RECEIPT");
        btnDisplayReceipt.setBounds(392, 467, 180, 34);
        panelForm.add(btnDisplayReceipt);

        DatabaseHelper dbHelper = new DatabaseHelper();
        loadPaymentData();
        
        btnProcessPayment.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String invoiceId = table.getValueAt(selectedRow, 0).toString();
                processPayment(invoiceId);
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a row to process payment.");
            }
        });

        
        btnGenerateReceipt.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String invoiceId = table.getValueAt(selectedRow, 0).toString();
                generateReceipt(invoiceId);  
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a row to generate receipt.");
            }
        });

        btnDisplayReceipt.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String invoiceId = table.getValueAt(selectedRow, 0).toString();
                displayReceipt(invoiceId);
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a row to display receipt.");
            }
        });
    }

    private void loadPaymentData() {
        DatabaseHelper dbHelper = new DatabaseHelper();
        try (Connection conn = dbHelper.getConnection()) {
            ResultSet rs = dbHelper.getPaymentDetails();
            String temp="Peding";
            tableModel.setRowCount(0); 
            double totalPrice = 0;
            while (rs.next()) {
            	String t=rs.getString("total_price");
            	double tot=Double.parseDouble(t);
            	totalPrice=totalPrice+tot;
                String name = rs.getString("cus_name");
                String ph=rs.getString("ph_no");
                double price=rs.getDouble("total_price");
                String date = rs.getString("sale_date");
                tableModel.addRow(new Object[]{ name, price,ph,date,temp});
            }
            textFieldTotalPrice.setText(String.format("%.2f", totalPrice)); 
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Error loading data: " + ex.getMessage());
        }
    }
    
    private void processPayment(String invoiceId) {
        DatabaseHelper dbHelper = new DatabaseHelper();
        try (Connection conn = dbHelper.getConnection()) {
            String getBillDetailsSql = "SELECT * FROM payment WHERE cus_name = ?";
            PreparedStatement stmtGetBill = conn.prepareStatement(getBillDetailsSql);
            stmtGetBill.setString(1, invoiceId);
            ResultSet rs = stmtGetBill.executeQuery();
            while(rs.next()) {
            	String invoice=rs.getString("invoice_id");
                String medicineName = rs.getString("medicine_name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");
                String g = "SELECT * FROM pays WHERE cus_name = ?";
                PreparedStatement s = conn.prepareStatement(g);
                s.setString(1, invoiceId);
                ResultSet r = s.executeQuery();
                double totalPrice = price * quantity;
                String getMedicineIdSql = "SELECT idMedicine FROM medicine WHERE medicine_name = ?";
                PreparedStatement stmtGetMedicineId = conn.prepareStatement(getMedicineIdSql);
                stmtGetMedicineId.setString(1, medicineName);
                ResultSet rsMedicine = stmtGetMedicineId.executeQuery();
                
                if (rsMedicine.next()) {
                    int medicineId = rsMedicine.getInt("idMedicine");
                    String insertBillItemsSql = "INSERT INTO BillItems (BillID,cus_name, MedicineID,  quantity, price,ph_no, sale_date) VALUES (?,  ?, ?, ?, ?,?,?)";
                    PreparedStatement stmtInsertBill = conn.prepareStatement(insertBillItemsSql);
                    stmtInsertBill.setString(1,invoice);
                    stmtInsertBill.setString(2, invoiceId);
                    stmtInsertBill.setInt(3, medicineId);
                    stmtInsertBill.setInt(4, quantity);
                    stmtInsertBill.setDouble(5, totalPrice);
                    if(r.next()) {
                    	String ph=r.getString("ph_no");
                        stmtInsertBill.setString(6,ph);
                    }
                    stmtInsertBill.setDate(7, java.sql.Date.valueOf(rs.getString("date"))); 
                    stmtInsertBill.executeUpdate();
                }
                String deletePaymentSql = "DELETE FROM payment WHERE invoice_id = ?";
                PreparedStatement stmtDelete = conn.prepareStatement(deletePaymentSql);
                stmtDelete.setInt(1, Integer.parseInt(invoice));
                stmtDelete.executeUpdate();
            }
            String deletePaymentSql = "DELETE FROM pays WHERE cus_name = ?";
            PreparedStatement stmtDelete = conn.prepareStatement(deletePaymentSql);
            stmtDelete.setString(1, invoiceId);
            stmtDelete.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Payment processed and bill item updated successfully.");
            
            loadPaymentData();
            
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Error processing payment: " + ex.getMessage());
        }
    }

    
    private void generateReceipt(String invoiceId) {
        DatabaseHelper dbHelper = new DatabaseHelper();
        try (Connection conn = dbHelper.getConnection()) {
            String sql = "SELECT * FROM payment WHERE invoice_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(invoiceId));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                String receiptText = "Invoice ID: " + rs.getString("invoice_id") + "\n" +
                                     "Medicine: " + rs.getString("medicine_name") + "\n" +
                                     "Date: " + rs.getString("date") + "\n" +
                                     "Price: " + rs.getString("price") + "\n" +
                                     "Quantity: " + rs.getString("quantity") + "\n" +
                                     "Total Price: " + (rs.getDouble("price") * rs.getInt("quantity")) + "\n" +
                                     "Payment Status: " + rs.getString("payment_status");
                String folderPath =  "C:" + File.separator + "Users" + File.separator + "Sakthibalan M" +
                        File.separator + "OneDrive" + File.separator + "Documents" +
                        File.separator + "PharmacyManagement";
                File folder = new File(folderPath);
                if (!folder.exists()) {
                    folder.mkdirs();
                }

                String path = folderPath + "Receipt_" + invoiceId + ".pdf";
                Document document = new Document();
                PdfWriter.getInstance(document, new FileOutputStream(path));
                
                document.open();
                document.add(new Paragraph("Receipt for Invoice ID: " + invoiceId, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16)));
                document.add(new Paragraph("\n" + receiptText, FontFactory.getFont(FontFactory.HELVETICA, 12)));
                document.close();

                JOptionPane.showMessageDialog(frame, "Receipt saved as PDF at: " + path, "Receipt Generated", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Error generating receipt: " + ex.getMessage());
        } catch (DocumentException  e) {
            JOptionPane.showMessageDialog(frame, "Error creating PDF: " + e.getMessage());
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(frame, "Error saving PDF file: " + e.getMessage());
        }
    }

    private void displayReceipt(String invoiceId) {
        DatabaseHelper dbHelper = new DatabaseHelper();
        try (Connection conn = dbHelper.getConnection()) {
        	JFrame f2=new JFrame();
        	JTextArea t=new JTextArea();
        	f2.setSize(800,500);
            t.setSize(800,600); 
            String sql = "SELECT * FROM payment WHERE cus_name = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, invoiceId);
            ResultSet rs = stmt.executeQuery();
            double tot=0;
            String receiptText="Name:"+"    "+invoiceId+"\n"+"\n"+"Invoice ID"+"\t"+"Customer name    "+"Medicine name    "+"Date"+"\t"+"Price"+"\t"+"Quantity"+"\t"+"Total Price"+"\t"+"\n"+"\n";
            while(rs.next()) {
            	String yt=rs.getString("price");
            	String tt=rs.getString("quantity");
            	double p=Double.parseDouble(yt);
            	double q=Double.parseDouble(tt);
            	tot=tot+(p*q);
                receiptText = receiptText+ rs.getString("invoice_id") + "\t" +rs.getString("cus_name")+"\t"+"    "+
                                      rs.getString("medicine_name") + "\t"  +"    " + rs.getString("date") + "\t" +
                                      rs.getString("price") + "\t" +
                                      rs.getString("quantity") + "\t" +
                                      (rs.getDouble("price") * rs.getInt("quantity")) + "\t" +"\n";
            }
            receiptText ="\n"+receiptText+"Total: "+tot;
            t.setText(receiptText);
            f2.add(t);
            f2.setAlwaysOnTop(true);
            f2.setBounds(400,150, 800, 500);
            f2.setVisible(true);
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Error generating receipt: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        PaymentForm window = new PaymentForm();
        window.frame.setVisible(true);
    }
}
