// Write a Java program to reverse a String using Stack.
package Collection_Framework.List;

import java.util.Stack;

public class StackIntermediate {
    public static void main(String[] args) {
        String str = "JAVA";
        Stack<Character> st = new Stack<Character>();

        for (int i = 0; i < str.length(); i++) {
            st.push(str.charAt(i));
        }
        String rev = "";
        while (!st.isEmpty()) {
            rev += st.pop();
        }
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + rev);

    }
}
