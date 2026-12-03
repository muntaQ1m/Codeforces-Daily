// Codeforces: https://codeforces.com/contest/1850/C
// Problem: Word on the Paper
// Submission: https://codeforces.com/contest/1850/submission/303477398
// Language: Java 21
// Submitted: 2025-01-29T08:31:20.000Z
// Rating: 800
import java.util.Scanner;

public class C_Word_on_the_Paper {

    public static String fun(String[] s) {
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<s.length;i++) {
            for (char ch: s[i].toCharArray()) {
                if (Character.isLetter(ch))
                    sb.append(ch);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tc = scanner.nextInt();
        scanner.nextLine();
        String[] s = new String[8];



        while (tc>0) {
            for (int i=0; i<8; i++) {
                s[i] = scanner.nextLine();
            }
            System.out.println(fun(s));
            tc--;
        }
    }
}
