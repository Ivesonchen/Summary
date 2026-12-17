# Find Optimal Commute

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | MEDIUM |
| Topics | GREEDY, BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/68521e291af0034b322764c7/practice?questionId=68523a801af0034b322764d9 |

## Problem

You are commuting across a simplified map of San Francisco, represented as a 2D grid. Each cell on the grid is one of the following:

* `'S'`: Your home location (starting point).
* `'D'`: Your office location (destination).
* A digit from `'1'` to `k`: A street segment reserved for exactly one transportation mode.
* `'X'`: An impassable roadblock.

You are also given three arrays with length `k`:
* `modes`: The name of each available transportation mode.
* `times`: The time (in minutes) required to traverse a single block using each mode.
* `costs`: The cost (in dollars) to traverse a single block using each mode.

Movement is allowed up, down, left, and right. You may only travel along contiguous cells of the **same transportation mode** (i.e., same digit). You cannot move between cells of different modes, nor can you cross roadblocks.

For each mode `i`, the time and cost to traverse a single block are given by `times[i]` and `costs[i]`, respectively. The total travel time and cost are calculated as the sum of the time and cost for each cell visited along the path from `'S'` to `'D'`. Specifically, whenever you move from one cell to another, add the `time` and `cost` values for the mode associated with the cell you are leaving. When stepping from `'S'` to any other cell, you may assume both time and cost are `0`.

Return the name of the transportation mode that yields the **minimum total time** from `'S'` to `'D'`. If multiple modes result in the same minimum time, return the one with the **lowest total cost**. Return an empty string if no valid route exists.

**Constraints:**

* 1 ≤ `grid.length`, `grid[0].length` ≤ 100
* Exactly one `'S'` and one `'D'` exist.
* `modes.length`  ≤ 10
* `costs[i]`, `times[i]` are non-negative integers.

**Example 1**
> **Input:**
> grid = [["3", "3", "S", "2", "X", "X"],
>   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "1", "1", "2", "X", "2"],
>   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "1", "1", "2", "2", "2"],
>   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "1", "1", "1", "D", "3"],
>   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "3", "3", "3", "3", "4"],
>   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "4", "4", "4", "4", "4"]],
> modes = ["Walk", "Bike", "Car", "Train"],
> costs = [0, 1, 3, 2],
> times = [3, 2, 1, 1]
> **Output:** "Bike"
> **Explanation:** The optimal path stays in mode "Bike". One possible route from "S" at (0,2) → (0,3) → (1,3) → (2,3) → (3,3) → "D" at (3,4) traverses 5 bike-blocks.
>
> * Total time = 5 × 2 = 10
> * Total cost = 5 × \$1 = \$5
>
> Other modes either cannot reach 'D' continuously or yield higher time/cost.

**Example 2**
> **Input:**
> grid = [["S", "1", "1"],
>   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "2", "2"],
>   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["D", "1", "1"]],
> modes = ["Walk", "Bike", "Car", "Train"],
> costs = [0, 1, 3, 2],
> times = [2, 2, 1, 1]
> **Output:** "Bike"

