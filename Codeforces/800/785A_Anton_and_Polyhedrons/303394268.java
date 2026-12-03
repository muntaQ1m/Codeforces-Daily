// Codeforces: https://codeforces.com/contest/785/A
// Problem: Anton and Polyhedrons
// Submission: https://codeforces.com/contest/785/submission/303394268
// Language: Java 21
// Submitted: 2025-01-28T15:58:57.000Z
// Rating: 800

import java.util.Scanner;

public class A_Anton_and_Polyhedrons {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        String[] s = new String[n];
        scanner.nextLine();
        for (int i=0; i<n ; i++) {
            s[i] = scanner.nextLine();

        }
        int sum=0;
        for (int i=0; i<n;i++) {
            if (s[i].equals("Icosahedron"))
                sum = sum+20;
            else if (s[i].equals("Cube"))
                sum = sum+6;
            else if (s[i].equals("Tetrahedron"))
                sum = sum+4;
            else if (s[i].equals("Dodecahedron"))
                sum = sum+12;
            else if (s[i].equals("Octahedron"))
                sum = sum+8;
        }
        System.out.println(sum);
    }
}
