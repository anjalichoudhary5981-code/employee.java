//ANJALI           ROLL NO. 2401360019
import java.util.Scanner;

class Employee {
    protected int employeeId;
    protected String name;
    protected double salary;

    // Constructor
    public Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    // Method to calculate bonus (base version)
    public double calculateBonus() {
        return salary * 0.05; // base bonus of 5%
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId + ", Name: " + name +
                           ", Salary: " + salary + ", Bonus: " + calculateBonus());
    }

    public int getEmployeeId() {
        return employeeId;
    }
}

class Manager extends Employee {
    private String department;

    public Manager(int employeeId, String name, double salary, String department) {
        super(employeeId, name, salary);
        this.department = department;
    }

    @Override
    public double calculateBonus() {
        return salary * 0.10; // Manager gets 10% bonus
    }

    @Override
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId + ", Name: " + name +
                           ", Department: " + department +
                           ", Salary: " + salary + ", Bonus: " + calculateBonus());
    }
}

class Developer extends Employee {
    private String programmingLanguage;

    public Developer(int employeeId, String name, double salary, String programmingLanguage) {
        super(employeeId, name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculateBonus() {
        return salary * 0.08; // Developer gets 8% bonus
    }

    @Override
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId + ", Name: " + name +
                           ", Programming Language: " + programmingLanguage +
                           ", Salary: " + salary + ", Bonus: " + calculateBonus());
    }
}

public class ManagementSystem {
    private static Employee[] employees = new Employee[100];
    private static int employeeCount = 0;
    private static Scanner sc = new Scanner(System.in);

    public static void addManager() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        employees[employeeCount++] = new Manager(id, name, salary, dept);
        System.out.println("Manager added successfully!");
    }

    public static void addDeveloper() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Programming Language: ");
        String lang = sc.nextLine();

        employees[employeeCount++] = new Developer(id, name, salary, lang);
        System.out.println("Developer added successfully!");
    }

    public static void displayEmployeeDetails() {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();

        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getEmployeeId() == id) {
                employees[i].displayDetails();
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    public static void displayAllEmployees() {
        if (employeeCount == 0) {
            System.out.println("No employees to display!");
        } else {
            for (int i = 0; i < employeeCount; i++) {
                employees[i].displayDetails();
            }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nWelcome to the Employee Management System!");
            System.out.println("1. Add Manager");
            System.out.println("2. Add Developer");
            System.out.println("3. Display Employee Details");
            System.out.println("4. Display All Employees");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addManager();
                case 2 -> addDeveloper();
                case 3 -> displayEmployeeDetails();
                case 4 -> displayAllEmployees();
                case 5 -> {
                    System.out.println("Thank you for using the Employee Management System!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
