
package Collections.HashMap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class Client {

    static HashMap<Integer, Employee> database = new HashMap<>();
    static int empId = 100;
    static Scanner sc = new Scanner(System.in);

    public static void addEmployee() throws InvalidsalaryException {

        System.out.println("Enter employee name:");
        String empName = sc.next();

        System.out.println("Enter salary:");
        int empSal = sc.nextInt();

        if (empSal <= 0) {
            throw new InvalidsalaryException("Salary must be greater than zero");
        }

        System.out.println("Enter address:");
        String empAdd = sc.next();

        System.out.println("Enter email:");
        String empMail = sc.next();

        Employee emp = new Employee(empName, empSal, empAdd, empMail);

        database.put(++empId, emp);

        System.out.println("Employee registered successfully. ID: " + empId);
    }

    public static void updateEmp() throws EmployeeIdNotFoundException,
            InvalidsalaryException {

        System.out.println("Enter employee ID to update:");
        int eid1 = sc.nextInt();

        if (!database.containsKey(eid1)) {
            throw new EmployeeIdNotFoundException("Employee ID not found: " + eid1);
        }

        System.out.println("Enter name:");
        String eName = sc.next();

        System.out.println("Enter salary:");
        int eSal = sc.nextInt();

        if (eSal <= 0) {
            throw new InvalidsalaryException("Salary must be greater than zero");
        }

        System.out.println("Enter address:");
        String eAdd = sc.next();

        System.out.println("Enter email:");
        String eMail = sc.next();

        Employee emp1 = new Employee(eName, eSal, eAdd, eMail);

        database.put(eid1, emp1);

        System.out.println("Employee updated successfully: " + eid1);
    }

    public static void getEmployees() throws EmployeeIdNotFoundException {

        System.out.println("Enter employee ID:");
        int eid2 = sc.nextInt();

        if (!database.containsKey(eid2)) {
            throw new EmployeeIdNotFoundException("Employee ID not found: " + eid2);
        }

        Employee fetchDetails = database.get(eid2);

        System.out.println(fetchDetails);
    }

    public static void deleteById() throws EmployeeIdNotFoundException {

        System.out.println("Enter ID to delete:");
        int empId3 = sc.nextInt();

        if (!database.containsKey(empId3)) {
            throw new EmployeeIdNotFoundException("Employee ID not found: " + empId3);
        }

        database.remove(empId3);

        System.out.println("Employee deleted successfully");
    }

    public static void getEmpEntry() {

        Set<Entry<Integer, Employee>> res = database.entrySet();

        Iterator<Entry<Integer, Employee>> itr = res.iterator();

        while (itr.hasNext()) {
            Entry<Integer, Employee> finalResult = itr.next();

            System.out.println(finalResult.getKey() + " " + finalResult.getValue());
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Get Employee by ID");
            System.out.println("4. Delete Employee");
            System.out.println("5. Get All Employees");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");

            int option = sc.nextInt();

            try {

                switch (option) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        updateEmp();
                        break;

                    case 3:
                        getEmployees();
                        break;

                    case 4:
                        deleteById();
                        break;

                    case 5:
                        getEmpEntry();
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        return;

                    default:
                        throw new InputInvalidException("Please enter a valid option (1-6)");
                }

            } catch (EmployeeIdNotFoundException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InvalidsalaryException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputInvalidException e) {

                System.out.println("Error: " + e.getMessage());

            }
        }
    }
}
