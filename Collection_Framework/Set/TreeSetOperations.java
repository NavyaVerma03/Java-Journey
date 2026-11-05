// Write a Java program to perform sorting and navigation operations using TreeSet.

package Collection_Framework.Set;

import java.util.TreeSet;

public class TreeSetOperations {
    public static void main(String[] args) {
        TreeSet<Integer> t = new TreeSet<>();
        t.add(50);
        t.add(20);
        t.add(80);
        t.add(10);
        t.add(40);
        t.add(60);
        t.add(90);
        t.add(30);

        System.out.println("TreeSet: "+ t);

        System.out.println("Ascending Order: " +t);

        System.out.println("Descending Order: " +t.descendingSet());

        System.out.println("Smallest Element: " +t.first());
        System.out.println("Largest Element: " +t.last());

        System.out.println("Higher than 40: " + t.higher(40));
        System.out.println("Lower than 40: " +t.lower(40));

        System.out.println("Ceiling of 45: " + t.ceiling(45));
        System.out.println("Floor of 45: " + t.floor(45));
    }

}
