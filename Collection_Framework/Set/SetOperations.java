// Write a Java program to perform Union and Intersection operations on two HashSets.
package Collection_Framework.Set;

import java.util.HashSet;

public class SetOperations {
    public static void main(String[] args) {
        HashSet<Integer> s1 = new HashSet<>();
        s1.add(10);
        s1.add(20);
        s1.add(30);
        s1.add(40);
        s1.add(50);

        HashSet<Integer> s2 = new HashSet<>();
        s2.add(30);
        s2.add(40);
        s2.add(50);
        s2.add(60);
        s2.add(70);

        System.out.println("Set 1: "+ s1);
        System.out.println("Set 2: "+ s2);

        HashSet<Integer> union = new HashSet<>(s1);
        union.addAll(s2);

        System.out.println("Union: "+ union);

        HashSet<Integer> intersection = new HashSet<>(s1);
        intersection.retainAll(s2);

        System.out.println("Intersection: "+ intersection);


    }
}
