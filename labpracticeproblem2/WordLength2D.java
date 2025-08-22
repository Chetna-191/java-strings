import java.util.Scanner;

public class WordLength2D {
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

        int[] spaces = new int[count + 1];  // <-- fix here
        int index = 0;
        spaces[index++] = -1;

        for (int i = 0; i < getLength(str); i++) {
            if (str.charAt(i) == ' ') spaces[index++] = i;
        }

        spaces[index] = getLength(str);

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

    public static String[][] getWordLengthTable(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(getLength(words[i]));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] words = customSplit(input);
        String[][] table = getWordLengthTable(words);
        System.out.println("Word\tLength");
        for (int i = 0; i < table.length; i++) {
            System.out.println(table[i][0] + "\t" + Integer.parseInt(table[i][1]));
        }
        sc.close();
    }
}

