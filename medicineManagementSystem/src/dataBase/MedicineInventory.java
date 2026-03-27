package dataBase;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.sql.*;
import java.awt.*;
import java.awt.event.*;
public class MedicineInventory extends JFrame {

    private static final String DB_URL = "jdbc:mysql://localhost/pharmacy1";
    private static final String USER = "sakthibalan";
    private static final String PASSWORD = "Sakthi*13";

    private JTable allMedicinesTable, lowStockTable, expiredMedicinesTable;

    public MedicineInventory() {
        setTitle("Medicine Inventory");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1));
        setBackground(new Color(0, 0, 139));
        setForeground(new Color(0, 0, 139));
        
        allMedicinesTable = new JTable();
        lowStockTable = new JTable();
        expiredMedicinesTable = new JTable();

        panel.add(createTablePanel("All Medicines", allMedicinesTable));
        panel.add(createTablePanel("Expired Medicines", expiredMedicinesTable));
        panel.add(createTablePanel("Low Stock Medicines", lowStockTable));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        JButton backButton = new JButton("Back to pharmacist");
        JButton back = new JButton("Back to Admin ");
        JButton medicineManagementButton = new JButton("Medicine Management");
        buttonPanel.add(backButton);
        buttonPanel.add(back);
        buttonPanel.add(medicineManagementButton);
        
        medicineManagementButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
            	Medicine window=new Medicine();
            	window.frame.setVisible(true);
        	}
        });
        
        back.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		setVisible(false);
        		new AdminLogin();
        	}
        });
        
        backButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		setVisible(false);
        		new MainForm();
        	}
        });
        
        panel.add(buttonPanel);

        add(panel);

        loadAllMedicines();
        loadLowStockMedicines();
        loadExpiredMedicines();
    }

    private JPanel createTablePanel(String label, JTable table) {
        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        tablePanel.add(new JLabel(label, JLabel.CENTER), BorderLayout.NORTH);
        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);
        return tablePanel;
    }

    private void loadAllMedicines() {
        String query = "SELECT * FROM medicine";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(metaData.getColumnName(i));
            }

            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                model.addRow(row);
            }
            allMedicinesTable.setModel(model);
            adjustTableColumnWidths(allMedicinesTable);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadLowStockMedicines() {
        String query = "SELECT * FROM medicine WHERE Quantity < 20";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(metaData.getColumnName(i));
            }

            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                model.addRow(row);
            }
            lowStockTable.setModel(model);
            adjustTableColumnWidths(lowStockTable);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadExpiredMedicines() {
        String query = "SELECT * FROM medicine WHERE expDate < CURDATE()";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(metaData.getColumnName(i));
            }

            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                model.addRow(row);
            }
            expiredMedicinesTable.setModel(model);
            adjustTableColumnWidths(expiredMedicinesTable);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void adjustTableColumnWidths(JTable table) {
        for (int column = 0; column < table.getColumnCount(); column++) {
            TableColumn tableColumn = table.getColumnModel().getColumn(column);
            int preferredWidth = 0;
            for (int row = 0; row < table.getRowCount(); row++) {
                int width = table.getCellRenderer(row, column).getTableCellRendererComponent(table, table.getValueAt(row, column), false, false, row, column).getPreferredSize().width;
                preferredWidth = Math.max(preferredWidth, width);
            }
            tableColumn.setPreferredWidth(preferredWidth + 10);
        }
    }

    public static void main(String[] args) {
    	MedicineInventory ap=new MedicineInventory();
    	ap.setVisible(true); 
    	}
}

