// Write a Java program to implement Queue using ArrayDeque and perform offer(), poll(), peek(), size(), and isEmpty() operations.
package Collection_Framework.Queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class QueueeIntermediate {
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);
        System.out.println("Original Queue: " + q);
        System.out.println("Front Element: " + q.peek());
        System.out.println("Remove Element: " + q.poll());
        System.out.println("Update Queue: " + q);
        System.out.println("Queue size: " + q.size());
        System.out.println("Is Queue Empty?: " + q.isEmpty());

    }
}
