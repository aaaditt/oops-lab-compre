// Lab 9 · Demo 2: abstract class — can have constructors, fields, AND abstract methods
public class Lab9D2AbstractClass {
    public static void main(String[] args) {
        Employee[] staff = { new Manager("Riya", 50000), new Intern("Kabir", 120, 100) };
        for (Employee e : staff) e.printPay();      // concrete method calls the abstract pay()
        // Employee e = new Employee("x");          // ❌ compile error: Employee is abstract
    }
}

abstract class Employee {
    protected String name;
    Employee(String name) { this.name = name; }    // abstract classes CAN have constructors
    abstract double pay();                         // no body — children MUST implement
    void printPay() { System.out.println(name + " earns " + pay()); }
}

class Manager extends Employee {
    private double base;
    Manager(String name, double base) { super(name); this.base = base; }
    double pay() { return base * 1.2; }
}

class Intern extends Employee {
    private int hours; private double rate;
    Intern(String name, int hours, double rate) { super(name); this.hours = hours; this.rate = rate; }
    double pay() { return hours * rate; }
}
