// Lab 10 · Demo 4: your own CHECKED exception — 'throws' becomes mandatory
public class Lab10D4CustomException {
    public static void main(String[] args) {
        Wallet w = new Wallet(100);
        try {
            w.withdraw(30);
            w.withdraw(200);                     // throws -> jumps to catch
            System.out.println("never printed");
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Balance left: " + w.balance);
        }
    }
}

class InsufficientFundsException extends Exception {     // extends Exception -> CHECKED
    InsufficientFundsException(String msg) { super(msg); }
}

class Wallet {
    double balance;
    Wallet(double balance) { this.balance = balance; }

    // remove 'throws ...' and this won't compile — that's what "checked" means
    void withdraw(double amt) throws InsufficientFundsException {
        if (amt > balance)
            throw new InsufficientFundsException("Cannot withdraw " + amt + ", balance is " + balance);
        balance -= amt;
        System.out.println("Withdrew " + amt);
    }
}
