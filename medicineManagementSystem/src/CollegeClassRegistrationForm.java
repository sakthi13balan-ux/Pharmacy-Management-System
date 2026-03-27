import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CollegeClassRegistrationForm extends JFrame implements ActionListener, ItemListener {
    // JDBC variables
    Connection conn;
    PreparedStatement pstmt;
    ResultSet rs;

    // Swing components
    JLabel lblStudentId, lblName, lblCourse, lblGender, lblSubjects, lblComments;
    JTextField txtStudentId, txtName, txtComments;
    JComboBox<String> cmbCourse;
    JRadioButton rbMale, rbFemale;
    JCheckBox cbMath, cbPhysics, cbCS, cbBiology;
    JButton btnSubmit, btnDelete, btnFetch,btnClear;
    JMenuBar menuBar;
    JMenu menuFile, menuEdit, menuHelp;
    JMenuItem menuItemExit, menuItemClear, menuItemAbout;
    JPopupMenu popupMenu;
    ButtonGroup genderGroup = new ButtonGroup();

    public CollegeClassRegistrationForm() {
        // Set up the frame
        setTitle("College Class Registration Form");
        setLayout(new BorderLayout());
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initialize components
        initializeComponents();

        // Set up the menu bar
        setupMenuBar();

        // Set up panels
        setupPanels();

        // Set up database connection
        setupDB();

        // Set visibility
        setVisible(true);
    }

    // Method to initialize components
    private void initializeComponents() {
        lblStudentId = new JLabel("Student ID:");
        lblName = new JLabel("Name:");
        lblCourse = new JLabel("Course:");
        lblGender = new JLabel("Gender:");
        lblSubjects = new JLabel("Select Subjects:");
        lblComments = new JLabel("Comments:");

        txtStudentId = new JTextField();
        txtName = new JTextField();
        txtComments = new JTextField();

        String[] courses = {"Undergraduate (UG)", "Postgraduate (PG)"};
        cmbCourse = new JComboBox<>(courses);
        cmbCourse.addItemListener(this);

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);

        cbMath = new JCheckBox("Mathematics");
        cbPhysics = new JCheckBox("Physics");
        cbCS = new JCheckBox("Computer Science");
        cbBiology = new JCheckBox("Biology");

        btnSubmit = new JButton("Submit");
        btnDelete = new JButton("Delete");
        btnFetch = new JButton("Fetch");
        btnClear=new JButton("clear");

        // Add action listeners
        btnSubmit.addActionListener(this);
        btnDelete.addActionListener(this);
        btnFetch.addActionListener(this);
        btnClear.addActionListener(this);
    }

    // Method to set up menu bar
    private void setupMenuBar() {
        menuBar = new JMenuBar();

        menuFile = new JMenu("File");
        menuItemExit = new JMenuItem("Exit");
        menuItemExit.addActionListener(this);
        menuFile.add(menuItemExit);

        menuEdit = new JMenu("Edit");
        menuItemClear = new JMenuItem("Clear Form");
        menuItemClear.addActionListener(this);
        menuEdit.add(menuItemClear);

        menuHelp = new JMenu("Help");
        menuItemAbout = new JMenuItem("About");
        menuItemAbout.addActionListener(this);
        menuHelp.add(menuItemAbout);

        menuBar.add(menuFile);
        menuBar.add(menuEdit);
        menuBar.add(menuHelp);

        setJMenuBar(menuBar);
    }
    private void setupPanels() {
        JPanel panelStudentDetails = new JPanel(new GridLayout(2, 2, 5, 5));
        panelStudentDetails.setBackground(new Color(224, 255, 255));  // Light cyan
        panelStudentDetails.setBorder(BorderFactory.createTitledBorder("Student Details"));
        panelStudentDetails.add(lblStudentId);
        panelStudentDetails.add(txtStudentId);
        panelStudentDetails.add(lblName);
        panelStudentDetails.add(txtName);

        // Panel for course details
        JPanel panelCourseDetails = new JPanel(new GridLayout(3, 2, 5, 5));
        panelCourseDetails.setBackground(new Color(255, 228, 225));  // Misty rose
        panelCourseDetails.setBorder(BorderFactory.createTitledBorder("Course Details"));
        panelCourseDetails.add(lblCourse);
        panelCourseDetails.add(cmbCourse);
        panelCourseDetails.add(lblGender);
        panelCourseDetails.add(rbMale);
        panelCourseDetails.add(new JLabel(""));  // Spacer
        panelCourseDetails.add(rbFemale);

        // Panel for subjects and comments
        JPanel panelSubjects = new JPanel(new GridLayout(3, 2, 5, 5));
        panelSubjects.setBackground(new Color(240, 255, 240));  // Honeydew
        panelSubjects.setBorder(BorderFactory.createTitledBorder("Subjects & Comments"));
        panelSubjects.add(lblSubjects);
        panelSubjects.add(new JLabel(""));
        panelSubjects.add(cbMath);
        panelSubjects.add(cbPhysics);
        panelSubjects.add(cbCS);
        panelSubjects.add(cbBiology);

        JPanel panelComments = new JPanel(new BorderLayout());
        panelComments.setBackground(new Color(240, 255, 240));  // Honeydew
        panelComments.add(lblComments, BorderLayout.WEST);
        panelComments.add(txtComments, BorderLayout.CENTER);

        // Panel for buttons
        JPanel panelButtons = new JPanel(new FlowLayout());
        panelButtons.setBackground(new Color(230, 230, 250));  // Lavender
        panelButtons.add(btnSubmit);
        panelButtons.add(btnDelete);
        panelButtons.add(btnFetch);
        panelButtons.add(btnClear);

        // Add panels to main frame
        JPanel mainPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        mainPanel.add(panelStudentDetails);
        mainPanel.add(panelCourseDetails);
        mainPanel.add(panelSubjects);
        mainPanel.add(panelComments);
        mainPanel.add(panelButtons);

        add(mainPanel, BorderLayout.CENTER);
    }

    // Method to handle button and menu actions
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            insertRecord();
        } else if (e.getSource() == btnDelete) {
            deleteRecord();
        } else if (e.getSource() == btnFetch) {
            fetchRecord();
        }
        else if(e.getSource() == btnClear) {
        	clearForm();
        }
        else if (e.getSource() == menuItemExit) {
            System.exit(0);
        } else if (e.getSource() == menuItemClear) {
            clearForm();
        } else if (e.getSource() == menuItemAbout) {
            JOptionPane.showMessageDialog(this, "College Class Registration Form\nVersion 1.0", "About", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    private void setupDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost/SAKTHI", "sakthibalan", "Sakthi*13");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Connection Error!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Method to insert a record into the database
    private void insertRecord() {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/SAKTHI", "sakthibalan", "Sakthi*13")) {
            String sql = "INSERT INTO college_students (student_id, name, course, gender, subjects, comments) VALUES (?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(txtStudentId.getText()));
            pstmt.setString(2, txtName.getText());
            pstmt.setString(3, (String) cmbCourse.getSelectedItem());
            pstmt.setString(4, rbMale.isSelected() ? "Male" : "Female");
            pstmt.setString(5, getSelectedSubjects());
            pstmt.setString(6, txtComments.getText());
            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Record inserted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error inserting record!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void deleteRecord() {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/SAKTHI", "sakthibalan", "Sakthi*13")){
            String sql = "DELETE FROM college_students WHERE student_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(txtStudentId.getText()));
            int rowsDeleted = pstmt.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(this, "Record deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } 
        catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting record!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fetchRecord() {
        try  (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/SAKTHI", "sakthibalan", "Sakthi*13")){
            String sql = "SELECT * FROM college_students WHERE student_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(txtStudentId.getText()));
            rs = pstmt.executeQuery();
            if (rs.next()) {
                txtName.setText(rs.getString("name"));
                cmbCourse.setSelectedItem(rs.getString("course"));
                if (rs.getString("gender").equals("Male")) {
                    rbMale.setSelected(true);
                } else {
                    rbFemale.setSelected(true);
                }
                String[] subjects = rs.getString("subjects").split(", ");
                cbMath.setSelected(false);
                cbPhysics.setSelected(false);
                cbCS.setSelected(false);
                cbBiology.setSelected(false);
                for (String subject : subjects) {
                    switch (subject) {
                        case "Mathematics":
                            cbMath.setSelected(true);
                            break;
                        case "Physics":
                            cbPhysics.setSelected(true);
                            break;
                        case "Computer Science":
                            cbCS.setSelected(true);
                            break;
                        case "Biology":
                            cbBiology.setSelected(true);
                            break;
                    }
                }
                txtComments.setText(rs.getString("comments"));
                JOptionPane.showMessageDialog(this, "Record fetched successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Record not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching record!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void clearForm() {
        txtStudentId.setText("");
        txtName.setText("");
        cmbCourse.setSelectedIndex(0);
        genderGroup.clearSelection();
        cbMath.setSelected(false);
        cbPhysics.setSelected(false);
        cbCS.setSelected(false);
        cbBiology.setSelected(false);
        txtComments.setText("");
    }
    private String getSelectedSubjects() {
        StringBuilder subjects = new StringBuilder();
        if (cbMath.isSelected()) subjects.append("Mathematics, ");
        if (cbPhysics.isSelected()) subjects.append("Physics, ");
        if (cbCS.isSelected()) subjects.append("Computer Science, ");
        if (cbBiology.isSelected()) subjects.append("Biology, ");
        if (subjects.length() > 0) {
            subjects.setLength(subjects.length() - 2); // Remove the last comma and space
        }
        return subjects.toString();
    }

    // Main method
    public static void main(String[] args) {
        new CollegeClassRegistrationForm();
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        // You could add code here for item events if needed
    }
}
