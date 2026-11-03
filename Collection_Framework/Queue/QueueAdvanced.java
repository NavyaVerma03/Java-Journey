// Write a Java program to process integers using a PriorityQueue in ascending order.
package Collection_Framework.Queue;

import java.util.PriorityQueue;

public class QueueAdvanced {
    public static void main(String[] args) {
       PriorityQueue<Integer> q = new PriorityQueue<>();
       q.offer (10);
       q.offer(20);
       q.offer(30);
       q.offer(40);
       q.offer(50);
        System.out.println("Queue Size: " + q.size());
        System.out.println("Smallest Element: " + q.peek());

        System.out.println("Element in Ascending Order: ");
        while (!q.isEmpty()) {
            System.out.println(q.poll());
        }


        System.out.println("Is Queue Empty?: " + q.isEmpty());
    }

}
