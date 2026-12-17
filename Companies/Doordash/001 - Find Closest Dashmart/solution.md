# Find Closest Dashmart

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/689bcafe1126a03aace65e50/practice?questionId=689bcb111126a03aace65e51 |

## Problem

*(This question is a variation of the LeetCode question [286. Walls and Gates](https://leetcode.com/problems/walls-and-gates/). If you haven't completed that question yet, it is recommended to solve it first.)*

The city map is represented by a 2D grid containing open roads, blocked roads, and DashMarts. As a city planner, your task is to help residents determine the shortest travel distance from their location to the nearest DashMart.

You are given a `city` grid where:
* `'D'` represents a DashMart.
* `' '` represents an open road you can travel on.
* `'X'` represents a blocked road you cannot pass through.

You are also given a list of `locations`, where each location is a pair of `[row, col]` coordinates. For each given location, you must find the **minimum** number of steps required to reach any DashMart. You can only move one step at a time to an adjacent open road (up, down, left, or right).

If a location is a DashMart itself, the distance is `0`. If a location is on a blocked cell or cannot reach any DashMart, its distance is `-1`.

Return an array of integers, where each element corresponds to the calculated shortest distance for each location in the input `locations` list, maintaining the original order.

**Example 1:**
> **Input:** city = [['X', ' ', ' ', 'D', ' ', ' ', 'X', ' ', 'X'],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;['X', ' ', 'X', 'X', ' ', ' ', ' ', ' ', 'X'],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[' ', ' ', ' ', 'D', 'X', 'X', ' ', 'X', ' '],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[' ', ' ', ' ', 'D', ' ', 'X', ' ', ' ', ' '],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[' ', ' ', ' ', ' ', ' ', 'X', ' ', ' ', 'X'],
 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[' ', ' ', ' ', ' ', 'X', ' ', ' ', 'X', 'X']],
locations = [[2, 2], [4, 0], [0, 4], [2, 6]]
> **Output:** [1, 4, 1, 5]
> **Explanation:** For the first location at [2, 2], the nearest DashMart is at [2, 3]. The shortest path is one step to the right: (2, 2) -> (2, 3). Therefore, the distance is 1. The other distances are calculated similarly by finding the shortest path from each location to its closest DashMart.

**Example 2:**
> **Input:** city = [[' ', 'D', ' '],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[' ', 'X', ' '],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[' ', ' ', ' ']],
locations = [[0, 0], [2, 2], [0, 2]]
> **Output:** [1, 3, 1]
>

**Example 3:**
> **Input:** city = [['D', ' ', ' ', 'D'],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[' ', ' ', ' ', ' '],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[' ', ' ', ' ', ' '],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;['D', ' ', ' ', 'D']],
locations = [[1, 1], [1, 2], [2, 1], [2, 2]]
> **Output:** [2, 2, 2, 2]
>

**Constraints:**
* 1 ≤ `rows`, `cols` ≤ 500
* 1 ≤ `city.length` and `locations.length` ≤ `$$10^5$$`
* `city[i][j]` is one of `'D'`, `' '`, or `'X'`.

## 推荐算法

**把所有门店同时入队，做一次多源广度优先搜索**

道路双向且每步距离相同，从各门店反向同时扩散，第一次到达某个空格时走的就是到最近门店的步数。先求整张距离表，再按查询顺序读取，重复查询同一坐标也不会漏掉。

设网格有 m 行 n 列，查询数为 q。时间 O(mn + q)，距离表和队列空间 O(mn)，结果空间 O(q)。

## 伪代码

```text
所有格子的距离先记成 -1
遍历整张图，把每个 D 的距离改成 0 并全部入队
队列非空时取出队首，查看它的四个相邻格
    仅当邻格在界内、是空路且距离仍为 -1 时
        把邻格距离设为当前距离加一，并立即入队
依次查出每个给定坐标的距离并返回，障碍和不可达位置仍为 -1
```

## Solution

```java
import java.util.*;

public class Solution {
    public int[] getClosestDashmart(char[][] city, int[][] locations) {
        int rows = city.length, cols = city[0].length;
        int[][] dist = new int[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < rows; r++) {
            Arrays.fill(dist[r], -1);
            for (int c = 0; c < cols; c++) {
                if (city[r][c] == 'D') {
                    dist[r][c] = 0;
                    queue.add(new int[]{r, c});
                }
            }
        }
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] pos = queue.remove();
            for (int[] d : dirs) {
                int r = pos[0] + d[0], c = pos[1] + d[1];
                if (r < 0 || r >= rows || c < 0 || c >= cols) continue;
                if (city[r][c] != ' ' || dist[r][c] != -1) continue;
                dist[r][c] = dist[pos[0]][pos[1]] + 1;
                queue.add(new int[]{r, c});
            }
        }
        int[] result = new int[locations.length];
        for (int i = 0; i < locations.length; i++) {
            result[i] = dist[locations[i][0]][locations[i][1]];
        }
        return result;
    }
}
```

## Signature

```java
public int[] getClosestDashmart(char[][] city, int[][] locations)
```

## Test cases

**Case 1**

```
Input:    city = [["X", " ", " ", "D", " ", " ", "X", " ", "X"], ["X", " ", "X", "X", " ", " ", " ", " ", "X"], [" ", " ", " ", "D", "X", "X", " ", "X", " "], [" ", " ", " ", "D", " ", "X", " ", " ", " "], [" ", " ", " ", " ", " ", "X", " ", " ", "X"], [" ", " ", " ", " ", "X", " ", " ", "X", "X"]]
Input:    locations = [[2, 2], [4, 0], [0, 4], [2, 6]]
Expected: [1, 4, 1, 5]
```

**Case 2**

```
Input:    city = [[" ", "D", " "], [" ", "X", " "], [" ", " ", " "]]
Input:    locations = [[0, 0], [2, 2], [0, 2]]
Expected: [1, 3, 1]
```

**Case 3**

```
Input:    city = [["D", " ", " ", "D"], [" ", " ", " ", " "], [" ", " ", " ", " "], ["D", " ", " ", "D"]]
Input:    locations = [[1, 1], [1, 2], [2, 1], [2, 2]]
Expected: [2, 2, 2, 2]
```

**Case 4**

```
Input:    city = [["D", "X", " "], ["X", "X", " "], [" ", " ", " "]]
Input:    locations = [[0, 2], [2, 0]]
Expected: [-1, -1]
```

**Case 5**

```
Input:    city = [[" ", "D", " "], [" ", " ", " "], [" ", " ", "D"]]
Input:    locations = [[0, 1], [2, 2], [1, 1]]
Expected: [0, 0, 1]
```

**Case 6**

```
Input:    city = [["D", "X", "X", "X", " ", " "], [" ", "X", " ", "X", " ", "D"], [" ", " ", " ", "X", " ", " "], ["X", "X", " ", "X", "X", "X"], [" ", " ", " ", " ", " ", " "], [" ", "X", "X", "D", " ", " "]]
Input:    locations = [[4, 0], [4, 5], [2, 2], [1, 2]]
Expected: [4, 3, 4, 5]
```

**Case 7**

```
Input:    city = [["D", " ", "X"], [" ", " ", " "], [" ", " ", " "]]
Input:    locations = [[0, 2], [1, 1]]
Expected: [-1, 2]
```

**Case 8**

```
Input:    city = [["D"]]
Input:    locations = [[0, 0]]
Expected: [0]
```
