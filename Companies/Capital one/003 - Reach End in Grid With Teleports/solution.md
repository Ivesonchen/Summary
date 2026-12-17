# Reach End in Grid With Teleports

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a39f116e73e4abccc9c0e6/practice?questionId=69a3a0426e73e4abccc9c0e9 |

## Problem

*(This question is a variation of the LeetCode question [63. Unique Paths II](https://leetcode.com/problems/unique-paths-ii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A robot is placed at the top-left corner `[0, 0]` of an `n * m` grid and needs to reach the bottom-right corner `[n - 1, m - 1]`. The robot can **only** move right.

The grid contains three types of cells:

- **Empty cell** (`0`): The robot can pass through freely.
- **Obstacle** (`1`): The robot cannot enter this cell. If the next cell to the right is an obstacle or the robot reaches the rightmost column without being at the destination, the robot is stuck.
- **Teleport entrance**: When the robot steps onto a teleport entrance, it is instantly transported to the corresponding teleport exit. After teleporting, the robot continues moving right from the exit position.

A list of `teleports` is provided, where each teleport is defined as `[r1, c1, r2, c2]`, meaning stepping on `[r1, c1]` transports the robot to `[r2, c2]`. Teleport chains are possible, a teleport exit may land on another teleport entrance.

The robot counts each position it occupies as one step, including the starting cell, teleport entrances, teleport exits, and the destination cell.

Return the **total number of steps** if the robot successfully reaches `[n - 1, m - 1]`. Return `-1` if the robot gets stuck (blocked by an obstacle or grid boundary). Return `-2` if the robot enters an **infinite loop** (revisiting a previously visited position due to teleport chains).

**Constraints:**
- 1 ≤ `n`, `m` ≤ `$$10^5$$`
- `grid[0][0]` and `grid[n-1][m-1]` are guaranteed to be empty.
- 0 ≤ `teleports.length` ≤ `n` * `m`
- Each teleport entrance is **unique**.
- Teleport entrances and exits are on empty cells.

**Example 1:**
> **Input:** n = 3, m = 5, grid = [[0, 0, 0, 0, 0], [0, 0, 0, 0, 0], [0, 0, 0, 0, 0]], teleports = [[0, 2, 2, 3]]
> **Output:** 5
> **Explanation:** The robot starts at [0, 0] (step 1), moves right to [0, 1] (step 2), then reaches the teleport entrance at [0, 2] (step 3). It is transported to [2, 3] (step 4), then moves right to the destination [2, 4] (step 5). The total number of steps is 5.
<img src="https://assets.hack2hire.com/post/69a39f116e73e4abccc9c0e6/b81b76ba-87e1-491c-8623-8826057f1eba_20260411.png" alt="" height="200" width="500" />
**Example 2:**
> **Input:** n = 1, m = 4, grid = [[0, 1, 0, 0]], teleports = []
> **Output:** -1

**Example 3:**
> **Input:** n = 2, m = 3, grid = [[0, 0, 0], [0, 0, 0]], teleports = [[0, 1, 1, 0], [1, 1, 0, 0]]
> **Output:** -2

## 推荐算法

**逐格模拟确定路线，用访问集合识别循环**

每个位置的下一步唯一：在入口就传送，否则向右。把出口当作下一次循环的当前位置，既能处理连续传送，又能让每个落点只计一步。状态不随时间改变，重访同一位置就一定会无限重复。

传送器数 t，首次访问的位置数 v 不超过 n × m。建表与模拟平均时间 O(t + v)，空间 O(t + v)。用 long 编码位置和计步，成功步数超出 int 时抛出 ArithmeticException。

## 伪代码

```text
用「行号 × 列数 + 列号」索引每个入口的出口，当前位置设为左上角
反复处理当前格
    若已经到过，返回 −2；否则登记并把步数加 1，起点也计数
    若已在右下角，返回步数
    若当前格是入口，移到对应出口并从循环开头重新判断
    否则若右侧越界或是障碍，返回 −1
    其余情况向右走一格
```

## Solution

```java
import java.util.*;

class Solution {
    public int reachEnd(int n, int m, int[][] grid, int[][] teleports) {
        Map<Long, int[]> exits = new HashMap<>();
        for (int[] t : teleports) {
            exits.put((long) t[0] * m + t[1], new int[]{t[2], t[3]});
        }
        Set<Long> visited = new HashSet<>();
        int row = 0, col = 0;
        long steps = 0;
        while (true) {
            long key = (long) row * m + col;
            if (!visited.add(key)) return -2;
            steps++;
            if (row == n - 1 && col == m - 1) return Math.toIntExact(steps);
            int[] exit = exits.get(key);
            if (exit != null) {
                row = exit[0];
                col = exit[1];
            } else {
                if (col + 1 >= m || grid[row][col + 1] == 1) return -1;
                col++;
            }
        }
    }
}
```

## Signature

```java
public int reachEnd(int n, int m, int[][] grid, int[][] teleports)
```

## Test cases

**Case 1**

```
Input:    n = 3
Input:    m = 5
Input:    grid = [[0, 0, 0, 0, 0], [0, 0, 0, 0, 0], [0, 0, 0, 0, 0]]
Input:    teleports = [[0, 2, 2, 3]]
Expected: 5
```

**Case 2**

```
Input:    n = 1
Input:    m = 4
Input:    grid = [[0, 1, 0, 0]]
Input:    teleports = []
Expected: -1
```

**Case 3**

```
Input:    n = 2
Input:    m = 3
Input:    grid = [[0, 0, 0], [0, 0, 0]]
Input:    teleports = [[0, 1, 1, 0], [1, 1, 0, 0]]
Expected: -2
```

**Case 4**

```
Input:    n = 1
Input:    m = 5
Input:    grid = [[0, 0, 0, 0, 0]]
Input:    teleports = []
Expected: 5
```

**Case 5**

```
Input:    n = 3
Input:    m = 4
Input:    grid = [[0, 0, 0, 0], [0, 0, 0, 0], [0, 0, 0, 0]]
Input:    teleports = [[0, 1, 1, 0], [1, 1, 2, 2]]
Expected: 6
```

**Case 6**

```
Input:    n = 1
Input:    m = 1
Input:    grid = [[0]]
Input:    teleports = []
Expected: 1
```

**Case 7**

```
Input:    n = 2
Input:    m = 3
Input:    grid = [[0, 0, 0], [0, 0, 0]]
Input:    teleports = []
Expected: -1
```
