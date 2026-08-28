import java.util.*;
import java.math.*;

class Solution {
    public String resolveExpression(String[] arr) {
        String target = arr[0];
        List<String> equations = Arrays.asList(Arrays.copyOfRange(arr, 1, arr.length));

        Map<String, Integer> values = new HashMap<>(); // Store known values
        Map<String, String> dependencies = new HashMap<>(); // Store dependencies

        for (String equation : equations) {
            String[] parts = equation.split(" = ");
            String left = parts[0].trim();
            String right = parts[1].trim();

            if (isNumeric(right)) {
                values.put(left, Integer.parseInt(right));
            } else {
                dependencies.put(left, right);
            }
        }

        int result = compute(target, values, dependencies);
        return String.valueOf(result);
    }

    private int compute(String variable, Map<String, Integer> values, Map<String, String> dependencies) {
        if (isNumeric(variable)) {
            return Integer.parseInt(variable);
        }
        if (values.containsKey(variable)) {
            return values.get(variable);
        }

        String dependency = dependencies.get(variable);
        int computedValue = compute(dependency, values, dependencies);

        values.put(variable, computedValue);
        return computedValue;
    }

    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty())
            return false;
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
