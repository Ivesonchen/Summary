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

## Solution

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
