// Lab 2 · Demo 1: static (shared) vs instance (per-object) variables + constructor chaining with this(...)
public class Lab2D1StaticVsInstance {
    public static void main(String[] args) {
        Student2 a = new Student2("Asha");
        Student2 b = new Student2("Ravi");
        Student2 c = new Student2();                 // no-arg constructor -> this("Unknown")

        System.out.println("names (instance, one each): " + a.name + ", " + b.name + ", " + c.name);
        System.out.println("count (static, shared)    : " + Student2.count);   // 3

        a.name = "Asha K";                            // changes only a
        Student2.count = 100;                         // changes it for EVERYONE
        System.out.println("b.name still              : " + b.name);
        System.out.println("b.count / c.count         : " + b.count + " / " + c.count);
    }
}

class Student2 {
    static int count = 0;    // ONE copy for the whole class
    String name;             // one copy PER object

    Student2() {
        this("Unknown");     // calls the other constructor; must be the FIRST statement
    }

    Student2(String name) {
        this.name = name;    // this.name = field, name = parameter
        count++;
    }
}
