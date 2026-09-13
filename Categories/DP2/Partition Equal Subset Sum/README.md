# Partition Equal Subset Sum

| Field | Value |
| --- | --- |
| Category | DP2 |

## Problem

Partition Equal Subset Sum (0/1 Knapsack)

Given an integer array nums, return true if you can partition the array into two subsets such that the sum of the elements in both subsets is equal.

```text
Example: nums = [1,5,11,5] -> true  ([1,5,5] and [11])
         nums = [1,2,3,5]  -> false
```

思路：转化为 0/1 背包的可行性问题。

```text
两个子集和相等 <=> 存在一个子集的和恰好是 totalSum / 2。
```

总和为奇数时直接返回 false。

```text
状态：canReach[sum] = 用已考虑过的数字能否凑出 sum。
转移：canReach[sum] |= canReach[sum - num]。
```

每个数字只能用一次，所以内层循环必须从大到小遍历 —— 从小到大会让同一个 num 被重复使用，那就变成完全背包了。

Time  O(n * totalSum / 2) Space O(totalSum / 2)

## Solution

```java
public class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        if (totalSum % 2 != 0) {
            return false;
        }

        int targetSum = totalSum / 2;
        boolean[] canReach = new boolean[targetSum + 1];
        canReach[0] = true;

        for (int num : nums) {
            for (int sum = targetSum; sum >= num; sum--) {
                if (canReach[sum - num]) {
                    canReach[sum] = true;
                }
            }
        }

        return canReach[targetSum];
    }
}
```
