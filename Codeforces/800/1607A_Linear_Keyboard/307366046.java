// Codeforces: https://codeforces.com/contest/1607/A
// Problem: Linear Keyboard
// Submission: https://codeforces.com/contest/1607/submission/307366046
// Language: Java 21
// Submitted: 2025-02-23T05:44:50.000Z
// Rating: 800
import java.util.Scanner;

public class KeyboardTypingTime {

    // Method to calculate the time to type the word
    public static int calculateTypingTime(String layout, String word) {
        int time = 0;

        // Iterate through each character in the word
        for (int i = 1; i < word.length(); i++) {
            // Find the position of the previous character and the current character in the layout
            int previousPosition = layout.indexOf(word.charAt(i - 1));
            int currentPosition = layout.indexOf(word.charAt(i));

            // Calculate the absolute difference between the positions
            time += Math.abs(currentPosition - previousPosition);
        }

        return time;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the number of test cases
        int testCases = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        for (int i = 0; i < testCases; i++) {
            // Read the keyboard layout and the word to be typed
            String layout = scanner.nextLine();
            String word = scanner.nextLine();

            // Calculate and print the time for each test case
            int time = calculateTypingTime(layout, word);
            System.out.println(time);
        }
    }
}
