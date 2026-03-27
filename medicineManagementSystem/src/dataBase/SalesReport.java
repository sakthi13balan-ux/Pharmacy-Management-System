package dataBase;
import java.sql.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import javax.swing.JOptionPane;
import java.io.*;

public class SalesReport {

    private Connection connection;

    public SalesReport() {
        try {
            String url = "jdbc:mysql://localhost/pharmacy1"; 
            String username = "sakthibalan"; 
            String password = "Sakthi*13"; 
            connection = DriverManager.getConnection(url, username, password);
            String report = "Sales Report for Date: " + new Date(System.currentTimeMillis()) + ":\n\n";  
            String salesQuery = "SELECT SUM(quantity) AS TotalSalesCount, SUM(quantity * price) AS TotalSales " +
                                "FROM BillItems WHERE sale_date = CURDATE()";
            try (PreparedStatement pstmt = connection.prepareStatement(salesQuery)) {
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        report += "Total Sales Count: " + rs.getInt("TotalSalesCount") + "\n";
                        report += "Total Sales Amount: " + rs.getDouble("TotalSales") + "\n";
                    }
                }
            }
            String returnQuery = "SELECT COUNT(*) AS TotalReturnCount FROM returns WHERE date = CURDATE()";
            try (PreparedStatement pstmt = connection.prepareStatement(returnQuery)) {
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        report += "Total Return Count: " + rs.getInt("TotalReturnCount") + "\n";
                    }
                }
            }
            String netSalesQuery = "SELECT SUM(b.quantity * b.price) - IFNULL(SUM(r.quantity * b.price), 0) AS TotalNetSales " +
                    "FROM BillItems b LEFT JOIN returns r ON b.MedicineID = r.medicine_id AND r.date = CURDATE() " +
                    "WHERE b.sale_date = CURDATE()";
            try (PreparedStatement pstmt = connection.prepareStatement(netSalesQuery)) {
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        report += "Total Net Sales Amount (after returns): " + rs.getDouble("TotalNetSales") + "\n";
                    }
                }
            }
            report += "\nBill Details:\n\n";
            String billQuery = "SELECT BillID, MedicineID, quantity, price, sale_date FROM BillItems WHERE sale_date = CURDATE()";
            try (PreparedStatement pstmt = connection.prepareStatement(billQuery)) {
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        report += "Bill ID: " + rs.getInt("BillID") + ", Medicine ID: " + rs.getInt("MedicineID") +
                                  ", Quantity: " + rs.getInt("quantity") + ", Price: " + rs.getDouble("price") +
                                  ", Sale Date: " + rs.getDate("sale_date") + "\n";
                    }
                }
            }
            
            report += "\nReturn Details:\n\n";
            String returnDetailsQuery = "SELECT return_id, medicine_id, name, date, reason, quantity FROM returns WHERE date = CURDATE()";
            try (PreparedStatement pstmt = connection.prepareStatement(returnDetailsQuery)) {
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        report += "Return ID: " + rs.getInt("return_id") + 
                                  ", Medicine ID: " + rs.getInt("medicine_id") + 
                                  ", Name: " + rs.getString("name") + 
                                  ", Date: " + rs.getDate("date") + 
                                  ", Reason: " + rs.getString("reason") + 
                                  ", Quantity: " + rs.getInt("quantity") + "\n";
                    }
                }
            }
            generatePDF(report);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void generatePDF(String reportContent) {
        Document document = new Document();
        try {
            String directory = "C:" + File.separator + "Users" + File.separator + "Sakthibalan M" +
                    File.separator + "OneDrive" + File.separator + "Documents" +
                    File.separator + "PharmacyManagement";
            File dir = new File(directory);
            if (!dir.exists()) {
                dir.mkdirs(); 
            }
            String fileName = directory + "Sales_Report_" + new Date(System.currentTimeMillis()) + ".pdf";
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();
            document.add(new Paragraph(reportContent));  
            JOptionPane.showMessageDialog(null, "Record downloaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (DocumentException | IOException e) {
            e.printStackTrace();
        } finally {
            document.close();  
        }
    }

    public static void main(String[] args) {
        new SalesReport();  
    }
}
