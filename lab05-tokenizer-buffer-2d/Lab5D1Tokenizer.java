import java.util.StringTokenizer;

// Lab 5 · Demo 1: StringTokenizer — default & custom delimiters, countTokens, longest word
public class Lab5D1Tokenizer {
    public static void main(String[] args) {
        StringTokenizer st = new StringTokenizer("apple,banana;cherry date", ",; ");   // each char is a delimiter
        System.out.println("countTokens at start : " + st.countTokens());   // 4
        System.out.println("first token          : " + st.nextToken());
        System.out.println("countTokens now      : " + st.countTokens() + "   (counts what's LEFT)");
        while (st.hasMoreTokens()) System.out.println("  -> " + st.nextToken());

        StringTokenizer words = new StringTokenizer("Java is an object oriented language");
        String longest = "";
        int count = 0;
        while (words.hasMoreTokens()) {
            String w = words.nextToken();
            count++;
            if (w.length() > longest.length()) longest = w;
        }
        System.out.println("\nwords = " + count + ", longest = " + longest);
    }
}
