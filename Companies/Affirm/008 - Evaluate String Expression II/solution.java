import java.util.*;
import java.math.*;

class Solution {
    public int evalStrExpression(String expr) {
        // tokenize the string
        expr = expr.replace("(", " ( ").replace(")", " ) ");
        List<String> tokens = new ArrayList<>(Arrays.asList(expr.split("\\s+")));
        tokens.remove(0);
        return dfs(tokens);
    }
    
    private int dfs(List<String> tokens) {
        String token = tokens.remove(0);  // start the pop() from the beginning
        if (isDigit(token)) {
            return Integer.parseInt(token);
        } else if (token.equals("(")) {
            String operation = tokens.remove(0);
            List<Integer> values = new ArrayList<>();

            while (!tokens.get(0).equals(")")) {
                values.add(dfs(tokens));
            }

            tokens.remove(0);  // this one has to be ")"
            if (operation.equals("add")) {
                int sum = 0;
                for (int v : values) {
                    sum += v;
                }
                return sum;
            } else if (operation.equals("mul")) {
                int rslt = 1;
                for (int v : values) {
                    rslt *= v;
                }
                return rslt;
            }
        }
        return 0;
    }
    
    private boolean isDigit(String token) {
        if (token == null || token.isEmpty()) {
            return false;
        }
        for (char c : token.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}
