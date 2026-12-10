class Employee {

    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {

    @Override
    void work() {
        System.out.println("Developer is writing code");
    }

    void writeCode() {
        System.out.println("Writing java code.");
    }
}

public class Upcasting {
    public static void main(String[] args) {
        
        Employee employee = new Developer();
        employee.work();
    }
}