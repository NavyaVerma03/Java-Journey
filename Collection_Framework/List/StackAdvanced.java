// Write a Java program to check whether the parentheses in a given expression are balanced using Stack.
package Collection_Framework.List;

import java.util.Stack;

public class StackAdvanced {
    public static void main(String[] args) {

        String str = "{[()]}";
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                if (st.empty()) {
                    System.out.println("Not Balanced");
                    return;
                }

                char top = st.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    System.out.println("Not Balanced");
                    return;
                }
            }
        }

        if (st.empty()) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }
}

