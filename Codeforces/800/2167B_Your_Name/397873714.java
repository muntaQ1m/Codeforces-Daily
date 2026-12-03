// Codeforces: https://codeforces.com/contest/2167/B
// Problem: Your Name
// Submission: https://codeforces.com/contest/2167/submission/397873714
// Language: Java 21
// Submitted: 2026-11-08T17:55:29.000Z
// Rating: 800
// import java.util.Arrays;
// import java.util.Scanner;

// public class YourName {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner (System.in);

//         int q = scanner.nextInt();

//         while (q-- >0) {
//             int n = scanner.nextInt();
//             String s = scanner.next();
//             String t = scanner.next();

//             char [] ara1 = s.toCharArray();
//             char [] ara2 = t.toCharArray();

            
//             if (Arrays.equals(ara1, ara2))
//                 System.out.println("yes");
//             else
//                 System.out.println("no");
            
//         }
//     }
// }


import java.util.Arrays;
import java.util.Scanner;

public class YourName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int q = scanner.nextInt();

        while (q-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            String t = scanner.next();

            char[] ara1 = s.toCharArray();
            char[] ara2 = t.toCharArray();

            Arrays.sort(ara1);
            Arrays.sort(ara2);

            if (Arrays.equals(ara1, ara2))
                System.out.println("YES");
            else
                System.out.println("NO");
        }

        scanner.close();
    }
}
