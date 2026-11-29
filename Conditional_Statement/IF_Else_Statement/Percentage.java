// Take input 5 subject's marks and print the overall percentage of student.

package Conditional_Statement.IF_Else_Statement;

import java.util.Scanner;

public class Percentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter marks of subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks of subject 3: ");
        int m3 = sc.nextInt();

        System.out.print("Enter marks of subject 4: ");
        int m4 = sc.nextInt();

        System.out.print("Enter marks of subject 5: ");
        int m5 = sc.nextInt();

        int total = m1 + m2 + m3 + m4 + m5;

        double percentage = (total / 500.0) * 100;

        System.out.println("Overall Percentage = " + percentage);

        sc.close();
    }
}
