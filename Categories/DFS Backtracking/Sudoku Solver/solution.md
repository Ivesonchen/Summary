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

## 推荐算法

**优先填候选数字最少的格子，失败才撤销**

用九个二进制位表示 1 到 9，分别记录每行、每列和每个小宫已经用过的数字。一个空格能选的数字就是三组标记都没用到的数字。先选候选最少的格子，若没有候选就能立即回退。题目只要一份原地解，递归成功时要保留填好的数字。

设有 E 个空格。每层至多检查 81 格并尝试 9 个数，时间上界 O(81·9^E)，递归栈和三组标记共占 O(E+27) 额外空间。

## 伪代码

```text
扫描原盘，把已有数字登记到对应行、列和 3×3 宫的占用表
求解()：
    查看每个空格，求出所属行、列、宫都未占用的数字
        若某格无候选，返回假；否则记住候选最少的格子及其候选
    若没有空格，返回真
    逐个尝试选中格的候选数字：
        写入数字并在行、列、宫中标记
        若递归求解成功，立即返回真
        否则擦回点号，并撤销三处标记
    所有候选都失败，返回假
调用求解，答案留在原盘上
```

## Solution

```java
class Solution {
    private static final int ALL = (1 << 9) - 1;

    public void solveSudoku(char[][] board) {
        int[] rows = new int[9], cols = new int[9], boxes = new int[9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') continue;
                int bit = 1 << (board[r][c] - '1');
                rows[r] |= bit;
                cols[c] |= bit;
                boxes[box(r, c)] |= bit;
            }
        }
        solve(board, rows, cols, boxes);
    }

    private int box(int r, int c) {
        return (r / 3) * 3 + c / 3;
    }

    private boolean solve(char[][] board, int[] rows, int[] cols, int[] boxes) {
        int r = -1, c = -1, choices = 0, fewest = 10;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') continue;
                int available = ALL & ~(rows[i] | cols[j] | boxes[box(i, j)]);
                int count = Integer.bitCount(available);
                if (count == 0) return false;
                if (count < fewest) {
                    fewest = count;
                    choices = available;
                    r = i;
                    c = j;
                }
            }
        }
        if (r == -1) return true;
        int b = box(r, c);
        for (int d = 0; d < 9; d++) {
            int bit = 1 << d;
            if ((choices & bit) == 0) continue;
            board[r][c] = (char) ('1' + d);
            rows[r] |= bit;
            cols[c] |= bit;
            boxes[b] |= bit;
            if (solve(board, rows, cols, boxes)) return true;
            board[r][c] = '.';
            rows[r] &= ~bit;
            cols[c] &= ~bit;
            boxes[b] &= ~bit;
        }
        return false;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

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
