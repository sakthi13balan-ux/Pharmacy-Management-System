package dataBase;
import java.awt.Color;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.Font;
import java.awt.Toolkit;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class AddPharmacist {
	private JFrame frame;
	private final JTextField IDField = new JTextField();
	private JTextField nameField;
	private JTextField addrField;
	private JTextField phField;
	private JTextField expField;
	private JButton fetchButton;
	private JLabel error; 

	public static void main(String[] args) {
		new AddPharmacist();
	}

	public AddPharmacist() {
		initialize();
		
        nameField.getDocument().addDocumentListener(new DocumentListener() {
           @Override
           public void insertUpdate(DocumentEvent e) {
        	   validateInput();
           }
           @Override
           public void removeUpdate(DocumentEvent e) {
               validateInput();
           }
           @Override
		   public void changedUpdate(DocumentEvent e) {
           
           }
           private void validateInput() {
               String text = nameField.getText();
               if (text.matches(".*\\d.*")) {
                   SwingUtilities.invokeLater(() -> {
                        nameField.setText("");
                        error.setText("Error:Name should not contains digits");
                        nameField.requestFocus(); 
                   });
               }
               else {
            	   error.setText(" ");
               }
           }
        });
        phField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
         	   validateInput();
            }
            @Override
            public void removeUpdate(DocumentEvent e) {
                validateInput();
            }
            @Override
 		   public void changedUpdate(DocumentEvent e) {
            
            }
            private void validateInput() {
                String text = phField.getText();
                if (!text.matches("\\d*") || text.length() > 10) {
                    SwingUtilities.invokeLater(() -> {
                        phField.setText("");
                        error.setText("Error: Phone number should consist of up to 10 digits and should not contain string.");
                        phField.requestFocus();
                    });
                } else if (text.length() == 10 && !text.matches("\\d{10}")) {
                    SwingUtilities.invokeLater(() -> {
                        phField.setText("");
                        error.setText("Error: Phone number must be exactly 10 digits.");
                        phField.requestFocus();
                    });
                } 
                else {
                	error.setText(" ");
                }
            }

         });
        
        expField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
         	   validateInput2();
            }
            @Override
            public void removeUpdate(DocumentEvent e) {
                validateInput2();
            }
            @Override
 		   public void changedUpdate(DocumentEvent e) {
            
            }
            private void validateInput2() {
                String text = expField.getText();
                if (!text.matches("\\d*")) {
                    SwingUtilities.invokeLater(() -> {
                        error.setText("Error: Experience should consist of digits only.");
                        expField.requestFocus(); 
                    });
                } else {
                    error.setText(""); 
                }
            }

         });
        
       
	}
	
	private void initialize() {
		frame = new JFrame();
		frame.setBackground(new Color(0,0,139));
		frame.getContentPane().setBackground(new Color(25, 25, 112));
		frame.setForeground(Color.WHITE);
		frame.getContentPane().setForeground(new Color(192, 192, 192));
		frame.setBounds(100, 100, 980, 678);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Sakthibalan M\\OneDrive\\Pictures\\Saved Pictures\\pharmacy.png"));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setForeground(new Color(0,0,139));
		panel.setBounds(68, 92, 851, 523);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel IDLabel = new JLabel("ID");
		IDLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		IDLabel.setBounds(54, 39, 127, 21);
		panel.add(IDLabel);
		IDField.setBounds(139, 38, 227, 32);
		panel.add(IDField);
		IDField.setColumns(10);
		
		JLabel nameLabel = new JLabel("NAME");
		nameLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		nameLabel.setBounds(33, 93, 148, 42);
		panel.add(nameLabel);
		
		nameField = new JTextField();
		nameField.setBounds(139, 101, 227, 32);
		panel.add(nameField);
		nameField.setColumns(10);
		
		JLabel addrLabel = new JLabel("ADDRESS");
		addrLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		addrLabel.setBounds(10, 176, 100, 32);
		panel.add(addrLabel);
		
		addrField = new JTextField();
		addrField.setBounds(139, 176, 227, 32);
		panel.add(addrField);
		addrField.setColumns(10);
		
		JLabel phLabel = new JLabel("PHONE NO:");
		phLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		phLabel.setBounds(482, 39, 107, 31);
		panel.add(phLabel);
		
		phField = new JTextField();
		phField.setBounds(627, 38, 165, 32);
		panel.add(phField);
		phField.setColumns(10);
		
		JLabel expLabel = new JLabel("experience:");
		expLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		expLabel.setBounds(482, 119, 117, 31);
		panel.add(expLabel);
		
		expField = new JTextField();
		expField.setBounds(627, 118, 165, 32);
		panel.add(expField);
		expField.setColumns(10);

		JButton addButton = new JButton("ADD");
		addButton.setForeground(Color.WHITE);
		addButton.setBackground(Color.BLUE);
		addButton.setFont(new Font("Tahoma", Font.BOLD, 25));
		addButton.setBounds(20, 331, 114, 42);
		panel.add(addButton);
		
		JButton delButton = new JButton("DELETE");
		delButton.setFont(new Font("Tahoma", Font.BOLD, 25));
		delButton.setBackground(Color.BLUE);
		delButton.setForeground(Color.WHITE);
		delButton.setBounds(180, 331, 140, 42);
		panel.add(delButton);
		
		JButton updateButton = new JButton("UPDATE");
		updateButton.setForeground(Color.WHITE);
		updateButton.setBackground(Color.BLUE);
		updateButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		updateButton.setBounds(370, 331, 120, 42);
		panel.add(updateButton);
		
		JButton clearButton = new JButton("CLEAR");
		clearButton.setBackground(Color.BLUE);
		clearButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		clearButton.setForeground(Color.white);
		clearButton.setBounds(689, 331, 100, 38);
		panel.add(clearButton);
		
	    fetchButton = new JButton("fetch");
		fetchButton.setBackground(Color.BLUE);
		fetchButton.setFont(new Font("Tahoma", Font.BOLD, 25));
		fetchButton.setForeground(Color.white);
		fetchButton.setBounds(524, 331, 127, 38);
		panel.add(fetchButton);
		
		
		JLabel txtrPharmacist = new JLabel();
		txtrPharmacist.setBackground(Color.LIGHT_GRAY);
		txtrPharmacist.setForeground(Color.white);
		txtrPharmacist.setFont(new Font("Arial Black", Font.BOLD, 35));
		txtrPharmacist.setText("PHARMACIST ");
		txtrPharmacist.setBounds(321, 21, 308, 44);
		frame.getContentPane().add(txtrPharmacist);
		frame.setTitle("medicine management system");
		
		error=new JLabel(" ");
		error.setBounds(104,248,450,80);
		error.setForeground(Color.RED);
		panel.add(error);
		
		JLabel erl;
		delButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id=IDField.getText();
				if(id.isEmpty()) {
					error.setText("ERROR:All fields must be filled to add!");
					return;
				}
				else {
					delete(id);
					JOptionPane.showMessageDialog(frame, "deletion successfull", "Success", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		
		addButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id=IDField.getText();
				String name=nameField.getText();
				String addr=addrField.getText();
				String ph=phField.getText();
				String Sexp=expField.getText();
				if(id.isEmpty() || name.isEmpty() || addr.isEmpty() || ph.isEmpty() || Sexp.isEmpty()) {
					error.setText("ERROR:All fields must be filled to add!");
					return;
				}
				if(ph.length()!=10) {
					error.setText("ERROR:Ph no should be exactly 10 digits!");
					return;
				}
				int exp=Integer.parseInt(Sexp);
				JFrame f2=new JFrame();
				JLabel user=new JLabel("USER NAME");
				JLabel passwd=new JLabel("PASSWORD");
				JLabel confirm=new JLabel("CONFIRM PASSWORD");
				JTextField userField=new JTextField();
				JPasswordField passwdField=new JPasswordField();
				JPasswordField confirmField=new JPasswordField();
				
				
				JLabel title=new JLabel("create a login to complete add user");
				title.setBounds(180,10,500,44);
				title.setFont(new Font("Tahoma", Font.BOLD, 25));
				title.setForeground(Color.WHITE);
				f2.getContentPane().add(title);

				user.setFont(new Font("Tahoma", Font.BOLD, 20));
				user.setBounds(20, 101, 127, 21);
				f2.getContentPane().add(user);
				userField.setBounds(200, 101, 227, 32);
				f2.getContentPane().add(userField);
				userField.setColumns(10);
				userField.setText(name);
				userField.setEditable(false);
				user.setForeground(Color.WHITE);
				
				passwd.setFont(new Font("Tahoma", Font.BOLD, 18));
				passwd.setBounds(20, 176, 148, 42);
				passwd.setForeground(Color.WHITE);
				f2.getContentPane().add(passwd);

				passwdField.setBounds(200, 176, 227, 32);
				f2.getContentPane().add(passwdField);
				passwdField.setColumns(10);
				
				confirm.setFont(new Font("Tahoma", Font.BOLD, 15));
				confirm.setBounds(20, 250, 190, 32);
				confirm.setForeground(Color.WHITE);
				f2.getContentPane().add(confirm);
				

				confirmField.setBounds(200, 250, 227, 32);
				f2.getContentPane().add(confirmField);
				confirmField.setColumns(10);
				
				JLabel storeLabel=new JLabel("Work store");
				storeLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
				storeLabel.setBounds(20,320, 127, 21);
				storeLabel.setForeground(Color.WHITE);
				f2.getContentPane().add(storeLabel);
				
				JLabel erl=new JLabel(" ");
				erl.setBounds(20,360,500,50);
				erl.setForeground(Color.RED);
				f2.getContentPane().add(erl);
				JButton add=new JButton("add");
				add.setBounds(200,410,120,60);
				add.setFont(new Font("Tahoma", Font.BOLD, 25));
				f2.getContentPane().add(add);
				
				JComboBox<String> store = new JComboBox<>();
				store.addItem("pharmacy1");
				store.addItem("pharmacist2");
				store.addItem("pharmacist3");
				store.setBounds(200, 320, 243, 31);
				f2.getContentPane().add(store);

				f2.setTitle("pharmacist sign in");
				f2.setSize(500,600);
				f2.setBackground(Color.LIGHT_GRAY);
				f2.getContentPane().setBackground(new Color(0,0,139));
				f2.setForeground(Color.WHITE);
				f2.getContentPane().setForeground(new Color(192, 192, 192));
				f2.setBounds(100, 100, 890, 566);
				frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				f2.getContentPane().setLayout(null);
				f2.setVisible(true);
				
				
				add.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						String p1=passwdField.getText();
						String p2=confirmField.getText();
		                String selectedStore = store.getSelectedItem().toString();
						if(p1.isEmpty() || p2.isEmpty()) {
							erl.setText("Password shoud be type!");
							return;
						}
						if(p1.equals(p2)) {
							insert(id,name,addr,ph,exp,selectedStore);
							login(name,p1);
							JOptionPane.showMessageDialog(f2, "insertion successfull", "Success", JOptionPane.INFORMATION_MESSAGE);
		                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		                    f2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
						}
						else {
							erl.setText("Error:password in both are not matched");
						}
					    String passwd=p1;
					    if (passwd.length() < 8) {
					        erl.setText("Password Condition violated: Must have a minimum of 8 characters");
					        return ;
					    }

					    boolean hasUpperCase = false;
					    boolean hasDigit = false;
					    boolean hasLowerCase=false;

					    for (int i = 0; i < passwd.length(); i++) {
					        char t = passwd.charAt(i);
					        if (Character.isUpperCase(t)) {
					            hasUpperCase = true;
					        }
					       if (Character.isLowerCase(t))
					       { 
					    	   hasLowerCase = true;
					       }
					        if (Character.isDigit(t)) {
					            hasDigit = true;
					        }
					    }

					    if (!hasUpperCase) {
					        erl.setText("Password Condition violated: Must have at least one uppercase letter");
					        return ;
					    }
					    if (!hasLowerCase) {
					        erl.setText("Password Condition violated: Must have at least one lowercase letter");
					        return ;
					    }

					    if (!hasDigit) {
					        erl.setText("Password Condition violated: Must have at least one digit");
					        return ;
					    }
					}
				});
				
		        userField.addFocusListener(new FocusAdapter() {
		        	public void focusGained(FocusEvent e) {
		        		erl.setText("User id must be your name it can't changed");
		        	}
		        	public void focusLost(FocusEvent e) {
		        		erl.setText(" ");
		        	}
		        });
	
			}
		});
        fetchButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
				JLabel erl=new JLabel(" ");
				erl.setBounds(20,280,500,50);
				erl.setForeground(Color.RED);
				panel.add(erl);
        		String idf=IDField.getText();
        		if(idf.isEmpty()) {
        			erl.setText("Error:enter pharmacist id to fetch the data ");
        			return;
        		}
        		else {
        			fetchRecord(idf);
        		}
        	}
        });

		frame.setVisible(true);

	}
	/*public boolean validatePassword(String passwd) {
	    if (passwd.length() < 8) {
	        erl.setText("Password Condition violated: Must have a minimum of 8 characters");
	        return false;
	    }

	    boolean hasUpperCase = false;
	    boolean hasDigit = false;
	    boolean hasLowerCase=false;
	    for (int i = 0; i < passwd.length(); i++) {
	        char t = passwd.charAt(i);
	        if (Character.isUpperCase(t)) {
	            hasUpperCase = true;
	        }
	       if (Character.isLowerCase(t))
	       { 
	    	   hasLowerCase = true;
	       }
	        if (Character.isDigit(t)) {
	            hasDigit = true;
	        }
	    }

	    if (!hasUpperCase) {
	        erl.setText("Password Condition violated: Must have at least one uppercase letter");
	        return false;
	    }
	    if (!hasLowerCase) {
	        erl.setText("Password Condition violated: Must have at least one lowercase letter");
	        return false;
	    }

	    if (!hasDigit) {
	        erl.setText("Password Condition violated: Must have at least one digit");
	        return false;
	    }

	    return true;
	}*/
    public void insert(String phar_id, String phar_name, String phar_addr, String ph_no,int exp,String pharm) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
            String query = "INSERT INTO pharmacist(phar_id,phar_name, phar_addr, ph_no,exp,pharmacy_name) VALUES (?, ?, ?, ?,?,?)";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, phar_id);
            stmt.setString(2, phar_name);
            stmt.setString(3, phar_addr);
            stmt.setString(4, ph_no);
            stmt.setInt(5, exp);
            stmt.setString(6, pharm);
            stmt.executeUpdate();
            System.out.println("Data inserted successfully!");
        } 
        catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }
    }
    public void delete(String phar_id) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
            String query = "delete from pharmacist where phar_id=?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, phar_id);
            stmt.executeUpdate();
            System.out.println("Data deleted successfully!");
        } 
        catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }
    }
    private void login(String us,String pass) {
    	try(Connection conn=DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1","sakthibalan","Sakthi*13")){
    		String q="INSERT INTO login(user_name,passwd) VALUES(?,?)";
            PreparedStatement stmt = conn.prepareStatement(q);
            stmt.setString(1,us);
            stmt.setString(2,pass);
            stmt.executeUpdate();
    	}
        catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }
    }
    private void fetchRecord(String name) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/PHARMACY1", "sakthibalan", "Sakthi*13")) {
            String sql = "SELECT * FROM pharmacist WHERE phar_id = ?";
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                nameField.setText(rs.getString("phar_name"));
                addrField.setText(rs.getString("phar_addr"));
                phField.setText(rs.getString("ph_no"));
                expField.setText(String.valueOf(rs.getInt("exp")));
            }
            else {
                JOptionPane.showMessageDialog(frame, "Record not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(SQLException e){
        	
        }
    }
}
