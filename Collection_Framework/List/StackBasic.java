// Write a Java program to demonstrate push(), peek(), pop(), and size() operations using Stack.
package Collection_Framework.List;

import java.util.Stack;

public class StackBasic {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        System.out.println("Stack: "+ st);
        System.out.println("Top Element: " + st.peek());
        System.out.println("Remove Top Element: " + st.pop());
        System.out.println("Updated Stack: "+ st);
        System.out.println("Stack Size: "+ st.size());
    }
}
