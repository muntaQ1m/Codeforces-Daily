// Codeforces: https://codeforces.com/contest/2000/A
// Problem: Primary Task
// Submission: https://codeforces.com/contest/2000/submission/304943319
// Language: Java 21
// Submitted: 2025-02-08T07:16:26.000Z
// Rating: 800

import java.util.Scanner;

public class A_Primary_Task {

    public static boolean is_primary (int n) {

        String s = Integer.toString(n);

        if (s.length()==3) {
            if (s.charAt(0)=='1' && s.charAt(1)=='0' && s.charAt(2)>='2')
                return true;
        }

        else if (s.length()>3)
            if (s.charAt(0)=='1' && s.charAt(1)=='0') {
                if (s.charAt(2)>='1' && s.charAt(3)>='0')
                    return true;
            }

        return false;

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        int t = scanner.nextInt();
        scanner.nextLine();
        while (t>0) {
            int n = scanner.nextInt();
            if (is_primary(n))
                System.out.println("YES");
            else 
                System.out.println("NO");
            t--;
        }
    }
}
