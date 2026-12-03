// Codeforces: https://codeforces.com/contest/2132/A
// Problem: Homework
// Submission: https://codeforces.com/contest/2132/submission/334830346
// Language: Java 21
// Submitted: 2025-08-21T14:49:29.000Z
// Rating: 800
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Fast input
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int t = Integer.parseInt(br.readLine()); // Number of test cases
        
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine()); // Length of a
            String a = br.readLine();                // Initial string a
            
            int m = Integer.parseInt(br.readLine()); // Length of b and c
            String b = br.readLine();                // Characters to add
            String c = br.readLine();                // Who adds them (V or D)

            StringBuilder result = new StringBuilder(a);
            
            for (int i = 0; i < m; i++) {
                char ch = b.charAt(i);
                char who = c.charAt(i);
                
                if (who == 'V') {
                    result.insert(0, ch); // Vlad: add to start
                } else {
                    result.append(ch);    // Dima: add to end
                }
            }
            
            System.out.println(result.toString());
        }
    }
}
