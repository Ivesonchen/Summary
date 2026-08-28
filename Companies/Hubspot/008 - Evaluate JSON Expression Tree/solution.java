import java.util.*;

public class Solution {
    public int evaluate(Map<String, Object> node) {
        String operation = (String) node.get("operation");

        if ("CONSTANT_NUMBER".equals(operation)) {
            Object valueObj = node.get("value");
            return ((Number) valueObj).intValue();
        }

        List<Object> inputs = (List<Object>) node.get("inputs");
        Map<String, Object> leftNode = (Map<String, Object>) inputs.get(0);
        Map<String, Object> rightNode = (Map<String, Object>) inputs.get(1);

        int left = evaluate(leftNode);
        int right = evaluate(rightNode);

        switch (operation) {
        case "ADD":
            return left + right;
        case "SUBTRACT":
            return left - right;
        case "MULTIPLY":
            return left * right;
        case "DIVIDE":
            return left / right;
        default:
            throw new IllegalArgumentException("Unknown operation: " + operation);
        }
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println(" ========= Test 1: 5 + 3 =========");
        Solution solution = new Solution();
        Map<String, Object> t1 = Map.of("operation", "ADD", "inputs",
                List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 5),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 3)));
        System.out.println(solution.evaluate(t1)); // Expected: 8
    }

    private static void test2() {
        System.out.println(" ========= Test 2: (10 - 4) * (2 + 3) =========");
        Solution solution = new Solution();
        Map<String, Object> t2 = Map.of("operation", "MULTIPLY", "inputs", List.of(
                Map.of("operation", "SUBTRACT", "inputs",
                        List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 10),
                                Map.of("operation", "CONSTANT_NUMBER", "value", 4))),
                Map.of("operation", "ADD", "inputs", List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 2),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 3)))));
        System.out.println(solution.evaluate(t2)); // Expected: 30
    }

    private static void test3() {
        System.out.println(" ========= Test 3: 7 / 2 =========");
        Solution solution = new Solution();
        Map<String, Object> t3 = Map.of("operation", "DIVIDE", "inputs",
                List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 7),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 2)));
        System.out.println(solution.evaluate(t3)); // Expected: 3
    }

    private static void test4() {
        System.out.println(" ========= Test 4: -5 - 3 =========");
        Solution solution = new Solution();
        Map<String, Object> t4 = Map.of("operation", "SUBTRACT", "inputs",
                List.of(Map.of("operation", "CONSTANT_NUMBER", "value", -5),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 3)));
        System.out.println(solution.evaluate(t4)); // Expected: -8
    }

    private static void test5() {
        System.out.println(" ========= Test 5: (3 * 4) + (20 / 5) =========");
        Solution solution = new Solution();
        Map<String, Object> t5 = Map.of("operation", "ADD", "inputs", List.of(
                Map.of("operation", "MULTIPLY", "inputs",
                        List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 3),
                                Map.of("operation", "CONSTANT_NUMBER", "value", 4))),
                Map.of("operation", "DIVIDE", "inputs", List.of(Map.of("operation", "CONSTANT_NUMBER", "value", 20),
                        Map.of("operation", "CONSTANT_NUMBER", "value", 5)))));
        System.out.println(solution.evaluate(t5)); // Expected: 16
    }
}
