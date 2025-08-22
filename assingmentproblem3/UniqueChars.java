import java.util.*;

public class UniqueChars {
    public static int strLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (Exception e) {}
        return count;
    }
    public static char[] uniqueCharacters(String s) {
        int len = strLength(s);
        char[] temp = new char[len];
        int index = 0;
        for (int i = 0; i < len; i++) {
            boolean unique = true;
            for (int j = 0; j < i; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    unique = false;
                    break;
                }
            }
            if (unique) temp[index++] = s.charAt(i);
        }
        return Arrays.copyOf(temp, index);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char[] res = uniqueCharacters(s);
        for (char c : res) System.out.print(c + " ");
        sc.close();
    }
}
