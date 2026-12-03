// Codeforces: https://codeforces.com/contest/271/A
// Problem: Beautiful Year
// Submission: https://codeforces.com/contest/271/submission/303440612
// Language: Java 21
// Submitted: 2025-01-28T21:36:55.000Z
// Rating: 800

/*
Online Java - IDE, Code Editor, Compiler

Online Java is a quick and easy tool that helps you to build, compile, test your programs online.
*/
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    
    public static int numOfDigits(int n) {
        int counter=0;
        while (n!=0) {
            counter++;
            n/=10;
        }
        return counter;
    }
    public static int isDistinct (int n) {
        HashSet <Integer> set = new HashSet<Integer>();
        int digits = numOfDigits(n);
        while (n !=0) {
            int mod = n%10;
            if (set.contains(mod))
                return 0;
            set.add(mod);
            n = n/10;
        }
        if(set.size() == digits)
            return 1;
        return 1;
        
    }
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        int year = scanner.nextInt();
        scanner.nextLine();
        int y = year+1;
        while (y<=90000) {
            int x = isDistinct(y);
            if (x==1) {
                System.out.println(y);
                break;
            }
            else
                y++;
        }
    }
}
