package dataBase;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Main {
	public Main(){
        JFrame frame = new JFrame("Pharmacy Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10)); 
        frame.getContentPane().setBackground(new Color(25, 25, 112));
        JButton btnPharmacistManagement = new JButton("Pharmacist Management");
        JButton btnMedicineManagement = new JButton("Medicine Management");
        JButton btnSupplierDetails = new JButton("Supplier Details");
        JButton btnSalesChart = new JButton("Sales Chart");
        JButton btnReport = new JButton("Report");
        JButton btnPaymentDetails = new JButton("Payment Details");
        JButton btnInventoryManagement = new JButton("Inventory Management");
        Dimension buttonSize = new Dimension(200, 60); 
        btnPharmacistManagement.setPreferredSize(buttonSize);
        btnMedicineManagement.setPreferredSize(buttonSize);
        btnSupplierDetails.setPreferredSize(buttonSize);
        btnSalesChart.setPreferredSize(buttonSize);
        btnReport.setPreferredSize(buttonSize);
        btnPaymentDetails.setPreferredSize(buttonSize);
        btnInventoryManagement.setPreferredSize(buttonSize);
        Font buttonFont = new Font("Arial", Font.PLAIN, 12);
        btnPharmacistManagement.setFont(buttonFont);
        btnMedicineManagement.setFont(buttonFont);
        btnSupplierDetails.setFont(buttonFont);
        btnSalesChart.setFont(buttonFont);
        btnReport.setFont(buttonFont);
        btnPaymentDetails.setFont(buttonFont);
        btnInventoryManagement.setFont(buttonFont);
        btnPharmacistManagement.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new AddPharmacist();
        	}
        });
        btnMedicineManagement.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
            	Medicine window=new Medicine();
            	window.frame.setVisible(true);
        	}
        });
        btnSupplierDetails.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new SupplierForm();
        	}
        });
        btnSalesChart.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new SalesChart();
        	}
        });
        btnReport.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new SalesReport();
        	}
        });
        btnPaymentDetails.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                PaymentForm window = new PaymentForm();
                window.frame.setVisible(true);
        	}
        });
        btnInventoryManagement.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
            	MedicineInventory ap=new MedicineInventory();
            	ap.setVisible(true); 
        	}
        });
        btnPharmacistManagement.setForeground(Color.BLACK);
        btnMedicineManagement.setForeground(Color.BLACK);
        btnSupplierDetails.setForeground(Color.BLACK);
        btnSalesChart.setForeground(Color.BLACK);
        btnReport.setForeground(Color.BLACK);
        btnPaymentDetails.setForeground(Color.BLACK);
        btnInventoryManagement.setForeground(Color.BLACK);
        frame.add(btnPharmacistManagement);
        frame.add(btnMedicineManagement);
        frame.add(btnSupplierDetails);
        frame.add(btnSalesChart);
        frame.add(btnReport);
        frame.add(btnPaymentDetails);
        frame.add(btnInventoryManagement);
        frame.setVisible(true);
        frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));
	}
    public static void main(String[] args) {
    	new Main();
    }
}
