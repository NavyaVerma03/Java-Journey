
// Write a Java program to reverse the first K elements of a Queue using Stack.

package Collection_Framework.Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class QueueIntermediate {

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();
        Stack<Integer> s = new Stack<>();


        for (int i = 1; i <= 5; i++) {
            q.offer(i);
        }


        System.out.println("Original Queue: " + q);


        for (int i = 0; i < 3; i++) {
            s.push(q.poll());
        }


        while (!s.isEmpty()) {
            q.offer(s.pop());
        }


        for (int i = 0; i < 2; i++) {
            q.offer(q.poll());
        }


        System.out.println("Reversed Queue: " + q);
    }
}

