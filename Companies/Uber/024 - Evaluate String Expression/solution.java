import java.util.*;
import java.math.*;

class Solution {
    public int evaluate(String expression) {
        Stack<String> stack = new Stack<>();
        int i = 0;
        int n = expression.length();

        while (i < n) {
            char c = expression.charAt(i);

            if (Character.isWhitespace(c) || c == ',') {
                // Skip spaces and commas
                i++;
            } else if (Character.isLetter(c)) {
                // Parse function name
                StringBuilder sb = new StringBuilder();
                while (i < n && Character.isLetter(expression.charAt(i))) {
                    sb.append(expression.charAt(i));
                    i++;
                }
                stack.push(sb.toString());
            } else if (c == '(') {
                stack.push("(");
                i++;
            } else if (c == ')') {
                // Pop arguments and function, compute result, push back to stack
                Stack<String> tempStack = new Stack<>();
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    tempStack.push(stack.pop());
                }
                // Pop the '('
                if (!stack.isEmpty() && stack.peek().equals("(")) {
                    stack.pop();
                }

                // Get the function name
                String function = "";
                if (!stack.isEmpty()) {
                    function = stack.pop();
                }

                // Collect arguments
                Stack<Integer> args = new Stack<>();
                while (!tempStack.isEmpty()) {
                    args.push(Integer.parseInt(tempStack.pop()));
                }

                int result = 0;
                if (function.equals("add")) {
                    result = 0;
                    while (!args.isEmpty()) {
                        result += args.pop();
                    }
                } else if (function.equals("sub")) {
                    if (!args.isEmpty()) {
                        result -= args.pop();
                        while (!args.isEmpty()) {
                            result += args.pop();
                        }
                    }
                }
                // Push the result back to the stack
                stack.push(String.valueOf(result));
                i++;
            } else if (Character.isDigit(c) || c == '-') {
                // Parse number (handle negative numbers)
                StringBuilder sb = new StringBuilder();
                if (c == '-') {
                    sb.append(c);
                    i++;
                }
                while (i < n && Character.isDigit(expression.charAt(i))) {
                    sb.append(expression.charAt(i));
                    i++;
                }
                stack.push(sb.toString());
            } else {
                // Invalid character, skip
                i++;
            }
        }

        // The final result should be on the top of the stack
        return Integer.parseInt(stack.pop());
    }
}
