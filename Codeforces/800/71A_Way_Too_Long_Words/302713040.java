// Codeforces: https://codeforces.com/contest/71/A
// Problem: Way Too Long Words
// Submission: https://codeforces.com/contest/71/submission/302713040
// Language: Java 21
// Submitted: 2025-01-24T07:58:08.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the number of words
        int n = scanner.nextInt();
        scanner.nextLine();  // Consume the newline character after the integer

        // Loop through each word
        for (int i = 0; i < n; i++) {
            String word = scanner.nextLine();

            // If the word length is greater than 10, abbreviate it
            if (word.length() > 10) {
                String abbreviation = word.charAt(0) + String.valueOf(word.length() - 2) + word.charAt(word.length() - 1);
                System.out.println(abbreviation);
            } else {
                // If the word length is 10 or less, print it unchanged
                System.out.println(word);
            }
        }

        scanner.close();  // Close the scanner
    }
}
