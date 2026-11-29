// Print counting from n to 1.

package Conditional_Statement.LoopStatement;

import java.util.Scanner;

public class CountingNTo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {
            System.out.println(i);
        }

        sc.close();
    }
}
