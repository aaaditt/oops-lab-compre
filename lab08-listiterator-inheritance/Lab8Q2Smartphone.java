// Lab 8 Q2: inheritance with extends + calling parent method via super (no overriding)
public class Lab8Q2Smartphone {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone("Samsung", true, "Android");
        phone.showDetails();
    }
}

class ElectronicDevice {
    protected String brand;          // protected: visible to subclasses
    protected boolean powerStatus;

    ElectronicDevice(String brand, boolean powerStatus) {
        this.brand = brand;
        this.powerStatus = powerStatus;
    }

    void displayStatus() {
        System.out.println("Brand: " + brand);
        System.out.println("Power Status: " + (powerStatus ? "ON" : "OFF"));
    }
}

class Smartphone extends ElectronicDevice {
    private String operatingSystem;

    Smartphone(String brand, boolean powerStatus, String operatingSystem) {
        super(brand, powerStatus);              // parent constructor FIRST
        this.operatingSystem = operatingSystem;
    }

    // a NEW method (different name) — this is NOT overriding
    void showDetails() {
        super.displayStatus();                  // call parent's method via super
        System.out.println("Operating System: " + operatingSystem);
    }
}
