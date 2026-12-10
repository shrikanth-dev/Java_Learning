class Employee {
    String name;
    int employeeId;
    double salary;

    Employee(String name, double salary, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayRole() {
        System.out.println(name+"is a General Employee");
    }

    void displaySalary() {
        System.out.println("Salary is: RS"+salary);
    }
}

class Manager extends Employee {
    int teamSize;

    Manager(String name, int employeeId, double salary, int teamSize) {
        super(name, salary, employeeId);
        this.teamSize = teamSize;
    }

    @Override 
    void displayRole() {
        System.out.println(name+" is a manager");
    }

    void manageTeam() {
        System.out.println("Managing "+teamSize+" employees");
    }
}

class Developer extends Employee {
    String language;

    Developer(String name, int employeeId, double salary, String language) {
        super(name, salary, employeeId);
        this.language = language;
    }

    @Override 
    void displayRole() {
        System.out.println(name+" is a developer");
    }

    void writeCode() {
        System.out.println("Programming language is: "+language);
    }
}



public class EmployeePolymorphismDemo {
    public static void main(String[] args) {
        Employee employee1 = new Manager("Rahul", 102, 133302, 5);
        Employee employee2 = new Developer("sunder", 12, 59954, "java");

        employee1.displayRole();
        employee1.displaySalary();

        System.out.println();
        employee2.displayRole();
        employee2.displaySalary();

        if (employee1 instanceof Manager manager) {
            manager.manageTeam();
        }

        if (employee2 instanceof Developer developer) {
            developer.writeCode();
        }

    }
    
}
