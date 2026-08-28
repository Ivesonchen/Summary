# Calculate Board Score

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/6a0233312608e589a944a29c/practice?questionId=6a02333a2608e589a944a29d |

## Problem

You are given a game board as a 2D string array, `board`, where `board[r][c]` is the tile at row `r`, column `c`. Every tile is a 2-character string: the first character is an uppercase letter identifying its terrain type, and the second character is a digit from 0 to 9 representing its crown count.

An **area** is a maximal group of orthogonally adjacent tiles (sharing an edge, not a corner) that all share the same terrain type. The score for an area is its **size** (number of tiles) multiplied by its total crown count. 

Return the total board score, which is the sum of scores across all areas.

**Constraints:**
- 1 ≤ `board.length` ≤ 100
- 1 ≤ number of tiles in each row ≤ 100
- Each tile is exactly 2 characters: one uppercase terrain letter followed by one crown digit (`0`-`9`)
- All rows contain the same number of tiles
- Adjacency is orthogonal only (up, down, left, right); diagonals do not count

**Example 1:**
> **Input:** board = [["L0","W1","W1","W0","F2"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["W0","W0","T0","T0","T0"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["W0","W1","T0","R2","R1"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["L0","K0","L1","L0","L0"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["R0","C2","C0","L1","T0"]]
> **Output:** 41
> **Explanation:** 
> <img src="https://assets.hack2hire.com/post/6a0233312608e589a944a29c/582bcfe7-b327-4bf2-8600-e004bf1c6ebe_20260515.png" alt="" height="400" width="500" />
> The large W region spans 7 connected tiles with 3 total crowns, contributing 7 × 3 = 21. The L region at the bottom spans 4 tiles with 2 crowns (score 8). The F tile has 2 crowns (score 2), the R pair has 3 crowns (score 6), and the C pair has 2 crowns (score 4). All remaining areas have zero crowns. 
>
> Total: 21 + 8 + 2 + 6 + 4 = 41.

**Example 2:**
> **Input:** board = [["W1","F0","F2"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["W0","W2","F1"]]
> **Output:** 18

**Example 3:**
> **Input:** board = [["G1","G2","W0","S1"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["G0","W0","W1","S0"],
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["S2","S1","W0","G0"]]
> **Output:** 21

## Signature

```java
public int calculateScore(String[][] board)
```

## Test cases

**Case 1**

```
Input:    board = [["L0", "W1", "W1", "W0", "F2"], ["W0", "W0", "T0", "T0", "T0"], ["W0", "W1", "T0", "R2", "R1"], ["L0", "K0", "L1", "L0", "L0"], ["R0", "C2", "C0", "L1", "T0"]]
Expected: 41
```

**Case 2**

```
Input:    board = [["W1", "F0", "F2"], ["W0", "W2", "F1"]]
Expected: 18
```

**Case 3**

```
Input:    board = [["G1", "G2", "W0", "S1"], ["G0", "W0", "W1", "S0"], ["S2", "S1", "W0", "G0"]]
Expected: 21
```

**Case 4**

```
Input:    board = [["G1", "G2", "W0", "G1", "G2"], ["G0", "G1", "W0", "G0", "G1"], ["W0", "W0", "W1", "W0", "W0"], ["G2", "G1", "W0", "G2", "G1"], ["G1", "G0", "W0", "G1", "G0"]]
Expected: 73
```

**Case 5**

```
Input:    board = [["G1", "G2", "G0", "G1", "G2"], ["W0", "W1", "W2", "W0", "W1"], ["S2", "S1", "S0", "S2", "S1"], ["G2", "G1", "G0", "G2", "G1"], ["W1", "W0", "W2", "W1", "W0"]]
Expected: 130
```

**Case 6**

```
Input:    board = [["G1", "G2", "W0", "W1", "S1"], ["G2", "G3", "W0", "W1", "S1"], ["S2", "S3", "S1", "G1", "S1"], ["G1", "G2", "W0", "W1", "S1"], ["G1", "G2", "W0", "W1", "S1"]]
Expected: 116
```

**Case 7**

```
Input:    board = [["G5"]]
Expected: 5
```

**Case 8**

```
Input:    board = [["F0", "F0", "F0"], ["F0", "F0", "F0"]]
Expected: 0
```
