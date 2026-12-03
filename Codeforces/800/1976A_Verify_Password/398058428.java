// Codeforces: https://codeforces.com/contest/1976/A
// Problem: Verify Password
// Submission: https://codeforces.com/contest/1976/submission/398058428
// Language: Java 21
// Submitted: 2026-11-10T16:48:25.000Z
// Rating: 800
import java.util.Arrays;
import java.util.Scanner;

public class Verify_Password {
    

public static boolean isValidCharacters(String s) {
    for (char ch : s.toCharArray()) {
        if (!(ch >= 'a' && ch <= 'z') &&
            !(ch >= '0' && ch <= '9')) {
            return false;
        }
    }
    return true;
}

public static boolean check(String s) {
    for (int i = 0; i < s.length() - 1; i++) {
        if (Character.isLetter(s.charAt(i)) &&
            Character.isDigit(s.charAt(i + 1))) {
            return false;
        }
    }
    return true;
}

public static boolean isAscendingChars(String s) {
    char prev = 'a';

    for (char ch : s.toCharArray()) {
        if (ch >= 'a' && ch <= 'z') {
            if (ch < prev)
                return false;

            prev = ch;
        }
    }
    return true;
}

public static boolean isAscendingDigits(String s) {
    char prev = '0';

    for (char ch : s.toCharArray()) {
        if (ch >= '0' && ch <= '9') {
            if (ch < prev)
                return false;

            prev = ch;
        }
    }
    return true;
}


    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        int n = scanner.nextInt();

        while (n-- >0) {
            int length = scanner.nextInt();
            String s = scanner.next();

            if (isAscendingChars(s) && isAscendingDigits(s) && isValidCharacters(s) && check(s))
                System.out.println("YES");
            else
                System.out.println("NO");

        }
    }
}
