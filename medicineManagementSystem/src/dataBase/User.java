package dataBase;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import javax.swing.JOptionPane;
public class User extends Frame{
	private Label errorLabel;
    private TextField nameField;
    private TextField modelField;
    private TextField priceField;
    private Checkbox checkbox1;
    private Checkbox checkbox2;
    private Choice productChoice;
    private List pList;
	public User() {
	       setTitle("Product Purchasing");
	        setSize(600, 500);
	        setLayout(null);
	        setBackground(Color.CYAN);
	        setForeground(Color.RED);

	        Label nameLabel = new Label("Enter name:");
	        nameField = new TextField(20);
	        Label modelLabel = new Label("Enter model:");
	        modelField = new TextField(5);

	        CheckboxGroup tg = new CheckboxGroup();
	        checkbox1 = new Checkbox("Offer", tg, false);
	        checkbox2 = new Checkbox("Warranty", tg, false);
	        productChoice = new Choice();
	        productChoice.add("Electronic");
	        productChoice.add("Clothing");
	        productChoice.add("Bikes");

	        pList = new List();
	        pList.add("Mobile");
	        pList.add("Womens Wear");
	        pList.add("Mens Wear");
	        pList.add("ktm");

	        Button submitButton = new Button("Submit");

	        TextArea textArea = new TextArea(5, 30);
	        textArea.setEditable(false);
	        textArea.setFont(new Font("Arial", Font.BOLD, 12));
	        textArea.setText("Product management\ntypes\nelectronics\nmobiles\nmodels\nsupplier\ncloths\nproduct details");

	        ScrollPane scrollPane = new ScrollPane();
	        scrollPane.add(textArea);
	        scrollPane.setSize(400, 100);
	        scrollPane.setBounds(50, 360, 400, 100);

	        MenuBar mb = new MenuBar();
	        setMenuBar(mb);
	        Menu menu = new Menu("Sort by");
	        Menu submenu = new Menu("Also by");
	        MenuItem i1 = new MenuItem("Product type");
	        MenuItem i2 = new MenuItem("Product number");
	        MenuItem i3 = new MenuItem("Manufacturer");
	        MenuItem i4 = new MenuItem("Low price");
	        MenuItem i5 = new MenuItem("High quality");
	        menu.add(i1);
	        menu.add(i2);
	        menu.add(i3);
	        submenu.add(i4);
	        submenu.add(i5);
	        menu.add(submenu);
	        mb.add(menu);

	        nameLabel.setBounds(50, 50, 100, 30);
	        nameField.setBounds(160, 50, 150, 30);
	        modelLabel.setBounds(50, 90, 100, 30);
	        modelField.setBounds(160, 90, 50, 30);
	        checkbox1.setBounds(50, 130, 150, 30);
	        checkbox2.setBounds(50, 160, 150, 30);
	        Label p1Label = new Label("Select product type:");
	        p1Label.setBounds(50, 200, 100, 30);
	        productChoice.setBounds(160, 200, 150, 30);
	        Label pLabel = new Label("Product List:");
	        pLabel.setBounds(50, 240, 100, 30);
	        pList.setBounds(160, 240, 150, 60);
	        submitButton.setBounds(50, 330, 80, 30);

	        errorLabel = new Label(); 
	        errorLabel.setBounds(50, 300, 300, 30); 
	        add(errorLabel); 
	        
	        menu.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		String i=menu.getName();
	        		String j=menu.getLabel();
	        		System.out.println(menu.getActionListeners());
	        	    System.out.println("selected menu:"+i+j);
	        	}
	        });
	        
	   
	        Button del=new Button("delete");
	        Button fetch=new Button("fecth");
	        del.setBounds(150,330,80,30);
	        fetch.setBounds(250,330,80,30);
	        Label price=new Label("enter price");
	        price.setBounds(260,90,80,50);
	        priceField=new TextField();
	        priceField.setBounds(350,90,80,30);
	        
	        add(nameLabel);
	        add(nameField);
	        add(modelLabel);
	        add(modelField);
	        add(price);
	        add(priceField);
	        add(checkbox1);
	        add(checkbox2);
	        add(p1Label);
	        add(productChoice);
	        add(pLabel);
	        add(pList);
	        add(submitButton);
	        add(scrollPane);
	        add(del);
	        add(fetch);

	        addWindowListener(new WindowAdapter() {
	            public void windowClosing(WindowEvent we) {
	                dispose();
	            }
	        });

	       
	        submitButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                String name = nameField.getText();
	                String model = modelField.getText();
	                String cost=priceField.getText();
	                String selectedProduct = productChoice.getSelectedItem();
	                StringBuilder message = new StringBuilder("Submitted:\n");
	                String s_pdt=pList.getSelectedItem();
	                String offer=tg.getCurrent().getLabel();
	                message.append("Name: ").append(name).append("\n");
	                message.append("Model: ").append(model).append("\n");
	                message.append("Product Type: ").append(selectedProduct).append("\n");
	                message.append("Selected Product: ").append(pList.getSelectedItem()).append("\n");
	                message.append("price:").append(cost);
	                Dialog dialog = new Dialog(User.this, "Submission Details", true);
	                TextArea detailsArea = new TextArea(message.toString(), 5, 40, TextArea.SCROLLBARS_NONE);
	                detailsArea.setEditable(false);
	                dialog.add(detailsArea, BorderLayout.CENTER);
	                Button okButton = new Button("OK");
	                okButton.addActionListener(new ActionListener() {
	                    public void actionPerformed(ActionEvent e) {
	                        dialog.dispose();
	                    }
	                });
	                
	                int rupee=Integer.parseInt(cost);
	                dialog.add(okButton, BorderLayout.SOUTH);
	                dialog.setSize(300, 200);
	                dialog.setVisible(true);
	                insert(name,model,selectedProduct,offer,s_pdt,rupee);
	            
	            }
	        });
	        
	        del.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		String name=nameField.getText();
	        		deleteRecord(name);
	        	}
	        });
	        
	        	        
	        pList.addItemListener(new ItemListener() {
	            public void itemStateChanged(ItemEvent ie) {
	                String selectedItem = pList.getSelectedItem();
	                System.out.println("Selected Item: " + selectedItem);
	            }
	        });

	        nameField.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                if (nameField.getText().length() != 5) {
	                    System.out.println(nameField.getText());
	                    nameField.setText("");
	                    errorLabel.setText("Error: Name must be 5 characters!");
	                }
	                else {
	                    errorLabel.setText(""); 
	                }
	            }
	        });

	        nameField.addTextListener(new TextListener() {
	            @Override
	            public void textValueChanged(TextEvent e) {
	                String text = nameField.getText();
	                if (text.matches(".*\\d.*")) { 
	                	nameField.setText("");	
	                   errorLabel.setText("Error: Digits are not allowed in name!");	
	                }

	            }
	        });
	        modelField.addFocusListener(new FocusAdapter() {
	        	public void focusGained(FocusEvent e) {
	        		System.out.println("model field is focused");
	        	}
	        });
	        
	        fetch.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                String name = nameField.getText();
	                if (!name.isEmpty()) {
	                    fetchRecord(name);
	                } else {
	                    JOptionPane.showMessageDialog(User.this, "Please enter a name to fetch!", "Warning", JOptionPane.WARNING_MESSAGE);
	                }
	            }
	        });

	        setVisible(true);   
	}
	public void insert() {
		try {
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost/SAKTHI","sakthibalan","Sakthi*13");
			String Querery="Select *from sailors";
			PreparedStatement stmt=con.prepareStatement(Querery);	
			ResultSet rs=stmt.executeQuery();
			System.out.println("successfully connected to sql"); 	
			}
        catch(Exception e) {
        	System.out.println(e.toString());
        }
	}
    public void insert(String name, String model, String productType, String offer,String selectedProduct,int amt) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/SAKTHI", "sakthibalan", "Sakthi*13")) {
            String query = "INSERT INTO products (pdt_name, pdt_model, pdt_type, offer_typer,s_pdt,price) VALUES (?, ?, ?, ?,?,?)";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, model);
            stmt.setString(3, productType);
            stmt.setString(4, offer);
            stmt.setString(5, selectedProduct);
            stmt.setInt(6, amt);
            stmt.executeUpdate();
            System.out.println("Data inserted successfully!");
            errorLabel.setText("Data inserted successfully!");
        } 
        catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
            errorLabel.setText("Error: Unable to insert data.");
        }
    }
    
    private void deleteRecord(String name) {
        try  (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/SAKTHI", "sakthibalan", "Sakthi*13"))
        {
            String sql = "DELETE FROM products WHERE pdt_name= ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt = con.prepareStatement(sql);
            stmt.setString(1, name);
            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(this, "Record deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting record!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void fetchRecord(String name) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/SAKTHI", "sakthibalan", "Sakthi*13")) {
            String sql = "SELECT * FROM products WHERE pdt_name = ?";
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                modelField.setText(rs.getString("pdt_model"));
                priceField.setText(String.valueOf(rs.getInt("price")));
                
                String offerType = rs.getString("offer_typer");
                if ("Offer".equals(offerType)) {
                    checkbox1.setState(true);
                } else {
                    checkbox2.setState(true);
                }

                String productType = rs.getString("pdt_type");
                System.out.println(productType);
                productChoice.select(productType);

                String selectedProduct = rs.getString("s_pdt");
                System.out.println(selectedProduct);
                int index = -1;
                for (int i = 0; i < pList.getItemCount(); i++) {
                    if (pList.getItem(i).equals(selectedProduct)) {
                        index = i;
                        break;
                    }
                }

                if (index != -1) {
                    pList.select(index);
                } else {
                    JOptionPane.showMessageDialog(this, "Selected product not found in the list!", "Warning", JOptionPane.WARNING_MESSAGE);
                }
                JOptionPane.showMessageDialog(this, "Record fetched successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Record not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching record!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }    
    
        
	public static void main(String[] args) {
		try {
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost/SAKTHI","sakthibalan","Sakthi*13");
			String Querery="Select *from sailors";
			PreparedStatement stmt=con.prepareStatement(Querery);	
			ResultSet rs=stmt.executeQuery();
			System.out.println("successfully connected to sql"); 
		}
        catch(Exception e) {
        	System.out.println(e.toString());
        }
		new User();
	}

}