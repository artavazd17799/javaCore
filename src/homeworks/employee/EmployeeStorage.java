package homeworks.employee;

import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;

public class EmployeeStorage {
    private Employee[] employees = new Employee[10];
    private int size = 0;

    public void add(Employee employee) throws DuplicateEmployeeException {
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getEmployeeID().equals(employee.getEmployeeID())) {
                throw new DuplicateEmployeeException("Employee with ID " + employee.getEmployeeID() + " already exists.");
            }

        }
        if (size == employees.length) {
            extend();

        }

        employees[size++] = employee;

    }

    private void extend() {
        Employee[] temp = new Employee[employees.length + 10];
        for (int i = 0; i < employees.length; i++) {
            temp[i] = employees[i];

        }
        employees = temp;
    }

    public Employee getById(String id) throws EmployeeNotFoundException {
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }
        throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
    }

    public void printAll() {
        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
        }
    }
    public void printByCompanyName(String companyName) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getCompany() != null
                    && companyName.equalsIgnoreCase(employees[i].getCompany().getName())) {
                System.out.println(employees[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for company: " + companyName);
        }
    }
    public void printByCompanyId(String companyId) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getCompany() != null
                    && companyId.equals(employees[i].getCompany().getCompanyId())) {
                System.out.println(employees[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for company ID: " + companyId);
        }
    }

    public void printByStatus(EmployeeStatus status) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getStatus() == status) {
                System.out.println(employees[i].getEmployeeID() + " - " + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found with status " + status.name() + ".");
        }
    }

    public void printByDepartment(Department department) {
        boolean found = false;
        System.out.println("\nEmployees in " + department.name() + ":\n");
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getDepartment() == department) {
                System.out.println(employees[i].getEmployeeID() + " - "
                        + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for company ID: " + department);
        }
    }

    public int countByCompanyId(String companyId) {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getCompanyId().equals(companyId)) {
                count++;
            }
        }
        return count;
    }

    public double getTotalSalaryByCompanyId(String companyId) {
        double totalSalary = 0;
        for (int i = 0; i < size; i++) {
            if (employees != null && employees[i].getCompany() != null &&
                    employees[i].getCompany().getCompanyId().equals(companyId)) {
                totalSalary += employees[i].getSalary();
            }
        }
        return totalSalary;
    }

    public Employee getHighestSalaryEmployee() {
        if (size == 0) {
            return null;
        }
        Employee maxEmployee = employees[0];
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getSalary() > maxEmployee.getSalary()) {
                maxEmployee = employees[i];
            }
        }
        return maxEmployee;
    }

    public void deleteById(String employeeId) {
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getEmployeeID().equals(employeeId)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Employee with ID " + employeeId + " not found.");
            return;
        }
        for (int i = index; i < size - 1; i++) {
            employees[i] = employees[i + 1];
        }
        employees[size - 1] = null;
        size--;
        System.out.println("Employee successfully deleted!");
    }
}
