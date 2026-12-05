// Lab 2 · Demo 3: Java is ALWAYS pass-by-value (for objects, the value is a copy of the reference)
public class Lab2D3PassByValue {
    public static void main(String[] args) {
        int x = 5;
        changePrimitive(x);
        System.out.println("primitive after changePrimitive : " + x);        // 5 — unchanged

        Box box = new Box(5);
        changeField(box);
        System.out.println("object after changeField        : " + box.value); // 99 — same object modified

        reassign(box);
        System.out.println("object after reassign           : " + box.value); // still 99
    }

    static void changePrimitive(int n) { n = 99; }       // changes the COPY
    static void changeField(Box b) { b.value = 99; }     // copy of reference -> SAME object
    static void reassign(Box b) { b = new Box(-1); }     // points the local copy elsewhere; caller unaffected
}

class Box {
    int value;
    Box(int value) { this.value = value; }
}
