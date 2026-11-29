// Print counting from 1 to n.

package Conditional_Statement.LoopStatement;

import java.util.Scanner;

public class Counting1ToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }

        sc.close();
    }
}
