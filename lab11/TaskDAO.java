import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {

    public List<String> getAllTasks() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM Tasks";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(rs.getInt("task_id") + " - " +
                         rs.getString("description") +
                         " (emp " + rs.getInt("employee_id") + ")");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addTask(int employeeId, String description) {
        String sql = "INSERT INTO Tasks (description, employee_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, description);
            ps.setInt(2, employeeId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> getTasksOfEmployee(int empId) {
        List<String> list = new ArrayList<>();
        String sql = "SELECT description FROM Tasks WHERE employee_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("description"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

