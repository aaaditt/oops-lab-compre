import java.util.Scanner;

// Lab 10 Q1: catch StringIndexOutOfBoundsException so the program doesn't terminate abnormally
public class Lab10Q1CharacterExtractor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter position: ");
        int position = sc.nextInt();

        CharacterExtractor ce = new CharacterExtractor();
        Character ch = ce.getCharacter(text, position);
        if (ch != null) {
            System.out.println("Character at position " + position + ": " + ch);
        }
        System.out.println("Program continues normally.");   // proves no crash
        sc.close();
    }
}

class CharacterExtractor {
    // returns Character (wrapper) so we can return null on error
    Character getCharacter(String text, int position) {
        try {
            return text.charAt(position);            // risky line
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: Position out of range.");
            return null;
        }
    }
}
