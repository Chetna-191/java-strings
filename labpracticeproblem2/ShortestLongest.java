import java.util.Scanner;

public class ShortestLongest {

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

    public static String[] customSplit(String input) {
        int spaceCount = 0;
        for (int i = 0; i < getLength(input); i++) {
            if (input.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int[] spaceIndexes = new int[spaceCount];
        int idx = 0;
        for (int i = 0; i < getLength(input); i++) {
            if (input.charAt(i) == ' ') {
                spaceIndexes[idx++] = i;
            }
        }

        String[] words = new String[spaceCount + 1];
        int start = 0;

        for (int i = 0; i < spaceCount; i++) {
            words[i] = input.substring(start, spaceIndexes[i]);
            start = spaceIndexes[i] + 1;
        }
        // Last word
        words[spaceCount] = input.substring(start);

        return words;
    }

    public static String[][] getWordLengthTable(String[] words) {
        String[][] table = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(getLength(words[i]));
        }
        return table;
    }

    public static int[] findShortestLongest(String[][] table) {
        int minIdx = 0;
        int maxIdx = 0;
        for (int i = 1; i < table.length; i++) {
            int len = Integer.parseInt(table[i][1]);
            if (len < Integer.parseInt(table[minIdx][1])) {
                minIdx = i;
            }
            if (len > Integer.parseInt(table[maxIdx][1])) {
                maxIdx = i;
            }
        }
        return new int[]{minIdx, maxIdx};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        String[] words = customSplit(input);
        String[][] wordTable = getWordLengthTable(words);
        int[] result = findShortestLongest(wordTable);

        System.out.println("Shortest Word: " + wordTable[result[0]][0]);
        System.out.println("Longest Word: " + wordTable[result[1]][0]);

        sc.close();
    }
}



