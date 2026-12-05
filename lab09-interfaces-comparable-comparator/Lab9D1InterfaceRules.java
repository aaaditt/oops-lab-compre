// Lab 9 · Demo 1: interface constants, default methods, interface-type references
public class Lab9D1InterfaceRules {
    public static void main(String[] args) {
        System.out.println("Shape.UNITS = " + Shape.UNITS + "  (interface fields are public static final)");

        Shape s = new Circle(2);           // interface reference, Circle object
        System.out.printf("area = %.2f%n", s.area());
        s.describe();                      // default method inherited from the interface
        // s.radius();                     // ❌ compile error: Shape doesn't know radius()
        // Shape x = new Shape();          // ❌ compile error: can't instantiate an interface

        Circle c = (Circle) s;
        System.out.println("radius = " + c.radius());
    }
}

interface Shape {
    String UNITS = "cm";                   // public static final
    double area();                         // public abstract
    default void describe() {              // Java 8+: default method has a body
        System.out.printf("I am a shape with area %.2f %s^2%n", area(), UNITS);
    }
}

class Circle implements Shape {
    private double r;
    Circle(double r) { this.r = r; }
    public double area() { return Math.PI * r * r; }     // must be PUBLIC
    double radius() { return r; }
}
