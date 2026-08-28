import java.util.*;
import java.math.*;

class Solution {
    public int getMaxValidLength(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        Map<Character, Integer> bracketWeights = new HashMap<>();
        bracketWeights.put('{', 3);
        bracketWeights.put('[', 2);
        bracketWeights.put('(', 1);
        bracketWeights.put('}', -3);
        bracketWeights.put(']', -2);
        bracketWeights.put(')', -1);

        int maxValidLength = 0, start = 0;
        Stack<int[]> stack = new Stack<>(); // Store the [index, weight] pair of opening brackets

        for (int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);
            int currentWeight = bracketWeights.getOrDefault(currentChar, 0);

            if (currentWeight < 0) {
                // Check if the stack is not empty and the top of the stack has a matching opening bracket
                if (!stack.isEmpty() && stack.peek()[1] == -currentWeight) {
                    stack.pop();

                    if (stack.isEmpty()) {
                        maxValidLength = Math.max(maxValidLength, i - start + 1);
                    } else {
                        maxValidLength = Math.max(maxValidLength, i - stack.peek()[0]);
                    }
                } else {
                    // If there's a mismatch or stack is empty, reset the stack and move the start to the next character
                    stack.clear();
                    start = i + 1;
                }
            } else if (currentWeight > 0) {
                if (!stack.isEmpty() && stack.peek()[1] < currentWeight) {
                    // Invalid nesting detected, so restart right after the conflicting opening bracket.
                    start = stack.peek()[0] + 1;
                    stack.clear();
                }
                stack.push(new int[] {i, currentWeight});
            }
        }

        return maxValidLength;
    }
}
