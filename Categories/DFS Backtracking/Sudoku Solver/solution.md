# Sudoku Solver

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |

## Problem

Solve a 9x9 Sudoku board in place. Empty cells are marked with the character `'.'` and must be filled so that every row, every column, and each of the nine 3x3 sub-boxes contains the digits `1-9` exactly once.

**Assumptions**

- The input board is 9x9 and is guaranteed to have exactly one solution.

**Examples**

```text
A partially filled board is mutated in place until every '.' holds a valid digit.
```

## Solution

```java
class Solution {
  public void solveSudoku(char[][] board) {
      if(board == null || board.length == 0) return;
      
      solve(board);
  }
  
  public boolean solve(char[][] board) {
      for(int i = 0; i < board.length; i++) {
          for(int j = 0; j < board[0].length; j++) {
              if(board[i][j] == '.') {
                  // 对于每一个位置尝试 1 到 9 如果没有一个可以放的话  return false
                  for(char c = '1'; c <= '9'; c++) {
                      if(isValid(board, i, j, c)) {
                          board[i][j] = c;
                          
                          if(solve(board)) {
                              return true;
                          } else {
                              board[i][j] = '.';
                          }
                      }
                  }
                  
                  return false;
              }
          }
      }
      
      return true;
  }
  
  public boolean isValid (char[][] board, int row, int col, char c) {
      for(int i = 0; i < 9; i++) {
          if(board[i][col] != '.' && board[i][col] == c) return false;
          if(board[row][i] != '.' && board[row][i] == c) return false;
          
          if(board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] != '.' &&
            board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c) return false;
      }
      
      return true;
  }
}
```
