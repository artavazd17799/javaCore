package homeworks.employee;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeAlreadyFiredException;
import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.InvalidSalaryException;
import homeworks.employee.exception.CompanyNotFoundException;
import java.util.Scanner;

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CompanyStorage companyStorage = new CompanyStorage();
        EmployeeStorage employeeStorage = new EmployeeStorage();
        boolean isRun = true;

        while (isRun) {
            printMenu();
            String choiceStr = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            try {
                switch (choice) {
                    case 0:
                        isRun = false;
                        System.out.println("Exiting...");
                        break;

                    case 1: // ADD EMPLOYEE
                        System.out.print("Enter employee name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter employee surname: ");
                        String surname = scanner.nextLine();

                        System.out.print("Enter employee ID: ");
                        String empId = scanner.nextLine();

                        System.out.print("Enter employee salary: ");
                        double salary = Double.parseDouble(scanner.nextLine().trim());

                        System.out.print("Enter employee position: ");
                        String position = scanner.nextLine();

                        System.out.print("Enter department: ");
                        Department department = Department.valueOf(scanner.nextLine().trim().toUpperCase());

                        System.out.print("Enter company ID: ");
                        String compId = scanner.nextLine().trim();
                        Company company = companyStorage.getCompanyById(compId);

                        Employee employee = new Employee(name, surname, empId, salary, company, position, department);
                        employeeStorage.add(employee);
                        System.out.println("Employee added successfully.");
                        break;

                    case 2: // PRINT ALL EMPLOYEES
                        employeeStorage.printAll();
                        break;

                    case 3: // SEARCH EMPLOYEE BY ID
                        System.out.print("Enter employee ID: ");
                        String searchEmpId = scanner.nextLine().trim();
                        Employee foundEmp = employeeStorage.getById(searchEmpId);
                        System.out.println("Employee found:\n" + foundEmp);
                        break;

                    case 4: // SEARCH EMPLOYEES BY COMPANY NAME
                        System.out.print("Enter company name: ");
                        String searchCompName = scanner.nextLine();
                        System.out.println("\nEmployees:");
                        employeeStorage.printByCompanyName(searchCompName);
                        break;

                    case 5: // ADD COMPANY
                        System.out.print("Enter company ID: ");
                        String cId = scanner.nextLine().trim();

                        System.out.print("Enter company name: ");
                        String cName = scanner.nextLine();

                        System.out.print("Enter industry: ");
                        String industry = scanner.nextLine();

                        System.out.print("Enter country: ");
                        String country = scanner.nextLine();

                        Company newComp = new Company(cId, cName, industry, country);
                        companyStorage.add(newComp);
                        System.out.println("Company added successfully.");
                        break;

                    case 6: // PRINT ALL COMPANIES
                        System.out.println("\nCompanies:");
                        companyStorage.printAll();
                        break;

                    case 7: // SEARCH COMPANY BY ID
                        System.out.print("Enter company ID: ");
                        String sCompId = scanner.nextLine().trim();
                        Company foundCompany = companyStorage.getCompanyById(sCompId);
                        System.out.println("Company found:\n" + foundCompany);
                        break;

                    case 8: // PRINT EMPLOYEES BY COMPANY ID
                        System.out.print("Enter company ID: ");
                        String empByCompId = scanner.nextLine().trim();
                        employeeStorage.printByCompanyId(empByCompId);
                        break;

                    case 9: // CHANGE EMPLOYEE COMPANY
                        System.out.print("Enter employee ID: ");
                        String chEmpId = scanner.nextLine().trim();
                        Employee chEmp = employeeStorage.getById(chEmpId);

                        System.out.println("Current company: " +
                                (chEmp.getCompany() != null ? chEmp.getCompany().getName() : "None"));

                        System.out.print("Enter new company ID: ");
                        String newCompId = scanner.nextLine().trim();
                        Company newCompany = companyStorage.getCompanyById(newCompId);

                        chEmp.setCompany(newCompany);
                        System.out.println("Employee company updated successfully.");
                        break;

                    case 10: // PRINT EMPLOYEE COMPANY
                        System.out.print("Enter employee ID: ");
                        String prEmpId = scanner.nextLine().trim();
                        Employee prEmp = employeeStorage.getById(prEmpId);
                        System.out.println(prEmp.getCompany() != null ? prEmp.getCompany() : "No company assigned.");
                        break;

                    case 11: // CHANGE EMPLOYEE STATUS
                        System.out.print("Enter employee ID: ");
                        String statusEmpId = scanner.nextLine().trim();
                        Employee empToUpdateStatus = employeeStorage.getById(statusEmpId);
                        System.out.println("Current status: " + empToUpdateStatus.getStatus());

                        System.out.print("Enter new status: ");
                        EmployeeStatus newStatus = EmployeeStatus.valueOf(scanner.nextLine().trim().toUpperCase());

                        if (empToUpdateStatus.getStatus() == EmployeeStatus.FIRED && newStatus == EmployeeStatus.FIRED) {
                            throw new EmployeeAlreadyFiredException("Employee " + statusEmpId + " is already fired.");
                        }

                        empToUpdateStatus.setStatus(newStatus);
                        System.out.println("Employee status successfully updated.");
                        break;

                    case 12: // SEARCH EMPLOYEES BY STATUS
                        System.out.print("Enter status: ");
                        EmployeeStatus searchStatus = EmployeeStatus.valueOf(scanner.nextLine().trim().toUpperCase());
                        employeeStorage.printByStatus(searchStatus);
                        break;

                    case 13: // SEARCH EMPLOYEES BY DEPARTMENT
                        System.out.print("Enter department: ");
                        Department searchDept = Department.valueOf(scanner.nextLine().trim().toUpperCase());
                        employeeStorage.printByDepartment(searchDept);
                        break;

                    case 14: // CHANGE EMPLOYEE SALARY
                        System.out.print("Enter employee ID: ");
                        String salaryEmpId = scanner.nextLine().trim();
                        Employee empToUpdateSalary = employeeStorage.getById(salaryEmpId);
                        System.out.println("Current salary: " + empToUpdateSalary.getSalary());

                        System.out.print("Enter new salary: ");
                        double newSalary = Double.parseDouble(scanner.nextLine().trim());
                        empToUpdateSalary.setSalary(newSalary);
                        System.out.println("Salary successfully updated.");
                        break;

                    case 15: // PRINT AVAILABLE STATUSES
                        System.out.println("Available statuses:\n");
                        for (EmployeeStatus st : EmployeeStatus.values()) {
                            System.out.println(st);
                        }
                        break;

                    case 16: // PRINT AVAILABLE DEPARTMENTS
                        System.out.println("Available departments:\n");
                        for (Department dep : Department.values()) {
                            System.out.println(dep + " - " + dep.getDescription());
                        }
                        break;

                    default:
                        System.out.println("Unknown command.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: Invalid enum value or number format.");
            } catch (EmployeeNotFoundException | CompanyNotFoundException |
                     DuplicateEmployeeException | InvalidSalaryException |
                     EmployeeAlreadyFiredException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Operation finished.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("Please input 0 for EXIT");
        System.out.println("Please input 1 for ADD EMPLOYEE");
        System.out.println("Please input 2 for PRINT ALL EMPLOYEES");
        System.out.println("Please input 3 for SEARCH EMPLOYEE BY ID");
        System.out.println("Please input 4 for SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.println("5  - ADD COMPANY");
        System.out.println("6  - PRINT ALL COMPANIES");
        System.out.println("7  - SEARCH COMPANY BY ID");
        System.out.println("8  - PRINT EMPLOYEES BY COMPANY ID");
        System.out.println("9  - CHANGE EMPLOYEE COMPANY");
        System.out.println("10 - PRINT EMPLOYEE COMPANY");
        System.out.println("11 - CHANGE EMPLOYEE STATUS");
        System.out.println("12 - SEARCH EMPLOYEES BY STATUS");
        System.out.println("13 - SEARCH EMPLOYEES BY DEPARTMENT");
        System.out.println("14 - CHANGE EMPLOYEE SALARY");
        System.out.println("15 - PRINT AVAILABLE STATUSES");
        System.out.println("16 - PRINT AVAILABLE DEPARTMENTS");
    }
}