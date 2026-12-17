# Find Word Path

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6795a7db010c9ed2f849b1fc/practice?questionId=6795a8a1010c9ed2f849b1fd |

## Problem

You are given a grid of lowercase English letters arranged in 6 rows and 5 columns as follows:
```
  0 1 2 3 4
0 a b c d e
1 f g h i j
2 k l m n o
3 p q r s t
4 u v w x y
5 z
```

Each letter corresponds to a unique position in the grid, with 'a' at the top-left corner (0,0). And the grid does not fully populate the last row, only the letter 'z' is present there.

Given a target word, determine the sequence of moves required to navigate from one letter to the next in the grid to spell out the word. The possible moves are:
- **U**: Move Up
- **D**: Move Down
- **L**: Move Left
- **R**: Move Right
- **!**: Select the current letter

Note the path should **start from the position (0, 0)** and follow the sequence of letters in the word.

**Constraints:**
- The grid layout is fixed as described above.
- The word consists of lowercase English letters only.
- It is guaranteed that all letters in the word exist in the grid.

**Example 1:**
> **Input:** word = "toy"
> **Output:** "DDDRRRR!U!DD!"
> **Explanation:**
> -   Start at "a" (0,0)
> -   Move Down three times to reach 'p' (3,0): "DDD"
> -   Move Right four times to reach 't' (3,4): "RRRR"
> -   Select 't': "!"
> -   Move Up once to reach 'o' (4,0): "U!"
> -   Move Down twice to reach 'y': "DD!"

**Example 2:**
> **Input:** word = "a"
**Output:** "!"

**Example 3:**
> **Input:** word = "hello"
**Output:** "DRR!URR!DDLLL!!RRR!"

## 推荐算法

**用字母序号换算行列，进入 z 所在行前先移到首列**

最后一行只有首列可走。普通目标先纵移再横移，离开 z 时就会先回到完整的一行。前往 z 则必须先向左走到首列。两种次序都只走必需的行差和列差。

设单词长 n，输出长 P。时间 O(n+P)，含路径缓冲的空间 O(P+1)，固定字母板上 P 为 O(n)。

## 伪代码

```text
从 a 的位置即第 0 行第 0 列出发，路径置空
按顺序读取目标字母，把相对 a 的序号除以 5，商为行，余数为列
    若目标在第 5 行，先写入足够多的 L，将当前列移到 0
    按行差写入相应次数的 D 或 U，再按列差写入 R 或 L
    追加一个 ! 选中字母并更新当前位置，连续相同字母也要逐次选中
返回完整路径
```

## Solution

```java
class Solution {
    public String findPath(String word) {
        int row = 0, col = 0;
        StringBuilder path = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            int r = index / 5, c = index % 5;
            if (r == 5) {
                path.append("L".repeat(col));
                col = 0;
            }
            path.append((r > row ? "D" : "U").repeat(Math.abs(r - row)));
            path.append((c > col ? "R" : "L").repeat(Math.abs(c - col)));
            path.append('!');
            row = r;
            col = c;
        }
        return path.toString();
    }
}
```

## Signature

```java
public String findPath(String word)
```

## Test cases

**Case 1**

```
Input:    word = "toy"
Expected: "DDDRRRR!U!DD!"
```

**Case 2**

```
Input:    word = "a"
Expected: "!"
```

**Case 3**

```
Input:    word = "hello"
Expected: "DRR!URR!DDLLL!!RRR!"
```
