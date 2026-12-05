// Lab 5 · Demo 2: StringBuffer methods (it changes ITSELF) + the equals() trap
public class Lab5D2StringBuffer {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");      System.out.println("append(\" World\")  : " + sb);
        sb.insert(0, ">> ");      System.out.println("insert(0, \">> \")  : " + sb);
        sb.replace(3, 8, "Hi");   System.out.println("replace(3, 8, Hi) : " + sb);
        sb.delete(0, 3);          System.out.println("delete(0, 3)      : " + sb);
        sb.setCharAt(0, 'h');     System.out.println("setCharAt(0, 'h') : " + sb);
        sb.reverse();             System.out.println("reverse()         : " + sb);
        System.out.println("length()          : " + sb.length());

        StringBuffer x = new StringBuffer("a"), y = new StringBuffer("a");
        System.out.println("\nx.equals(y)                       : " + x.equals(y) + "  <- compares REFERENCES!");
        System.out.println("x.toString().equals(y.toString()) : " + x.toString().equals(y.toString()));

        // capitalise first letter of each word
        StringBuffer cap = new StringBuffer();
        for (String w : "hello from acm".split(" "))
            cap.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        System.out.println("\ncapitalised: " + cap.toString().trim());
    }
}
