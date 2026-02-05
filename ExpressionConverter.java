package com.mycompany.expressionconverter;

import java.util.*;

public class ExpressionConverter {

    // Operator precedence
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
            case "log":
                return 3;
        }
        return -1;
    }

    static boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") ||
               s.equals("/") || s.equals("%") || s.equals("^") ||
               s.equals("log");
    }

    // ================= INFIX → POSTFIX =================
    static String infixToPostfix(String infix) {
        Stack<String> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();

        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);

            // Skip spaces
            if (ch == ' ') continue;

            // Operand (number or variable)
            if (Character.isLetterOrDigit(ch)) {
                StringBuilder operand = new StringBuilder();
                while (i < infix.length() && Character.isLetterOrDigit(infix.charAt(i))) {
                    operand.append(infix.charAt(i));
                    i++;
                }
                i--; // step back because for-loop increments
                postfix.append(operand); // NO space
            }

            // log function
            else if (ch == 'l' && infix.startsWith("log", i)) {
                stack.push("log");
                i += 2; // skip 'o' and 'g'
            }

            // Opening parenthesis
            else if (ch == '(') {
                stack.push("(");
            }

            // Closing parenthesis
            else if (ch == ')') {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    postfix.append(stack.pop());
                }
                stack.pop(); // remove "("

                // pop log after closing parenthesis
                if (!stack.isEmpty() && stack.peek().equals("log")) {
                    postfix.append(stack.pop());
                }
            }

            // Operator
            else {
                String op = String.valueOf(ch);
                while (!stack.isEmpty() &&
                       precedence(op) <= precedence(stack.peek())) {
                    postfix.append(stack.pop());
                }
                stack.push(op);
            }
        }

        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }

        return postfix.toString(); // no trailing space
    }

    // ================= POSTFIX → PREFIX =================
    static String postfixToPrefix(String postfix) {
        Stack<String> stack = new Stack<>();
        String[] tokens = postfix.split(""); // split by character since no spaces

        for (String token : tokens) {
            if (token.equals("")) continue;

            if (isOperator(token)) {
                String op2 = stack.pop();
                String op1 = stack.pop();
                stack.push(token + op1 + op2);
            } else { // operand
                stack.push(token);
            }
        }

        return stack.pop();
    }

    // ================= INFIX → PREFIX =================
    static String infixToPrefix(String infix) {
        String postfix = infixToPostfix(infix);
        return postfixToPrefix(postfix);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter infix: ");
        String infix = sc.nextLine();

        System.out.println("Prefix is: " + infixToPrefix(infix));
        System.out.println("Postfix is: " + infixToPostfix(infix));
    }
}
