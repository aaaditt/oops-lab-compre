// Lab 10 Q2: throw + throws with built-in exceptions, handled with multiple catch blocks
public class Lab10Q2StringProcessor {
    public static void main(String[] args) {
        String[] words = {"hello", null, "world"};
        int[] indices = {0, 1, -1, 5};

        for (int idx : indices) {
            try {
                String result = StringProcessorUtility.processString(words, idx);
                System.out.println("Processed string: " + result);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Array index out of range.");
            }
        }
    }
}

class StringProcessorUtility {
    // 'throws' DECLARES what may go wrong (both unchecked here -> documentation for the caller)
    static String processString(String[] words, int index)
            throws NullPointerException, ArrayIndexOutOfBoundsException {

        if (index < 0) {
            // 'throw' RAISES an exception object right now
            throw new IllegalArgumentException("Index cannot be negative.");
        }

        String word = words[index];   // index >= length -> Java throws ArrayIndexOutOfBoundsException itself

        if (word == null) {
            throw new NullPointerException("String value is null.");
        }
        return word.toUpperCase();
    }
}
