# Partition Array by Equivalence Function

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | UNION_FIND |
| Interview stage | SCREENING |
| Frequency | 1 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68dc08499736cfa4e90623e4/practice?questionId=68dc36c49736cfa4e9062419 |

## Problem

You are given an integer array `nums` and an **equivalence function** `equiv(x, y)`. The `equiv` function returns `true` if two elements `x` and `y` belong to the same equivalence class, and `false` otherwise. The function is guaranteed to represent a valid equivalence relation (i.e., it is reflexive, symmetric, and transitive).

Your task is to partition the input array `nums` into groups of subarrays based on this equivalence relation. The partitioning must satisfy the following conditions:

- All elements within a single subarray must be equivalent to each other.
- Elements from different subarrays must **not** be equivalent.
- The relative order of elements within each subarray must be preserved from the original `nums` array, but the subarray order in the final output is not required.

**Constraints:**
- 1 ≤ `nums.length` ≤ `$$10^4$$`
- `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums = [2, 4, 7, 9, 6], equiv(x, y) => (x % 2 == y % 2)
> **Output:** [[2, 4, 6], [7, 9]]
> **Explanation:** The equivalence function checks for the same parity. The numbers 2, 4, and 6 are all even and are grouped together in their original order. The numbers 7 and 9 are both odd and form another group.

**Example 2:**
> **Input:** nums = [5, 10, 15, 20], equiv(x, y) => (x % 5 == y % 5)
> **Output:** [[5, 10, 15, 20]]

**Example 3:**
> **Input:** nums = [-1, 1, -2, 0, 5, -9, 0, 8], equiv(x, y) => (x and y have the same sign)
> **Output:** [[-1, -2, -9], [1, 5, 8], [0, 0]]

## 推荐算法

**每个等价类选一个代表，按原顺序追加元素**

等价关系具有传递性。只要新元素与某组代表等价，就与组内所有元素等价，也不可能同时属于另一个组。只和代表比较就够了。按输入顺序追加，组内顺序不需要再调整。

数组长 n，最终有 g 组。至多调用等价函数 O(ng) 次，每次为常数时间时总时间 O(ng)。代表表占空间 O(g)，分组结果占 O(n)。

## 伪代码

```text
准备相互对应的组列表和代表列表
按输入顺序读取每个数
    依次用 equiv 比较该数和已有代表
    找到等价代表就把当前数追加到对应组，不再查其他组
    若全都不等价，就用该数建立新组并把它登记为代表
返回所有组，空输入返回空列表
```

## Solution

```java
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
```
