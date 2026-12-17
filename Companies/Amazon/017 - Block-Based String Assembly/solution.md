# Block-Based String Assembly

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING, DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/687e9cba7bd121d1f502daa1/practice?questionId=687e9cfe7bd121d1f502daa2 |

## Problem

You are given a list of blocks (`blocks`), where each block is represented by an array of characters, and a target string (`target`).

Determine whether it is possible to form the target string by choosing exactly **one character** from **distinct** blocks for each position in the string. Each block can be used at most once, and blocks may be used in any order.

**Constraints:**
- 1 ≤ `blocks.length` ≤ 100
- 1 ≤ `target.length` ≤ `blocks.length`
- 1 ≤ `blocks[i].length` ≤ 26
- All characters are uppercase English letters.

**Example 1:**
> **Input:** blocks = [['A','B','C'], ['B','N','M'], ['X','W']], target = "BXN"
> **Output:** true
> **Explanation:** "BXN" can be formed by:
> - Choose 'B' from block 0 (['A','B','C'])
> - Choose 'X' from block 2 (['X','W'])
> - Choose 'N' from block 1 (['B','N','M'])

**Example 2:**
> **Input:** blocks = [['A','B'], ['C','D'], ['E','F']], target = "BED"
> **Output:** true

**Example 3:**
> **Input:** blocks = [['A'], ['B'], ['C']], target = "DEF"
> **Output:** false

## 推荐算法

**用二分图匹配，把目标的每个位置分配给不同积木**

同一个字母出现两次，仍需要两块不同的积木。若当前能用的积木已经分给前面的位置，先看看原位置能否换到另一块。沿这样的替换链找到空位，就能让匹配数增加一，而不必重试全部排列。

设积木数 m、目标长度 n、积木字符总数 S。建表时间 O(S)，每个目标位置至多访问 m 个候选块且可能反复检查候选表，最坏总时间 O(S + n²m)，空间 O(26m + n)。

## 伪代码

```text
目标比积木多时，直接返回假
用表记录每个大写字母出现在哪些积木上，开始时所有积木都空闲
依次为每个目标位置找一块积木，每轮重置已尝试标记
    枚举含该字母、且本轮未试过的积木，立即标记
    若积木空闲，或原占用者可以递归换到另一块，就把这块分给当前位置
    若尝试所有候选都无法安排，整个目标无解
所有位置都获得不同积木才返回真
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean canForm(char[][] blocks, String target) {
        if (target.length() > blocks.length) return false;
        boolean[][] has = new boolean[26][blocks.length];
        for (int i = 0; i < blocks.length; i++) {
            for (char c : blocks[i]) has[c - 'A'][i] = true;
        }
        int[] owner = new int[blocks.length];
        Arrays.fill(owner, -1);
        for (int pos = 0; pos < target.length(); pos++) {
            if (!assign(pos, target, has, owner, new boolean[blocks.length])) return false;
        }
        return true;
    }

    private boolean assign(int pos, String target, boolean[][] has, int[] owner, boolean[] tried) {
        int letter = target.charAt(pos) - 'A';
        for (int i = 0; i < owner.length; i++) {
            if (!has[letter][i] || tried[i]) continue;
            tried[i] = true;
            if (owner[i] == -1 || assign(owner[i], target, has, owner, tried)) {
                owner[i] = pos;
                return true;
            }
        }
        return false;
    }
}
```

## Signature

```java
public boolean canForm(char[][] blocks, String targets)
```

## Test cases

**Case 1**

```
Input:    blocks = [["A", "B", "C"], ["B", "N", "M"], ["X", "W", "Z"]]
Input:    targets = "BXN"
Expected: true
```

**Case 2**

```
Input:    blocks = [["A", "B"], ["C", "D"], ["E", "F"]]
Input:    targets = "BED"
Expected: true
```

**Case 3**

```
Input:    blocks = [["A"], ["B"], ["C"]]
Input:    targets = "DEF"
Expected: false
```

**Case 4**

```
Input:    blocks = [["A", "B"], ["C", "D"]]
Input:    targets = ""
Expected: true
```

**Case 5**

```
Input:    blocks = [["A", "Z"], ["Y", "B"], ["C", "X"]]
Input:    targets = "ABC"
Expected: true
```
