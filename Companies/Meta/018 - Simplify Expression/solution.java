import java.util.*;
import java.math.*;

public class Solution {
    public String simplifyExpression(String expr) {
        // Stack to track sign contexts:
        //   false -> no flip (like "+"),
        //   true  -> flipped (like "-").
        Deque<Boolean> stack = new ArrayDeque<>();
        stack.push(false);  // start in a "no flip" context

        // Map from variable -> accumulated integer coefficient
        // Use a LinkedHashMap if you want to preserve first appearance order of variables.
        Map<Character, Integer> coeffMap = new LinkedHashMap<>();

        // Keep track of the last operator we saw; default is '+' for the very first term
        char currentSign = '+';

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (isVariable(c)) {
                // Determine effective sign:
                //   if stack.top() == true, we flip signs
                //   XOR with (currentSign == '-')
                //   => if exactly one is true => negative; else => positive
                boolean flippedContext = stack.peek();
                boolean isMinus = (currentSign == '-');
                boolean effectiveMinus = (flippedContext ^ isMinus);

                int coeff = effectiveMinus ? -1 : +1;
                coeffMap.put(c, coeffMap.getOrDefault(c, 0) + coeff);

                // Reset to '+' after using it
                currentSign = '+';

            } else if (c == '+' || c == '-') {
                // Update the currentSign
                currentSign = c;

            } else if (c == '(') {
                // If we're about to enter parentheses under a '-', flip the context
                if (currentSign == '-') {
                    stack.push(!stack.peek());
                } else {
                    // currentSign == '+'
                    stack.push(stack.peek());
                }
                // Reset sign after encountering '('
                currentSign = '+';

            } else if (c == ')') {
                // Leaving the parenthesis, pop the context
                stack.pop();
            }
            // Ignore any other characters (by the problem statement, none should appear)
        }

        // Build the final simplified expression from the accumulated coefficients
        StringBuilder sb = new StringBuilder();
        boolean firstTerm = true;
        for (Map.Entry<Character, Integer> entry : coeffMap.entrySet()) {
            char var = entry.getKey();
            int coeff = entry.getValue();
            if (coeff == 0) {
                continue; // skip terms that canceled out
            }

            if (firstTerm) {
                // For the very first nonzero term, handle sign carefully
                if (coeff == -1) {
                    sb.append('-').append(var);
                } else if (coeff == 1) {
                    sb.append(var);
                } else {
                    // e.g., +2, +3, etc.
                    sb.append(coeff).append(var);
                }
                firstTerm = false;
            } else {
                // Subsequent terms
                if (coeff == 1) {
                    sb.append('+').append(var);
                } else if (coeff == -1) {
                    sb.append('-').append(var);
                } else if (coeff > 1) {
                    sb.append('+').append(coeff).append(var);
                } else { // coeff < -1
                    // e.g. -2, -3, etc.
                    sb.append(coeff).append(var);
                }
            }
        }

        // If everything canceled out, return "0" or an empty string depending on your preference
        if (sb.length() == 0) {
            return "0";
        }

        return sb.toString();
    }

    private boolean isVariable(char c) {
        return (c >= 'a' && c <= 'z');
    }
}
