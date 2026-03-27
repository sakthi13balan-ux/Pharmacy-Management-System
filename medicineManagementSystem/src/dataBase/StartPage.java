package dataBase;
import javax.swing.JFrame;
import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import java.awt.Font;
import java.awt.Toolkit;
import javax.swing.JComboBox;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.event.*;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
public class StartPage {
	private JFrame frame;
	public StartPage() {
		frame = new JFrame();
		frame.setTitle("Pharmacy management system");
		frame.getContentPane().setBackground(new Color(0, 0, 139));
		frame.setBackground(new Color(255, 255, 255));
		frame.setBounds(100, 100, 813, 513);
		frame.getContentPane().setLayout(null);
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));
		JLabel welcome = new JLabel("WELCOME TO PHARMACY MANAGEMENT");
		welcome.setForeground(new Color(255, 255, 255));
		welcome.setBackground(new Color(0, 0, 128));
		welcome.setFont(new Font("Arial Black", Font.BOLD, 30));
		welcome.setBounds(41, 34, 728, 58);
		frame.getContentPane().add(welcome);
		JLabel label1 = new JLabel("Please enter your role");
		label1.setBackground(Color.RED);
		label1.setForeground(new Color(255, 255, 255));
		label1.setFont(new Font("Arial Black", Font.BOLD, 28));
		label1.setBounds(185, 172, 381, 38);
		frame.getContentPane().add(label1);
		JComboBox<String> role = new JComboBox<>();
		role.addItem("biller");
		role.addItem("pharmacist");
		role.addItem("admin");
		role.setBounds(250, 256, 243, 31);
		frame.getContentPane().add(role);
		JButton confirmButton = new JButton("Confirm");
		confirmButton.setForeground(new Color(0, 0, 139));
		confirmButton.setFont(new Font("Tahoma", Font.BOLD, 24));
		confirmButton.setBackground(new Color(255, 255, 255));
		confirmButton.setBounds(294, 342, 157, 58);
		frame.getContentPane().add(confirmButton);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);	
		confirmButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                String selectedRole= role.getSelectedItem().toString();
                if(selectedRole=="biller") {
                   EventQueue.invokeLater(() -> {
                        try {
                            Selling window = new Selling();
                            window.frame.setVisible(true);
                        } catch (Exception e1) {
                            e1.printStackTrace();
                        }
                    });
                   frame.dispose();
                }
                else if(selectedRole=="pharmacist") {
                	frame.dispose();
                	new PharmaSignin();
                }
                else {
                	frame.dispose();
                	new AdminLogin();
                }
			}
		});
		frame.setVisible(true);
	}

	public static void main(String[] args) {
		new StartPage();
	}

}
