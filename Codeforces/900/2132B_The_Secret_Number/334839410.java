// Codeforces: https://codeforces.com/contest/2132/B
// Problem: The Secret Number
// Submission: https://codeforces.com/contest/2132/submission/334839410
// Language: Java 21
// Submitted: 2025-08-21T14:55:40.000Z
// Rating: 900
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Fast input and output
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();

        int t = Integer.parseInt(br.readLine()); // Number of test cases

        while (t-- > 0) {
            long n = Long.parseLong(br.readLine());

            List<Long> validX = new ArrayList<>();

            // Try k from 1 up to 18 (since 10^18 is max n)
            for (int k = 1; k <= 18; k++) {
                long denominator = 1 + (long)Math.pow(10, k);
                if (n % denominator == 0) {
                    long x = n / denominator;
                    validX.add(x);
                }
            }

            if (validX.isEmpty()) {
                output.append("0\n");
            } else {
                Collections.sort(validX);
                output.append(validX.size()).append("\n");
                for (long x : validX) {
                    output.append(x).append(" ");
                }
                output.append("\n");
            }
        }

        // Print all at once
        System.out.print(output);
    }
}
