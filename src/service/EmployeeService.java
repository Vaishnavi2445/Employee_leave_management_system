package service;

import dao.EmployeeDAO;
import model.Employee;

import java.util.List;

public class EmployeeService {

    private EmployeeDAO employeeDAO =
            new EmployeeDAO();


    public boolean addEmployee(
            Employee employee) {

        if (employee.getName() == null ||
            employee.getName().isEmpty()) {

            return false;
        }

        if (employee.getEmail() == null ||
            employee.getEmail().isEmpty()) {

            return false;
        }

        return employeeDAO.addEmployee(employee);
    }


    public Employee login(
            String email,
            String password) {

        return employeeDAO.login(
                email,
                password
        );
    }


    public Employee getEmployee(int id) {

        return employeeDAO.findById(id);
    }


    public List<Employee> getAllEmployees() {

        return employeeDAO.getAllEmployees();
    }


    public boolean updateEmployee(
            Employee employee) {

        return employeeDAO.updateEmployee(
                employee
        );
    }


    public boolean deleteEmployee(int id) {

        return employeeDAO.deleteEmployee(id);
    }
}