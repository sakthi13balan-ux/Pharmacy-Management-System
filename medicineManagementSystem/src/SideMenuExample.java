import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class SideMenuExample {
    private JFrame frame;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JPanel reportPanel, pharmacistPanel, salesPanel, medicinePanel;
    private JTable reportTable, medicineTable;
    private JTextField medicineNameField, medicineQuantityField, salesAmountField;

    // Sample data for medicine availability and sales
    private List<String[]> medicineData = new ArrayList<>();
    private List<String[]> salesData = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SideMenuExample().createAndShowGUI());
    }

    public void createAndShowGUI() {
        frame = new JFrame("Pharmacy Admin System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        // CardLayout to switch between different panels
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Create the panels for each functionality
        createReportPanel();
        createPharmacistPanel();
        createSalesPanel();
        createMedicinePanel();

        // Create the menu bar
        JMenuBar menuBar = createMenuBar();

        // Set the layout of the frame
        frame.setJMenuBar(menuBar);
        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Create the menus
        JMenu manageMenu = new JMenu("Manage");
        JMenuItem reportsMenuItem = new JMenuItem("View Reports");
        JMenuItem managePharmacistsMenuItem = new JMenuItem("Manage Pharmacists");
        JMenuItem addSalesMenuItem = new JMenuItem("Add Sales");
        JMenuItem checkMedicinesMenuItem = new JMenuItem("Check Medicines");

        // Add actions to menu items
        reportsMenuItem.addActionListener(e -> cardLayout.show(mainPanel, "Reports"));
        managePharmacistsMenuItem.addActionListener(e -> cardLayout.show(mainPanel, "Pharmacists"));
        addSalesMenuItem.addActionListener(e -> cardLayout.show(mainPanel, "Sales"));
        checkMedicinesMenuItem.addActionListener(e -> cardLayout.show(mainPanel, "Medicines"));

        // Add items to menu
        manageMenu.add(reportsMenuItem);
        manageMenu.add(managePharmacistsMenuItem);
        manageMenu.add(addSalesMenuItem);
        manageMenu.add(checkMedicinesMenuItem);

        // Add menu to menu bar
        menuBar.add(manageMenu);

        return menuBar;
    }

    private void createReportPanel() {
        reportPanel = new JPanel(new BorderLayout());
        reportPanel.setName("Reports");

        // Create a table to display reports (mocked data)
        String[] columns = {"Date", "Medicine", "Quantity Sold", "Total Sales"};
        String[][] data = {
            {"2024-11-01", "Aspirin", "10", "$100"},
            {"2024-11-02", "Paracetamol", "5", "$50"}
        };
        reportTable = new JTable(data, columns);
        reportPanel.add(new JScrollPane(reportTable), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh Report");
        refreshButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Report refreshed."));
        reportPanel.add(refreshButton, BorderLayout.SOUTH);

        mainPanel.add(reportPanel, "Reports");
    }

    private void createPharmacistPanel() {
        pharmacistPanel = new JPanel();
        pharmacistPanel.setName("Pharmacists");
        pharmacistPanel.setLayout(new BoxLayout(pharmacistPanel, BoxLayout.Y_AXIS));

        JLabel pharmacistLabel = new JLabel("Manage Pharmacists");
        JTextField pharmacistNameField = new JTextField(15);
        JButton addPharmacistButton = new JButton("Add Pharmacist");
        addPharmacistButton.addActionListener(e -> {
            String name = pharmacistNameField.getText();
            if (!name.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Pharmacist " + name + " added.");
                pharmacistNameField.setText("");
            } else {
                JOptionPane.showMessageDialog(frame, "Please enter a name.");
            }
        });

        pharmacistPanel.add(pharmacistLabel);
        pharmacistPanel.add(new JLabel("Pharmacist Name:"));
        pharmacistPanel.add(pharmacistNameField);
        pharmacistPanel.add(addPharmacistButton);

        mainPanel.add(pharmacistPanel, "Pharmacists");
    }

    private void createSalesPanel() {
        salesPanel = new JPanel();
        salesPanel.setName("Sales");

        // Input fields for sales
        salesPanel.setLayout(new GridLayout(4, 2));
        salesPanel.add(new JLabel("Medicine Name:"));
        medicineNameField = new JTextField(15);
        salesPanel.add(medicineNameField);

        salesPanel.add(new JLabel("Quantity Sold:"));
        medicineQuantityField = new JTextField(10);
        salesPanel.add(medicineQuantityField);

        salesPanel.add(new JLabel("Sale Amount:"));
        salesAmountField = new JTextField(10);
        salesPanel.add(salesAmountField);

        JButton addSaleButton = new JButton("Add Sale");
        addSaleButton.addActionListener(e -> {
            String medicineName = medicineNameField.getText();
            String quantity = medicineQuantityField.getText();
            String amount = salesAmountField.getText();

            if (!medicineName.isEmpty() && !quantity.isEmpty() && !amount.isEmpty()) {
                salesData.add(new String[]{medicineName, quantity, amount});
                JOptionPane.showMessageDialog(frame, "Sale added for " + medicineName);
                medicineNameField.setText("");
                medicineQuantityField.setText("");
                salesAmountField.setText("");
            } else {
                JOptionPane.showMessageDialog(frame, "Please fill all fields.");
            }
        });

        salesPanel.add(addSaleButton);
        mainPanel.add(salesPanel, "Sales");
    }

    private void createMedicinePanel() {
        medicinePanel = new JPanel(new BorderLayout());
        medicinePanel.setName("Medicines");

        // Table to show medicines (mocked data)
        String[] columns = {"Medicine Name", "Quantity Available"};
        medicineData.add(new String[]{"Aspirin", "100"});
        medicineData.add(new String[]{"Paracetamol", "50"});

        String[][] data = new String[medicineData.size()][2];
        for (int i = 0; i < medicineData.size(); i++) {
            data[i] = medicineData.get(i);
        }

        medicineTable = new JTable(data, columns);
        medicinePanel.add(new JScrollPane(medicineTable), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh Medicines");
        refreshButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Medicines refreshed."));
        medicinePanel.add(refreshButton, BorderLayout.SOUTH);

        mainPanel.add(medicinePanel, "Medicines");
    }
}


