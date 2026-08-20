package service;

import dao.EmployeeDAO;
import dao.LeaveDAO;
import model.Employee;
import model.Leave;
import util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class LeaveService {

    private LeaveDAO leaveDAO =
            new LeaveDAO();

    private EmployeeDAO employeeDAO =
            new EmployeeDAO();


    // Employee applies for leave
    public boolean applyLeave(
            Leave leave) {

        Employee employee =
                employeeDAO.findById(
                        leave.getEmployeeId()
                );

        if (employee == null) {
            return false;
        }

        LocalDate start =
                leave.getStartDate()
                        .toLocalDate();

        LocalDate end =
                leave.getEndDate()
                        .toLocalDate();

        // End date cannot be before start date
        if (end.isBefore(start)) {
            return false;
        }

        long days =
                ChronoUnit.DAYS.between(
                        start,
                        end
                ) + 1;

        // Check leave balance
        if (days > employee.getLeaveBalance()) {
            return false;
        }

        return leaveDAO.applyLeave(leave);
    }


    public List<Leave> getEmployeeLeaves(
            int employeeId) {

        return leaveDAO.getLeavesByEmployee(
                employeeId
        );
    }


    public List<Leave> getPendingLeaves() {

        return leaveDAO.getPendingLeaves();
    }


    // Manager approves/rejects leave
    public boolean processLeave(
            int leaveId,
            String decision) {

        Leave leave =
                leaveDAO.findById(leaveId);

        if (leave == null) {
            return false;
        }

        if (!leave.getStatus()
                .equals("PENDING")) {

            return false;
        }

        if (!decision.equals("APPROVED") &&
            !decision.equals("REJECTED")) {

            return false;
        }


        try (
                Connection con =
                        DBConnection.getConnection()
        ) {

            con.setAutoCommit(false);

            try {

                // If approved, decrease balance
                if (decision.equals("APPROVED")) {

                    Employee employee =
                            employeeDAO.findById(
                                    leave.getEmployeeId()
                            );

                    LocalDate start =
                            leave.getStartDate()
                                    .toLocalDate();

                    LocalDate end =
                            leave.getEndDate()
                                    .toLocalDate();

                    int days =
                            (int) (
                                ChronoUnit.DAYS.between(
                                    start,
                                    end
                                ) + 1
                            );

                    if (days >
                            employee.getLeaveBalance()) {

                        con.rollback();
                        return false;
                    }

                    int newBalance =
                            employee.getLeaveBalance()
                            - days;

                    employeeDAO.updateLeaveBalance(
                            employee.getEmployeeId(),
                            newBalance,
                            con
                    );
                }


                // Update leave status
                leaveDAO.updateStatus(
                        leaveId,
                        decision,
                        con
                );

                con.commit();

                return true;

            } catch (SQLException e) {

                con.rollback();

                e.printStackTrace();

                return false;
            }

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }
}