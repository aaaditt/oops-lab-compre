// Lab 8 Q3: method OVERRIDING + super.displayAccountInfo()
public class Lab8Q3CheckingAccount {
    public static void main(String[] args) {
        CheckingAccount acc = new CheckingAccount("CHK12345", 2500.0, 500.0);
        acc.displayAccountInfo();

        // bonus: runtime polymorphism — parent reference, child object
        System.out.println("\nVia an Account reference:");
        Account ref = acc;
        ref.displayAccountInfo();      // still runs CheckingAccount's version
    }
}

class Account {
    protected String accountNumber;
    protected double balance;

    Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class CheckingAccount extends Account {
    private double overdraftLimit;

    CheckingAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override                                   // SAME name + params as the parent method
    void displayAccountInfo() {
        super.displayAccountInfo();             // parent part first
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}
