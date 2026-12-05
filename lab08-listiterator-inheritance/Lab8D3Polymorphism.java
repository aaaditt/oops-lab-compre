// Lab 8 · Demo 3: overriding + runtime polymorphism (and overloading for contrast)
public class Lab8D3Polymorphism {
    public static void main(String[] args) {
        // parent-type references, child objects
        Payment[] payments = { new Payment(), new CardPayment(), new UpiPayment() };
        for (Payment p : payments) {
            p.pay(500);        // which version runs is decided at RUNTIME by the actual object
        }

        Payment p = new CardPayment();
        // p.swipe();                      // ❌ compile error: reference type Payment has no swipe()
        ((CardPayment) p).swipe();         // ✅ downcast first
        System.out.println("p instanceof CardPayment? " + (p instanceof CardPayment));

        // overloading = same class, different params, decided at COMPILE time
        Receipt r = new Receipt();
        r.print(500);
        r.print(500, "INR");
    }
}

class Payment {
    void pay(double amt) { System.out.println("Generic payment of " + amt); }
}

class CardPayment extends Payment {
    @Override
    void pay(double amt) { System.out.println("Card payment of " + amt + " (+2% fee)"); }
    void swipe() { System.out.println("Card swiped"); }
}

class UpiPayment extends Payment {
    @Override
    void pay(double amt) { System.out.println("UPI payment of " + amt + " (no fee)"); }
}

class Receipt {
    void print(double amt) { System.out.println("Receipt: " + amt); }
    void print(double amt, String currency) { System.out.println("Receipt: " + amt + " " + currency); }
}
