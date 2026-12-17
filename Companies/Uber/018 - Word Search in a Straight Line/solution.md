# Word Search in a Straight Line

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | ARRAY, STRING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/68e86c2780f69c7a01706885/practice?questionId=68e86c2f80f69c7a01706886 |

## Problem

*(This question is a variation of the LeetCode question [79. Word Search](https://leetcode.com/problems/word-search/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an `m x n` grid of characters `board` and a string `word`, return `true` if `word` exists in the grid.

The word can be constructed from letters in sequentially adjacent cells, where "adjacent" cells are those horizontally, vertically, or diagonally neighboring.

The word must be formed by characters that all lie in a **straight line**. Once a starting cell and a direction are chosen, the path cannot change direction.

**Constraints:**

- 1 ≤ `m`, `n` ≤ 100
- 1 ≤ `word.length` ≤ 100
- `board` and `word` consist of lowercase English letters.

**Example 1:**
> **Input:** board = [["a","b","c","d"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["e","f","g","h"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["i","j","k","l"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["m","n","o","p"]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;word = "bfjn"
> **Output:** true
> **Explanation:** The word "bfjn" can be found starting at (0, 1) and moving in the down-right diagonal direction.

**Example 2:**
> **Input:** board = [["a","b","c","d"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["e","f","g","h"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["i","j","k","l"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["m","n","o","p"]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;word = "dgjm"
> **Output:** true

**Example 3:**
> **Input:** board = [["a","b","c","d"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["e","f","g","h"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["i","j","k","l"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["m","n","o","p"]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;word = "abf"
> **Output:** false

## 推荐算法

**枚举首字母位置和八个固定方向**

单词不能拐弯，选定起点和方向后，第 k 个偏移位置的坐标就唯一确定。横、竖、两条对角线各有正反两个方向，逐一核对即可，不需要回溯或访问标记。

矩阵 m 行 n 列，单词长度 L。最坏时间 O(8mnL) 即 O(mnL)，额外空间 O(1)。

## 伪代码

```text
若矩阵为空，返回假
逐格寻找与单词首字母相同的起点 (r,c)
    对横、竖和对角线的八个方向分别取固定步长 (dr,dc)
        从偏移 1 开始，检查 (r + k × dr, c + k × dc) 是否匹配第 k 个零起点字符
        若越界或字符不符，只放弃当前方向
        若所有字符都匹配，立即返回真，单字只需首格命中
遍历结束仍未命中则返回假
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean wordSearch(String[][] board, String word) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return false;
        }

        int numRows = board.length;
        int numCols = board[0].length;
        int wordLen = word.length();

        // Directions: Right, Left, Down, Up, Down-Right, Down-Left, Up-Right, Up-Left
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c < numCols; c++) {
                if (board[r][c].equals(String.valueOf(word.charAt(0)))) {
                    for (int[] direction : directions) {
                        int dr = direction[0];
                        int dc = direction[1];

                        // Check if the word can be formed in this direction
                        boolean found = true;
                        for (int k = 1; k < wordLen; k++) {
                            int nextR = r + k * dr;
                            int nextC = c + k * dc;

                            if (!(nextR >= 0 && nextR < numRows && nextC >= 0 && nextC < numCols && board[nextR][nextC].equals(String.valueOf(word.charAt(k))))) {
                                found = false;
                                break;
                            }
                        }

                        if (found) {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}
```

## Signature

```java
public boolean wordSearch(String[][] board, String word)
```

## Test cases

**Case 1**

```
Input:    board = [["a", "b", "c", "d"], ["e", "f", "g", "h"], ["i", "j", "k", "l"], ["m", "n", "o", "p"]]
Input:    word = "bfjn"
Expected: true
```

**Case 2**

```
Input:    board = [["a", "b", "c", "d"], ["e", "f", "g", "h"], ["i", "j", "k", "l"], ["m", "n", "o", "p"]]
Input:    word = "dgjm"
Expected: true
```

**Case 3**

```
Input:    board = [["a", "b", "c", "d"], ["e", "f", "g", "h"], ["i", "j", "k", "l"], ["m", "n", "o", "p"]]
Input:    word = "abf"
Expected: false
```

**Case 4**

```
Input:    board = [["a", "b", "c", "d"], ["e", "f", "g", "h"], ["i", "j", "k", "l"], ["m", "n", "o", "p"]]
Input:    word = "dhlp"
Expected: true
```

**Case 5**

```
Input:    board = [["c", "a", "t", "s"], ["a", "p", "p", "l"], ["t", "e", "s", "t"]]
Input:    word = "apple"
Expected: false
```

**Case 6**

```
Input:    board = [["x", "y"], ["z", "a"]]
Input:    word = "a"
Expected: true
```

**Case 7**

```
Input:    board = [["h", "e", "l", "l", "o"]]
Input:    word = "olleh"
Expected: true
```

**Case 8**

```
Input:    board = [["a", "b"], ["c", "d"]]
Input:    word = "abc"
Expected: false
```
