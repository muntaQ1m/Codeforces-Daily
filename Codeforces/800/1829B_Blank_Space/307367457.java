// Codeforces: https://codeforces.com/contest/1829/B
// Problem: Blank Space
// Submission: https://codeforces.com/contest/1829/submission/307367457
// Language: Java 21
// Submitted: 2025-02-23T06:01:26.000Z
// Rating: 800
import java.util.Scanner;

public class LongestBlankSpace {
    
    // Method to find the length of the longest blank space
    public static int findLongestBlankSpace(int[] arr) {
        int maxLength = 0;  // To store the maximum length of consecutive 0s
        int currentLength = 0;  // To store the current length of consecutive 0s

        for (int num : arr) {
            if (num == 0) {
                currentLength++;  // Increase the current streak of zeros
            } else {
                maxLength = Math.max(maxLength, currentLength);  // Update max length
                currentLength = 0;  // Reset the current streak since we hit a 1
            }
        }
        
        // After the loop, check again in case the longest blank space ends at the last element
        maxLength = Math.max(maxLength, currentLength);

        return maxLength;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the number of test cases
        int t = scanner.nextInt();
        
        // Iterate over each test case
        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();  // Read the size of the array
            int[] arr = new int[n];
            
            // Read the binary array elements
            for (int j = 0; j < n; j++) {
                arr[j] = scanner.nextInt();
            }
            
            // Find and print the length of the longest blank space
            System.out.println(findLongestBlankSpace(arr));
        }
        
        scanner.close();
    }
}
