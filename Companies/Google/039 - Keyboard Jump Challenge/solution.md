# Keyboard Jump Challenge

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/677c3ffa5cbaff553b53b069/practice?questionId=677c44295cbaff553b53b06a |

## Problem

Given a 2D keyboard represented by a *m* × *n* character matrix, a maximum jump distance, and a target word, determine if you can type the word by moving between characters without exceeding this distance. The distance here is calculated as the Manhattan distance: `$$|x1 - x2| + |y1 - y2|$$`.

**Constraints:**
- Jump distance ≥ 0
- The word can have up to 1000 characters.

**Example 1:**
> **Input:**
> jumpDistance = 2
> keyboard = [["Q","X",**"P"**,**"L"**,**"E"**],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ["W","A",**"C"**,**"I"**,**"N"**]]
> word = "PENCIL"
> **Output:** true
> **Explanation:**
> - Start from 'P' at position (0, 2).
> - Jump to 'E' at (0, 4), distance = |0-0| + |4-2| = 2.
> - Jump to 'N' at (1, 4), distance = |1-0| + |4-4| = 1.
> - Jump to 'C' at (1, 2), distance = |1-1| + |2-4| = 2.
> - Jump to 'I' at (1, 3), distance = |1-1| + |3-2| = 1.
> - Finally, jump to 'L' at (0, 3), distance = |0-1| + |3-3| = 1.
> - All jumps stay within the maximum distance of 2.

**Example 2:**
> **Input:**
> jumpDistance = 4
> keyboard = [[**"T"**,**"E"**,**"C"**,**"H"**],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[**"W"**,**"A"**,**"V"**,**"E"**],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;["X","Y","Z","M"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["N","O","P","Q"]]
> word = "TECHWAVE"
> **Output:** true

**Example 3:**
> **Input:**
> jumpDistance = 2
keyboard = [[**"C"**,"A","T","X","O","J","W","Z"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[**"O"**,"M","B","V","R","T","U","P"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[**"M"**,"U","R","P","Q","G","D","R"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[**"P"**,"I","S","R","A","C","T","G"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[**"U"**,"O","L","E","M","S","P","V"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[**"T"**,"U","Q",**"H"**,"I","C","R","A"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[**"E"**,"X","Z","B","T","D","Y","N"],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["F",**"G"**,**"R"**,"G",**"A"**,"M",**"P"**,"O"]]
> word = "COMPUTERGRAPH"
> **Output:** false

## 推荐算法

**逐字保留可达按键，用多源广度优先搜索限制跳距**

同一个字母可能有多个按键，随便选一个会错过后面的路径。打完相同前缀且停在相同位置的方案，后续选择完全一样。把这些位置同时作为起点，四向走过的最少格数就是到最近起点的曼哈顿距离。

键盘有 m 行 n 列，单词长 L。每轮每格至多入队一次，非空单词最坏时间 O(Lmn)，额外空间 O(mn)。

## 伪代码

```text
空单词返回真，非空单词遇到空键盘返回假
找出键盘上所有等于首字母的位置，作为当前可达集合
依次处理余下的每个字母，若当前集合为空就返回假
    将所有当前按键标记并入队，从距离 0 开始逐层搜索
    取出一格时，若字符正好匹配，就把它加入下一轮可达集合
    若尚未达到跳距上限，就将未访问的四邻格标记并入队
    本轮结束后，用新集合替换旧集合，下一轮重新标记
返回最后的可达集合是否非空
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean canTypeWord(char[][] keyboard, int jumpDistance, String word) {
        if (word.isEmpty()) return true;
        if (keyboard.length == 0 || keyboard[0].length == 0) return false;
        int rows = keyboard.length, cols = keyboard[0].length;
        int[] dir = {-1, 0, 1, 0, -1};
        Queue<Integer> keys = new ArrayDeque<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (keyboard[r][c] == word.charAt(0)) keys.add(r * cols + c);
            }
        }
        for (int i = 1; i < word.length() && !keys.isEmpty(); i++) {
            boolean[][] seen = new boolean[rows][cols];
            for (int key : keys) seen[key / cols][key % cols] = true;
            Queue<Integer> next = new ArrayDeque<>();
            for (int distance = 0; !keys.isEmpty(); distance++) {
                int size = keys.size();
                for (int k = 0; k < size; k++) {
                    int cell = keys.remove();
                    int row = cell / cols, col = cell % cols;
                    if (keyboard[row][col] == word.charAt(i)) next.add(cell);
                    if (distance == jumpDistance) continue;
                    for (int d = 0; d < 4; d++) {
                        int r = row + dir[d], c = col + dir[d + 1];
                        if (r < 0 || r >= rows || c < 0 || c >= cols || seen[r][c]) continue;
                        seen[r][c] = true;
                        keys.add(r * cols + c);
                    }
                }
            }
            keys = next;
        }
        return !keys.isEmpty();
    }
}
```

## Signature

```java
public boolean canTypeWord(char[][] keyboard, int jumpDistance, String word)
```

## Test cases

**Case 1**

```
Input:    keyboard = [["Q", "X", "P", "L", "E"], ["W", "A", "C", "I", "N"]]
Input:    jumpDistance = 2
Input:    word = "PENCIL"
Expected: true
```

**Case 2**

```
Input:    keyboard = [["T", "E", "C", "H"], ["W", "A", "V", "E"], ["X", "Y", "Z", "M"], ["N", "O", "P", "Q"]]
Input:    jumpDistance = 4
Input:    word = "TECHWAVE"
Expected: true
```

**Case 3**

```
Input:    keyboard = [["C", "A", "T", "X", "O", "J", "W", "Z"], ["O", "M", "B", "V", "R", "T", "U", "P"], ["M", "U", "R", "P", "Q", "G", "D", "R"], ["P", "I", "S", "R", "A", "C", "T", "G"], ["U", "O", "L", "E", "M", "S", "P", "V"], ["T", "U", "Q", "H", "I", "C", "R", "A"], ["E", "X", "Z", "B", "T", "D", "Y", "N"], ["F", "G", "R", "G", "A", "M", "P", "O"]]
Input:    jumpDistance = 2
Input:    word = "COMPUTERGRAPH"
Expected: false
```

**Case 4**

```
Input:    keyboard = [["O", "P", "A", "S", "D", "F", "G", "H"], ["J", "K", "L", "Z", "X", "C", "V", "B"], ["N", "M", "Q", "W", "E", "R", "T", "Y"], ["U", "I", "O", "P", "A", "S", "D", "F"], ["G", "H", "J", "K", "L", "Z", "X", "C"], ["V", "B", "N", "M", "Q", "W", "E", "R"], ["T", "Y", "U", "I", "O", "P", "A", "S"]]
Input:    jumpDistance = 4
Input:    word = "QUESTIONMARK"
Expected: false
```

**Case 5**

```
Input:    keyboard = [["A", "B", "C", "D", "E", "F", "G", "H", "I"], ["J", "K", "L", "M", "N", "O", "P", "Q", "R"], ["S", "T", "U", "V", "W", "X", "Y", "Z", "A"], ["B", "C", "D", "E", "F", "G", "H", "I", "J"], ["K", "L", "M", "N", "O", "P", "Q", "R", "S"], ["T", "U", "V", "W", "X", "Y", "Z", "A", "B"], ["C", "D", "E", "F", "G", "H", "I", "J", "K"], ["L", "M", "N", "O", "P", "Q", "R", "S", "T"]]
Input:    jumpDistance = 2
Input:    word = "ALPHABETICAL"
Expected: false
```
