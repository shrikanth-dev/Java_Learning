class Account {
    String accountHolder;
    String accountNumber;
    double balance;

    Account() {
        this("unknown", "not Assigned", 0);
    }

    Account(String accountHolder, String accountNumber) {
        this(accountHolder, accountNumber, 1000 );
    }

    Account (String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0 ) {
            this.balance += amount;
            System.out.println("Deposit successful: "+amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println("withdrawn amount: "+amount);
        } else {
            System.out.println("Invalid withdrawal or Insufficiet balance");
        }
    }

    void displayAccountDetails() {
        System.out.println("=====Account Details=========");
        System.out.println("accountHolder: "+accountHolder);
        System.out.println("accountNumber: "+accountNumber);
        System.out.println("Balance: "+balance);
    }
}

public class BankAccount {
    public static void main(String[] args) {
        Account account1 = new Account("shiva", "ACC100", 120);
        Account account2 = new Account("Rahul", "ACC101");
        Account account3 = new  Account("ramana", "ACC102", 10000);

        account1.displayAccountDetails();
        account2.displayAccountDetails();
        account3.displayAccountDetails();

        account3.deposit(1250);
        account3.withdraw(1000);
        account3.displayAccountDetails();

        account2.deposit(120);
        account2.displayAccountDetails();

    }
}
