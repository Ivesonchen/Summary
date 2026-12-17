# Least Insertions To Form A Palindrome

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 3 - Hard |

## Problem

Insert the least number of characters to a string in order to make the new string a palindrome. Return the least number of characters should be inserted.

**Assumptions**

- The given string is not null.

## 推荐算法

**比较子串两端，向内缩短区间**

`D(l,r)` 是让闭区间内的子串变成回文的最少插入数。空串和单字符已经是回文。两端相同就让它们配对，只处理内部。若不同，必须为其中一端在另一侧补一个相同字符，剩下的是去掉这一端的子问题。左端从右向左移动，右端从左向右移动，就能用一行数组保留这两种选择。

字符串长 n，时间 O(n²)，额外空间 O(n)。

## 伪代码

```text
若不足两个字符，返回 0
把单字符的插入数都设为 0
左端 l 从倒数第二个位置移到开头：
    内部费用 ← 0，表示相邻两端之间的空串
    右端 r 从 l+1 逐步移到末尾：
        暂存旧值 D(l+1,r)
        若两端字符相等，本列写入内部费用
        否则本列写入 1 + 较小值(暂存的旧值, 本行左列的新值)
        把暂存的旧值作为下一列的内部费用
返回完整区间的最少插入数
```

## Solution

```java
class Solution {
	public int leastInsertion(String input) {
		int n = input.length();
		if (n < 2) return 0;
		int[] cost = new int[n];
		for (int l = n - 2; l >= 0; l--) {
			int inner = 0;
			for (int r = l + 1; r < n; r++) {
				int dropLeft = cost[r];
				if (input.charAt(l) == input.charAt(r)) {
					cost[r] = inner;
				} else {
					cost[r] = 1 + Math.min(dropLeft, cost[r - 1]);
				}
				inner = dropLeft;
			}
		}
		return cost[n - 1];
	}
}
```

## 原有笔记与解法

### 原始笔记

Intuition

```text
    Split the string s into to two parts,
    and we try to make them symmetrical by adding letters.

    The more common symmetrical subsequence they have,
    the less letters we need to add.

    Now we change the problem to find the length of longest common sequence.
    This is a typical dynamic problem.
```

**Explanation**

```text
    Step1.
    Initialize dp[n+1][n+1],
    wheredp[i][j] means the length of longest common sequence between
    i first letters in s1 and j first letters in s2.

    Step2.
    Find the the longest common sequence between s1 and s2,
    where s1 = s and s2 = reversed(s)

    Step3.
    return n - dp[n][n]

    Complexity
    Time O(N^2)
    Space O(N^2)
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int leastInsertion(String input) {
      // Write your solution here
      int n = input.length();
  
      int[][] dp = new int[n + 1][n + 1];
  
      for(int i = 0; i < n; i++){
        for(int j = 0; j < n; j++){
          if(input.charAt(i) == input.charAt(n - 1 - j)){
            dp[i + 1][j + 1] = dp[i][j] + 1;
          } else {
            dp[i + 1][j + 1] = Math.max(dp[i + 1][j], dp[i][j + 1]);
          }
        }
      }
  
      return n - dp[n][n];
    }
  }
```
