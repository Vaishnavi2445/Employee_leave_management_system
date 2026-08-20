import java.sql.Date;
import java.util.List;
import java.util.Scanner;
import model.Attendance;
import model.Employee;
import model.Leave;
import service.AttendanceService;
import service.EmployeeService;
import service.LeaveService;

public class Main {

    private static Scanner scanner =
            new Scanner(System.in);

    private static EmployeeService
            employeeService =
            new EmployeeService();

    private static LeaveService
            leaveService =
            new LeaveService();

    private static AttendanceService
            attendanceService =
            new AttendanceService();


    public static void main(String[] args) {

        while (true) {

            System.out.println(
                    "\n===== EMPLOYEE MANAGEMENT SYSTEM ====="
            );

            System.out.println("1. Login");
            System.out.println("2. Exit");

            System.out.print("Enter choice: ");

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:
                    login();
                    break;

                case 2:
                    System.out.println(
                            "Application closed."
                    );
                    return;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }


    // Login
    private static void login() {

        System.out.print("Email: ");
        String email =
                scanner.nextLine();

        System.out.print("Password: ");
        String password =
                scanner.nextLine();

        Employee employee =
                employeeService.login(
                        email,
                        password
                );

        if (employee == null) {

            System.out.println(
                    "Invalid email or password."
            );

            return;
        }

        System.out.println(
                "\nWelcome " +
                employee.getName()
        );

        System.out.println(
                "Role: " +
                employee.getRole()
        );


        switch (employee.getRole()) {

            case "ADMIN":
                adminMenu();
                break;

            case "MANAGER":
                managerMenu(employee);
                break;

            case "EMPLOYEE":
                employeeMenu(employee);
                break;

            default:
                System.out.println(
                        "Unknown role."
                );
        }
    }


    // ================= ADMIN =================

    private static void adminMenu() {

        while (true) {

            System.out.println(
                    "\n===== ADMIN MENU ====="
            );

            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Logout");

            System.out.print("Choice: ");

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    updateEmployee();
                    break;

                case 4:
                    deleteEmployee();
                    break;

                case 5:
                    return;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }


    private static void addEmployee() {

        System.out.print("Name: ");
        String name =
                scanner.nextLine();

        System.out.print("Email: ");
        String email =
                scanner.nextLine();

        System.out.print("Password: ");
        String password =
                scanner.nextLine();

        System.out.print(
                "Role (ADMIN/MANAGER/EMPLOYEE): "
        );

        String role =
                scanner.nextLine()
                        .toUpperCase();

        System.out.print("Department ID: ");

        int departmentId =
                scanner.nextInt();

        scanner.nextLine();

        Employee employee =
                new Employee(
                        0,
                        name,
                        email,
                        password,
                        role,
                        departmentId,
                        20
                );

        boolean result =
                employeeService.addEmployee(
                        employee
                );

        if (result) {

            System.out.println(
                    "Employee added successfully."
            );

        } else {

            System.out.println(
                    "Failed to add employee."
            );
        }
    }


    private static void viewEmployees() {

        List<Employee> employees =
                employeeService
                        .getAllEmployees();

        System.out.println(
                "\n===== EMPLOYEES ====="
        );

        for (Employee employee :
                employees) {

            System.out.println(
                    "ID: " +
                    employee.getEmployeeId()
            );

            System.out.println(
                    "Name: " +
                    employee.getName()
            );

            System.out.println(
                    "Email: " +
                    employee.getEmail()
            );

            System.out.println(
                    "Role: " +
                    employee.getRole()
            );

            System.out.println(
                    "Leave Balance: " +
                    employee.getLeaveBalance()
            );

            System.out.println("-------------------");
        }
    }


    private static void updateEmployee() {

        System.out.print("Employee ID: ");

        int id =
                scanner.nextInt();

        scanner.nextLine();

        Employee employee =
                employeeService.getEmployee(id);

        if (employee == null) {

            System.out.println(
                    "Employee not found."
            );

            return;
        }

        System.out.print("New Name: ");

        String name =
                scanner.nextLine();

        System.out.print("New Email: ");

        String email =
                scanner.nextLine();

        System.out.print("New Role: ");

        String role =
                scanner.nextLine()
                        .toUpperCase();

        System.out.print(
                "New Department ID: "
        );

        int departmentId =
                scanner.nextInt();

        scanner.nextLine();

        employee.setName(name);
        employee.setEmail(email);
        employee.setRole(role);
        employee.setDepartmentId(
                departmentId
        );

        boolean result =
                employeeService
                        .updateEmployee(employee);

        System.out.println(
                result
                        ? "Employee updated."
                        : "Update failed."
        );
    }


    private static void deleteEmployee() {

        System.out.print("Employee ID: ");

        int id =
                scanner.nextInt();

        scanner.nextLine();

        boolean result =
                employeeService
                        .deleteEmployee(id);

        System.out.println(
                result
                        ? "Employee deleted."
                        : "Delete failed."
        );
    }


    // ================= EMPLOYEE =================

    private static void employeeMenu(
            Employee employee) {

        while (true) {

            System.out.println(
                    "\n===== EMPLOYEE MENU ====="
            );

            System.out.println("1. View Profile");
            System.out.println("2. Apply Leave");
            System.out.println("3. View Leaves");
            System.out.println("4. View Attendance");
            System.out.println("5. Logout");

            System.out.print("Choice: ");

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.println(
                            employee
                    );
                    break;

                case 2:
                    applyLeave(employee);
                    break;

                case 3:
                    viewLeaves(employee);
                    break;

                case 4:
                    viewAttendance(employee);
                    break;

                case 5:
                    return;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }


    private static void applyLeave(
            Employee employee) {

        System.out.print(
                "Start date (YYYY-MM-DD): "
        );

        String start =
                scanner.nextLine();

        System.out.print(
                "End date (YYYY-MM-DD): "
        );

        String end =
                scanner.nextLine();

        System.out.print("Reason: ");

        String reason =
                scanner.nextLine();

        Leave leave =
                new Leave();

        leave.setEmployeeId(
                employee.getEmployeeId()
        );

        leave.setStartDate(
                Date.valueOf(start)
        );

        leave.setEndDate(
                Date.valueOf(end)
        );

        leave.setReason(reason);

        boolean result =
                leaveService.applyLeave(
                        leave
                );

        System.out.println(
                result
                        ? "Leave applied successfully."
                        : "Leave application failed."
        );
    }


    private static void viewLeaves(
            Employee employee) {

        List<Leave> leaves =
                leaveService
                        .getEmployeeLeaves(
                                employee.getEmployeeId()
                        );

        System.out.println(
                "\n===== MY LEAVES ====="
        );

        for (Leave leave : leaves) {

            System.out.println(
                    "Leave ID: " +
                    leave.getLeaveId()
            );

            System.out.println(
                    "Start: " +
                    leave.getStartDate()
            );

            System.out.println(
                    "End: " +
                    leave.getEndDate()
            );

            System.out.println(
                    "Reason: " +
                    leave.getReason()
            );

            System.out.println(
                    "Status: " +
                    leave.getStatus()
            );

            System.out.println("-------------------");
        }
    }


    // ================= MANAGER =================

    private static void managerMenu(
            Employee manager) {

        while (true) {

            System.out.println(
                    "\n===== MANAGER MENU ====="
            );

            System.out.println(
                    "1. View Pending Leaves"
            );

            System.out.println(
                    "2. Approve/Reject Leave"
            );

            System.out.println(
                    "3. View Employee Attendance"
            );

            System.out.println("4. Logout");

            System.out.print("Choice: ");

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:
                    viewPendingLeaves();
                    break;

                case 2:
                    processLeave();
                    break;

                case 3:
                    System.out.print(
                            "Employee ID: "
                    );

                    int employeeId =
                            scanner.nextInt();

                    scanner.nextLine();

                    showAttendance(employeeId);
                    break;

                case 4:
                    return;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }


    private static void viewPendingLeaves() {

        List<Leave> leaves =
                leaveService
                        .getPendingLeaves();

        System.out.println(
                "\n===== PENDING LEAVES ====="
        );

        for (Leave leave : leaves) {

            System.out.println(
                    "Leave ID: " +
                    leave.getLeaveId()
            );

            System.out.println(
                    "Employee ID: " +
                    leave.getEmployeeId()
            );

            System.out.println(
                    "Start: " +
                    leave.getStartDate()
            );

            System.out.println(
                    "End: " +
                    leave.getEndDate()
            );

            System.out.println(
                    "Reason: " +
                    leave.getReason()
            );

            System.out.println("-------------------");
        }
    }


    private static void processLeave() {

        System.out.print("Leave ID: ");

        int leaveId =
                scanner.nextInt();

        scanner.nextLine();

        System.out.print(
                "Enter APPROVED or REJECTED: "
        );

        String decision =
                scanner.nextLine()
                        .toUpperCase();

        boolean result =
                leaveService.processLeave(
                        leaveId,
                        decision
                );

        System.out.println(
                result
                        ? "Leave processed successfully."
                        : "Unable to process leave."
        );
    }


    // ================= ATTENDANCE =================

    private static void viewAttendance(
            Employee employee) {

        showAttendance(
                employee.getEmployeeId()
        );
    }


    private static void showAttendance(
            int employeeId) {

        List<Attendance> list =
                attendanceService
                        .getAttendance(employeeId);

        System.out.println(
                "\n===== ATTENDANCE ====="
        );

        for (Attendance attendance :
                list) {

            System.out.println(
                    attendance.getAttendanceDate()
                    + " : "
                    + attendance.getStatus()
            );
        }
    }
}