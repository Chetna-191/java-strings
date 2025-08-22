import java.util.*;

public class NestedLoopFreq {
    public static String[][] nestedFreq(String s) {
        char[] arr = s.toCharArray();
        int[] freq = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            freq[i] = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    freq[i]++;
                    arr[j] = '0';
                }
            }
        }
        String[][] res = new String[arr.length][2];
        int idx = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != '0') {
                res[idx][0] = String.valueOf(arr[i]);
                res[idx][1] = String.valueOf(freq[i]);
                idx++;
            }
        }
        return Arrays.copyOf(res, idx);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String[][] res = nestedFreq(s);
        for (String[] row : res) System.out.println(row[0] + " : " + row[1]);
        sc.close();
    }
}
