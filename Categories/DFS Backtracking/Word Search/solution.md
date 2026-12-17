# Word Search

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 3 - Hard |

## Problem

Given a 2D board and a word, find if the word exists in the grid. The word can be constructed from letters of sequentially adjacent cell, where "adjacent" cells are those horizontally or vertically neighboring. The same letter cell may not be used more than once.

```text
Input: board = [[“ABCE”],
                [“SFCS”],
                [“ADEE”]]

Output: Word = “ABCCED”   return true
        Word = “SEE”      return true
        Word = “ABCB”     return false
```

## 推荐算法

**从每个起点试走单词，只标记当前路径上的格子**

一层要匹配一个字母，再决定从哪一个四邻格继续。已经在这条路径上的格子不能重用，但别的起点或岔路仍能使用它。无论找到单词还是走进死路，返回前都要解除本层的占用。单独用布尔表，不必假设某个特殊字符不会出现在棋盘上。

设棋盘有 m 行 n 列，词长为 L。起步至多选四个方向，之后不能立即走回上一格，最坏时间 O(mn·3^L)，标记表和调用栈共占 O(mn+L) 额外空间。

## 伪代码

```text
空棋盘返回假；有格子时，空词返回真
若词长超过格数，返回假；否则建立空的路径标记表
匹配(格子, i)：
    若越界、已占用或字母不等于第 i 个字符，返回假
    若刚匹配最后一个字符，返回真
    占用当前格，按四个方向尝试匹配下一字符，任一成功就停止试探
    解除当前格的占用，返回是否成功
遍历每个起点，若匹配(起点, 0) 成功就返回真
所有起点都失败，返回假
```

## Solution

```java
class Solution {
    public boolean isWord(char[][] board, String word) {
        if (board.length == 0 || board[0].length == 0) return false;
        if (word.isEmpty()) return true;
        if (word.length() > (long) board.length * board[0].length) return false;
        boolean[][] used = new boolean[board.length][board[0].length];
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (match(board, word, used, r, c, 0)) return true;
            }
        }
        return false;
    }

    private boolean match(char[][] board, String word, boolean[][] used, int r, int c, int i) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length) return false;
        if (used[r][c] || board[r][c] != word.charAt(i)) return false;
        if (i == word.length() - 1) return true;
        used[r][c] = true;
        boolean found = match(board, word, used, r - 1, c, i + 1)
                     || match(board, word, used, r + 1, c, i + 1)
                     || match(board, word, used, r, c - 1, i + 1)
                     || match(board, word, used, r, c + 1, i + 1);
        used[r][c] = false;
        return found;
    }
}
```

## 原有笔记与解法

### 原始笔记

有个技巧用'#' 标记走过的 路径  之后再清除 # 来实现backtracking

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isWord(char[][] board, String word) {
      // Write your solution here
      if(board.length == 0) return false;
      int m = board.length;
      int n = board[0].length;
  
      for(int i = 0; i < m; i++){
        for(int j = 0; j < n; j++){
          if(dfs(board, word, i, j, 0)) {
            return true;
          }
        }
      }
  
      return false;
    }
  
    public boolean dfs(char[][] board, String word, int x, int y, int index){
      if(index == word.length()){
        return true;
      }
      if(x < 0 || y < 0 || x >= board.length || y >= board[x].length || board[x][y] == '#') return false;
  
      boolean res = false;
  
      if(board[x][y] == word.charAt(index)){
        int[] dx = {1,0,-1,0};
        int[] dy = {0,1,0,-1};
  
        board[x][y] = '#';
        for(int i = 0; i < 4; i++){
          res = dfs(board, word, x + dx[i], y + dy[i], index + 1); // 但凡有一个方向能走下去 就返回true
          if(res) break;
        }
        board[x][y] = word.charAt(index);
      }
  
      return res;
    }
}
```
