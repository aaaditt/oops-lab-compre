import java.util.Scanner;
import java.util.StringTokenizer;

// Lab 5 Q1: reverse each word of an SMS using StringTokenizer + StringBuffer
public class Lab5Q1SMSFilter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter SMS: ");
        String sms = sc.nextLine();

        SMSFilter filter = new SMSFilter();
        System.out.println("Filtered SMS: " + filter.filter(sms));
        sc.close();
    }
}

class SMSFilter {
    String filter(String text) {
        StringTokenizer st = new StringTokenizer(text);   // splits on whitespace
        StringBuffer result = new StringBuffer();

        while (st.hasMoreTokens()) {
            String word = st.nextToken();
            StringBuffer sb = new StringBuffer(word);
            result.append(sb.reverse());                  // reverse() changes sb itself
            if (st.hasMoreTokens()) result.append(" ");   // no trailing space
        }
        return result.toString();
    }
}
