package Stack_and_Queues;
import java.util.Stack;
public class prefix_to_Infix {
    static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '^';
    }

    static String prefixToInfix(String prefix) {
        Stack<String> stack = new Stack<>();

        // Scan from right to left
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char ch = prefix.charAt(i);

            // Operand
            if (Character.isLetterOrDigit(ch)) {
                stack.push(ch + "");
            }
            // Operator
            else if (isOperator(ch)) {
                String op1 = stack.pop();
                String op2 = stack.pop();

                String expr = "(" + op1 + ch + op2 + ")";
                stack.push(expr);
            }
        }
        return stack.peek();
    }

    public static void main(String[] args) {
        String prefix = "*+ab-cd";
        System.out.println("Infix: " + prefixToInfix(prefix));
    }
}
