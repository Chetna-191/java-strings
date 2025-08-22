import java.util.Scanner;

public class SplitCompare {
    public static int getLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {
            return count;
        }
    }

    public static String[] customSplit(String str) {
        int count = 1;
        for (int i = 0; i < getLength(str); i++) {
            if (str.charAt(i) == ' ') count++;
        }

        int[] spaces = new int[count + 1]; // ✅ FIXED HERE
        int index = 0;
        spaces[index++] = -1;

        for (int i = 0; i < getLength(str); i++) {
            if (str.charAt(i) == ' ') spaces[index++] = i;
        }

        spaces[index] = getLength(str); // ✅ Now safe to assign

        String[] words = new String[count];
        for (int i = 0; i < count; i++) {
            int start = spaces[i] + 1;
            int end = spaces[i + 1];
            String word = "";
            for (int j = start; j < end; j++) {
                word += str.charAt(j);
            }
            words[i] = word;
        }
        return words;
    }

    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] custom = customSplit(input);
        String[] builtin = input.split(" ");
        System.out.println("Are splits equal? " + compareArrays(custom, builtin));
        sc.close();
    }
}

