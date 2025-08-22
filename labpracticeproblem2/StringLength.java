import java.util.Scanner;

public class StringLength {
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        System.out.println("Length (user method): " + getLength(input));
        System.out.println("Length (built-in): " + input.length());
        sc.close();
    }
}
