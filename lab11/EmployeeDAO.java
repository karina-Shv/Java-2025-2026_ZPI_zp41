import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public List<String> getAllEmployees() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM Employees";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(rs.getInt("employee_id") + " | " +
                         rs.getString("lastname") + " " +
                         rs.getString("firstname") +
                         " (" + rs.getString("position") + ")");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<String> getEmployeesByDepartment(int depId) {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM Employees WHERE department_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, depId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("lastname") + " " +
                         rs.getString("firstname") +
                         " (" + rs.getString("position") + ")");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void deleteEmployee(int id) {
        String sql = "DELETE FROM Employees WHERE employee_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
