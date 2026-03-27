package dataBase;
import javax.swing.JFrame;

import java.sql.*;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import javax.swing.JComboBox;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

import dataBase.Medicine.DatabaseHelper;

import java.awt.event.*;
public class PharmaSignin {

	private JFrame frame;
	private JTextField textField;
	private JPasswordField textField_1;
	private JLabel errorlabel;
	private JFrame frame1;
	
	public PharmaSignin() {
		frame = new JFrame();
		frame.setBounds(100, 100, 771, 662);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));
		
		JPanel panel = new JPanel();
		panel.setBackground(UIManager.getColor("Button.light"));
		panel.setBounds(0, 0, 760, 626);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblSiginUp = new JLabel("LOGIN IN");
		lblSiginUp.setForeground(new Color(0, 0, 139));
		lblSiginUp.setFont(new Font("Segoe UI Black", Font.BOLD, 24));
		lblSiginUp.setBounds(383, 64, 125, 54);
		panel.add(lblSiginUp);
		
		JLabel lblNewLabel = new JLabel("USER NAME :");
		lblNewLabel.setForeground(new Color(0, 0, 139));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(286, 195, 143, 31);
		panel.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(467, 197, 247, 35);
		panel.add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("PASSWORD :");
		lblNewLabel_1.setForeground(new Color(0, 0, 139));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1.setBounds(286, 307, 143, 24);
		panel.add(lblNewLabel_1);
		
		textField_1 = new JPasswordField();
		textField_1.setBounds(467, 288, 247, 36);
		panel.add(textField_1);
		textField_1.setColumns(10);
		
		JButton btnNewButton = new JButton("SUBMIT");
		btnNewButton.setForeground(new Color(0, 0, 139));
		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton.setBounds(286, 429, 131, 31);
		panel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("CLEAR");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textField.setText("");
				textField_1.setText("");
			}
		});
		btnNewButton_1.setBackground(new Color(255, 255, 255));
		btnNewButton_1.setForeground(new Color(0, 0, 139));
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1.setBounds(523, 429, 137, 31);
		panel.add(btnNewButton_1);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(0, 0, 139));
		panel_1.setBounds(10, 10, 266, 606);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("PHARMACY");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblNewLabel_2.setBounds(28, 225, 190, 39);
		panel_1.add(lblNewLabel_2);
		
		JLabel lblNewLabel_2_1 = new JLabel("MANAGEMENT");
		lblNewLabel_2_1.setForeground(Color.WHITE);
		lblNewLabel_2_1.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblNewLabel_2_1.setBounds(28, 274, 190, 39);
		panel_1.add(lblNewLabel_2_1);
		
		errorlabel=new JLabel("");
		errorlabel.setBounds(300,360,400,50);	
		errorlabel.setForeground(Color.RED);
		errorlabel.setFont(new Font("Tahoma", Font.HANGING_BASELINE, 16));
		panel.add(errorlabel);
		
		ActionListener l = new ActionListener() {
			public void actionPerformed(ActionEvent e ){
				String name=textField.getText();
				String passwd=textField_1.getText();
				if(name.isEmpty() || passwd.isEmpty()) {
					errorlabel.setText("ERROR:Enter username and password");
					return;
				}
                int i=check(name,passwd);
                if(i==-1) {
                	JOptionPane.showMessageDialog(frame, "Invalid user","Error",JOptionPane.ERROR_MESSAGE);
                }
                else if(i==1) {
                	Medicine window=new Medicine();
                	window.frame.setVisible(true);
                	
                	JOptionPane.showMessageDialog(frame," login succesfull","Success",JOptionPane.INFORMATION_MESSAGE);
                }
                else {
                	errorlabel.setText("error:Invalid password!");
                }
			}
			
		};
		btnNewButton.addActionListener(l);
        textField_1.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
         	   errorlabel.setText(" ");
            }
            @Override
            public void removeUpdate(DocumentEvent e) {
          	   errorlabel.setText(" ");
            }
            @Override
 		   public void changedUpdate(DocumentEvent e) {
          	   errorlabel.setText(" ");
            }

         });
		frame.setVisible(true);
	}
	public int check(String n,String p) {
		String iscorrect=null;
		try(Connection conn=DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")){
			String query="select *from login where user_name=?";
			PreparedStatement ps=conn.prepareStatement(query);
			ps.setString(1,n);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				iscorrect=rs.getString("passwd").trim();
			}			
		}
		catch(SQLException e) {
			System.out.println(e);
		}
		if(iscorrect==null) {
			return -1;
		}
		else if(iscorrect.equals(p)) {
			return 1;
		}
		return -2;
	}
	
	
	
	
	
	static class Medicine {

    private JFrame frame;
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

    public class DatabaseHelper {
        private static final String URL = "jdbc:mysql://localhost/PHARMACY1";
        private static final String USER = "sakthibalan";
        private static final String PASSWORD = "Sakthi*13";

        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }

        public void insertMedicine(String idMedicine, String name, double price, int quantity, String fabDate, String expDate, String company, String rackNo) {
            try (Connection conn =  DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                String sql = "INSERT INTO medicine (idMedicine, Medicine_name, price, Quantity, fabDate, expDate, company, Rack_no) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, idMedicine);
                stmt.setString(2, name);
                stmt.setDouble(3, price);
                stmt.setInt(4, quantity);
                stmt.setString(5, fabDate);
                stmt.setString(6, expDate);
                stmt.setString(7, company);
                stmt.setString(8, rackNo);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Record inserted successfully.");
                loadTableData();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        }

        public void updateMedicine(String idMedicine, String name, double price, int quantity, String fabDate, String expDate, String company, String rackNo) {
            try (Connection conn =  DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                String sql = "UPDATE medicine SET Medicine_name=?, price=?, Quantity=?, fabDate=?, expDate=?, company=?, Rack_no=? WHERE idMedicine=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                
                stmt.setString(1, name);
                stmt.setDouble(2, price);
                stmt.setInt(3, quantity);
                stmt.setString(4, fabDate);
                stmt.setString(5, expDate);
                stmt.setString(6, company);
                stmt.setString(7, rackNo);
                stmt.setString(8, idMedicine);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Record updated successfully.");
                loadTableData();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        }

        public void deleteMedicine(String idMedicine) {
            try (Connection conn =  DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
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
        frame.setBounds(100, 100, 1291, 873);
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

        JLabel lblFabDate = new JLabel("FAB DATE:");
        lblFabDate.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblFabDate.setForeground(new Color(0, 0, 139));
        lblFabDate.setBounds(575, 160, 137, 23);
        panelForm.add(lblFabDate);

        textFieldFabDate = new JTextField();
        textFieldFabDate.setBounds(784, 157, 185, 28);
        panelForm.add(textFieldFabDate);

        JLabel lblExpDate = new JLabel("EXP DATE:");
        lblExpDate.setForeground(new Color(0, 0, 139));
        lblExpDate.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblExpDate.setBounds(575, 235, 137, 23);
        panelForm.add(lblExpDate);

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

        tableModel = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "Name", "Price", "Quantity", "Fab Date", "Exp Date", "Company", "Rack No"});
        table = new JTable(tableModel);
        scrollPane.setViewportView(table);

        DatabaseHelper dbHelper = new DatabaseHelper();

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

            // Validation
            if (idMedicine.isEmpty() || name.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty() || fabDate.isEmpty() || expDate.isEmpty() || rackNo.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "All fields must be filled out.");
                return;
            }

            try {
                double price = Double.parseDouble(priceStr);
                int quantity = Integer.parseInt(quantityStr);
                dbHelper.insertMedicine(idMedicine, name, price, quantity, fabDate, expDate, company, rackNo);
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

        // Validation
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
                    dbHelper.updateMedicine(idMedicine, name, price, quantity, fabDate, expDate, company, rackNo);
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

        // Clear button action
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

            // Validation
            if (idMedicine.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter an ID.");
                return;
            }

            // Fetch and display details in a dialog
            try (Connection conn =  DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
                String sql = "SELECT * FROM medicine WHERE idMedicine = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, idMedicine);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    // Collect all medicine details
                    String details = "ID: " + rs.getString("idMedicine") + "\n" +
                                     "Name: " + rs.getString("Medicine_name") + "\n" +
                                     "Price: " + rs.getDouble("price") + "\n" +
                                     "Quantity: " + rs.getInt("Quantity") + "\n" +
                                     "Fabrication Date: " + rs.getString("fabDate") + "\n" +
                                     "Expiry Date: " + rs.getString("expDate") + "\n" +
                                     "Company: " + rs.getString("company") + "\n" +
                                     "Rack No: " + rs.getString("Rack_no");

                    // Display details in a JOptionPane dialog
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
                double price = rs.getDouble("price");
                int quantity = rs.getInt("Quantity");
                String fabDate = rs.getString("fabDate");
                String expDate = rs.getString("expDate");
                String company = rs.getString("company");
                String rackNo = rs.getString("Rack_no");
                tableModel.addRow(new Object[]{id, name, price, quantity, fabDate, expDate, company, rackNo});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(frame, "Error loading data: " + e.getMessage());
        }
    }

   
}

	public static void main(String[] args) {
        new PharmaSignin();
	}
}
