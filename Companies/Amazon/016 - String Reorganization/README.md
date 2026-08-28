# String Reorganization

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | STRING, BACKTRACKING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6887e0ec6509c24ee64e4b20/practice?questionId=6887e0fc6509c24ee64e4b21 |

## Problem

*(This question is a variation of the LeetCode question [767. Reorganize String](https://leetcode.com/problems/reorganize-string/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a string `s` consisting of lowercase English letters, rearrange the characters of `s` so that **no two adjacent characters are the same.**

Return **all valid rearranged strings** that satisfy this requirement:
- Each string in the returned array must meet the requirement that no two adjacent characters are the same.
- If there are multiple valid rearrangements, return all of them in any order.
- If there is no valid rearrangement, return an empty array.

**Constraints:**
- 1 ≤ `s.length` ≤ 500
- `s` consists only of lowercase English letters (`'a'` to `'z'`).

**Example 1:**  

> **Input:** s = "aab"
> **Output:** ["aba", "bab"]
> **Explanation:** Both "aba" and "bab" are valid rearrangements where no two identical characters are adjacent.

**Example 2:**  
> **Input:** s = "aaab"
> **Output:** []
> 

**Example 3:**  
> **Input:** s = "vvvlo"
> **Output:** ["vlvov", "vovlv"]

## Signature

```java
public List<String> reorganizeString(String s)
```

## Test cases

**Case 1**

```
Input:    s = "aab"
Expected: ["aba"]
```

**Case 2**

```
Input:    s = "aaab"
Expected: []
```

**Case 3**

```
Input:    s = "vvvlo"
Expected: ["vlvov", "vovlv"]
```

**Case 4**

```
Input:    s = "abc"
Expected: ["abc", "acb", "bac", "bca", "cab", "cba"]
```

**Case 5**

```
Input:    s = "aaabb"
Expected: ["ababa"]
```
