// Codeforces: https://codeforces.com/contest/228/A
// Problem: Is your horseshoe on the other hoof?
// Submission: https://codeforces.com/contest/228/submission/304360675
// Language: Java 21
// Submitted: 2025-02-04T07:36:47.000Z
// Rating: 800
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class A_Is_your_horseshoe_on_the_other_hoof {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Use a HashSet to store unique integers
        Set<Integer> uniqueHorseshoes = new HashSet<>();
        
        // Read the 4 integers and add them to the Set
        for (int i = 0; i < 4; i++) {
            uniqueHorseshoes.add(scanner.nextInt());
        }
        
        // The number of duplicates is the difference between 4 and the number of unique horseshoes
        int counter = 4 - uniqueHorseshoes.size();
        
        // Print the number of duplicates
        System.out.println(counter);
    }
}
