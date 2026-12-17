# Edit Distance

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 4 - Advanced |

## Problem

Given two strings of alphanumeric characters, determine the minimum number of Replace, Delete, and Insert operations needed to transform one string into the other.

**Assumptions**

- Both strings are not null

**Examples**

- string one: “sigh”, string two : “asith”

- the edit distance between one and two is 2 (one insert “a” at front then replace “g” with “t”).

## 推荐算法

**按两个前缀的末字符决定最后一次编辑**

`D(i,j)` 表示把第一个串的前 i 个字符改成第二个串的前 j 个字符所需的最少操作数。空串变成长度 j 的串要插入 j 次，反向则逐个删除。末字符相同就沿用左上值。否则，删除源串末字符看上方，插入目标末字符看左方，替换看左上方。选代价最小的前一步再加一。

两串长度为 m、n。时间 O((m+1)(n+1))，只存一行和一个左上值，额外空间 O(n+1)。

## 伪代码

```text
把空源串对应的一行填为 0 到 n
按源串前缀长度 i 从 1 递增到 m：
    保存首列旧值作为左上值，把首列改为 i
    按目标串前缀长度 j 从 1 递增到 n：
        先把本列旧值存为上方值
        如果两个末字符相同，本列改为左上值
        否则本列改为 1 + 最小值(上方值, 左列新值, 左上值)
        左上值 ← 上方值，留给下一列
返回最后一行的第 n 列
```

## Solution

```java
class Solution {
	public int editDistance(String one, String two) {
		int n = two.length();
		int[] cost = new int[n + 1];
		for (int j = 0; j <= n; j++) cost[j] = j;
		for (int i = 1; i <= one.length(); i++) {
			int diagonal = cost[0];
			cost[0] = i;
			for (int j = 1; j <= n; j++) {
				int above = cost[j];
				if (one.charAt(i - 1) == two.charAt(j - 1)) {
					cost[j] = diagonal;
				} else {
					cost[j] = 1 + Math.min(diagonal, Math.min(above, cost[j - 1]));
				}
				diagonal = above;
			}
		}
		return cost[n];
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
if    one.charAt(i - 1) == two.charAt(j - 1)  dp[i][j] = dp[i - 1][j - 1];
else     dp[i][j] =  左上, 上, 左， 三个数字中取最小数字  + 1
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int editDistance(String one, String two) {
      // Write your solution here
  
      int oneLen = one.length();
      int twoLen = two.length();
  
      int[][] dp = new int[oneLen + 1][twoLen + 1];
  
      for(int i = 0; i <= oneLen; i++){
        dp[i][0] = i;
      }
  
      for(int i = 0; i <= twoLen; i++){
        dp[0][i] = i;
      }
  
      for(int i = 1; i <= oneLen; i++){
        for(int j = 1; j <= twoLen; j++){
          if(one.charAt(i - 1) == two.charAt(j - 1)){
            dp[i][j] = dp[i - 1][j - 1];
          } else {
            dp[i][j] = Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1])) + 1;
          }
        }
      }
  
      return dp[oneLen][twoLen];
    }
}
```
