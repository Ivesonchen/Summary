# Max Product Of Cutting Rope

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 1 - Basic |

## Problem

```text
Given a rope with positive integer-length n, how to cut the rope into m integer-length parts with length p[0], p[1], ...,p[m-1],
in order to get the maximal product of p[0]*p[1]* ... *p[m-1]? m is determined by you and must be greater than 0
```

(at least one cut must be made). Return the max product you can have.

**Assumptions**

- n >= 2

**Examples**

```text
n = 12, the max product is 3 * 3 * 3 * 3 = 81(cut the rope into 4 pieces with length of each is 3).
```

## 推荐算法

**固定第一段长度，比较剩余部分继续切和不再切的乘积**

`best[i]` 表示长度 i 的绳子至少切一刀后的最大乘积。长度 1 不能再切，记为 0。每种合法切法都有一段最左边的成品，设其长度为 j，必须给右边留下至少 1。余段长 r，可以原样保留，也可以取 `best[r]`。按长度递增计算时，余段更短，答案已知。这样既保证首刀必切，又允许后面不切。

时间 O(n²)，额外空间 O(n)，n 为绳长。乘积按原接口返回 `int`。

## 伪代码

```text
最大乘积表初始为 0，长度 1 没有可行的切法
从长度 i = 2 开始依次算到 n：
    枚举成品第一段的长度 j 从 1 到 i−1：
        剩余长度 r ← i−j
        余段贡献 ← 较大值(r, best[r])
        用 j × 余段贡献更新 best[i] 的最大值
返回 best[n]
```

## Solution

```java
class Solution {
	public int maxProduct(int length) {
		int[] best = new int[length + 1];
		for (int i = 2; i <= length; i++) {
			for (int first = 1; first < i; first++) {
				int rest = i - first;
				int tail = Math.max(rest, best[rest]);
				best[i] = Math.max(best[i], Math.multiplyExact(first, tail));
			}
		}
		return best[length];
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
         size = 1m               M[1] = 1 or 0       //Or to be decided

         size = 2m               M[1] =   ?????  M[2]
                                 For a rope of size = 2m, there is only 1 way to cut this rope
                                 Case 1: left = 1m,      right = 1m
                                         M[2] = max(1, M[1]) * max(1, M[1]) = 1

         size = 3m               M[3] =   ?????  M[1] M[2]
                                 For a rope of size = 3m, there are 2 ways to cut this rope
                                 Case 1: left = 1m       right = 1m
                                         product_case1 = max(1, M[1]) * max(2, M[2]) = 1 * 2 = 2
                                 Case 2: left = 2m       right = 1m
                                         product_case2 = max(2, M[2]) * max(1, M[1]) = 2 * 1 = 2
                                 M[3] = max(case1, case2) = max(2, 2) = 2

         size = 4m               M[4] =   ?????  M[1] M[2] M[3]
                                 For a rope of size = 4m, there are 3 ways to cut this rope
                                 Case 1: left = 1m       right = 3m
                                         product_case1 = max(1, M[1]) * max(3, M[3]) = 1 * 3 = 3
                                 Case 2: left = 2m       right = 2m
                                         product_case2 = max(2, M[2]) * max(2, M[2]) = 2 * 2 = 4
                                 Case 2: left = 3m       right = 1m
                                         product_case3 = max(3, M[3]) * max(1, M[1]) = 3 * 1 = 3
                                 M[3] = max(case1, case2, case3) = max(3, 4, 3) = 4
```

Time O(n^2)  Space O(n)

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxProduct(int length) {
      // Write your solution here
      int[] dp = new int[length + 1];
  
      dp[0] = 0;
      dp[1] = 0;
  
      for(int i = 1; i <= length; i++){
        int curMax = 0;
        for(int j = 1; j < i; j++){
          curMax = Math.max(curMax, Math.max(j, dp[j]) * Math.max(i - j, dp[i - j]));
        }
        dp[i] = curMax;
      }
  
      return dp[length];
    }
  }
```
