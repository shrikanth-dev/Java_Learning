class BankAccount {
    
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw:"+ amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void displayBalance() {
        System.out.println("Account Holder: "+ accountHolder);
        System.out.println("Current Balance: "+ balance);
    }
}

public class BankAccountMain {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount();

        account1.accountHolder = "Rahul";
        account1.balance = 10000;

        account1.deposit(5000);
        account1.withdraw(2000);

        account1.displayBalance();
    }  
}
