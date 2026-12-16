abstract class Employee {
    String name;
    int employeeId;
    double basicSalary;

    Employee(String name, int employeeId, double basicSalary) {
        this.name = name;
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
    }

    abstract double calculateSalary();

    abstract void getRole();

    void displayDetails() {
        System.out.println("\n ------ Employee Details ------");

        System.out.println("name: "+name);
        System.out.println("employeeId: "+employeeId);
        System.out.println("basicSalary: "+basicSalary);
        System.out.println("Salary: "+calculateSalary());
    }

}

class Manager extends Employee {

    Manager(String name, int employeeId, double basicSalary) {
        super(name, employeeId, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }

    @Override
    void getRole() {
        System.out.println(name+" is a Manager");
    }
}

class Developer extends Employee {
    Developer(String name, int employeeId, double basicSalary) {
        super(name, employeeId, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.15);
    }

    @Override
    void getRole() {
        System.out.println(name+" is a Developer");
    }
 }

 class Intern extends Employee {
    Intern (String name, int employeeId, double basicSalary) {
        super(name, employeeId, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary +(basicSalary * 0.05);
    }

    @Override
    void getRole() {
        System.out.println(name+" is an Intern");
    }
 }


public class EmployeeSalaryManagement {
    public static void main(String[] args) {
        Employee[] employees = {
            new Manager("Sushal", 1001, 120000),
            new Developer("sunil",1002, 100000),
            new Intern("Roshan", 1003, 50000),
        };

        for ( Employee emp: employees) {
            emp.getRole();
            emp.displayDetails();
        }

       

    }
}
