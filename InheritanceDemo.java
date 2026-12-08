class Employee {
    protected String name;
    protected int employeeId;
    protected double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void DisplayDetails() {
        System.out.println("|\n ==============Employee Details =============");
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Salary: " + salary);
    }
}

class Manager extends Employee {
    int teamSize;

    Manager(String name, int employeeId, double salary, int teamSize) {
        super(name, employeeId, salary);
        this.teamSize = teamSize;
    }

    void displayManagerDetails() {
        System.out.println("\n ----Manager Detatils----");
        super.DisplayDetails();
        System.out.println("Team Size: " + teamSize);
    }
}

class Developer extends Employee {
    String programmingLanguage;

    Developer(String name, int employeeId, double salary, String language) {
        super(name, employeeId, salary);
        this.programmingLanguage = language;
    }

    void displayDeveloperDetails() {
        System.out.println("\n --------Developer Details---------");
        super.DisplayDetails();
        System.out.println("Programming Language: "+programmingLanguage);
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Manager manager = new Manager("Rahul", 101, 60000, 5);
        Developer developer = new Developer("Arun", 102, 45000, "Java");

        manager.displayManagerDetails();
        developer.displayDeveloperDetails();
    }
}
