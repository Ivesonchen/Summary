# Maximum SubArray

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

LeetCode: Given an integer array nums, find the contiguous subarray (containing at least one number) which has the largest sum and return its sum.

**Example**

```text
Input: [-2,1,-3,4,-1,2,1,-5,4],
```

- Output: 6

```text
Explanation: [4,-1,2,1] has the largest sum = 6.
```

**Follow up**

- If you have figured out the O(n) solution, try coding another solution using the divide and conquer approach, which is more subtle.

## 推荐算法

**滚动更新以当前位置结尾的最大连续和**

以当前数结尾的非空子数组只有两种来源：从这里开始，或接在前一个位置的最佳连续段之后。前一段的和为负时，舍弃它更好。用首项初始化答案，才能在全为负数时选出最大的那一个。

时间 O(n)，额外空间 O(1)。连续和用 long 保存，返回时检查 int 范围。

## 伪代码

```text
如果数组为 null 或没有元素，返回 0
结尾最大和、全局最大和 ← 首项
从第二项起依次读取 x：
    结尾最大和 ← x 与 旧的结尾最大和 + x 中的较大者
    若结尾最大和更大，更新全局最大和
返回全局最大和
```

## Solution

```java
class Solution {
    public int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        long ending = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            ending = Math.max(nums[i], ending + nums[i]);
            best = Math.max(best, ending);
        }
        return Math.toIntExact(best);
    }
}
```

## 原有笔记与解法

### 原始笔记

Thoughts: sequence dp continous subarray: cannot skip element

```text
dp[i]: for first i items, what's the largest sum that containts nums[i]?
dp[i] = Math.max(dp[i - 1] + nums[i - 1], nums[i - 1])
```

record max globally

```text
dp[i]: 0 items, max = 0
```

### 原始代码（仅供对照）

```java
class Solution {
    public int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;
        int[] dp = new int[n + 1];
        dp[0] = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            dp[i] = Math.max(dp[i - 1] + nums[i - 1], nums[i - 1]); // contious, or start from nums[i-1]
            max = Math.max(max, dp[i]);
        }
        
        return max;
    }

    maxSubArray() {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;
        // int[] dp = new int[n + 1];
        // dp[0] = 0;
        int temp = nums[0];

        int max = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            
            temp = Math.max(temp + nums[i], nums[i]); // contious, or start from nums[i-1]
            max = Math.max(max, temp);
        }
        
        return max;

    }
}

 /**
  * #### Sequence DP
- dp[i]: 前i个element,包括 last element (i-1), 可能组成的 subarray 的最大sum.
- init: dp = int[n + 1], dp[0]: first 0 items, does not have any sum
- 因为continous sequence, 所以不满足条件的时候, 会断. That is: need to take curr num, regardless => can drop prev max in dp[i]
- track overall max 
- init dp[0] = 0; max = MIN_VALUE 因为有负数
- Time, space O(n)
- Rolling array, space O(1)
  */
```
