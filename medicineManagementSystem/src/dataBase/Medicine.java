package dataBase;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Medicine {

    JFrame frame;
    private JTextField textFieldId;
    private JTextField textFieldName;
    private JTextField textFieldPrice;
    private JTextField textFieldQuantity;
    private JTextField textFieldFabDate;
    private JTextField textFieldExpDate;
    private JTable table;
    private JComboBox<String> comboBoxCompany;
    private DefaultTableModel tableModel;
    private JTextField textFieldRackNo;
    private JComboBox<String> comboBoxMedicineType;


    public class DatabaseHelper {
        private static final String URL = "jdbc:mysql://localhost/PHARMACY1";
        private static final String USER = "sakthibalan";
        private static final String PASSWORD = "Sakthi*13";

        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
        
        public void insertMedicine(String idMedicine, String name, double price, int quantity, String fabDate, String expDate, String company, String rackNo, String type) {
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                String sql = "INSERT INTO medicine (idMedicine, Medicine_name, Medicine_Type, price, Quantity, fabDate, expDate, company, Rack_no) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, idMedicine);
                stmt.setString(2, name);
                stmt.setString(3, type); 
                stmt.setDouble(4, price);
                stmt.setInt(5, quantity);
                stmt.setString(6, fabDate);
                stmt.setString(7, expDate);
                stmt.setString(8, company);
                stmt.setString(9, rackNo);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Record inserted successfully.");
                loadTableData();
                supplier(company,name);
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        }
        private void supplier(String company,String name) {
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                if(company=="COMPANY 1") {
                	String sql="UPDATE supplier_details  SET medicines = CONCAT(medicines,?) WHERE supplier_id = ?";
                	PreparedStatement stmt=conn.prepareStatement(sql);
                	stmt.setString(1,","+name);
                	stmt.setInt(2,1);
                	stmt.executeUpdate();
                }
                else if(company=="COMPANY 2") {
                	String sql="UPDATE supplier_details  SET medicines = CONCAT(medicines,?) WHERE supplier_id = ?";
                	PreparedStatement stmt=conn.prepareStatement(sql);
                	stmt.setString(1,","+name);
                	stmt.setInt(2,2);
                	stmt.executeUpdate();
                }
                else if(company=="COMPANY 3") {
                	String sql="UPDATE supplier_details  SET medicines = CONCAT(medicines,?) WHERE supplier_id = ?";
                	PreparedStatement stmt=conn.prepareStatement(sql);
                	stmt.setString(1,","+name);
                	stmt.setInt(2,3);
                	stmt.executeUpdate();
                }
                else if(company=="COMPANY 4") {
                	String sql="UPDATE supplier_details  SET medicines = CONCAT(medicines,?) WHERE supplier_id = ?";
                	PreparedStatement stmt=conn.prepareStatement(sql);
                	stmt.setString(1,","+name);
                	stmt.setInt(2,4);
                	stmt.executeUpdate();
                }
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }       
        }
        
        public void updateMedicine(String idMedicine, String name, String type, double price, int quantity, String fabDate, String expDate, String company, String rackNo) {
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                String oldCompany = "";
                String checkSql = "SELECT company FROM medicine WHERE idMedicine=?";
                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, idMedicine);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    oldCompany = rs.getString("company");
                }
                String sql = "UPDATE medicine SET Medicine_name=?, Medicine_Type=?, price=?, Quantity=?, fabDate=?, expDate=?, company=?, Rack_no=? WHERE idMedicine=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, name);         
                stmt.setString(2, type);         
                stmt.setDouble(3, price);        
                stmt.setInt(4, quantity);        
                stmt.setString(5, fabDate);      
                stmt.setString(6, expDate);      
                stmt.setString(7, company);      
                stmt.setString(8, rackNo);       
                stmt.setString(9, idMedicine);   
                stmt.executeUpdate();
                if (!oldCompany.equals(company)) {
                    updateSupplierMedicines(oldCompany, name, false); 
                    updateSupplierMedicines(company, name, true);      
                } else {
                    updateSupplierMedicines(company, name, true);
                }
                
                JOptionPane.showMessageDialog(frame, "Record updated successfully.");
                loadTableData(); 
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        }

        private void updateSupplierMedicines(String company, String name, boolean add) {
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                String sql;
                PreparedStatement stmt;
                if (add) {
                    sql = "UPDATE supplier_details SET medicines = CONCAT(medicines, ?) WHERE supplier_id = ?";
                    stmt = conn.prepareStatement(sql);
                    stmt.setString(1, "," + name);
                } else {
                    sql = "UPDATE supplier_details SET medicines = REPLACE(medicines, ?, '') WHERE supplier_id = ?";
                    stmt = conn.prepareStatement(sql);
                    stmt.setString(1, "," + name);
                }
                
                if (company.equals("COMPANY 1")) {
                    stmt.setInt(2, 1);
                } else if (company.equals("COMPANY 2")) {
                    stmt.setInt(2, 2);
                } else if (company.equals("COMPANY 3")) {
                    stmt.setInt(2, 3);
                } else if (company.equals("COMPANY 4")) {
                    stmt.setInt(2, 4);
                }
                
                stmt.executeUpdate();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        }

        public void deleteMedicine(String idMedicine) {
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                String company = "";
                String checkSql = "SELECT company, Medicine_name FROM medicine WHERE idMedicine=?";
                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, idMedicine);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    company = rs.getString("company");
                    String name = rs.getString("Medicine_name");
                    updateSupplierMedicines(company, name, false);
                }
                String sql = "DELETE FROM medicine WHERE idMedicine=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, idMedicine);
                stmt.executeUpdate();
                
                JOptionPane.showMessageDialog(frame, "Record deleted successfully.");
                loadTableData();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        }


        public ResultSet getMedicines() throws SQLException {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13");
            String sql = "SELECT * FROM medicine";
            PreparedStatement stmt = conn.prepareStatement(sql);
            return stmt.executeQuery();
        }
    }

    public Medicine() {
        frame = new JFrame();
        frame.setBounds(100, 0, 1291, 873);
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

        JLabel lblTitle = new JLabel("MEDICINE MANAGEMENT");
        lblTitle.setForeground(new Color(0, 0, 139));
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 28));
        lblTitle.setBounds(285, 41, 375, 34);
        panelForm.add(lblTitle);

        JLabel lblId = new JLabel("ID:");
        lblId.setForeground(new Color(0, 0, 139));
        lblId.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblId.setBounds(52, 157, 93, 28);
        panelForm.add(lblId);

        textFieldId = new JTextField();
        textFieldId.setBounds(196, 159, 231, 34);
        panelForm.add(textFieldId);

        JLabel lblName = new JLabel("NAME:");
        lblName.setForeground(new Color(0, 0, 139));
        lblName.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblName.setBounds(52, 226, 137, 40);
        panelForm.add(lblName);

        textFieldName = new JTextField();
        textFieldName.setBounds(196, 223, 231, 40);
        panelForm.add(textFieldName);
        
        JLabel lblType = new JLabel("Type:");
        lblType.setForeground(new Color(0, 0, 139));
        lblType.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblType.setBounds(52, 280, 137, 40);
        panelForm.add(lblType);
        
        comboBoxMedicineType = new JComboBox<>(new String[]{"Tablet", "Syrup", "Injection", "Capsule"});
        comboBoxMedicineType.setBounds(196, 280,137, 40);
        panelForm.add(comboBoxMedicineType);

        JLabel lblPrice = new JLabel("PRICE:");
        lblPrice.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblPrice.setForeground(new Color(0, 0, 139));
        lblPrice.setBounds(52, 345, 93, 28);
        panelForm.add(lblPrice);

        textFieldPrice = new JTextField();
        textFieldPrice.setBounds(196, 347, 231, 34);
        panelForm.add(textFieldPrice);

        JLabel lblQuantity = new JLabel("QUANTITY:");
        lblQuantity.setForeground(new Color(0, 0, 139));
        lblQuantity.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblQuantity.setBounds(575, 315, 122, 34);
        panelForm.add(lblQuantity);

        textFieldQuantity = new JTextField();
        textFieldQuantity.setBounds(786, 323, 183, 28);
        panelForm.add(textFieldQuantity);

        JLabel lblFabDate = new JLabel("FAB DATE  :");
        lblFabDate.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblFabDate.setForeground(new Color(0, 0, 139));
        lblFabDate.setBounds(575, 160, 137, 23);
        panelForm.add(lblFabDate);
        JLabel lblscr =new JLabel("(yyyy-mm-dd)");
        lblscr.setBounds(575,268,103,23);
        lblscr.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblscr.setForeground(new Color(0, 0, 139));
        panelForm.add(lblscr);
        
        textFieldFabDate = new JTextField();
        textFieldFabDate.setBounds(784, 157, 185, 28);
        panelForm.add(textFieldFabDate);

        JLabel lblExpDate = new JLabel("EXP DATE  :");
        lblExpDate.setForeground(new Color(0, 0, 139));
        lblExpDate.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblExpDate.setBounds(575, 235, 137, 23);
        panelForm.add(lblExpDate);
        JLabel lblscr1 =new JLabel("(yyyy-mm-dd)");
        lblscr1.setBounds(575,193,103,23);
        lblscr1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblscr1.setForeground(new Color(0, 0, 139));
        panelForm.add(lblscr1);

        textFieldExpDate = new JTextField();
        textFieldExpDate.setBounds(784, 226, 185, 28);
        panelForm.add(textFieldExpDate);

        JLabel lblCompany = new JLabel("COMPANY:");
        lblCompany.setForeground(new Color(0, 0, 139));
        lblCompany.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblCompany.setBounds(52, 406, 122, 25);
        panelForm.add(lblCompany);

        comboBoxCompany = new JComboBox<>(new String[]{"COMPANY 1", "COMPANY 2", "COMPANY 3", "COMPANY 4"});
        comboBoxCompany.setBounds(196, 406, 231, 27);
        panelForm.add(comboBoxCompany);
        

        JLabel lblRackNumber = new JLabel("Rack No:");
        lblRackNumber.setForeground(new Color(0, 0, 139));
        lblRackNumber.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblRackNumber.setBounds(575, 401, 122, 34);
        panelForm.add(lblRackNumber);

        textFieldRackNo = new JTextField();
        textFieldRackNo.setBounds(786, 403, 183, 28);
        panelForm.add(textFieldRackNo);

        JButton btnInsert = new JButton("INSERT");
        btnInsert.setBounds(63, 467, 121, 34);
        panelForm.add(btnInsert);

        JButton btnDelete = new JButton("DELETE");
        btnDelete.setBounds(231, 467, 121, 34);
        panelForm.add(btnDelete);

        JButton btnUpdate = new JButton("UPDATE");
        btnUpdate.setBounds(392, 467, 121, 34);
        panelForm.add(btnUpdate);

        JButton btnDisplay = new JButton("DISPLAY");
        btnDisplay.setBounds(557, 467, 121, 34);
        panelForm.add(btnDisplay);

        // Clear button
        JButton btnClear = new JButton("CLEAR");
        btnClear.setBounds(715, 467, 121, 34);
        panelForm.add(btnClear);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(52, 518, 865, 236);
        panelForm.add(scrollPane);

        tableModel = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "Name","Type", "Price", "Quantity", "Fab Date", "Exp Date", "Company", "Rack No"});
        table = new JTable(tableModel);
        scrollPane.setViewportView(table);

        DatabaseHelper dbHelper = new DatabaseHelper();
        frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));

        loadTableData();

        btnInsert.addActionListener(e -> {
            String idMedicine = textFieldId.getText().trim();
            String name = textFieldName.getText().trim();
            String priceStr = textFieldPrice.getText().trim();
            String quantityStr = textFieldQuantity.getText().trim();
            String fabDate = textFieldFabDate.getText().trim();
            String expDate = textFieldExpDate.getText().trim();
            String company = (String) comboBoxCompany.getSelectedItem();
            String rackNo = textFieldRackNo.getText().trim();
            String type = (String) comboBoxMedicineType.getSelectedItem();
            if (idMedicine.isEmpty() || name.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty() || fabDate.isEmpty() || expDate.isEmpty() || rackNo.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "All fields must be filled out.");
                return;
            }

            try {
                double price = Double.parseDouble(priceStr);
                int quantity = Integer.parseInt(quantityStr);
                dbHelper.insertMedicine(idMedicine, name, price, quantity, fabDate, expDate, company, rackNo,type);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid number format.");
            }
        });

        btnUpdate.addActionListener(e -> {
        String idMedicine = textFieldId.getText().trim();
        String name = textFieldName.getText().trim();
        String priceStr = textFieldPrice.getText().trim();
        String quantityStr = textFieldQuantity.getText().trim();
        String fabDate = textFieldFabDate.getText().trim();
        String expDate = textFieldExpDate.getText().trim();
        String company = (String) comboBoxCompany.getSelectedItem();
        String rackNo = textFieldRackNo.getText().trim();
        String type = (String) comboBoxMedicineType.getSelectedItem();

        if (idMedicine.isEmpty() || name.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty() || fabDate.isEmpty() || expDate.isEmpty() || rackNo.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "All fields must be filled out.");
            return;
        }

        try {
            double price = Double.parseDouble(priceStr);
            int quantity = Integer.parseInt(quantityStr);

            try ( Connection conn =  DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                String checkSql = "SELECT * FROM medicine WHERE idMedicine = ?";
                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, idMedicine);
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    dbHelper.updateMedicine(idMedicine,name,type, price, quantity, fabDate, expDate, company, rackNo);
                } else {
                    JOptionPane.showMessageDialog(frame, "Record with ID " + idMedicine + " not found.");
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid number format for price or quantity.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    });
        btnDisplay.addActionListener(e -> loadTableData());
        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String idMedicine = (String) table.getValueAt(selectedRow, 0);
                dbHelper.deleteMedicine(idMedicine);
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a row to delete.");
            }
        });
        btnClear.addActionListener(e -> {
            textFieldId.setText("");
            textFieldName.setText("");
            textFieldPrice.setText("");
            textFieldQuantity.setText("");
            textFieldFabDate.setText("");
            textFieldExpDate.setText("");
            comboBoxCompany.setSelectedIndex(0);
            textFieldRackNo.setText("");
            
            JButton btnNewButton = new JButton("AGENT");
            btnNewButton.setForeground(new Color(0, 0, 128));
            btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 24));
            btnNewButton.setBounds(10, 467, 115, 21);
            panelMain.add(btnNewButton);
            
            JButton btnCompany = new JButton("COMPANY");
            btnCompany.setForeground(new Color(0, 0, 128));
            btnCompany.setFont(new Font("Tahoma", Font.BOLD, 24));
            btnCompany.setBounds(10, 405, 160, 21);
            panelMain.add(btnCompany);
            
            JButton btnBilling = new JButton("BILLING");
            btnBilling.setForeground(new Color(0, 0, 128));
            btnBilling.setFont(new Font("Tahoma", Font.BOLD, 24));
            btnBilling.setBounds(10, 348, 141, 21);
            panelMain.add(btnBilling);
        });
        JButton btnShowDetails = new JButton("SHOW DETAILS");
        btnShowDetails.setBounds(850, 467, 160, 34); 
        panelForm.add(btnShowDetails);
        btnShowDetails.addActionListener(e -> {
            String idMedicine = textFieldId.getText().trim();
            if (idMedicine.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter an ID.");
                return;
            }
            try (Connection conn =  DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                String sql = "SELECT * FROM medicine WHERE idMedicine = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, idMedicine);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    String details = "ID: " + rs.getString("idMedicine") + "\n" +
                                     "Name: " + rs.getString("Medicine_name") + "\n" +
                                     "Price: " + rs.getDouble("price") + "\n" +
                                     "Quantity: " + rs.getInt("Quantity") + "\n" +
                                     "Fabrication Date: " + rs.getString("fabDate") + "\n" +
                                     "Expiry Date: " + rs.getString("expDate") + "\n" +
                                     "Company: " + rs.getString("company") + "\n" +
                                     "Rack No: " + rs.getString("Rack_no");
                    JOptionPane.showMessageDialog(frame, details, "Medicine Details", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "No record found with ID " + idMedicine);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });


    }

    private void loadTableData() {
        DatabaseHelper dbHelper = new DatabaseHelper();
        try( Connection conn =  DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")){
            ResultSet rs = dbHelper.getMedicines();
            tableModel.setRowCount(0); // Clear the table
            while (rs.next()) {
                String id = rs.getString("idMedicine");
                String name = rs.getString("Medicine_name");
                String type=rs.getString("Medicine_Type");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("Quantity");
                String fabDate = rs.getString("fabDate");
                String expDate = rs.getString("expDate");
                String company = rs.getString("company");
                String rackNo = rs.getString("Rack_no");
                tableModel.addRow(new Object[]{id, name,type,price, quantity, fabDate, expDate, company, rackNo});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(frame, "Error loading data: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
    	Medicine window=new Medicine();
    	window.frame.setVisible(true);
    }
}
