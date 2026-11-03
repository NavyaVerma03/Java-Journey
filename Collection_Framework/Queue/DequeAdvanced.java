// Write a Java program to implement Deque using ArrayDeque and perform insertion and deletion operations from both Front and Rear.
package Collection_Framework.Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeAdvanced {
    public static void main(String[] args) {
        Deque<Integer> d = new ArrayDeque<>();
        d.addFirst(10);
        d.addLast(20);
        d.addFirst(5);
        d.addLast(30);
        System.out.println("Original Deque" + d);
        System.out.println("Remove First Element: " + d.removeFirst());
        System.out.println("Remove Last Element: " + d.removeLast());
        System.out.println("Update Deque: " + d);
        System.out.println("First Element: " + d.peekFirst());
        System.out.println("Last Element: " + d.peekLast());

    }
}
