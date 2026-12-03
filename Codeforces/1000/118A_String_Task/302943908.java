// Codeforces: https://codeforces.com/contest/118/A
// Problem: String Task
// Submission: https://codeforces.com/contest/118/submission/302943908
// Language: Java 21
// Submitted: 2025-01-25T18:35:16.000Z
// Rating: 1000
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        s = s.toLowerCase();
        for (char ch: s.toCharArray()) {
            if(ch =='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='y')
                continue;
            else {
                sb.append('.');
                sb.append(ch);
            }
        }
        System.out.println(sb.toString());



        scanner.close();  // Close the scanner
    }
}
