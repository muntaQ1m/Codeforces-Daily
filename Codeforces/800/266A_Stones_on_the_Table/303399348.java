// Codeforces: https://codeforces.com/contest/266/A
// Problem: Stones on the Table
// Submission: https://codeforces.com/contest/266/submission/303399348
// Language: Java 21
// Submitted: 2025-01-28T16:26:51.000Z
// Rating: 800
import java.util.Scanner;
import java.util.Stack;

public class A_Stones_on_the_Table {
    public static void main(String[] args) {
        Stack <Character> stack = new Stack<>();

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();

        String s = scanner.nextLine();
        int counter=0;
        for (char ch: s.toCharArray()) {
            if (stack.empty())
                stack.push(ch);
            else if (stack.peek() == ch) {
                counter++;
                continue;
            }
            else
                stack.push(ch);
        }
        System.out.println(counter);
    }
}
