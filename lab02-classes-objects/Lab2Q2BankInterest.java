import java.util.Scanner;

// Lab 2 Q2: BankAccount — simple interest = (P * R * T) / 100
public class Lab2Q2BankInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account holder name: ");
        String holder = sc.nextLine();
        System.out.print("Enter principal amount: ");
        double p = sc.nextDouble();
        System.out.print("Enter rate of interest: ");
        double r = sc.nextDouble();
        System.out.print("Enter time in years: ");
        int t = sc.nextInt();

        BankAccount acc = new BankAccount(holder, p, r, t);
        acc.displayDetails();
        sc.close();
    }
}

class BankAccount {
    private String accountHolder;
    private double principal;
    private double rate;
    private int time;

    BankAccount(String accountHolder, double principal, double rate, int time) {
        this.accountHolder = accountHolder;
        this.principal = principal;
        this.rate = rate;
        this.time = time;
    }

    double calculateInterest() {
        return (principal * rate * time) / 100;
    }

    void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Principal: " + principal);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Time: " + time + " years");
        System.out.println("Interest: " + calculateInterest());
    }
}
