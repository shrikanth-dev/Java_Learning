 class EmployeeManagement {
    String name;
    String employeeId;
    String department;
    double salary;

    void DisplayDetails() {
        System.out.println("Employee Name: "+ name);
        System.out.println("EmployeeId: "+ employeeId);
        System.out.println("departement: "+ department);
        System.out.println("Salary: "+salary);
    }
}

public class EmployeeManagementMain {
    public static void main(String[] args) {
        EmployeeManagement employee1 = new EmployeeManagement();

        employee1.name = "somit";
        employee1.employeeId = "1223bfbn";
        employee1.department = "IT";
        employee1.salary = 123456;

        employee1.DisplayDetails();
    }
}
