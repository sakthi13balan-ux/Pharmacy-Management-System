package dataBase;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.sql.*;

public class SalesChart extends JFrame {

    private Connection connection; 

    public SalesChart() {
        connectDatabase(); 
        createAndShowChart(); 
        }
    private void connectDatabase() {
        try {
            connection = DataBaseConnection.getConnection(); 
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database connection error.");
        }
    }

    static class DataBaseConnection {

        private static final String URL = "jdbc:mysql://localhost/pharmacy1"; 
        private static final String USER = "sakthibalan";  
        private static final String PASSWORD = "Sakthi*13"; 
        public static Connection getConnection() throws SQLException {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                throw new SQLException("MySQL Driver not found.");
            }
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
    }

    private void createAndShowChart() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        fetchMedicineSalesData(dataset);
        fetchTotalSales(dataset);
        JFreeChart barChart = ChartFactory.createBarChart(
                "Medicine Sales and Total Sales", 
                "Medicine", 
                "Total Sales (in INR)", 
                dataset
        );
        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setPreferredSize(new java.awt.Dimension(800, 600));
        setContentPane(chartPanel);
        setTitle("Medicine Sales Report");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }


    private void fetchMedicineSalesData(DefaultCategoryDataset dataset) {
        String medicineSalesQuery = "SELECT MedicineID, SUM(Quantity * Price) AS total_sales " +
                                    "FROM BillItems GROUP BY MedicineID";
        
        try (PreparedStatement pstmt = connection.prepareStatement(medicineSalesQuery)) {
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int medicineId = rs.getInt("MedicineID"); // Correct column name here
                    double totalSales = rs.getDouble("total_sales");
                    dataset.addValue(totalSales, "Medicine Sales", "Medicine " + medicineId);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching Medicine Sales data.");
        }
    }

    private void fetchTotalSales(DefaultCategoryDataset dataset) {
        String totalSalesQuery = "SELECT SUM(TotalAmount) AS total_sales FROM bill ";
        
        try (PreparedStatement pstmt = connection.prepareStatement(totalSalesQuery)) {
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    double totalSales = rs.getDouble("total_sales");
                    dataset.addValue(totalSales, "Total Sales", "Total Sales");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching Total Sales data.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SalesChart();
        });
    }
}
