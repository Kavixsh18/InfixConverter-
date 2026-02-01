import java.util.Scanner;
import java.util.Stack;

public class InfixConverter {

    static int precedence(String op) {
        switch (op) {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
            case "%":
                return 2;
            case "^":
                return 3;
            case "log":
                return 4; // highest
        }
        return -1;
    }

    static boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") ||
               s.equals("/") || s.equals("%") || s.equals("^");
    }

    // INFIX → POSTFIX
    static String infixToPostfix(String exp) {
        Stack<String> stack = new Stack<>();
        String result = "";

        for (int i = 0; i < exp.length(); i++) {

            // Handle log
            if (i + 2 < exp.length() && exp.substring(i, i + 3).equals("log")) {
                stack.push("log");
                i += 2;
            }

            else if (Character.isLetterOrDigit(exp.charAt(i))) {
                result += exp.charAt(i);
            }

            else if (exp.charAt(i) == '(') {
                stack.push("(");
            }

            else if (exp.charAt(i) == ')') {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    result += stack.pop();
                }
                stack.pop(); // remove '('

                // pop function if exists
                if (!stack.isEmpty() && stack.peek().equals("log")) {
                    result += stack.pop();
                }
            }

            else {
                String op = String.valueOf(exp.charAt(i));
                while (!stack.isEmpty() &&
                        precedence(op) <= precedence(stack.peek())) {
                    result += stack.pop();
                }
                stack.push(op);
            }
        }

        while (!stack.isEmpty()) {
            result += stack.pop();
        }

        return result;
    }

    // INFIX → PREFIX
    static String infixToPrefix(String exp) {
        String reversed = "";
        for (int i = exp.length() - 1; i >= 0; i--) {
            char c = exp.charAt(i);
            if (c == '(')
                reversed += ')';
            else if (c == ')')
                reversed += '(';
            else
                reversed += c;
        }

        String postfix = infixToPostfix(reversed);

        String prefix = "";
        for (int i = postfix.length() - 1; i >= 0; i--) {
            prefix += postfix.charAt(i);
        }

        return prefix;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter infix: ");
        String infix = sc.nextLine();

        System.out.println("Prefix is: " + infixToPrefix(infix));
        System.out.println("Postfix is: " + infixToPostfix(infix));
    }
}