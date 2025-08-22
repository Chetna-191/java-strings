import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your full name (First and Last): ");
        String fullName = scanner.nextLine();

       
        System.out.print("Enter your favorite programming language: ");
        String favLang = scanner.nextLine();

        System.out.print("Write a sentence about your programming experience: ");
        String experience = scanner.nextLine();

      
        String[] nameParts = fullName.trim().split(" ");
        String firstName = nameParts.length > 0 ? nameParts[0] : "";
        String lastName = nameParts.length > 1 ? nameParts[1] : "";

      
        String noSpaces = experience.replace(" ", "");
        int charCount = noSpaces.length();

       
        String langUpper = favLang.toUpperCase();

        System.out.println("\n--- Summary ---");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Favorite Programming Language: " + langUpper);
        System.out.println("Your experience sentence: " + experience);
        System.out.println("Total characters in your sentence (excluding spaces): " + charCount);

        scanner.close();
    }
}
