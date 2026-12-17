# Array Hopper III

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 2 - Medium |

## Problem

Given an array of non-negative integers, you are initially positioned at index 0 of the array.

```text
A[i] means the maximum jump distance from that position (you can only jump towards the end of the array).
```

Determine the minimum number of jumps you need to jump out of the array.

```text
  By jump out, it means you can not stay at the end of the array. Return -1 if you can not do so.
```

**Assumptions**

```text
  The given array is not null and has length of at least 1.
```

**Examples**

```text
  {1, 3, 2, 0, 2}, the minimum number of jumps needed is 3 (jump to index 1 then to the end of array, then jump out)

  {3, 2, 1, 1, 0}, you are not able to jump out of array, return -1 in this case.
```

## 推荐算法

**按最少跳数扫描新增的可达区间，直到能跳出数组**

这里的目标是下标 n 或更远，到达 `n−1` 还不够。第 0 层只有起点。由于可以缩短跳距，从本层再跳一次新到达的位置连续分布在旧右界之后。只扫描这些新增位置，每层跳数恰好多一，所以第一次能跳出时就得到最小值。例如 `[0]` 无法跳出，`[1]` 则需跳一次。

每个下标最多扫描一次，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
本层区间 ← [0, 0]，已跳次数 ← 0
只要本层区间非空：
    新右界 ← 本层右界
    依次检查本层区间内的位置 i：
        若 array[i] ≥ n−i，返回已跳次数 + 1
        用 i + array[i] 扩大新右界
    下一层只取 [本层右界+1, 新右界]
    已跳次数加一
没有新增位置且未跳出，返回 −1
```

## Solution

```java
class Solution {
	public int minJump(int[] array) {
		int left = 0, right = 0, jumps = 0;
		while (left <= right) {
			int nextRight = right;
			for (int i = left; i <= right; i++) {
				if (array[i] >= array.length - i) return jumps + 1;
				nextRight = Math.max(nextRight, i + array[i]);
			}
			left = right + 1;
			right = nextRight;
			jumps++;
		}
		return -1;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
similar to Array Hopper II   set DP length to len + 1
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int minJump(int[] array) {
      // Write your solution here
      int len = array.length;
      int[] dp = new int[len + 1];
      dp[0] = 0;
  
      for(int i = 1; i < len + 1; i ++){
        dp[i] = Integer.MAX_VALUE;
        for(int j = 0; j < i; j++){
          if(array[j] + j >= i) dp[i] = Math.min(dp[i], dp[j] + 1);
          if(j == i - 1 && dp[i] == Integer.MAX_VALUE) return -1; 
        }
      }
  
      return dp[len];
    }
}
```
