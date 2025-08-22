import java.util.*;

public class UniqueCharFreq {
    public static char[] uniqueCharacters(String s) {
        String u = "";
        for (int i = 0; i < s.length(); i++) if (u.indexOf(s.charAt(i)) == -1) u += s.charAt(i);
        return u.toCharArray();
    }
    public static String[][] freqWithUnique(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i)]++;
        char[] unique = uniqueCharacters(s);
        String[][] res = new String[unique.length][2];
        for (int i = 0; i < unique.length; i++) {
            res[i][0] = String.valueOf(unique[i]);
            res[i][1] = String.valueOf(freq[unique[i]]);
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String[][] res = freqWithUnique(s);
        for (String[] row : res) System.out.println(row[0] + " : " + row[1]);
        sc.close();
    }
}
