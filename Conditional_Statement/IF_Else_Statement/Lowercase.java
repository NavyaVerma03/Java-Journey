// Take input a uppercase character and print its lowercase version.

package Conditional_Statement.IF_Else_Statement;

import java.util.Scanner;

public class Lowercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an uppercase character: ");
        char ch = sc.next().charAt(0);

        char lower = Character.toLowerCase(ch);

        System.out.println("Lowercase = " + lower);

        sc.close();
    }
}