**Example 3**
> **Input:**
> grid = [["S", "1", "X"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  ["X", "3", "3"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  ["2", "2", "D"]],
> modes = ["Walk", "Bike", "Car"],
> costs = [0, 1, 3, 2],
> times = [3, 2, 1, 1]
> **Output:** ""

## 推荐算法

**按总时间、总费用的优先级做 Dijkstra 搜索**

每个数字格只允许一种交通方式，走到同一格后能继续走的路相同。时间和费用都非负，所以按时间优先、再按费用出堆，首次取出的终点就是最优解。按题干在离开数字格时计费，离开 S 免费，示例一的骑行路线实际经过四个 2 格。

设网格共 N 个格子，每格至多四个邻居。时间 O(N log(N + 1))，标记与优先队列共用 O(N) 空间。

## 伪代码

```text
起点以未选方式、时间 0、费用 0 入小根堆，先比时间再比费用
反复取出堆顶，跳过已确定最优结果的格子，否则标记该格
    若到达 D，返回记录的交通方式名称
    从 S 出发不收费，否则把当前方式的一格时间和费用加到累计值
    查看上下左右尚未确定的邻格，跳过越界和障碍
        从 S 进入数字格时选定方式，之后只允许进入同数字格或 D
        到 D 时沿用原方式；若 S 与 D 直接相邻，各方式同为零，约定返回第一种
        把符合条件的邻格连同方式及新累计值入堆
堆空仍未到达则返回空字符串
```

## Solution

```java
import java.util.*;

public class Solution {
    private record State(int row, int col, int mode, long time, long cost) {}
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public String findOptimalCommute(char[][] grid, String[] modes, int[] costs, int[] times) {
        if (grid == null || grid.length == 0 || modes.length == 0) return "";
        int rows = grid.length, cols = grid[0].length;
        boolean[][] done = new boolean[rows][cols];
        PriorityQueue<State> queue = new PriorityQueue<>(
            Comparator.comparingLong(State::time).thenComparingLong(State::cost));
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 'S') queue.add(new State(r, c, -1, 0, 0));
            }
        }
        while (!queue.isEmpty()) {
            State s = queue.remove();
            if (done[s.row][s.col]) continue;
            done[s.row][s.col] = true;
            if (grid[s.row][s.col] == 'D') return modes[s.mode];
            long time = s.time + (s.mode < 0 ? 0L : times[s.mode]);
            long cost = s.cost + (s.mode < 0 ? 0L : costs[s.mode]);
            for (int[] d : DIRS) {
                int r = s.row + d[0], c = s.col + d[1];
                if (r < 0 || r >= rows || c < 0 || c >= cols || done[r][c]) continue;
                char cell = grid[r][c];
                if (cell == 'D') {
                    if (s.mode < 0) return modes[0];
                    queue.add(new State(r, c, s.mode, time, cost));
                } else {
                    int mode = cell - '1';
                    if (mode < 0 || mode >= modes.length) continue;
                    if (s.mode < 0 || s.mode == mode) {
                        queue.add(new State(r, c, mode, time, cost));
                    }
                }
            }
        }
        return "";
    }
}
```

## Signature

```java
public String findOptimalCommute(char[][] grid, String[] modes, int[] costs, int[] times)
```

## Test cases

**Case 1**

```
Input:    grid = [["3", "3", "S", "2", "X", "X"], ["3", "1", "1", "2", "X", "2"], ["3", "1", "1", "2", "2", "2"], ["3", "1", "1", "1", "D", "3"], ["3", "3", "3", "3", "3", "4"], ["4", "4", "4", "4", "4", "4"]]
Input:    modes = ["Walk", "Bike", "Car", "Train"]
Input:    costs = [0, 1, 3, 2]
Input:    times = [3, 2, 1, 1]
Expected: "Bike"
```

**Case 2**

```
Input:    grid = [["S", "1", "1"], ["2", "2", "2"], ["D", "1", "1"]]
Input:    modes = ["Walk", "Bike", "Car", "Train"]
Input:    costs = [0, 1, 3, 2]
Input:    times = [2, 2, 1, 1]
Expected: "Bike"
```

**Case 3**

```
Input:    grid = [["S", "1", "X"], ["X", "3", "3"], ["2", "2", "D"]]
Input:    modes = ["Walk", "Bike", "Car"]
Input:    costs = [0, 1, 3, 2]
Input:    times = [3, 2, 1, 1]
Expected: ""
```

**Case 4**

```
Input:    grid = [["S", "2"], ["1", "D"]]
Input:    modes = ["Walk", "Car"]
Input:    costs = [0, 3]
Input:    times = [1, 1]
Expected: "Walk"
```

**Case 5**

```
Input:    grid = [["S", "4", "4", "4", "4"], ["1", "4", "2", "3", "4"], ["1", "4", "2", "3", "4"], ["1", "4", "2", "3", "4"], ["1", "1", "1", "1", "D"]]
Input:    modes = ["Train", "Car", "Walk", "Bike"]
Input:    costs = [2, 3, 0, 1]
Input:    times = [1, 3, 5, 4]
Expected: "Train"
```
