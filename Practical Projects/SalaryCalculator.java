public class SalaryCalculator {
    public static void main(String[] args) {
        double monthlySalary = 45000.0;
        double bonus = 5000.0;
        double taxPercentage = 10.0;

        double annualSalary = monthlySalary * 12;
        double totalMonthlyIncome = monthlySalary + bonus;
        double taxAmount = totalMonthlyIncome * taxPercentage / 100;
        double takeHomeSalary = totalMonthlyIncome - taxAmount;

        boolean earnsAboveMinimum = monthlySalary  >= 30000;

        boolean receiveBonus = earnsAboveMinimum && bonus > 0;

        double savings = 0;
         savings += takeHomeSalary * 0.20;

        System.out.println("Monthly Salary: " + monthlySalary);
        System.out.println("Annual Salary: " + annualSalary);
        System.out.println("Tax Amount: " + totalMonthlyIncome);
        System.out.println("Take-Home Salary: " + takeHomeSalary);
        System.out.println("Above Minimum Salary: " + earnsAboveMinimum);
        System.out.println("Receive Bonus: " + receiveBonus);
        System.out.println("Monthly Savings: " + savings);
    }
}
