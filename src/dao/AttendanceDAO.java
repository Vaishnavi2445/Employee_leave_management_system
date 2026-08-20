package dao;

import model.Attendance;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {


    // Mark attendance
    public boolean markAttendance(
            Attendance attendance) {

        String sql =
                "INSERT INTO attendance " +
                "(employee_id, attendance_date, status) " +
                "VALUES (?, ?, ?)";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    attendance.getEmployeeId()
            );

            ps.setDate(
                    2,
                    attendance.getAttendanceDate()
            );

            ps.setString(
                    3,
                    attendance.getStatus()
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }


    // Get attendance
    public List<Attendance> getAttendance(
            int employeeId) {

        List<Attendance> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM attendance " +
                "WHERE employee_id = ? " +
                "ORDER BY attendance_date DESC";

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

                    Attendance attendance =
                            new Attendance();

                    attendance.setAttendanceId(
                            rs.getInt("attendance_id")
                    );

                    attendance.setEmployeeId(
                            rs.getInt("employee_id")
                    );

                    attendance.setAttendanceDate(
                            rs.getDate(
                                    "attendance_date"
                            )
                    );

                    attendance.setStatus(
                            rs.getString("status")
                    );

                    list.add(attendance);
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
}