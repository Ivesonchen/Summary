# Jump Game Prime

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e9319cfbaf3da641828683/practice?questionId=69e931b2fbaf3da641828684 |

## Problem

*(This question is a variation of the LeetCode question [1696. Jump Game VI](https://leetcode.com/problems/jump-game-vi/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a 0-indexed integer array `nums` of length `n`. Starting at index `0`, you can jump forward using one of two move types at each step:

- Jump exactly `1` step forward
- Jump exactly `p` steps forward, where `p` is any **prime number whose last digit is `3`** (e.g., `3`, `13`, `23`, `43`, ...)

At every index you land on, including the start (index `0`) and the destination (index `n - 1`), you collect the value at that position. Return the **maximum** total sum you can collect along any valid path from index `0` to index `n - 1`.

**Constraints:**
- 1 ≤ `nums.length` ≤ `$$10^4$$`
- `$$-10^4$$` ≤ `nums[i]` ≤ `$$10^4$$`

**Example 1:**
> **Input:** nums = [3, -2, -3, 4, 5]
> **Output:** 12
> **Explanation:** Jumping 3 steps from index 0 lands on index 3, then 1 step to index 4, collecting 3 + 4 + 5 = 12. Taking all 1-step hops instead yields 3 + (−2) + (−3) + 4 + 5 = 7, which is worse. Since 3 is a prime whose last digit is 3, the large jump is a valid move, and the maximum collectible sum is 12.

**Example 2:**
> **Input:** nums = [1, 2, 3, 4, 5]
> **Output:** 15

**Example 3:**
> **Input:** nums = [5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 8]
> **Output:** 13

## 推荐算法

**用埃氏筛列出合法跳距，再按落点做最大和动态规划**

跳跃只能向前，所以到达下标 i 时，所有可能的上一个落点都已算好。最后一步要么长 1，要么是个位为 3 的质数。选这些前驱中得分最高的，再加上当前位置的值，即使当前位置是负数也不能省略。

数组长度 n，小于 n 且个位为 3 的质数有 p 个。筛选时间 O(n log log(n + 2))，转移时间 O(n(1 + p))，空间 O(n)。

## 伪代码

```text
若只有一个位置，直接返回起点值
筛出小于 n 的质数，从每个质数的平方开始标记其倍数
按升序收集个位为 3 的质数作为额外步长
将起点最优得分设为起点值
从左到右计算其他位置 i
    先取前一格的最优得分，再用每个不超过 i 的合法质数步长 d 比较位置 i − d 的得分
    把最大的前驱得分加上当前位置的值，存为本格最优得分
返回末格的最优得分
```

## Solution

```java
import java.util.*;

class Solution {

    public int maxSumJump(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }

        // Find all primes in [0, n-1]
        boolean[] sieve = new boolean[n];
        Arrays.fill(sieve, true);
        sieve[0] = false;
        sieve[1] = false;
        for (int p = 2; (long) p * p < n; p++) {
            if (sieve[p]) {
                for (int mul = p * p; mul < n; mul += p) {
                    sieve[mul] = false;
                }
            }
        }

        // Collect valid jump sizes: primes whose last digit is 3, sorted ascending
        List<Integer> prime3List = new ArrayList<>();
        for (int v = 3; v < n; v++) {
            if (sieve[v] && v % 10 == 3) {
                prime3List.add(v);
            }
        }
        int[] prime3 = new int[prime3List.size()];
        for (int i = 0; i < prime3List.size(); i++) {
            prime3[i] = prime3List.get(i);
        }

        // dp[i] = max collected sum when landing on index i
        int[] dp = new int[n];
        int negInf = Integer.MIN_VALUE / 2;
        Arrays.fill(dp, negInf);
        dp[0] = nums[0];

        for (int i = 1; i < n; i++) {
            int best = dp[i - 1];

            for (int j = 0; j < prime3.length; j++) {
                int step = prime3[j];
                if (step > i) {
                    break; // All remaining steps are also too large
                }
                if (dp[i - step] > best) {
                    best = dp[i - step];
                }
            }

            dp[i] = best + nums[i];
        }

        return dp[n - 1];
    }
}
```

## Signature

```java
public int maxSumJump(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [3, -2, -3, 4, 5]
Expected: 12
```

**Case 2**

```
Input:    nums = [1, 2, 3, 4, 5]
Expected: 15
```

**Case 3**

```
Input:    nums = [5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 8]
Expected: 13
```

**Case 4**

```
Input:    nums = [7]
Expected: 7
```

**Case 5**

```
Input:    nums = [5, -100, 10, -100, 20, 30]
Expected: -45
```

**Case 6**

```
Input:    nums = [-1, -2, -3, -4]
Expected: -5
```

**Case 7**

```
Input:    nums = [10, -100, 2, 3, 4]
Expected: 17
```

**Case 8**

```
Input:    nums = [1, -5, 3]
Expected: -1
```
