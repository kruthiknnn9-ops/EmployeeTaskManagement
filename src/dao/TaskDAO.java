package dao;

import model.Task;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class TaskDAO {

    public void addTask(Task task) {
        String sql = "INSERT INTO task(title, status, emp_id) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getStatus());
            ps.setInt(3, task.getEmpId());
            ps.executeUpdate();

            System.out.println("Task assigned successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
