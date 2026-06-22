package Stack_and_Queues;
import java.util.Stack;
public class infix_to_prefix {
    static int priority(char ch) {
        if (ch == '+' || ch == '-')
            return 1;
        if (ch == '*' || ch == '/')
            return 2;
        if (ch == '^')
            return 3;
        return 0;
    }

    static String infixToPostfix(String infix) {

        Stack<Character> stack = new Stack<>();
        String postfix = "";

        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);

            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                postfix += ch;
            }
            else if (ch == '(') {
                stack.push(ch);
            }
            else if (ch == ')') {
                while (stack.peek() != '(') {
                    postfix += stack.pop();
                }
                stack.pop();
            }
            else {
                while (!stack.isEmpty() && priority(ch) < priority(stack.peek())) {
                    postfix += stack.pop();
                }
                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {
            postfix += stack.pop();
        }

        return postfix;
    }

    static String infixToPrefix(String infix) {

        // Step 1: Reverse
        String rev = "";
        for (int i = infix.length() - 1; i >= 0; i--) {
            rev += infix.charAt(i);
        }

        // Step 2: Swap brackets
        String swapped = "";
        for (int i = 0; i < rev.length(); i++) {
            char ch = rev.charAt(i);
            if (ch == '(')
                swapped += ')';
            else if (ch == ')')
                swapped += '(';
            else
                swapped += ch;
        }

        // Step 3: Postfix
        String postfix = infixToPostfix(swapped);

        // Step 4: Reverse postfix
        String prefix = "";
        for (int i = postfix.length() - 1; i >= 0; i--) {
            prefix += postfix.charAt(i);
        }

        return prefix;
    }
    public static void main(String[] args) {
        String infix ="(A+B)*C-D+F";
        System.out.println("Prefix : " + infixToPrefix(infix));
    }
}
