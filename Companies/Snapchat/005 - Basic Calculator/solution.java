import java.util.*;
import java.math.*;

public class Solution {
    private int idx;

    public int calculate(String s) {
        idx = 0;
        return evaluate(s);
    }

    private int evaluate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        char op = '+';

        while (idx < s.length()) {
            char c = s.charAt(idx);

            if (c == ')') {
                idx++;
                break;
            }

            int num = parseNumber(s);

            // Apply operator
            if (op == '+') {
                stack.push(num);
            } else if (op == '-') {
                stack.push(-num);
            } else if (op == '*') {
                stack.push(stack.pop() * num);
            } else if (op == '/') {
                stack.push(stack.pop() / num);
            }

            if (idx < s.length() && s.charAt(idx) != ')') {
                op = s.charAt(idx);
                idx++;
            }
        }

        int result = 0;
        for (int val : stack) {
            result += val;
        }
        return result;
    }

    private int parseNumber(String s) {
        int sign = 1;
        // Handle unary +/-
        if (idx < s.length() && (s.charAt(idx) == '+' || s.charAt(idx) == '-')) {
            sign = (s.charAt(idx) == '-') ? -1 : 1;
            idx++;
        }

        int num = 0;
        if (idx < s.length() && s.charAt(idx) == '(') {
            idx++;
            num = evaluate(s);
        } else {
            while (idx < s.length() && Character.isDigit(s.charAt(idx))) {
                num = num * 10 + (s.charAt(idx) - '0');
                idx++;
            }
        }

        return sign * num;
    }
}
