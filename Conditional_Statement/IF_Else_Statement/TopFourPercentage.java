// Take input 5 subject's marks, drop the least one and calculate the overall percentage considering only the top 4 marks, print it.

package Conditional_Statement.IF_Else_Statement;

import java.util.Scanner;

public class TopFourPercentage {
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

        int least = m1;

        if (m2 < least) {
            least = m2;
        }
        if (m3 < least) {
            least = m3;
        }
        if (m4 < least) {
            least = m4;
        }
        if (m5 < least) {
            least = m5;
        }

        int topFourTotal = total - least;

        double percentage = (topFourTotal / 400.0) * 100;

        System.out.println("Percentage of top 4 subjects = " + percentage);

        sc.close();
    }
}
