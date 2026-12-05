// Lab 3 · Demo 3: encapsulation — private fields + validating setter
public class Lab3D3Encapsulation {
    public static void main(String[] args) {
        Wallet3 w = new Wallet3();
        w.setBalance(500);
        System.out.println("balance = " + w.getBalance());

        w.setBalance(-1000);                      // setter REJECTS bad data
        System.out.println("balance = " + w.getBalance());

        // w.balance = -1000;                     // ❌ compile error: balance has private access
    }
}

class Wallet3 {
    private double balance;                       // hidden from outside

    public double getBalance() { return balance; }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Rejected: balance can't be negative");
            return;
        }
        this.balance = balance;
    }
}
