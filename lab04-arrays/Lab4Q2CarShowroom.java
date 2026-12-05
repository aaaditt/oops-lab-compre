import java.util.Scanner;

// Lab 4 Q2: array of Car objects, calc totals, 10% Navratri discount, find car with min grand total
public class Lab4Q2CarShowroom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of cars: ");
        int n = sc.nextInt();

        Car[] cars = new Car[n];           // only creates n EMPTY (null) slots!

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Car " + (i + 1) + ":");
            System.out.print("Vehicle ID: ");
            String id = sc.next();
            System.out.print("Base Cost: ");
            float base = sc.nextFloat();
            System.out.print("Excise Duty: ");
            float excise = sc.nextFloat();
            System.out.print("Sales Tax: ");
            float tax = sc.nextFloat();
            cars[i] = new Car(id, base, excise, tax);   // NOW the object exists
        }

        System.out.println("\nOutput:");
        for (int i = 0; i < n; i++) {
            cars[i].calcTotal();
            cars[i].calcGrandTotal();
            System.out.println("Car " + (i + 1) + ": Vehicle ID: " + cars[i].getVehicleId());
            System.out.printf("Total Price: %.2f%n", cars[i].getTotal());
            System.out.printf("Grand Total after 10%% discount: %.2f%n%n", cars[i].getGrandTotal());
            // note: %% prints a literal % in printf
        }

        Car min = Car.findMinGrandTotal(cars);
        System.out.println("Car with minimum grand total:");
        min.display();
        sc.close();
    }
}

class Car {
    private String vehicleId;
    private float baseCost, exciseDuty, salesTax;
    private float total, grandTotal;

    Car(String vehicleId, float baseCost, float exciseDuty, float salesTax) {
        this.vehicleId = vehicleId;
        this.baseCost = baseCost;
        this.exciseDuty = exciseDuty;
        this.salesTax = salesTax;
    }

    void calcTotal() {
        total = baseCost + exciseDuty + salesTax;
    }

    void calcGrandTotal() {
        grandTotal = total * 0.9f;         // 10% discount  (0.9f because grandTotal is float)
    }

    // static: it works on the whole array, not on one particular car
    static Car findMinGrandTotal(Car[] cars) {
        Car min = cars[0];
        for (int i = 1; i < cars.length; i++) {
            if (cars[i].grandTotal < min.grandTotal) min = cars[i];
        }
        return min;
    }

    String getVehicleId() { return vehicleId; }
    float getTotal() { return total; }
    float getGrandTotal() { return grandTotal; }

    void display() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.printf("Base Cost: %.2f%n", baseCost);
        System.out.printf("Excise Duty: %.2f%n", exciseDuty);
        System.out.printf("Sales Tax: %.2f%n", salesTax);
        System.out.printf("Total: %.2f%n", total);
        System.out.printf("Grand Total: %.2f%n", grandTotal);
    }
}
