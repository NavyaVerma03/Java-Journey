// Write a Java program to remove duplicate elements from an ArrayList using HashSet.

package Collection_Framework.Set;

import java.util.ArrayList;
import java.util.HashSet;

public class RemoveDuplicates {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(50);
        System.out.println("Original List: " + list);

        HashSet<Integer> set = new HashSet<>(list);
        System.out.println("Affter Removing Duplicates: " + set);

    }
}
