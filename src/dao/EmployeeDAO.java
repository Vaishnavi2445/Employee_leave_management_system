package dao;

import model.Employee;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // Add Employee
    public boolean addEmployee(Employee employee) {

        String sql =
                "INSERT INTO employee " +
                "(name, email, password, role, department_id, leave_balance) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getPassword());
            ps.setString(4, employee.getRole());
            ps.setInt(5, employee.getDepartmentId());
            ps.setInt(6, employee.getLeaveBalance());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }


    // Find Employee by ID
    public Employee findById(int id) {

        String sql =
                "SELECT * FROM employee " +
                "WHERE employee_id = ?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                if (rs.next()) {

                    return mapEmployee(rs);
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }


    // Login
    public Employee login(
            String email,
            String password) {

        String sql =
                "SELECT * FROM employee " +
                "WHERE email = ? AND password = ?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                if (rs.next()) {

                    return mapEmployee(rs);
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }


    // Get all employees
    public List<Employee> getAllEmployees() {

        List<Employee> employees =
                new ArrayList<>();

        String sql =
                "SELECT * FROM employee";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                employees.add(
                        mapEmployee(rs)
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return employees;
    }


    // Update employee
    public boolean updateEmployee(
            Employee employee) {

        String sql =
                "UPDATE employee SET " +
                "name = ?, email = ?, role = ?, " +
                "department_id = ? " +
                "WHERE employee_id = ?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getRole());
            ps.setInt(4, employee.getDepartmentId());
            ps.setInt(5, employee.getEmployeeId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }


    // Delete employee
    public boolean deleteEmployee(int id) {

        String sql =
                "DELETE FROM employee " +
                "WHERE employee_id = ?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }


    // Update leave balance
    public boolean updateLeaveBalance(
            int employeeId,
            int newBalance,
            Connection con)
            throws SQLException {

        String sql =
                "UPDATE employee " +
                "SET leave_balance = ? " +
                "WHERE employee_id = ?";

        try (
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, newBalance);
            ps.setInt(2, employeeId);

            return ps.executeUpdate() > 0;
        }
    }


    // Convert ResultSet into Employee object
    private Employee mapEmployee(
            ResultSet rs)
            throws SQLException {

        Employee employee =
                new Employee();

        employee.setEmployeeId(
                rs.getInt("employee_id")
        );

        employee.setName(
                rs.getString("name")
        );

        employee.setEmail(
                rs.getString("email")
        );

        employee.setPassword(
                rs.getString("password")
        );

        employee.setRole(
                rs.getString("role")
        );

        employee.setDepartmentId(
                rs.getInt("department_id")
        );

        employee.setLeaveBalance(
                rs.getInt("leave_balance")
        );

        return employee;
    }
}