// Codeforces: https://codeforces.com/contest/1999/A
// Problem: A+B Again?
// Submission: https://codeforces.com/contest/1999/submission/303329123
// Language: Java 21
// Submitted: 2025-01-28T07:26:09.000Z
// Rating: 800

import java.util.Scanner;

public class a_plus_b_again {

    public static int add (int n) {
        int mod=0, sum=0;
        while (n !=0) {
            mod = n%10;
            sum = sum+mod;
            n = n/10;
        }

        return sum;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tc = scanner.nextInt();

        while (tc >0) {
            int n = scanner.nextInt();
            System.out.println(add(n));
            tc--;
        }
    }
}
