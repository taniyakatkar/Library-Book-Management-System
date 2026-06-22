package Stack_and_Queues;
import java.util.Stack;
public class postfix_to_prefix {
    static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '^';
    }

    static String postfixToPrefix(String postfix) {
        Stack<String> stack = new Stack<>();

        for (int i = 0; i < postfix.length(); i++) {
            char ch = postfix.charAt(i);

            // Operand
            if (Character.isLetterOrDigit(ch)) {
                stack.push(ch + "");
            }
            // Operator
            else if (isOperator(ch)) {
                String op2 = stack.pop();
                String op1 = stack.pop();
                String expr = ch + op1 + op2;
                stack.push(expr);
            }
        }
        return stack.peek();
    }

    public static void main(String[] args) {
        String postfix = "ab+c*";
        System.out.println("Prefix: " + postfixToPrefix(postfix));
    }
}
