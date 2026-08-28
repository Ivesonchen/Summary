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
