import java.util.*;
import java.util.function.BiPredicate;

public class Solution {
    public List<List<Integer>> partitionArray(List<Integer> nums, BiPredicate<Integer, Integer> equiv) {
        if (nums.isEmpty()) {
            return new ArrayList<>();
        }

        // Use a list to maintain the order of groups as they are discovered.
        List<List<Integer>> groups = new ArrayList<>();
        // Store a representative element for each group to check for equivalence.
        List<Integer> representatives = new ArrayList<>();

        for (int num : nums) {
            boolean foundGroup = false;
            for (int i = 0; i < representatives.size(); i++) {
                int rep = representatives.get(i);
                if (equiv.test(num, rep)) {
                    groups.get(i).add(num);
                    foundGroup = true;
                    break;
                }
            }

            if (!foundGroup) {
                List<Integer> newGroup = new ArrayList<>();
                newGroup.add(num);
                groups.add(newGroup);
                representatives.add(num);
            }
        }

        return groups;
    }

    public static void test1() {
        System.out.println("===== Test 1 =====");
        Solution sol = new Solution();
        List<Integer> nums = Arrays.asList(2, 4, 7, 9, 6);
        BiPredicate<Integer, Integer> equiv = (x, y) -> x % 2 == y % 2;
        List<List<Integer>> result = sol.partitionArray(nums, equiv);
        System.out.println("Result: " + result);  // Expected: [[2, 4, 6], [7, 9]]
        System.out.println();
    }

    public static void test2() {
        System.out.println("===== Test 2 =====");
        Solution sol = new Solution();
        List<Integer> nums = Arrays.asList(5, 10, 15, 20);
        BiPredicate<Integer, Integer> equiv = (x, y) -> x % 5 == y % 5;
        List<List<Integer>> result = sol.partitionArray(nums, equiv);
        System.out.println("Result: " + result);  // Expected: [[5, 10, 15, 20]]
        System.out.println();
    }

    public static void test3() {
        System.out.println("===== Test 3 =====");
        Solution sol = new Solution();
        List<Integer> nums = Arrays.asList(-1, 1, -2, 0, 5, -9, 0, 8);
        BiPredicate<Integer, Integer> equiv = (x, y) -> {
            if (x == 0 && y == 0) return true;
            if (x * y > 0) return true;
            return false;
        };
        List<List<Integer>> result = sol.partitionArray(nums, equiv);
        System.out.println("Result: " + result);  // Expected: [[-1, -2, -9], [1, 5, 8], [0, 0]]
        System.out.println();
    }

    public static void test4() {
        System.out.println("===== Test 4  =====");
        Solution sol = new Solution();
        List<Integer> nums = Arrays.asList(12, 23, 15, 34, 28, 19);
        BiPredicate<Integer, Integer> equiv = (x, y) ->
                String.valueOf(Math.abs(x)).charAt(0) == String.valueOf(Math.abs(y)).charAt(0);
        List<List<Integer>> result = sol.partitionArray(nums, equiv);
        System.out.println("Result: " + result);  // Expected: [[12, 15, 19], [23, 28], [34]]
        System.out.println();
    }

    public static void test5() {
        System.out.println("===== Test 5 =====");
        Solution sol = new Solution();
        List<Integer> nums = Arrays.asList(12, 30, 21, 4, 5, 3, 40);
        BiPredicate<Integer, Integer> equiv = (x, y) -> sumDigits(x) == sumDigits(y);
        List<List<Integer>> result = sol.partitionArray(nums, equiv);
        System.out.println("Result: " + result);  // Expected: [[12, 30, 21, 3], [4, 40], [5]]
        System.out.println();
    }

    private static int sumDigits(int n) {
        int s = 0;
        for (char digit : String.valueOf(Math.abs(n)).toCharArray()) {
            s += Character.getNumericValue(digit);
        }
        return s;
    }

    public static void test6() {
        System.out.println("===== Test 6 =====");
        Solution sol = new Solution();
        List<Integer> nums = new ArrayList<>();
        BiPredicate<Integer, Integer> equiv = Integer::equals;
        List<List<Integer>> result = sol.partitionArray(nums, equiv);
        System.out.println("Result: " + result);  // Expected: []
        System.out.println();
    }

    public static void test7() {
        System.out.println("===== Test 7 =====");
        Solution sol = new Solution();
        List<Integer> nums = Arrays.asList(100);
        BiPredicate<Integer, Integer> equiv = Integer::equals;
        List<List<Integer>> result = sol.partitionArray(nums, equiv);
        System.out.println("Result: " + result);  // Expected: [[100]]
        System.out.println();
    }

    public static void test8() {
        System.out.println("===== Test 8 =====");
        Solution sol = new Solution();
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        BiPredicate<Integer, Integer> equiv = Integer::equals;
        List<List<Integer>> result = sol.partitionArray(nums, equiv);
        System.out.println("Result: " + result);  // Expected: [[1], [2], [3], [4], [5]]
        System.out.println();
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
        test8();
    }
}
