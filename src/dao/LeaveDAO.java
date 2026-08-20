package dao;

import model.Leave;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaveDAO {


    // Apply Leave
    public boolean applyLeave(Leave leave) {

        String sql =
                "INSERT INTO leaves " +
                "(employee_id, start_date, end_date, reason, status) " +
                "VALUES (?, ?, ?, ?, 'PENDING')";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    leave.getEmployeeId()
            );

            ps.setDate(
                    2,
                    leave.getStartDate()
            );

            ps.setDate(
                    3,
                    leave.getEndDate()
            );

            ps.setString(
                    4,
                    leave.getReason()
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }


    // Get employee leaves
    public List<Leave> getLeavesByEmployee(
            int employeeId) {

        List<Leave> leaves =
                new ArrayList<>();

        String sql =
                "SELECT * FROM leaves " +
                "WHERE employee_id = ?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, employeeId);

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                while (rs.next()) {

                    leaves.add(
                            mapLeave(rs)
                    );
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return leaves;
    }


    // Get pending leaves
    public List<Leave> getPendingLeaves() {

        List<Leave> leaves =
                new ArrayList<>();

        String sql =
                "SELECT * FROM leaves " +
                "WHERE status = 'PENDING'";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                leaves.add(
                        mapLeave(rs)
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return leaves;
    }


    // Find leave
    public Leave findById(int leaveId) {

        String sql =
                "SELECT * FROM leaves " +
                "WHERE leave_id = ?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, leaveId);

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                if (rs.next()) {

                    return mapLeave(rs);
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }


    // Update leave status
    public boolean updateStatus(
            int leaveId,
            String status,
            Connection con)
            throws SQLException {

        String sql =
                "UPDATE leaves SET status = ? " +
                "WHERE leave_id = ?";

        try (
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, status);
            ps.setInt(2, leaveId);

            return ps.executeUpdate() > 0;
        }
    }


    private Leave mapLeave(ResultSet rs)
            throws SQLException {

        Leave leave =
                new Leave();

        leave.setLeaveId(
                rs.getInt("leave_id")
        );

        leave.setEmployeeId(
                rs.getInt("employee_id")
        );

        leave.setStartDate(
                rs.getDate("start_date")
        );

        leave.setEndDate(
                rs.getDate("end_date")
        );

        leave.setReason(
                rs.getString("reason")
        );

        leave.setStatus(
                rs.getString("status")
        );

        return leave;
    }
}