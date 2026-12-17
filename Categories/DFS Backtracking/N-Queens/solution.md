# N-Queens

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 3 - Hard |

## Problem

N-Queen 问题, 给数字n, 和 nxn board, 找到所有N-queens的答案.

#### Backtracking
- 用dfs找所有情况, 每一个iteration, 从找一行里挑合适的点, dfs
- 选中的点加进candidate list 里面, 记得要backtracking.
- 每一个candidate都需要validation, 检查 row, col, 2 diagnal 有没有queen

#### validate n queue at certain (x, y)
- 1. array 里面不能有 target row#
- 2. diagnal. 记得公式：
- row1 - row2 == col1 - col2.     Diagnal elelment.fail
- row1 - row2 == - (col1 - col2). Diagnal element. fail
- Draw a 3x3 board to test the 2 scanarios:
- (0,0) and (3,3) are diagnal
- (0,2) and (2,0) are diagnal

## 推荐算法

**逐行放皇后，用三张标记表检查列和两种对角线**

每行只放一枚皇后，就不用再查行冲突。同一条对角线上的格子具有相同的行列和或行列差，给差加 n−1 就能用作非负下标。本层选好列后同时占用列和两条对角线，下一层返回时同时释放，才不会误伤其他布局。

设 U 为解数。每个合法前缀最多检查 n 列，时间上界 O(n·n!+Un²)，列号、标记和调用栈占 O(n) 额外空间，输出占 O(Un²) 空间。

## 伪代码

```text
若 n ≤ 0，返回空列表；否则清空三张占用表，从第 0 行开始
放置(r)：
    若 r 等于 n，按每行记录的列号画出 Q 和点，保存棋盘并返回
    依次尝试列 c：
        a ← r−c+n−1，b ← r+c
        若列 c、差对角线 a 或和对角线 b 已被占用，跳过
        记录本行列号，标记这三处，递归放置(r+1)
        取消这三处标记，本行列号可由下一次选择覆盖
返回全部棋盘
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        if (n <= 0) return result;
        place(0, new int[n], new boolean[n], new boolean[2 * n - 1],
              new boolean[2 * n - 1], result);
        return result;
    }

    private void place(int r, int[] columnAt, boolean[] column, boolean[] diff,
                       boolean[] sum, List<List<String>> result) {
        int n = columnAt.length;
        if (r == n) {
            List<String> board = new ArrayList<>();
            for (int c : columnAt) {
                char[] row = new char[n];
                Arrays.fill(row, '.');
                row[c] = 'Q';
                board.add(new String(row));
            }
            result.add(board);
            return;
        }
        for (int c = 0; c < n; c++) {
            int a = r - c + n - 1, b = r + c;
            if (column[c] || diff[a] || sum[b]) continue;
            columnAt[r] = c;
            column[c] = diff[a] = sum[b] = true;
            place(r + 1, columnAt, column, diff, sum, result);
            column[c] = diff[a] = sum[b] = false;
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

The n-queens puzzle is the problem of placing n queens on an n×n chessboard such that no two queens attack each other. Given an integer n, return all distinct solutions to the n-queens puzzle. Each solution contains a distinct board configuration of the n-queens' placement, where 'Q' and '.' both indicate a queen and an empty space respectively. For example, There exist two distinct solutions to the 4-queens puzzle:

```text
[
 [".Q..",  // Solution 1
  "...Q",
  "Q...",
  "..Q."],
 ["..Q.",  // Solution 2
  "Q...",
  "...Q",
  ".Q.."]
]
```

Hide Tags Backtracking

### 原始代码（仅供对照）

```java
class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> rst = new ArrayList<>();
        if (n <= 0) return rst;

        dfs(rst, new ArrayList<>(), n);

        return rst;
    }
    // build sequence row
    private void dfs(List<List<String>> rst, List<Integer> list, int n){
        if (list.size() == n) {
            rst.add(createBoard(list));
            return;
        }
        //For next row, which col to put queen? Now do recursive:
        for (int i = 0; i < n; i++) {
            if (validate(list, i)) {
                list.add(i);
                dfs(rst, list, n);
                list.remove(list.size() - 1);
            }
        }
    }
    
    /*
      Validate the board with given input.
      Draw a 3x3 board to test the 2 scanarios:
      - (0,0) and (3,3) are diagnal
      - (0,2) and (2,0) are diagnal
    */
    private boolean validate(List<Integer> list, int newColNum) {
        int newRowNum = list.size(); // the new row that colNum is going to be put on
        for (int rowNum = 0; rowNum < list.size(); rowNum++) {
            //check row, check diagnal
            int colNum = list.get(rowNum);
            if (colNum == newColNum || Math.abs(rowNum - newRowNum) == Math.abs(colNum - newColNum)) {
                return false;
            }
        }
        return true;
    }
    /*
    private boolean validate(List<Integer> list, int newColNum) {
        int newRowNum = list.size(); // the new row that colNum is going to be put on
        for (int rowNum = 0; rowNum < list.size(); rowNum++) {
            //check row
            int colNum = list.get(rowNum);
            if (colNum == newColNum) {
                return false;
            }
            //check diagnal
            //q1 row - newQ row == q1 col - newQ col
            if (rowNum - newRowNum == colNum - newColNum) {
                return false;
            }
            //q1 row - newQ row == -(q1 col - newQ col)
            if (rowNum - newRowNum == - (colNum - newColNum)) {
                return false;
            }
        }
        return true;
    }*/

    private List<String> createBoard(List<Integer> list){
        List<String> board = new ArrayList<>();
        for (int row = 0; row < list.size(); row++) {
            StringBuffer sb = new StringBuffer();
            for (int col : list) {
                if (row == col) {
                    sb.append("Q");
                } else {
                    sb.append(".");
                }
            }
            board.add(sb.toString());
        }
        return board;
    }
}
```
