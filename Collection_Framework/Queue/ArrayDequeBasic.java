// Write a Java program to implement Stack using ArrayDeque and perform push(), peek(), pop(), size(), and isEmpty() operations.
package Collection_Framework.Queue;

import java.util.ArrayDeque;

public class ArrayDequeBasic {
    public static void main(String[] args) {
        ArrayDeque<Integer> a = new ArrayDeque<>();
        a.push(10);
        a.push(20);
        a.push(30);
        a.push(40);
        System.out.println("Original Deque: " + a);
        System.out.println("Top Peek: " + a.peek());
        System.out.println("Remove Element: " + a.pop());
        System.out.println("Update Deque: " + a);
        System.out.println("Deque size: " + a.size());
        System.out.println("Is Deque Empty?: " + a.isEmpty());
    }
}
