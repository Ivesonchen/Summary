# Minimum Idleness After K Flips

| Field | Value |
| --- | --- |
| Company | Squarepoint |
| Difficulty | HARD |
| Topics | BINARY_SEARCH, SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/squarepoint/coding-questions/699b55036e73e4abccc9a863/practice?questionId=699e789b6e73e4abccc9b2c8 |

## Problem

*(This question is a variation of the LeetCode question [424. Longest Repeating Character Replacement
](https://leetcode.com/problems/longest-repeating-character-replacement/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A game renders shaders using two GPUs: GPU `a` and GPU `b`.

You are given a string `s` where:

- `s[i] = 'a'` → the `$$i^{th}$$` shader uses GPU `a`
- `s[i] = 'b'` → the `$$i^{th}$$` shader uses GPU `b`

The **idleness** of the system is defined as the **maximum** number of consecutive shaders that use the same GPU.

You want to minimize this idleness to balance the load. You are allowed to modify the schedule by performing at most `k` operations. In one operation, you can flip the assignment of any single shader:
-   Change `'a'` to `'b'`
-   Change `'b'` to `'a'`

Your task is to find the **minimum possible idleness** value that can be achieved by performing at most `k` flips optimally.

**Constraints:**
-   1 ≤ `s.length` ≤ 10⁵
-   0 ≤ `k` ≤ `s.length`
-   `s` consists only of lowercase English letters `'a'` and `'b'`.

**Example 1:**
> **Input:** s = "aabbbaaaa", k = 2
> **Output:** 2
> **Explanation:** The optimal way is to use 2 flips: flip one character in "bbb" to split it, and flip one character in "aaaa" to split it. The final string could be "aabab aaba". The shaders can be split as  "aa", "b", "a", "b", "aa", "b", "a", which achieves minimal idleness 2.

**Example 2:**
> **Input:** s = "aaabb", k = 0
> **Output:** 3

**Example 3:**
> **Input:** s = "aaaa", k = 1
> **Output:** 2

## Signature

```java
public int findMinimumIdleness(String s, int k)
```

## Test cases

**Case 1**

```
Input:    s = "aabbbaaaa"
Input:    k = 2
Expected: 2
```

**Case 2**

```
Input:    s = "aaabb"
Input:    k = 0
Expected: 3
```

**Case 3**

```
Input:    s = "ababab"
Input:    k = 0
Expected: 1
```

**Case 4**

```
Input:    s = "aaaa"
Input:    k = 0
Expected: 4
```

**Case 5**

```
Input:    s = "aaaa"
Input:    k = 1
Expected: 2
```

**Case 6**

```
Input:    s = "aaaa"
Input:    k = 2
Expected: 1
```

**Case 7**

```
Input:    s = "aab"
Input:    k = 1
Expected: 1
```

**Case 8**

```
Input:    s = "aab"
Input:    k = 0
Expected: 2
```

**Case 9**

```
Input:    s = "aaaaaaa"
Input:    k = 1
Expected: 3
```

**Case 10**

```
Input:    s = "aaaaaaa"
Input:    k = 2
Expected: 2
```

**Case 11**

```
Input:    s = "aaabbbbaaa"
Input:    k = 3
Expected: 2
```

**Case 12**

```
Input:    s = "aaabbbbaaa"
Input:    k = 2
Expected: 3
```
