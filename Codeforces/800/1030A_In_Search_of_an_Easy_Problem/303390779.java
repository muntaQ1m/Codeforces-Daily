// Codeforces: https://codeforces.com/contest/1030/A
// Problem: In Search of an Easy Problem
// Submission: https://codeforces.com/contest/1030/submission/303390779
// Language: Java 21
// Submitted: 2025-01-28T15:37:49.000Z
// Rating: 800
import java.util.Scanner;

public class A_In_Search_of_an_Easy_Problem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [] ara = new int[n];

        for (int i=0; i<n; i++) {
            int x = scanner.nextInt();
            ara[i] = x;
        }
        scanner.close();

        for (int num: ara) {
            if (num == 1) {
                System.out.println("HARD");
                return;
            }
        }
        System.out.println("EASY");

    }
}
