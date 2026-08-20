package service;

import dao.AttendanceDAO;
import model.Attendance;

import java.util.List;

public class AttendanceService {

    private AttendanceDAO attendanceDAO =
            new AttendanceDAO();


    public boolean markAttendance(
            Attendance attendance) {

        if (attendance.getStatus() == null) {
            return false;
        }

        return attendanceDAO.markAttendance(
                attendance
        );
    }


    public List<Attendance> getAttendance(
            int employeeId) {

        return attendanceDAO.getAttendance(
                employeeId
        );
    }
}