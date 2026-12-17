# Find Shortest Path in Matrix

| Field | Value |
| --- | --- |
| Company | Meta |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/meta/coding-questions/67dcd81b99f4f89b276f1889/practice?questionId=67dcd82499f4f89b276f188a |

## Problem

*(This question is a variation of the LeetCode question [1091. Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an `$$m × n$$` grid where each cell contains a digit, find the shortest path from the top-left corner `$$(0, 0)$$` to the bottom-right corner `$$(m - 1, n - 1)$$`. A cell with a value from `1` to `9` is walkable, while a cell with a value of `0` represents a wall that cannot be traversed. You can move in all eight possible directions (up, down, left, right, and the four diagonals).

Return the shortest path as a list of cell values along the path. If multiple paths of the shortest length exist, return any of them. If no valid path is found, return an empty list.

**Constraints:**
- You can only move through cells with values from `1` to `9`.
- Movement is allowed in 8 directions.
- If either the starting or ending cell is blocked, no path exists.

**Example 1:**
> **Input**: grid = [[**1**, **2**, 3],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, **4**],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, **5**]]
>   **Output**: [1, 2, 4, 5]
>   **Explanation**: The starting cell is (0, 0) with value 1. We can move right to (0, 1) with value 2, then diagonally down-right to (1, 2) with value 4, and finally down to (2, 2) with value 5. Since we reach the bottom-right cell, we return [1, 2, 4, 5].

**Example 2:**
> **Input**: grid = [[**1**, 0, **4**, 0],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[2, **3**, 0, **5**],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 7, 0, **6**]]
>   **Output**: [1, 3, 4, 5, 6]

**Example 3:**
> **Input**: grid = [[1, 0, 0],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 0],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 2]]
>   **Output**: []

## 推荐算法

**八方向广度优先搜索，用前驱坐标还原路径值**

每走一格代价都相同，格内数字只是要输出的值，不是权重。第一次发现一个坐标时就记录前驱，沿它回溯一定能得到最少步数。按含 100 的测试用例，只有 0 是墙，其余非零值都可以经过。

网格有 m 行 n 列，路径含 p 格。按坐标键长度有界计，搜索平均时间 O(mn)，Java 在数组列表头部逐次插入，回溯时间 O(p²)，总空间 O(mn)。

## 伪代码

```text
若左上角或右下角为 0，返回空列表
将起点入队，记录它没有前驱，前驱表同时作为访问标记
按层从队列取出位置，检查上下左右和四个对角方向
    略过越界、值为 0 或已有前驱记录的坐标
    新坐标第一次入队时，把当前位置记为它的前驱
若终点从未入表，返回空列表
从终点沿前驱走回起点，把每个格子的值插到结果最前面
返回从起点到终点的值序列，包含两端
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> findShortestPath(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        List<Integer> res = new ArrayList<>();

        if (grid[0][0] == 0 || grid[m - 1][n - 1] == 0)
            return res;

        int[][] dirs = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

        Map<String, String> parentMap = new HashMap<>(); // Key: current cell; Value: parent cell
        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{0, 0});
        parentMap.put(getKey(0, 0), null);

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();

                if (cur[0] == m - 1 && cur[1] == n - 1) {
                    break;
                }

                for (int[] dir : dirs) {
                    int x = cur[0] + dir[0], y = cur[1] + dir[1];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] != 0 && !parentMap.containsKey(getKey(x, y))) {
                        q.offer(new int[]{x, y});
                        parentMap.put(getKey(x, y), getKey(cur[0], cur[1]));
                    }
                }
            }
        }

        // Construct the shortest path backwards
        String key = getKey(m - 1, n - 1);
        while (parentMap.containsKey(key)) {
            String[] coordinate = key.split(",");
            int x = Integer.parseInt(coordinate[0]), y = Integer.parseInt(coordinate[1]);
            res.add(0, grid[x][y]);
            key = parentMap.get(key);
        }

        return res;
    }

    private String getKey(int x, int y) {
        return x + "," + y;
    }
}
```

## Signature

```java
public List<Integer> findShortestPath(int[][] grid)
```

## Test cases

**Case 1**

```
Input:    grid = [[1, 2, 3], [0, 0, 4], [0, 0, 5]]
Expected: [[1, 2, 4, 5]]
```

**Case 2**

```
Input:    grid = [[1, 0, 4, 0], [2, 3, 0, 5], [0, 7, 0, 6]]
Expected: [[1, 3, 4, 5, 6]]
```

**Case 3**

```
Input:    grid = [[1, 0, 0], [0, 0, 0], [0, 0, 2]]
Expected: [[]]
```

**Case 4**

```
Input:    grid = [[1, 2], [3, 4], [5, 0]]
Expected: [[]]
```

**Case 5**

```
Input:    grid = [[1, 1, 2, 0], [1, 1, 2, 3]]
Expected: [[1, 1, 2, 3]]
```

**Case 6**

```
Input:    grid = [[1, 1, 100, 1, 0], [0, 1, 0, 1, 0], [0, 1, 0, 1, 1], [0, 0, 1, 0, 1]]
Expected: [[1, 1, 1, 1, 1, 1], [1, 1, 100, 1, 1, 1]]
```
