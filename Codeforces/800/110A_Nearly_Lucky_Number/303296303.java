// Codeforces: https://codeforces.com/contest/110/A
// Problem: Nearly Lucky Number
// Submission: https://codeforces.com/contest/110/submission/303296303
// Language: Java 21
// Submitted: 2025-01-27T20:35:23.000Z
// Rating: 800
import java.util.Scanner;

public class Nearly_Lucky_Number {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        
        int luckyDigitCount = 0;

        // Count lucky digits (4 and 7)
        while (n != 0) {
            long digit = n % 10;
            if (digit == 4 || digit == 7) {
                luckyDigitCount++;
            }
            n /= 10;
        }

        // Check if luckyDigitCount itself is a lucky number
        if (luckyDigitCount > 0 && isLuckyNumber(luckyDigitCount)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    // Helper function to check if a number is a lucky number
    private static boolean isLuckyNumber(int num) {
        // A number is a lucky number if all its digits are 4 or 7
        while (num > 0) {
            if (num % 10 != 4 && num % 10 != 7) {
                return false;
            }
            num /= 10;
        }
        return true;
    }
}
