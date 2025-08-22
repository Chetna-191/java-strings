import java.util.*;

public class FirstNonRepeating {
    public static char firstNonRepeat(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i)]++;
        for (int i = 0; i < s.length(); i++) if (freq[s.charAt(i)] == 1) return s.charAt(i);
        return '\0';
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char c = firstNonRepeat(s);
        System.out.println(c == '\0' ? "No unique char" : c);
        sc.close();
    }
}
