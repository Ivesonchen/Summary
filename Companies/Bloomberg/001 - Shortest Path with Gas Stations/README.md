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
