import java.util.*;

class Expr {
    int value;
    String expr;
    char op; // '+', '*', or '\0' for numbers

    Expr(int value, String expr, char op) {
        this.value = value;
        this.expr = expr;
        this.op = op;
    }
}

public class Solution {

    public String solveEquation(int[] numbers, int target) {
        // Use memoization to cache results for each subarray defined by its start and
        // end indices.
        Map<String, Map<Integer, Expr>> memo = new HashMap<>();
        Map<Integer, Expr> resultMap = compute(numbers, 0, numbers.length - 1, memo);

        if (resultMap.containsKey(target)) {
            return resultMap.get(target).expr + "=" + target;
        }
        return "";
    }

    // Recursively compute a mapping for the subarray numbers[start...end]
    // The mapping's keys are the computed integer results and the values are one
    // valid expression string for that result.
    private Map<Integer, Expr> compute(int[] nums, int start, int end, Map<String, Map<Integer, Expr>> memo) {
        String key = start + "," + end;
        if (memo.containsKey(key))
            return memo.get(key);

        Map<Integer, Expr> result = new HashMap<>();

        if (start == end) {
            int val = nums[start];
            result.put(val, new Expr(val, String.valueOf(val), '\0'));
            memo.put(key, result);
            return result;
        }

        for (int k = start; k < end; k++) {
            Map<Integer, Expr> leftMap = compute(nums, start, k, memo);
            Map<Integer, Expr> rightMap = compute(nums, k + 1, end, memo);

            for (Expr left : leftMap.values()) {
                for (Expr right : rightMap.values()) {
                    // Addition
                    int sum = left.value + right.value;
                    String sumExpr = format(left, right, '+');
                    if (!result.containsKey(sum)) {
                        result.put(sum, new Expr(sum, sumExpr, '+'));
                    }

                    // Multiplication
                    int prod = left.value * right.value;
                    String prodExpr = format(left, right, '*');
                    if (!result.containsKey(prod)) {
                        result.put(prod, new Expr(prod, prodExpr, '*'));
                    }
                }
            }
        }

        memo.put(key, result);
        return result;
    }

    // Format expression based on operator precedence
    private String format(Expr left, Expr right, char op) {
        String l = needsParens(left.op, op) ? "(" + left.expr + ")" : left.expr;
        String r = needsParens(right.op, op) ? "(" + right.expr + ")" : right.expr;
        return l + op + r; // No spaces added
    }

    // Decide if parentheses are needed around a subexpression
    private boolean needsParens(char subOp, char parentOp) {
        if (subOp == '\0') return false;
        if (subOp == parentOp) return false;
        return parentOp == '*' && subOp == '+';
    }
}
