// Codeforces: https://codeforces.com/contest/2094/A
// Problem: Trippi Troppi
// Submission: https://codeforces.com/contest/2094/submission/318693956
// Language: Java 21
// Submitted: 2025-05-07T06:31:59.000Z
// Rating: 800
import java.util.Scanner;

public class A_Trippi_Troppi  {

    public static void soln (String s) {

        String [] words = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (String word: words) {
            sb.append(Character.toLowerCase(word.charAt(0)));
        }
        System.out.println(sb.toString());
    }
    public static void main (String [] args) {
        Scanner scanner = new Scanner (System.in);
        int t = Integer.parseInt(scanner.nextLine());

        while (t>0) {
            String s = scanner.nextLine();
            soln(s);
            t--;
        }
    }
}
