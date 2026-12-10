class Employee {

    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {
    void writeCode() {
        System.out.println("Developer is writing java code");
    }
}

public class DowncastingDemo {
    public static void main(String[] args) {
        
        Employee employee = new Developer();

        Developer developer = (Developer) employee;

        developer.work();
        developer.writeCode();
    }
}