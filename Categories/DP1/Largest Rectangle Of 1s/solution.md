# Largest Rectangle Of 1s

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 3 - Hard |

## Problem

Determine the largest rectangle of 1s in a binary matrix (a binary matrix only contains 0 and 1), return the area.

**Assumptions**

- The given matrix is not null and has size of M * N, M >= 0 and N >= 0

**Examples**

```text
{ {0, 0, 0, 0},

  {1, 1, 1, 1},

  {0, 1, 1, 1},

  {1, 0, 1, 1} }
```

- the largest rectangle of 1s has area of 2 * 3 = 6

## 推荐算法

**逐行累积柱高，用单调栈求最大矩形面积**

每个矩形都有一条底边。把当前行当作底边时，各列向上连续的 1 就是柱高，遇到 0 高度归零。按列把下标压入高度不降的栈。遇到矮柱时，被弹出的柱不能再向右延伸，左侧宽度由新栈顶限定。等高柱中最左的一根最后弹出，能覆盖整段。

矩阵有 m 行、n 列。每行每根柱子至多进栈、出栈各一次，时间 O(mn)，额外空间 O(n)。

## 伪代码

```text
若没有行或列，返回 0
各列高度和最大面积初值为 0，在行尾补一根高度恒为 0 的柱
从上往下处理每一行：
    逐列更新高度：遇 1 加一，遇 0 清零
    清空下标栈，从左到右扫描到补的柱子：
        当栈不空且栈顶柱高于当前柱 j：
            弹出栈顶，取其高度 h
            左界 ← 新栈顶下标，若栈空则为 −1
            用 h × (j−左界−1) 更新最大面积
        把 j 压栈
返回最大面积
```

## Solution

```java
class Solution {
	public int largest(int[][] matrix) {
		if (matrix.length == 0 || matrix[0].length == 0) return 0;
		int n = matrix[0].length;
		int[] height = new int[n + 1];
		int[] stack = new int[n + 1];
		long best = 0;
		for (int[] row : matrix) {
			for (int j = 0; j < n; j++) {
				height[j] = row[j] == 0 ? 0 : height[j] + 1;
			}
			int size = 0;
			for (int j = 0; j <= n; j++) {
				while (size > 0 && height[stack[size - 1]] > height[j]) {
					int h = height[stack[--size]];
					int left = size == 0 ? -1 : stack[size - 1];
					best = Math.max(best, (long) h * (j - left - 1));
				}
				stack[size++] = j;
			}
		}
		return Math.toIntExact(best);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int largest(int[][] matrix) {
      // Write your solution here
      if(matrix == null || matrix.length == 0 || matrix[0] == null || matrix[0].length == 0) return 0;
  
      int m = matrix.length;
      int n = matrix[0].length;
      int[][] heightMap = new int[m][n];
  
      for(int i = 0; i < m; i++){
        for(int j = 0; j < n; j++){
          if(matrix[i][j] == 0){
            heightMap[i][j] = 0;
          } else {
            heightMap[i][j] = i == 0 ? 1 : heightMap[i - 1][j] + 1;
          }
        }
      }
  
      int maxArea = 0;
      for(int i = 0; i < m; i++){
        maxArea = Math.max(maxArea, findLargestRectInHistogram(heightMap[i]));
      }
  
      return maxArea;
    }
  
    private int findLargestRectInHistogram(int[] height){
      Stack<Integer> stack = new Stack<>();
      int m = height.length;
      int max = 0;
      for(int i = 0; i <= m; i++){
        int currHeight = i == m ? -1 : height[i];
        while(!stack.isEmpty() && currHeight <= height[stack.peek()]){
          int peekHeight = height[stack.pop()];
          int width = stack.isEmpty() ? i : i - stack.peek() - 1;
          max = Math.max(max, peekHeight * width);
        }
        stack.push(i);
      }
      return max;
    }
}
```
