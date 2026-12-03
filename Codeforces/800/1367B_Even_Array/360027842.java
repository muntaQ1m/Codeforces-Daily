// Codeforces: https://codeforces.com/contest/1367/B
// Problem: Even Array
// Submission: https://codeforces.com/contest/1367/submission/360027842
// Language: Java 21
// Submitted: 2026-01-26T16:55:18.000Z
// Rating: 800
import java.util.Scanner;

public class GoodArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();  // number of test cases
        while (t-- > 0) {
            int n = sc.nextInt();  // length of the array
            int[] arr = new int[n];
            
            // Read the array elements
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            
            // Mismatches counters
            int evenMismatch = 0;
            int oddMismatch = 0;
            
            // Check mismatches based on index parity
            for (int i = 0; i < n; i++) {
                if (i % 2 == 0) {  // even index
                    if (arr[i] % 2 != 0) {  // odd number at even index
                        evenMismatch++;
                    }
                } else {  // odd index
                    if (arr[i] % 2 == 0) {  // even number at odd index
                        oddMismatch++;
                    }
                }
            }
            
            // If mismatches are not equal, it is impossible to fix
            if (evenMismatch != oddMismatch) {
                System.out.println(-1);
            } else {
                System.out.println(evenMismatch);
            }
        }
        sc.close();
    }
}
