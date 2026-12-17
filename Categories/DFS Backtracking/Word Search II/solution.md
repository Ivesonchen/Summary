# Word Search II

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |

## Problem

Given an `m x n` board of characters and a list of `words`, return all words from the list that can be constructed on the board. A word is formed from sequentially adjacent cells (horizontally or vertically neighbouring); the same cell may not be used more than once within a single word.

**Assumptions**

- Words consist of lowercase English letters.
- Every word in the answer is unique.

**Examples**

```text
board = [["o","a","a","n"],
         ["e","t","a","e"],
         ["i","h","k","r"],
         ["i","f","l","v"]]
words = ["oath","pea","eat","rain"] -> ["oath","eat"]
```

## 推荐算法

**用前缀树合并词典，在棋盘上沿可行前缀回溯**

多个单词可能有相同开头。走一格就沿前缀树下降一层，找不到对应的子节点就可以停止。格子只在当前路径中禁用，返回时要恢复。找到单词后则永久清空它的终点标记，避免多条路径重复报告同一词，同时保留子节点以便继续找更长的词。

设词典字符总数为 S，最长词长为 L，找到 U 个不同单词。时间上界 O(S+mn·3^L)，前缀树和调用栈占 O(S+L) 额外空间，输出存放 O(U) 个原词引用。

## 伪代码

```text
把词典中的每个词插入前缀树，在末节点保存这个词
依次从每个格子和树根出发搜索
搜索(格子, 当前节点)：
    若越界、格子已被占用，或没有对应字母的子节点，返回
    沿格子上的字母走到子节点
    若该节点存有完整单词，把它加入答案并清空该单词标记
    暂存原字母，把格子改为占用标记
    带着子节点，分别搜索上下左右四个邻格
    把原字母写回格子
返回找到的不同单词
```

## Solution

```java
import java.util.*;

class Solution {
    private static class Node {
        Node[] children = new Node[26];
        String word;
    }

    public List<String> findWords(char[][] board, String[] words) {
        Node root = new Node();
        for (String word : words) {
            Node p = root;
            for (int i = 0; i < word.length(); i++) {
                int index = word.charAt(i) - 'a';
                if (p.children[index] == null) p.children[index] = new Node();
                p = p.children[index];
            }
            p.word = word;
        }
        List<String> result = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                search(board, r, c, root, result);
            }
        }
        return result;
    }

    private void search(char[][] board, int r, int c, Node parent, List<String> result) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[r].length) return;
        char ch = board[r][c];
        if (ch < 'a' || ch > 'z') return;
        Node next = parent.children[ch - 'a'];
        if (next == null) return;
        if (next.word != null) {
            result.add(next.word);
            next.word = null;
        }
        board[r][c] = '#';
        search(board, r - 1, c, next, result);
        search(board, r + 1, c, next, result);
        search(board, r, c - 1, next, result);
        search(board, r, c + 1, next, result);
        board[r][c] = ch;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
  public List<String> findWords(char[][] board, String[] words) {
      List<String> res = new ArrayList<>();
      TrieNode root = buildTrie(words);
      for(int i = 0; i < board.length; i++) {
          for(int j = 0; j < board[0].length; j++) {
              dfs(board, i, j, root, res);
          }
      }
      return res;
  }
  
  public void dfs(char[][] board, int i, int j, TrieNode p, List<String> res) {
      char c = board[i][j];
      if(c == '#' || p.next[c - 'a'] == null) return;
      p = p.next[c - 'a'];
      if(p.word != null) {
          res.add(p.word);
          p.word = null;
      }
      
      board[i][j] = '#';
      if(i > 0) dfs(board, i - 1, j, p, res);
      if(j > 0) dfs(board, i, j - 1, p, res);
      if(i < board.length - 1) dfs(board, i + 1, j, p, res);
      if(j < board[0].length - 1) dfs(board, i, j + 1, p, res);
      
      board[i][j] = c;
  }

  public void dfs(char[][] board, int i, int j, TrieNode p, List<String> res) {
    if(i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] == '#' || p.next[board[i][j] - 'a'] == null) return;
    char c = board[i][j];

    p = p.next[c - 'a'];
    if(p.word != null) {
        res.add(p.word);
        p.word = null;
    }
    
    board[i][j] = '#';
    dfs(board, i - 1, j, p, res);
    dfs(board, i, j - 1, p, res);
    dfs(board, i + 1, j, p, res);
    dfs(board, i, j + 1, p, res);
    
    board[i][j] = c;
}
  
  public TrieNode buildTrie (String[] words) {
      TrieNode root = new TrieNode();
      for(String w : words) {
          TrieNode p = root;
          for(char c : w.toCharArray()) {
              int i = c - 'a';
              if(p.next[i] == null) p.next[i] = new TrieNode();
              p = p.next[i];
          }
          p.word = w;
      }
      return root;
  }
}

class TrieNode {
  TrieNode[] next = new TrieNode[26];
  String word;
}
```
