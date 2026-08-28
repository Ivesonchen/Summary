# Reversi Move Simulation

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/69c0a16521f6ab42269647a7/practice?questionId=69c3477921f6ab42269655fa |

## Problem

*(This question is a variation of the LeetCode question [1958. Check if Move is Legal
](https://leetcode.com/problems/check-if-move-is-legal/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are simulating a single move in the board game [Reversi](https://en.wikipedia.org/wiki/Reversi) on an `n x n` board.

Each cell in `board` contains `'B'`, `'W'`, or `'.'`, where `'B'` represents a black piece, `'W'` represents a white piece, and `'.'` represents an **empty** cell. You are also given `row`, `col`, and `player`, and you need to return the board after trying to place `player` at position `(row, col)`.

After the new piece is placed, opponent pieces may be flipped. A flip happens when there is a sequence of **one or more** consecutive opponent pieces in a single straight line starting from the new piece, and another piece of the current player immediately follows that sequence. This can happen in any of the **8 directions**: horizontal, vertical, or diagonal. Every opponent piece in each valid bounded sequence must be flipped to the current player's color.

Your task is to return the new `board` after the potential movement. If the move is **out of bounds**, the target cell is not empty, or the move flips no pieces, return `board` unchanged.

**Constraints:**
- 1 ≤ `n` ≤ 100
- `board.length` = `board[i].length` = `n`
- `board[i][j]` is `'B'`, `'W'`, or `'.'`
- `player` is either `'B'` or `'W'`

**Example 1:**
> **Input:** board = ["....", ".WB.", ".BW.", "...."], row = 1, col = 0, player = "B"
> **Output:** ["....", "BBB.", ".BW.", "...."]
> **Explanation:** 
> <img src="https://assets.hack2hire.com/post/69c0a16521f6ab42269647a7/80d05a4f-70c6-48e2-bc9d-dfb4e642b2df_20260423.png" alt="" height="300" width="580" />
> Placing a black piece at (1, 0) creates a horizontal line where the white piece at (1, 1) is directly between two black pieces, so it is flipped. No other direction forms a valid bounded sequence.

**Example 2:**
> **Input:** board = ["...", ".W.", ".B."], row = 0, col = 1, player = "B"
> **Output:** [".B.", ".B.", ".B."]

**Example 3:**
> **Input:** board = ["...", ".W.", "..B"], row = 0, col = 0, player = "B"
> **Output:** ["B..", ".B.", "..B"]

## Signature

```java
public String[] simulateMove(String[] board, int row, int col, String player)
```

## Test cases

**Case 1**

```
Input:    board = ["....", ".WB.", ".BW.", "...."]
Input:    row = 1
Input:    col = 0
Input:    player = "B"
Expected: ["....", "BBB.", ".BW.", "...."]
```

**Case 2**

```
Input:    board = ["...", ".W.", ".B."]
Input:    row = 0
Input:    col = 1
Input:    player = "B"
Expected: [".B.", ".B.", ".B."]
```

**Case 3**

```
Input:    board = ["...", ".W.", "..B"]
Input:    row = 0
Input:    col = 0
Input:    player = "B"
Expected: ["B..", ".B.", "..B"]
```

**Case 4**

```
Input:    board = ["B.B.B", ".WWW.", "BW.WB", ".WWW.", "B.B.B"]
Input:    row = 2
Input:    col = 2
Input:    player = "B"
Expected: ["B.B.B", ".BBB.", "BBBBB", ".BBB.", "B.B.B"]
```

**Case 5**

```
Input:    board = ["BW", ".."]
Input:    row = 0
Input:    col = 0
Input:    player = "W"
Expected: ["BW", ".."]
```

**Case 6**

```
Input:    board = ["...", ".W.", "..."]
Input:    row = 0
Input:    col = 1
Input:    player = "B"
Expected: ["...", ".W.", "..."]
```

**Case 7**

```
Input:    board = [".WWB", "W.W.", "W..B", "B..B"]
Input:    row = 0
Input:    col = 0
Input:    player = "B"
Expected: ["BBBB", "B.W.", "B..B", "B..B"]
```

**Case 8**

```
Input:    board = ["."]
Input:    row = 0
Input:    col = 0
Input:    player = "B"
Expected: ["."]
```
