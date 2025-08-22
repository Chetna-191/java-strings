import java.util.*;

public class TextProcessor {

    public static String cleanInput(String input) {
        input = input.trim();
        String[] sentences = input.split("\\.\\s*");
        StringBuilder cleaned = new StringBuilder();
        for (String sentence : sentences) {
            if (!sentence.isEmpty()) {
                sentence = sentence.trim();
                cleaned.append(sentence.substring(0, 1).toUpperCase())
                       .append(sentence.substring(1).toLowerCase())
                       .append(". ");
            }
        }
        return cleaned.toString().trim();
    }

    public static void analyzeText(String text) {
        String cleanText = text.replaceAll("[^a-zA-Z0-9\\s]", "");
        String[] words = cleanText.split("\\s+");
        int wordCount = words.length;
        int sentenceCount = text.split("[.!?]").length;
        int charCount = cleanText.replace(" ", "").length();

        String longestWord = "";
        for (String word : words) {
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }

        Map<Character, Integer> charFrequency = new HashMap<>();
        for (char c : cleanText.replace(" ", "").toCharArray()) {
            charFrequency.put(c, charFrequency.getOrDefault(c, 0) + 1);
        }
        char mostCommonChar = ' ';
        int maxFreq = 0;
        for (Map.Entry<Character, Integer> entry : charFrequency.entrySet()) {
            if (entry.getValue() > maxFreq) {
                mostCommonChar = entry.getKey();
                maxFreq = entry.getValue();
            }
        }

        System.out.println("\n--- TEXT ANALYSIS ---");
        System.out.println("Words: " + wordCount);
        System.out.println("Sentences: " + sentenceCount);
        System.out.println("Characters (excluding spaces): " + charCount);
        System.out.println("Longest word: " + longestWord);
        System.out.println("Most common character: '" + mostCommonChar + "' (" + maxFreq + " times)");
    }

    public static String[] getWordsSorted(String text) {
        String cleanText = text.replaceAll("[^a-zA-Z0-9\\s]", "");
        String[] words = cleanText.split("\\s+");
        Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
        return words;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== TEXT PROCESSOR ===");
        System.out.print("Enter a paragraph: ");
        String paragraph = scanner.nextLine();

        String cleanedParagraph = cleanInput(paragraph);
        analyzeText(cleanedParagraph);

        String[] sortedWords = getWordsSorted(cleanedParagraph);
        System.out.println("\n--- SORTED WORDS ---");
        for (String word : sortedWords) {
            System.out.println(word);
        }

        System.out.print("\nEnter a word to search: ");
        String searchWord = scanner.nextLine().trim();

        boolean found = false;
        for (String word : sortedWords) {
            if (word.equalsIgnoreCase(searchWord)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("The word '" + searchWord + "' was found in the text.");
        } else {
            System.out.println("The word '" + searchWord + "' was NOT found in the text.");
        }

        scanner.close();
    }
}

