// Lab 8 · Demo 2: multilevel inheritance — parent constructors ALWAYS run first
public class Lab8D2ConstructorOrder {
    public static void main(String[] args) {
        System.out.println("new Puppy():");
        Puppy p = new Puppy();

        System.out.println("\nPuppy can use methods from every level:");
        p.eat();    // from Animal (2 levels up)
        p.bark();   // from Dog
        p.play();   // its own
    }
}

class Animal {
    Animal() { System.out.println("  1. Animal constructor"); }
    void eat() { System.out.println("  eating (Animal)"); }
}

class Dog extends Animal {
    Dog() {
        // super();   <- Java inserts this automatically
        System.out.println("  2. Dog constructor");
    }
    void bark() { System.out.println("  woof (Dog)"); }
}

class Puppy extends Dog {
    Puppy() { System.out.println("  3. Puppy constructor"); }
    void play() { System.out.println("  playing (Puppy)"); }
}
