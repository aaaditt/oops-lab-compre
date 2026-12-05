// Lab 3 · Demo 2: tour of the String methods you'll actually use
public class Lab3D2StringMethods {
    public static void main(String[] args) {
        String t = "  Object Oriented  ";
        String u = t.trim();
        System.out.println("trim           : [" + u + "]");
        System.out.println("length()       : " + u.length());
        System.out.println("charAt(1)      : " + u.charAt(1));
        System.out.println("indexOf(\"Ori\") : " + u.indexOf("Ori"));
        System.out.println("indexOf('z')   : " + u.indexOf('z') + "   (-1 = not found)");
        System.out.println("substring(7)   : " + u.substring(7));
        System.out.println("substring(0,6) : " + u.substring(0, 6) + "   (end index excluded)");
        System.out.println("contains       : " + u.contains("Ori"));
        System.out.println("startsWith     : " + u.startsWith("Obj"));
        System.out.println("endsWith       : " + u.endsWith("ted"));
        System.out.println("replace        : " + u.replace(' ', '_'));
        System.out.println("toLowerCase    : " + u.toLowerCase());
        System.out.println("compareTo      : \"apple\" vs \"banana\" = " + "apple".compareTo("banana") + " (negative = comes first)");

        String[] parts = "red,green,blue".split(",");
        System.out.println("split          : " + parts.length + " parts, parts[1] = " + parts[1]);

        // classic mini-question: count vowels
        String w = "Encapsulation";
        int vowels = 0;
        for (int i = 0; i < w.length(); i++)
            if ("aeiouAEIOU".indexOf(w.charAt(i)) != -1) vowels++;
        System.out.println("vowels in " + w + " = " + vowels);

        // classic mini-question: palindrome
        String p = "Madam";
        String rev = new StringBuilder(p).reverse().toString();
        System.out.println(p + " is palindrome? " + p.equalsIgnoreCase(rev));
    }
}
