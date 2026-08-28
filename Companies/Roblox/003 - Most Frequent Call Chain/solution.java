import java.util.*;
import java.math.*;

class Solution {
    public String[] findMostFrequentCallStack(List<String> traces) {
        Stack<String> stack = new Stack<>();
        Map<String, Integer> stackCount = new HashMap<>();

        for (String trace : traces) {
            if (trace.startsWith("-> ")) {
                String funcName = trace.substring(3);
                stack.push(funcName);

                // Record current stack state
                String stackState = String.join(" -> ", stack);
                stackCount.put(stackState, stackCount.getOrDefault(stackState, 0) + 1);
            } else if (trace.startsWith("<- ")) {
                stack.pop();
            }
        }

        // Find most frequent stack with the deepest depth
        String mostFrequent = "";
        int maxCount = 0;
        int maxDepth = 0;
        for (Map.Entry<String, Integer> entry : stackCount.entrySet()) {
            int count = entry.getValue();
            int depth = entry.getKey().split(" -> ").length;

            if (count > maxCount || (count == maxCount && depth > maxDepth)) {
                maxCount = count;
                maxDepth = depth;
                mostFrequent = entry.getKey();
            }
        }

        return new String[] {mostFrequent, String.valueOf(maxCount)};
    }
}
