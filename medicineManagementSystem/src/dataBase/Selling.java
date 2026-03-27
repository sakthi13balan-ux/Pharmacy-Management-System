package dataBase;

import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.*;
import java.sql.Date;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.event .*;

public class Selling {

    JFrame frame;
    private JTextField billIdField, medicineNameField, quantityField;
    private JTextArea billArea;
    private JTable table;

    private List<BillItem> currentBillItems = new ArrayList<>();
    private double totalAmount = 0.0;
    private  JButton lateBillButton;
    private JLabel name;
    private JLabel ph;
    private JTextField nf;
    private JTextField pf;

    public static class BillItem {
        private int medicineId;
        private String name;
        private int quantity;
        private double price;

        public BillItem(int medicineId, String name, int quantity, double price) {
            this.medicineId = medicineId;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }
    }

    public Selling() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(0, 0, 128));
        frame.setTitle("Pharmacy Billing System");
        frame.setBounds(100, 10, 1190, 900);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JMenuBar menuBar = new JMenuBar();
        frame.setJMenuBar(menuBar);

        JMenu menu = new JMenu("Options");
        menu.setFont(new Font("Tahoma", Font.BOLD, 16));
        menuBar.add(menu);

        JMenuItem billHistoryMenuItem = new JMenuItem("Bill History");
        billHistoryMenuItem.setFont(new Font("Tahoma", Font.PLAIN, 14));
        menu.add(billHistoryMenuItem);

        billHistoryMenuItem.addActionListener(e -> showBillHistory());
        
        JPanel billingPanel = new JPanel();
        billingPanel.setBackground(new Color(245, 245, 245));
        billingPanel.setBounds(20, 20, 1130, 300);
        billingPanel.setBorder(BorderFactory.createTitledBorder("Billing Section"));
        billingPanel.setLayout(null);
        frame.getContentPane().add(billingPanel);

        JLabel lblBillId = new JLabel("Bill ID:");
        lblBillId.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblBillId.setBounds(20, 40, 100, 25);
        billingPanel.add(lblBillId);

        billIdField = new JTextField();
        billIdField.setBounds(197, 40, 200, 25);
        billingPanel.add(billIdField);
        
        name=new JLabel("Customer name:");
        name.setFont(new Font("Tahoma", Font.BOLD, 16));
        name.setBounds(470, 40, 200, 25);
        billingPanel.add(name);
        nf=new JTextField();
        nf.setBounds(660,40,200,25);
        billingPanel.add(nf);
        
        ph=new JLabel("Contact Number:");
        ph.setFont(new Font("Tahoma", Font.BOLD, 16));
        ph.setBounds(470, 92, 200, 25);
        billingPanel.add(ph);
        pf=new JTextField();
        pf.setBounds(660,92,200,25);
        billingPanel.add(pf);

        JLabel lblMedicineName = new JLabel("Medicine Name:");
        lblMedicineName.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblMedicineName.setBounds(20, 90, 150, 25);
        billingPanel.add(lblMedicineName);

        medicineNameField = new JTextField();
        medicineNameField.setBounds(197, 92, 200, 25);
        billingPanel.add(medicineNameField);

        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblQuantity.setBounds(20, 140, 100, 25);
        billingPanel.add(lblQuantity);

        quantityField = new JTextField();
        quantityField.setBounds(197, 142, 200, 25);
        billingPanel.add(quantityField);

        JButton addToBillButton = new JButton("Add to Bill");
        addToBillButton.setForeground(new Color(255, 255, 255));
        addToBillButton.setBackground(new Color(0, 0, 128));
        addToBillButton.setBounds(87, 200, 150, 30);
        billingPanel.add(addToBillButton);
        
        JButton clearButton = new JButton("Clear Bill");
        clearButton.setForeground(new Color(255, 255, 255));
        clearButton.setBackground(new Color(0, 0, 128));
        clearButton.setBounds(87, 240, 150, 30);
        billingPanel.add(clearButton);

        JButton saveBillButton = new JButton("Save Bill");
        saveBillButton.setForeground(new Color(255, 255, 255));
        saveBillButton.setBackground(new Color(0, 0, 128));
        saveBillButton.setBounds(375, 200, 150, 30);
        billingPanel.add(saveBillButton);

        JMenuItem i=new JMenuItem("Medicine Search");
        JPanel inventoryPanel = new JPanel();
        inventoryPanel.setBackground(new Color(245, 245, 245));
        inventoryPanel.setBounds(600, 20, 550, 300);
        inventoryPanel.setBorder(BorderFactory.createTitledBorder("Medicine Inventory"));
        inventoryPanel.setLayout(null);
        i.add(inventoryPanel);
        i.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
           	 JFrame Frame = new JFrame("Medicine Search");
             Frame.setSize(800, 600);
             Frame.add(i);
             Frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));
             Frame.setVisible(true);
        	}
        });

        JTextField searchField = new JTextField();
        searchField.setBounds(20, 30, 300, 25);
        inventoryPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        searchButton.setForeground(new Color(255, 255, 255));
        searchButton.setBackground(new Color(0, 0, 128));
        searchButton.setBounds(330, 30, 100, 25);
        inventoryPanel.add(searchButton);

        String[] columnNames = {"Medicine ID", "Name", "Price", "Quantity"};
        table = new JTable(new DefaultTableModel(new Object[][]{}, columnNames));
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 70, 500, 200);
        inventoryPanel.add(scrollPane);
        menu.add(i);

        JPanel billPreviewPanel = new JPanel();
        billPreviewPanel.setBackground(new Color(245, 245, 245));
        billPreviewPanel.setBounds(20, 340, 1130, 400);
        billPreviewPanel.setBorder(BorderFactory.createTitledBorder("Bill Preview"));
        billPreviewPanel.setLayout(null);
        frame.getContentPane().add(billPreviewPanel);

        billArea = new JTextArea();
        JScrollPane billScrollPane = new JScrollPane(billArea);
        billScrollPane.setBounds(20, 30, 1080, 340);
        billPreviewPanel.add(billScrollPane);
        
        lateBillButton = new JButton("Late Bill");
        lateBillButton.setForeground(new Color(255, 255, 255));
        lateBillButton.setBackground(new Color(0, 0, 128));
        lateBillButton.setBounds(375, 240, 150, 30);
        billingPanel.add(lateBillButton);
        lateBillButton.addActionListener(new ActionListener() {
        		public void actionPerformed(ActionEvent e) {
        	                 saveLateBill();
        	    }
        });
        addToBillButton.addActionListener(e -> addToBill());
        clearButton.addActionListener(e -> clearBill());
        saveBillButton.addActionListener(new ActionListener() {
    		public void actionPerformed(ActionEvent e) {
                saveBill();
                }
    		});

        frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));
        searchButton.addActionListener(e -> searchMedicines(searchField.getText()));
    }
    
    private void saveLateBill() {
        String billId = billIdField.getText();
        String name=nf.getText();
        String ph=pf.getText();
        double tot=0;;
        if (billId.isEmpty() || currentBillItems.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Bill ID or items missing!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
            String query = "INSERT INTO payment (cus_name,medicine_name, date, price, quantity, payment_status) VALUES (?,?, CURDATE(), ?, ?, 'Pending')";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            for (BillItem item : currentBillItems) {
            	tot=tot+item.price*item.quantity;
                ps.setString(2, item.name);
                ps.setDouble(3, item.price);
                ps.setInt(4, item.quantity);
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(frame, "Bill saved as pending!");
            String q="insert into pays (cus_name,ph_no,total_price,id) values(?,?,?,?)";
            PreparedStatement ps1 = con.prepareStatement(q);
            ps1.setString(1,name);
            ps1.setString(2, ph);
            ps1.setDouble(3, tot);
            ps1.setString(4, billId);
            ps1.execute();
            clearBill();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    private void addToBill() {
        String medicineName = medicineNameField.getText().trim();
        String quantityText = quantityField.getText().trim();
        String n=nf.getText().trim();
        String p=pf.getText().trim();

        if (medicineName.isEmpty() || quantityText.isEmpty() || n.isEmpty() || p.isEmpty() ) {
            JOptionPane.showMessageDialog(frame, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int quantity;
        int temp;
        try {
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Quantity must be a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(p.length()!=10) {
            JOptionPane.showMessageDialog(frame, "Phone no must be a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        	return;
        }
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
            String query = "SELECT idMedicine, price, Quantity FROM medicine WHERE Medicine_name = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, medicineName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int medicineId = rs.getInt("idMedicine");
                double price = rs.getDouble("price");
                int availableQuantity = rs.getInt("Quantity");

                if (quantity > availableQuantity) {
                    JOptionPane.showMessageDialog(frame, "Insufficient stock available!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                updateMedicineQuantity(medicineId, availableQuantity - quantity);
                currentBillItems.add(new BillItem(medicineId, medicineName, quantity, price * quantity));
                totalAmount += price * quantity;
                updateBillArea();
            } else {
                JOptionPane.showMessageDialog(frame, "Medicine not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private void saveBill() {
        String billId = billIdField.getText().trim();
        String n=nf.getText().trim();
        String p=pf.getText().trim();
        int pt=Integer.parseInt(p);
        if (billId.isEmpty() || currentBillItems.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Bill ID or items missing!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
            String query = "INSERT INTO Bill (BillID, TotalAmount) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, billId);
            ps.setDouble(2, totalAmount);
            ps.executeUpdate();

            for (BillItem item : currentBillItems) {
                String itemQuery = "INSERT INTO BillItems (BillID, cus_name,MedicineID, Quantity, Price,ph_no) VALUES (?, ?, ?, ?,?,?)";
                PreparedStatement itemPs = con.prepareStatement(itemQuery);
                itemPs.setString(1, billId);
                itemPs.setString(2, n);
                itemPs.setInt(3, item.medicineId);
                itemPs.setInt(4, item.quantity);
                itemPs.setDouble(5, item.price);
                itemPs.setInt(6, pt);
                itemPs.executeUpdate();
            }

            JOptionPane.showMessageDialog(frame, "Bill saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            String bill=billArea.getText();
            generatePDF(bill);
            clearBill();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateMedicineQuantity(int medicineId, int newQuantity) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
            String query = "UPDATE medicine SET Quantity = ? WHERE idMedicine = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, newQuantity);
            ps.setInt(2, medicineId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void updateBillArea() {
        StringBuilder billText = new StringBuilder();
        String n=nf.getText().trim();
        String p=pf.getText().trim();
        billText.append("===== Pharmacy Bill =====\n").append("\n");
        billText.append("Customer Name:").append("     ").append(n).append("\n");
        billText.append("Contact No:").append("             ").append(p).append("\n");
        billText.append("Date:").append("                       ").append(new Date(System.currentTimeMillis()) ).append("\n").append("\n");
        billText.append("Item\t"+"  "+"Quantity\t"+"  "+"Price ");
        billText.append("\n").append("\n");
        for (BillItem item : currentBillItems) {
            billText.append(item.name).append("\t").append("  ")
                    .append(item.quantity).append("\t").append("  ")
                    .append(String.format("%.2f", item.price)).append("\n");
        }
        billText.append("\nTotal: ").append(String.format("%.2f", totalAmount)).append("\n");
        billArea.setText(billText.toString());
    }
    

    private void searchMedicines(String searchText) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
            String query = "SELECT idMedicine, Medicine_name, price, Quantity FROM medicine WHERE Medicine_name LIKE ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "%" + searchText + "%");
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt("idMedicine"), rs.getString("Medicine_name"), rs.getDouble("price"), rs.getInt("Quantity")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    

    private void generatePDF(String reportContent) {
        Document document = new Document();
        try {
            String directory = "C:" + File.separator + "Users" + File.separator + "Sakthibalan M" +
                    File.separator + "OneDrive" + File.separator + "Documents" +
                    File.separator + "PharmacyManagement";
            File dir = new File(directory);
            if (!dir.exists()) {
                dir.mkdirs(); 
            }
            String fileName = directory + "Sales_Report_" + new Date(System.currentTimeMillis()) + ".pdf";
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();
            document.add(new Paragraph(reportContent));  
            JOptionPane.showMessageDialog(null, "Record downloaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (DocumentException | IOException e) {
            e.printStackTrace();
        } finally {
            document.close();  
        }
    }
    
    private void clearBill() {
        billIdField.setText("");
        medicineNameField.setText("");
        quantityField.setText("");
        currentBillItems.clear();
        totalAmount = 0.0;
        nf.setText("");
        pf.setText("");
        billArea.setText("");
    }

    private void showBillHistory() {
    	 JFrame historyFrame = new JFrame("Bill History");
         historyFrame.setSize(800, 600);
         historyFrame.setLocationRelativeTo(frame);
         historyFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
         historyFrame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));
         JTable billHistoryTable = new JTable();
         JScrollPane scrollPane = new JScrollPane(billHistoryTable);
         historyFrame.getContentPane().add(scrollPane);

         try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
             String query = "SELECT BillID, TotalAmount FROM Bill";
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery();

             DefaultTableModel model = new DefaultTableModel(new String[]{"Bill ID", "Total Amount"}, 0);
             while (rs.next()) {
                 model.addRow(new Object[]{rs.getString("BillID"), rs.getDouble("TotalAmount")});
             }

             billHistoryTable.setModel(model);
         } catch (SQLException e) {
             e.printStackTrace();
             JOptionPane.showMessageDialog(historyFrame, "Error fetching bill history!", "Error", JOptionPane.ERROR_MESSAGE);
         }

         historyFrame.setVisible(true);
     }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Selling window = new Selling();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
