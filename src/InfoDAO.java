import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class InfoDAO {

    //ADD RECORD
    public void addRecord(String name, int age, String address) {
        String sql = "INSERT INTO info (name, age, address) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, address);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Record Added!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    //UPDATE RECORD
    public void updateRecord(int id, String name, int age, String address) {
        String sql = "UPDATE info SET name = ?, age = ?, address = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, address);
            stmt.setInt(4, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) JOptionPane.showMessageDialog(null, "Record Updated!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    //DELETE RECORD
    public void deleteRecord(int id) {
        String sql = "DELETE FROM info WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) JOptionPane.showMessageDialog(null, "Record Deleted!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    //VIEW RECORDS  
    public void viewRecords(DefaultTableModel model) {
        model.setRowCount(0);
        String sql = "SELECT * FROM info";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("address")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    //RESET ALL 
    public void resetTable() {
        String sql = "DELETE FROM info";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            JOptionPane.showMessageDialog(null, "All records deleted!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}
