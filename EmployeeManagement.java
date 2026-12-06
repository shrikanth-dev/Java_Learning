class Employee {
    private String name;
    private int employeeId;
    private String department;
    private double salary;

    public Employee(String name, int employeeId, String department, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.department = department;

        setSalary(salary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Invalid employee name!");
        }
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department != null && !department.trim().isEmpty()) {
            this.department = department;
        } else {
            System.out.println("Invalid department");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative!");
        }
    }

    public double calculateAnnualSalary() {
        return salary * 12;
    }

    public void displayDetails() {
        System.out.println("\n===== EMPLOYEE DETAILS ======");

        System.out.println("Name: "+getName());
        System.out.println("Employee ID: "+getEmployeeId());
        System.out.println("Department: "+getDepartment());
        System.out.println("Monthly Salary: "+getSalary());

        System.out.println("Annual Salary: "+calculateAnnualSalary());
    }
}



public class EmployeeManagement {
   public static void main(String[] args) {
        Employee employee1 = new Employee("Rahul", 101, "Development", 35000);
        Employee employee2 = new Employee("Arun", 102, "Testing", 40000);

        employee1.displayDetails();
        employee2.displayDetails();

        employee1.setSalary(45000);

        employee2.setSalary(-5000);

        System.out.println("\n ==== UPDATED EMPLOYEE ====");
        System.out.println("Name: "+employee1.getName());
        System.out.println("Salary: "+employee1.getSalary());
   } 
}
