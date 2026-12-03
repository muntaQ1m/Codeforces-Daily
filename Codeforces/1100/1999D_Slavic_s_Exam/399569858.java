// Codeforces: https://codeforces.com/contest/1999/D
// Problem: Slavic's Exam
// Submission: https://codeforces.com/contest/1999/submission/399569858
// Language: Java 21
// Submitted: 2026-11-23T05:03:46.000Z
// Rating: 1100

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int test = sc.nextInt();

        while (test-- > 0) {
            String s = sc.next();
            String t = sc.next();

            char[] arr = s.toCharArray();

            int i = 0;
            int j = 0;

            while (i < arr.length && j < t.length()) {

                if (arr[i] == '?' || arr[i] == t.charAt(j)) {
                    arr[i] = t.charAt(j);
                    i++;
                    j++;
                } else {
                    i++;
                }
            }

            if (j == t.length()) {
                for (int k = 0; k < arr.length; k++) {
                    if (arr[k] == '?') {
                        arr[k] = 'a';
                    }
                }

                System.out.println("YES");
                System.out.println(new String(arr));
            } else {
                System.out.println("NO");
            }
        }

        sc.close();
    }
}
