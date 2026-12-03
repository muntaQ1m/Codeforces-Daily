// Codeforces: https://codeforces.com/contest/281/A
// Problem: Word Capitalization
// Submission: https://codeforces.com/contest/281/submission/303441815
// Language: Java 21
// Submitted: 2025-01-28T21:57:01.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    

    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        s = Character.toUpperCase(s.charAt(0)) + s.substring(1);
        System.out.print(s);
 
    }
}
