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
