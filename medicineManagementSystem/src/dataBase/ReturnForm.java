package dataBase;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class ReturnForm {

    JFrame frame;
    private JTextField textFieldBillId;
    private JTextField textFieldMedicineName;
    private JTextField textFieldQuantity;
    private JTextField textFieldPrice;
    private JTextField textFieldSaleDate;
    private JTextField textFieldReason;

    public class DatabaseHelper {
        private static final String URL = "jdbc:mysql://localhost/PHARMACY1";
        private static final String USER = "sakthibalan";
        private static final String PASSWORD = "Sakthi*13";

        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }

        public ResultSet getBillDetailsByBillId(String billId) throws SQLException {
            String sql = "SELECT b.BillID, b.MedicineID, b.quantity, b.price, b.sale_date, m.Medicine_name " +
                         "FROM BillItems b " +
                         "JOIN Medicine m ON b.MedicineID = m.idMedicine " +
                         "WHERE b.BillItemID = ?";
            PreparedStatement stmt = getConnection().prepareStatement(sql);
            stmt.setString(1, billId);
            return stmt.executeQuery();
        }

        public void insertReturnDetails(int medicineId, String name, String reason, int quantity) throws SQLException {
            String sql = "INSERT INTO Returns (medicine_id, name, date, reason, quantity) VALUES (?, ?, CURDATE(), ?, ?)";
            PreparedStatement stmt = getConnection().prepareStatement(sql);
            stmt.setInt(1, medicineId);
            stmt.setString(2, name);
            stmt.setString(3, reason);
            stmt.setInt(4, quantity);
            stmt.executeUpdate();
        }
    }

    public ReturnForm() {
        frame = new JFrame();
        frame.setBounds(300, 150, 600, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        frame.getContentPane().setBackground(new Color(0, 0, 139));
        frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));

        JLabel lblBillId = new JLabel("Bill ID:");
        lblBillId.setForeground(Color.WHITE);
        lblBillId.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblBillId.setBounds(50, 50, 80, 25);
        frame.getContentPane().add(lblBillId);

        textFieldBillId = new JTextField();
        textFieldBillId.setBounds(190, 50, 200, 25);
        frame.getContentPane().add(textFieldBillId);
        textFieldBillId.setColumns(10);

        JLabel lblMedicineName = new JLabel("Medicine Name:");
        lblMedicineName.setForeground(Color.WHITE);
        lblMedicineName.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblMedicineName.setBounds(50, 100, 120, 25);
        frame.getContentPane().add(lblMedicineName);

        textFieldMedicineName = new JTextField();
        textFieldMedicineName.setBounds(190, 100, 200, 25);
        textFieldMedicineName.setEditable(false);
        frame.getContentPane().add(textFieldMedicineName);

        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setForeground(Color.WHITE);
        lblQuantity.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblQuantity.setBounds(50, 150, 80, 25);
        frame.getContentPane().add(lblQuantity);

        textFieldQuantity = new JTextField();
        textFieldQuantity.setBounds(190, 150, 200, 25);
        textFieldQuantity.setEditable(false);
        frame.getContentPane().add(textFieldQuantity);

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setForeground(Color.WHITE);
        lblPrice.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblPrice.setBounds(50, 200, 80, 25);
        frame.getContentPane().add(lblPrice);

        textFieldPrice = new JTextField();
        textFieldPrice.setBounds(190, 200, 200, 25);
        textFieldPrice.setEditable(false);
        frame.getContentPane().add(textFieldPrice);

        JLabel lblSaleDate = new JLabel("Sale Date:");
        lblSaleDate.setForeground(Color.WHITE);
        lblSaleDate.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblSaleDate.setBounds(50, 250, 80, 25);
        frame.getContentPane().add(lblSaleDate);

        textFieldSaleDate = new JTextField();
        textFieldSaleDate.setBounds(190, 250, 200, 25);
        textFieldSaleDate.setEditable(false);
        frame.getContentPane().add(textFieldSaleDate);

        JLabel lblReason = new JLabel("Reason:");
        lblReason.setForeground(Color.WHITE);
        lblReason.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblReason.setBounds(50, 300, 80, 25);
        frame.getContentPane().add(lblReason);

        textFieldReason = new JTextField();
        textFieldReason.setBounds(190, 300, 200, 25);
        frame.getContentPane().add(textFieldReason);
        

        JButton btnFetch = new JButton("Fetch Details");
        btnFetch.setBounds(100, 350, 150, 25);
        frame.getContentPane().add(btnFetch);
       

        JButton btnReturn = new JButton("Return Item");
        btnReturn.setBounds(260, 350, 150, 25);
        frame.getContentPane().add(btnReturn);


        btnFetch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String billIdText = textFieldBillId.getText();
                if (!billIdText.isEmpty()) {
                    try {
                        DatabaseHelper dbHelper = new DatabaseHelper();
                        ResultSet rs = dbHelper.getBillDetailsByBillId(billIdText);

                        if (rs.next()) {
                            String medicineName = rs.getString("Medicine_name");
                            int quantity = rs.getInt("quantity");
                            double price = rs.getDouble("price");
                            String saleDate = rs.getString("sale_date");

                            textFieldMedicineName.setText(medicineName);
                            textFieldQuantity.setText(String.valueOf(quantity));
                            textFieldPrice.setText(String.valueOf(price));
                            textFieldSaleDate.setText(saleDate);
                        } else {
                            JOptionPane.showMessageDialog(frame, "No details found for this Bill ID.");
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(frame, "Error fetching details: " + ex.getMessage());
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Please enter a Bill ID.");
                }
            }
        });

        btnReturn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int quantity = Integer.parseInt(textFieldQuantity.getText());
                    String reason = textFieldReason.getText();
                    String medicineName = textFieldMedicineName.getText();

                    DatabaseHelper dbHelper = new DatabaseHelper();
                    ResultSet rs = dbHelper.getBillDetailsByBillId(textFieldBillId.getText());

                    if (rs.next()) {
                        int medicineId = rs.getInt("MedicineID");

                        dbHelper.insertReturnDetails(medicineId, medicineName, reason, quantity);
                        JOptionPane.showMessageDialog(frame, "Return details inserted successfully!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "No details found to insert a return.");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(frame, "Error inserting return: " + ex.getMessage());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid quantity.");
                }
            }
        });
    }

    public static void main(String[] args) {
        ReturnForm window = new ReturnForm();
        window.frame.setVisible(true);
    }
}
