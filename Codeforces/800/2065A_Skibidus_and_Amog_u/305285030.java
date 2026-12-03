// Codeforces: https://codeforces.com/contest/2065/A
// Problem: Skibidus and Amog'u
// Submission: https://codeforces.com/contest/2065/submission/305285030
// Language: Java 21
// Submitted: 2025-02-09T15:53:43.000Z
// Rating: 800
/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner (System.in);
		int n = scanner.nextInt();
		scanner.nextLine();
		
		while (n>0) {
		    String s = scanner.nextLine();
		    if (s.contains("us"))
		        s = s.substring(0, s.length() - 2) + "i";
		    System.out.println(s);
		    n--;
		}
	}
}
