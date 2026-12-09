class Employee {
     String name;
     int employeeId;
     double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayyDetails() {
        System.out.println("employee Name: " + name);
        System.out.println("Employee Id: " + employeeId);
        System.out.println("salary: " + salary);
    }

    double calculateAnnualSalary() {
        return  salary * 12;
    }
}

class Manager extends Employee {
    int teamSize;

    Manager(String name, int employeeId, double salary, int teamSize) {
        super(name, employeeId, salary);
        this.teamSize = teamSize;
    }

    void displayManagerDetails() {
        super.displayyDetails();
        System.out.println("team Size is: " + teamSize);
        System.out.println("Annual Salary: "+calculateAnnualSalary());
    }

    void displayRole() {
        System.out.println("Role: Manager");
    }
}

class Developer extends Employee {
    String programmingLanguage;

    Developer(String name, int employeeId, double salary, String programmingLanguage) {
        super(name, employeeId, salary);
        this.programmingLanguage = programmingLanguage;
    }

    void displayDeveloperDetails() {
        super.displayyDetails();
        System.out.println("Programming Language: " + programmingLanguage);
        System.out.println("Annual Salary: "+calculateAnnualSalary());
    }

    void displayRole() {
        System.out.println("Role: Developer");
    }
}

public class EmployeeManagementInheritance {
    public static void main(String[] args) {

        Manager manager1 = new Manager("rohit", 112, 12000, 4);
        Manager manager2 = new Manager("shamala", 113, 100000, 6);

        Developer dev1 = new Developer("raghu", 102, 56000, "react");
        Developer dev2 = new Developer("rithu", 103, 70000, "Java");

        
        System.out.println("-----Manager Details------");
        manager1.displayManagerDetails();
        manager1.displayRole();
        System.out.println();
        manager2.displayManagerDetails();

        System.out.println();
        System.out.println("------- Developer Details------");
        dev1.displayDeveloperDetails();
        System.out.println();
        dev2.displayDeveloperDetails();
        dev2.displayRole();
    }
}
