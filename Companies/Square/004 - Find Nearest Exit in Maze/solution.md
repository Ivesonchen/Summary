# Find Nearest Exit in Maze

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68f7fb6786f7cb4953d41094/practice?questionId=68f93bebd7ff180d0ab95208 |

## Problem

*(This question is a variation of the LeetCode question [1926. Nearest Exit from Entrance in Maze](https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a binary matrix `matrix`, where each cell contains either `0` (wall) or `1` (open space), and a starting coordinate `entrance` as an array of two integers. The cell at `entrance` is guaranteed to be an open space.

You may move **up, down, left, or right** to adjacent cells containing `1`. An exit is defined as any cell with value `1` that lies on the first or last row, or the first or last column of `matrix`. The `entrance` cell itself **cannot** be considered an exit, even if it is on the edge.

Return the coordinate `[row, col]` of the **nearest** exit reachable from the `entrance` by walking only on `1`s. And it guarantees that the answer is unique. If no exit is reachable, return `[-1, -1]`.

**Constraints**

* 1 ≤ `matrix.length` ≤ 100
* 1 ≤ `matrix[0].length` ≤ 100
* It guarantees that the entrance is always on `1` cell.

**Example 1:**

> **Input:** matrix = [[0, 0, 1, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 1, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 1, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 0, 0]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;entrance = [0, 2]
> **Output:** [3, 1]
> **Explanation:** Since the entrance cannot serve as an exit, the only reachable exit on the border is at [3 ,1]

**Example 2:**

> **Input:** matrix = [[1, 1, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 1]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;entrance = [0, 1]
> **Output:** [0, 0]

**Example 3:**

> **Input:** matrix = [[1, 0, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 0],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 1]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;entrance = [0, 0]
> **Output:** [-1, -1]

## 推荐算法

**从入口广度优先搜索，返回第一个出队的其他边界格**

每移动到相邻通路都只用一步，队列会按最短步数从小到大取出可达格子。第一个符合条件的边界格就是最近出口。即使入口本身在边界，也必须从它开始探索，不能把它当作答案。

设有 m 行 n 列。每格至多入队一次，检查四个方向，时间 O(mn)，队列和访问标记共占 O(mn) 空间。

## 伪代码

```text
将入口标为已访问并加入队列
每次取出队首格子
    若它不是入口且位于首末行或首末列，立即返回 [行号，列号]
    向上、下、左、右各查看相邻一格
        若在界内、值为 1 且尚未访问，就立即标记并加入队尾
队列耗尽仍未找到出口，返回 [−1, −1]
```

## Solution

```java
import java.util.*;

public class Solution {
    public int[] nearestExit(int[][] matrix, int[] entrance) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] dirs = {-1, 0, 1, 0, -1};

        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[rows][cols];

        queue.offer(new int[] {entrance[0], entrance[1]});
        visited[entrance[0]][entrance[1]] = true;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int row = curr[0];
            int col = curr[1];

            // Check if current cell is an exit (not entrance)
            if ((row != entrance[0] || col != entrance[1]) && isExit(row, col, rows, cols)) {
                return new int[] {row, col};
            }

            // Explore four directions
            for (int i = 0; i < 4; i++) {
                int newRow = row + dirs[i];
                int newCol = col + dirs[i + 1];

                if (isValid(newRow, newCol, rows, cols) && !visited[newRow][newCol] && matrix[newRow][newCol] == 1) {
                    visited[newRow][newCol] = true;
                    queue.offer(new int[] {newRow, newCol});
                }
            }
        }

        return new int[] {-1, -1};
    }

    private boolean isValid(int row, int col, int rows, int cols) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    private boolean isExit(int row, int col, int rows, int cols) {
        return row == 0 || row == rows - 1 || col == 0 || col == cols - 1;
    }
}
```

## Signature

```java
public int[] nearestExit(int[][] matrix, int[] entrance)
```

## Test cases

**Case 1**

```
Input:    matrix = [[0, 0, 1, 0], [0, 0, 1, 0], [0, 1, 1, 0], [0, 1, 0, 0]]
Input:    entrance = [0, 2]
Expected: [3, 1]
```

**Case 2**

```
Input:    matrix = [[1, 1, 0], [0, 1, 0], [0, 1, 1]]
Input:    entrance = [0, 1]
Expected: [0, 0]
```

**Case 3**

```
Input:    matrix = [[1, 0, 0], [0, 1, 0], [0, 0, 1]]
Input:    entrance = [0, 0]
Expected: [-1, -1]
```

**Case 4**

```
Input:    matrix = [[1], [1], [1], [1], [1]]
Input:    entrance = [4, 0]
Expected: [3, 0]
```

**Case 5**

```
Input:    matrix = [[1, 1, 1, 1, 0], [0, 0, 0, 1, 0], [1, 1, 0, 1, 0], [1, 1, 0, 1, 1], [1, 1, 1, 1, 1]]
Input:    entrance = [2, 0]
Expected: [3, 0]
```

**Case 6**

```
Input:    matrix = [[1, 1, 1, 1, 0, 0], [0, 0, 0, 1, 0, 0], [0, 1, 0, 1, 0, 0], [0, 1, 1, 1, 1, 1], [0, 1, 0, 0, 0, 1], [0, 1, 1, 1, 1, 1]]
Input:    entrance = [3, 3]
Expected: [3, 5]
```

**Case 7**

```
Input:    matrix = [[1]]
Input:    entrance = [0, 0]
Expected: [-1, -1]
```

**Case 8**

```
Input:    matrix = [[0, 0, 0, 0], [0, 1, 1, 0], [0, 1, 1, 0], [0, 0, 0, 0]]
Input:    entrance = [1, 1]
Expected: [-1, -1]
```
