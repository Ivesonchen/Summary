# Target Sum

| Field | Value |
| --- | --- |
| Category | DP2 |

## Problem

You are given an integer array nums and an integer target. Put a '+' or '-' in front of each number and concatenate them into an expression. Return the number of different expressions that evaluate to target.

```text
Example: nums = [1,1,1,1,1], target = 3 -> 5
```

思路：把符号问题转成子集和问题。 设加正号的那部分和为 positiveSum，加负号的那部分和为 negativeSum：

```text
    positiveSum - negativeSum = target
    positiveSum + negativeSum = totalSum
```

两式相加得 positiveSum = (target + totalSum) / 2。 于是问题变成"有多少个子集的和等于 positiveSum"，标准 0/1 背包计数。 若 target + totalSum 是奇数或为负，说明无解。 内层依然从大到小遍历，保证每个数只用一次。

Time  O(n * positiveSum) Space O(positiveSum)

## Solution

```java
public class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        int doubledPositiveSum = target + totalSum;
        if (doubledPositiveSum < 0 || doubledPositiveSum % 2 != 0) {
            return 0;
        }
        int positiveSum = doubledPositiveSum / 2;

        int[] waysToReach = new int[positiveSum + 1];
        waysToReach[0] = 1;

        for (int num : nums) {
            for (int sum = positiveSum; sum >= num; sum--) {
                waysToReach[sum] += waysToReach[sum - num];
            }
        }

        return waysToReach[positiveSum];
    }
}
```
