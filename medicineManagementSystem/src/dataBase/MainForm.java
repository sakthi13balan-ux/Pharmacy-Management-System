package dataBase;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainForm {
	public MainForm() {
        JFrame frame = new JFrame("Medicine Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);  
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(25, 25, 112));
        frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));

        JButton btnMedicineManagement = new JButton("Medicine Management");
        JButton btnAssistCustomer = new JButton("Assist Customer");
        JButton btnReturnMedicines = new JButton("Return Medicines");
        JButton btnInventoryManagement = new JButton("Inventory Management");
        Font buttonFont = new Font("Arial", Font.PLAIN, 16);
        btnMedicineManagement.setFont(buttonFont);
        btnAssistCustomer.setFont(buttonFont);
        btnReturnMedicines.setFont(buttonFont);
        btnInventoryManagement.setFont(buttonFont);
        
        btnMedicineManagement.setForeground(Color.BLACK);
        btnAssistCustomer.setForeground(Color.BLACK);
        btnReturnMedicines.setForeground(Color.BLACK);
        btnInventoryManagement.setForeground(Color.BLACK);
        btnMedicineManagement.setBounds(50, 30, 300, 40);
        btnAssistCustomer.setBounds(50, 80, 300, 40);
        btnReturnMedicines.setBounds(50, 130, 300,40);
        btnInventoryManagement.setBounds(50, 180, 300, 40); 
        frame.add(btnMedicineManagement);
        frame.add(btnAssistCustomer);
        frame.add(btnReturnMedicines);
        frame.add(btnInventoryManagement);
        frame.setVisible(true);
        btnMedicineManagement.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	Medicine window=new Medicine();
            	window.frame.setVisible(true);
            }
        });
        btnAssistCustomer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                EventQueue.invokeLater(() -> {
                    try {
                        Selling window = new Selling();
                        window.frame.setVisible(true);
                    } catch (Exception e1) {
                        e1.printStackTrace();
                    }
                });
            }
        });
        btnReturnMedicines.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ReturnForm window = new ReturnForm();
                window.frame.setVisible(true);
            }
        });
        btnInventoryManagement.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	MedicineInventory ap=new MedicineInventory();
            	ap.setVisible(true);
            }
        });
	}
    public static void main(String[] args) {
    	new MainForm();
    }
}
