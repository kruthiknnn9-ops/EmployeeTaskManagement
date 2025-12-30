package dao;

import model.Employee;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class EmployeeDAO {

    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO employee(name, email, role) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getRole());
            ps.executeUpdate();

            System.out.println("Employee added successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}