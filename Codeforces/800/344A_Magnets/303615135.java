// Codeforces: https://codeforces.com/contest/344/A
// Problem: Magnets
// Submission: https://codeforces.com/contest/344/submission/303615135
// Language: Java 21
// Submitted: 2025-01-30T08:04:53.000Z
// Rating: 800


import java.util.Scanner;
import java.util.Stack;


public class A_Magnets {
    public static void main(String[] args) {
        Stack <String> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();


        
        String[] s = new String[n];
        int counter=1;
        for (int i=0; i<n; i++) {
            s[i] = scanner.nextLine();
            if (stack.empty())
                stack.push(s[i]);
            else if (s[i].equals(stack.peek())) 
                continue;      
            else {
                counter++;
                stack.push(s[i]);
            }
                
        }
        System.out.println(counter);
    }
}
