class Employee {
    String name;
    int employeeId;
    double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    double calculateBonus() {
        return salary * 0.05;
    }

    void displayDetails() {
        System.out.println("\n ---- Employee Details ------");
        System.out.println("Employee name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Emploee salary: " + salary);
        System.out.println("Bonus: " + calculateBonus());
    }
}

class Manager extends Employee {

    Manager(String name, int employeeId, double salary) {
        super(name, employeeId, salary);

    }

    @Override
    double calculateBonus() {
        return salary * 0.15;
    }

    void manageTeam() {
        System.out.println(name + " managng the team");
    }

}

class Developer extends Employee {

    Developer(String name, int employeeId, double salary) {
        super(name, employeeId, salary);
    }

    @Override
    double calculateBonus() {
        return salary * 0.10;
    }

    void writeCode() {
        System.out.println("developer writing the code.");
    }

}

public class EmployeePolymorphism {
    public static void main(String[] args) {

        Employee manager = new Manager("sunder", 1221, 60000);
        Employee developer = new Developer("rithu", 1212, 45000);

        manager.displayDetails();
        developer.displayDetails();

        if (manager instanceof Manager m1) {
            m1.manageTeam();
        }

        if (developer instanceof Developer dev1) {
            dev1.writeCode();
        }

    }

}
