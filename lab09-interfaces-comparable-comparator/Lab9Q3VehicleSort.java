import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// Lab 9 Q3: two Comparator classes — sort by price, then by model
public class Lab9Q3VehicleSort {
    public static void main(String[] args) {
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new Vehicle("V101", "Tesla", 75000));
        vehicles.add(new Vehicle("V102", "Audi", 55000));
        vehicles.add(new Vehicle("V103", "BMW", 60000));

        Collections.sort(vehicles, new PriceComparator());
        System.out.println("Sorting by Price:");
        for (Vehicle v : vehicles) System.out.println(v);

        Collections.sort(vehicles, new ModelComparator());
        System.out.println("\nSorting by Model:");
        for (Vehicle v : vehicles) System.out.println(v);
    }
}

class Vehicle {
    private String vehicleId;
    private String model;
    private double price;

    Vehicle(String vehicleId, String model, double price) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.price = price;
    }

    String getModel() { return model; }
    double getPrice() { return price; }

    @Override
    public String toString() {
        return "ID: " + vehicleId + " Model: " + model + " Price: " + (long) price;
    }
}

// separate classes -> Vehicle itself is untouched, and we can have as many orders as we like
class PriceComparator implements Comparator<Vehicle> {
    @Override
    public int compare(Vehicle a, Vehicle b) {
        return Double.compare(a.getPrice(), b.getPrice());   // low -> high
    }
}

class ModelComparator implements Comparator<Vehicle> {
    @Override
    public int compare(Vehicle a, Vehicle b) {
        return a.getModel().compareTo(b.getModel());          // alphabetical
    }
}
