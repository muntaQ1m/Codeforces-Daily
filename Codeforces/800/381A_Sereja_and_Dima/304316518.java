// Codeforces: https://codeforces.com/contest/381/A
// Problem: Sereja and Dima
// Submission: https://codeforces.com/contest/381/submission/304316518
// Language: Java 21
// Submitted: 2025-02-03T20:06:22.000Z
// Rating: 800

import java.util.ArrayList;
import java.util.Scanner;

public class A_Sereja_and_Dima {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> seraja = new ArrayList<>();
        ArrayList<Integer> dima = new ArrayList<>();
        int flag=0;
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i=0; i<n; i++) {
            int x = scanner.nextInt();
            list.add(x);
        }

        while (!list.isEmpty()) {
            int rightmost = list.get (list.size()-1);
            int leftmost = list.get(0);
            int max = Math.max(leftmost, rightmost);
            if (flag ==0) {
                seraja.add(max);
                flag=1;
            }
            else if (flag ==1) {
                dima.add(max);
                flag=0;
            }
            
            if (max == leftmost)
                list.remove(0);
            else if (max  == rightmost)
                list.remove(list.size()-1);

        }
        
        int s_sum=0, d_sum=0;
        for (int num: seraja)
            s_sum +=+ num;

        for (int num: dima)
            d_sum += num;          
            
            
        System.out.println(s_sum + " " + d_sum);

    }
}
