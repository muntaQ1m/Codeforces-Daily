// Codeforces: https://codeforces.com/contest/1772/A
// Problem: A+B?
// Submission: https://codeforces.com/contest/1772/submission/399198195
// Language: Java 21
// Submitted: 2026-11-20T06:03:27.000Z
// Rating: 800
// import java.util.Scanner;

// public class ab {

//     public static void solve () {
//         Scanner scanner = new Scanner(System.in);
//         String s = scanner.nextLine();
//         int sum=0;
//         for (char ch: s.toCharArray()) {
//             if (Character.isDigit(ch))
//                 sum+= Integer.parseInt(String.valueOf(ch));
//         }
//         System.out.println(sum);
//     }
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         int n = scanner.nextInt();

//         while (n-- >0) {
//             solve();
//         }
//     }
// }


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (t-- > 0) {
            String s = scanner.next();

            int a = s.charAt(0) - '0';
            int b = s.charAt(2) - '0';

            System.out.println(a + b);
        }

        scanner.close();
    }
}
