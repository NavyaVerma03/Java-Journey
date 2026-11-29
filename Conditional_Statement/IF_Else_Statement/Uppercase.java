// Take input a lowercase character and print its uppercase version.

package Conditional_Statement.IF_Else_Statement;

import java.util.Scanner;

public class Uppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a lowercase character: ");
        char ch = sc.next().charAt(0);

        char upper = Character.toUpperCase(ch);

        System.out.println("Uppercase = " + upper);

        sc.close();
    }
}
