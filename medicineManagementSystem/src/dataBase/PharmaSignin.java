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
		
		JLabel lblSiginUp = new JLabel("LOG IN");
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
                	frame.dispose();
                	JOptionPane.showMessageDialog(frame," login succesfull","Success",JOptionPane.INFORMATION_MESSAGE);
                   	new MainForm();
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
	
	public static void main(String[] args) {
        new PharmaSignin();
	}
}
