# Shortest Path with Gas Stations

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | HARD |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68dc09c39736cfa4e90623e6/practice?questionId=68dc5856dd5418be11109afb |

## Problem

You are given an `m x n` grid where each cell represents a location. The grid contains different types of cells:
- `'.'` represents an empty, traversable cell.
- `'#'` represents a rock or an obstacle that you cannot pass through.
- `'S'` is your starting position (there is exactly one).
- `'D'` is your destination (there is exactly one).
- `'G'` is a gas station, which is traversable (there can be multiple or none).

You are also given an integer `fuelCapacity`. You start at `'S'` with a full tank of fuel, equal to `fuelCapacity`.

Your movement is restricted to the four cardinal directions (up, down, left, right). Each move to an adjacent cell costs **1 unit of fuel**. You cannot make a move if your fuel level drops below zero.

When you enter a cell with a gas station `G`, your fuel is instantly and fully refilled to `fuelCapacity`. This refueling action is part of the move onto the gas station cell and has no extra step cost.

Your goal is to find the **minimum** number of steps to travel from `'S'` to `'D'`. Return `-1` If it's impossible to reach the destination.

**Example 1:**
> **Input:**
> grid = [["S", ".", ".", "#", "."],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[".", "#", ".", "G", "."],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[".", "#", ".", ".", "."],
 > &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[".", ".", "#", ".", "D"]],
fuelCapacity = 4
> **Output:** 7
> **Explanation:** One of the shortest paths involves traveling to the gas station at (1, 3) to refuel before proceeding to the destination. The total steps taken are 7.

**Example 2:**
> **Input:**
> grid = [["S", ".", "#", "G"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[".", ".", "#", "."],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[".", "G", ".", "."],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["#", "#", ".", "D"]],
fuelCapacity = 3
> **Output:** 6

**Example 3:**
> **Input:** grid = [["S",".",".","D"]], fuelCapacity = 2
> **Output:** -1

## 推荐算法

**按步数广度优先搜索，每格只接受更高的剩余油量**

先到某格且油量不少的走法，能完成后到走法的全部后续路线。但先到时油量较少，就不能阻止后来带更多油的状态进入。按步数扩展，每格只在剩余油量刷新纪录时入队，第一次到达终点就是最短路。

网格有 m 行 n 列，满油为 F。每格至多入队 F+1 次，时间 O(mn(F + 1))，油量表占 O(mn)，含队列的空间上界 O(mn(F + 1))。

## 伪代码

```text
找到起点 S，把 (0 步, S, 满油) 入队，除起点外各格最高剩余油量记为 −1
逐个取出队首状态，检查上下左右四个邻格
    跳过越界、岩石或当前油量不足 1 的走法
    若走进 D，立即返回当前步数加 1，允许刚好耗尽
    走进 G 就把余油恢复到 F，其他格的余油为原油量减 1
    若新余油严格高于该格记录，更新记录并把新状态按步数加 1 入队
所有状态耗尽仍无法到达时，返回 −1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int shortestPath(String[][] grid, int fuelCapacity) {
        int m = grid.length, n = grid[0].length;
        int[] start = null;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c].equals("S")) {
                    start = new int[]{r, c};
                    break;
                }
            }
            if (start != null) {
                break;
            }
        }

        // state: (steps, r, c, fuel)
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, start[0], start[1], fuelCapacity});

        // To avoid cycles and redundant paths, store max fuel at each cell
        int[][] maxFuelAt = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(maxFuelAt[i], -1);
        }
        maxFuelAt[start[0]][start[1]] = fuelCapacity;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int steps = current[0], r = current[1], c = current[2], fuel = current[3];

            int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
            for (int[] dir : directions) {
                int dr = dir[0], dc = dir[1];
                int nr = r + dr, nc = c + dc;

                if (0 <= nr && nr < m && 0 <= nc && nc < n && !grid[nr][nc].equals("#")) {
                    if (fuel - 1 < 0) {
                        continue; // Not enough fuel to make the move
                    }

                    if (grid[nr][nc].equals("D")) {
                        return steps + 1;
                    }

                    int newFuel = grid[nr][nc].equals("G") ? fuelCapacity : fuel - 1;

                    // If we reach this cell with more fuel, it's a better path
                    if (newFuel > maxFuelAt[nr][nc]) {
                        maxFuelAt[nr][nc] = newFuel;
                        queue.offer(new int[]{steps + 1, nr, nc, newFuel});
                    }
                }
            }
        }

        return -1;
    }
}
```

## Signature

```java
public int shortestPath(String[][] grid, int fuelCapacity)
```

## Test cases

**Case 1**

```
Input:    grid = [["S", ".", ".", "#", "."], [".", "#", ".", "G", "."], [".", "#", ".", ".", "."], [".", ".", "#", ".", "D"]]
Input:    fuelCapacity = 4
Expected: 7
```

**Case 2**

```
Input:    grid = [["S", ".", "#", "G"], [".", ".", "#", "."], [".", "G", ".", "."], ["#", "#", ".", "D"]]
Input:    fuelCapacity = 3
Expected: 6
```

**Case 3**

```
Input:    grid = [["S", ".", ".", "D"]]
Input:    fuelCapacity = 2
Expected: -1
```

**Case 4**

```
Input:    grid = [["S", ".", "G", ".", "D"]]
Input:    fuelCapacity = 10
Expected: 4
```

**Case 5**

```
Input:    grid = [["S", ".", ".", ".", "G", ".", ".", ".", "D"]]
Input:    fuelCapacity = 4
Expected: 8
```

**Case 6**

```
Input:    grid = [["S", "D"]]
Input:    fuelCapacity = 1
Expected: 1
```

**Case 7**

```
Input:    grid = [["S", "#", "D"]]
Input:    fuelCapacity = 1
Expected: -1
```

**Case 8**

```
Input:    grid = [["S", "#", "."], [".", "#", "."], [".", "#", "D"]]
Input:    fuelCapacity = 100
Expected: -1
```

**Case 9**

```
Input:    grid = [["S", ".", ".", ".", "#", ".", "."], ["#", "#", ".", "#", "#", ".", "#"], [".", ".", ".", ".", ".", ".", "."], [".", "G", "#", ".", "#", "#", "."], [".", "#", "#", ".", ".", "D", "."], [".", ".", ".", ".", "#", ".", "."]]
Input:    fuelCapacity = 8
Expected: 13
```

**Case 10**

```
Input:    grid = [["S", ".", "G", ".", "."], [".", "#", "#", "#", "."], [".", "G", ".", ".", "D"]]
Input:    fuelCapacity = 3
Expected: 6
```
