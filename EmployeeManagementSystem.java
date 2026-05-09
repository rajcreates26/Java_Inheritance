// Employee Management System using Inheritance

class Employee {
    String name;
    int employeeId;
    double salary;

    // Constructor
    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    // Method to display employee details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Base Salary: " + salary);
    }

    // Method to calculate salary
    double calculateSalary() {
        return salary;
    }
}

// FullTimeEmployee subclass
class FullTimeEmployee extends Employee {
    double bonus;

    // Constructor
    FullTimeEmployee(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    // Overriding calculateSalary()
    @Override
    double calculateSalary() {
        return salary + bonus;
    }

    // Overriding displayDetails()
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

// PartTimeEmployee subclass
class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    // Constructor
    PartTimeEmployee(String name, int employeeId, int hoursWorked, double hourlyRate) {
        super(name, employeeId, 0);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // Overriding calculateSalary()
    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    // Overriding displayDetails()
    @Override
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

// Main class
public class EmployeeManagementSystem {
    public static void main(String[] args) {

        // Full-time employee object
        FullTimeEmployee emp1 = new FullTimeEmployee(
                "Raj", 101, 50000, 10000);

        // Part-time employee object
        PartTimeEmployee emp2 = new PartTimeEmployee(
                "Aman", 102, 40, 500);

        System.out.println("----- Full Time Employee -----");
        emp1.displayDetails();

        System.out.println("\n----- Part Time Employee -----");
        emp2.displayDetails();
    }
}