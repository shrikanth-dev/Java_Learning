public class EmployeeDetails {
    public static void main(String[] args) {
        String name = "Rahul";
        int age = 24;
        double monthlySalary = 35000.0;
        boolean isActive = true;

        double annualSalary = monthlySalary * 12;

        double salaryAfterDeduction = monthlySalary * 0.90;


        System.out.println("Employee Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("MonthlySalary:" + monthlySalary);
        System.out.println("isactive: " + isActive);
        System.out.println("salaryAfterDeduction" + salaryAfterDeduction);

    }
}