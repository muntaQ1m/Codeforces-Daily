// Codeforces: https://codeforces.com/contest/1985/A
// Problem: Creating Words
// Submission: https://codeforces.com/contest/1985/submission/303617446
// Language: Java 21
// Submitted: 2025-01-30T08:34:54.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read the number of test cases
        int t = sc.nextInt();
        sc.nextLine();  // Consume the newline character after the integer input
        
        // Iterate over each test case
        for (int i = 0; i < t; i++) {
            // Read the two strings a and b
            String[] strings = sc.nextLine().split(" ");
            String a = strings[0];
            String b = strings[1];
            
            // Swap the first character of a with b
            String swappedA = b.charAt(0) + a.substring(1);
            String swappedB = a.charAt(0) + b.substring(1);
            
            // Output the result
            System.out.println(swappedA + " " + swappedB);
        }
        
        sc.close();
    }
}
