// Lab 4 · Demo 2: 'new Pet[3]' creates 3 EMPTY slots, not 3 Pets.
// This program CRASHES ON PURPOSE with NullPointerException — then read the fix below.
public class Lab4D2NullObjects {
    public static void main(String[] args) {
        Pet[] pets = new Pet[3];
        System.out.println("pets[0] = " + pets[0]); // null

        // FIX: create each object first — uncomment these 2 lines and run again
        // for (int i = 0; i < pets.length; i++)
        // pets[i] = new Pet("Pet" + (i + 1));

        for (Pet p : pets)
            p.speak(); // 💥 NullPointerException if not created
        System.out.println("All pets spoke.");
    }
}

class Pet {
    String name;

    Pet(String name) {
        this.name = name;
    }

    void speak() {
        System.out.println(name + " says hi");
    }
}
