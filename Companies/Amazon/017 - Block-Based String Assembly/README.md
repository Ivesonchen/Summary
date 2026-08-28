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
