// Codeforces: https://codeforces.com/contest/1703/B
// Problem: ICPC Balloons
// Submission: https://codeforces.com/contest/1703/submission/303563012
// Language: Java 21
// Submitted: 2025-01-29T18:34:08.000Z
// Rating: 800

import java.util.HashSet;
import java.util.Scanner;

public class B_ICPC_Balloons {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t=0, n=0;
        t = scanner.nextInt();
        scanner.nextLine();

        while (t>0) {
            HashSet <Character> set = new HashSet<>();
            int counter=0;
            n = scanner.nextInt();
            scanner.nextLine();
            String s = scanner.nextLine();
            for (char ch: s.toCharArray()) {
                if (set.contains(ch))
                    counter+=1;
                else {
                    counter+=2;
                    set.add(ch);
                }    
                    
            }
            System.out.println(counter);
            t--;
        }

    }
}
