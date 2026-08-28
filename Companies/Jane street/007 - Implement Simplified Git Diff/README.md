# Implement Simplified Git Diff

| Field | Value |
| --- | --- |
| Company | Jane_street |
| Difficulty | MEDIUM |
| Topics | DIVIDE_AND_CONQUER |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/jane_street/coding-questions/69bc635c1cbff60a929be395/practice?questionId=69bd5fda1cbff60a929be96f |

## Problem

You are given two arrays of strings, `lines1` and `lines2`, each representing a sequence of text lines.

A string is called a *unique common line* if it appears exactly once in `lines1` and exactly once in `lines2`. A line that appears more than once in either array is disqualified, even if it appears in both.

Return an array `[i, j]`, where `i` is the index in `lines1` and `j` is the index in `lines2` of **any one** unique common line. If no such line exists, return `[-1, -1]`. If multiple valid answers exist, return any one of them.

**Constraints:**
- 1 ≤ `lines1.length`, `lines2.length` ≤ 1000
- 0 ≤ `lines1[i].length`, `lines2[i].length` ≤ 200
- `lines1[i]` and `lines2[i]` consist of printable ASCII characters

**Example 1:**
> **Input:** lines1 = ["load config", "connect db", "start server", "send metrics"], lines2 = ["connect db", "connect db", "send metrics", "flush cache"]
> **Output:** [3, 2]
> **Explanation:** "connect db" appears once in `lines1` but twice in `lines2`, so it is disqualified. "send metrics" appears exactly once in both arrays, so [3, 2] is a valid answer.

**Example 2:**
> **Input:** lines1 = ["open file", "read file", "close file"], lines2 = ["init logger", "read file", "shutdown"]
> **Output:** [1, 1]

**Example 3:**
> **Input:** lines1 = ["parse args", "load config", "load config"], lines2 = ["parse args", "parse args", "run app"]
> **Output:** [-1, -1]

## Signature

```java
public int[] findUniqueCommonLine(String[] lines1, String[] lines2)
```

## Test cases

**Case 1**

```
Input:    lines1 = ["load config", "connect db", "start server", "send metrics"]
Input:    lines2 = ["connect db", "connect db", "send metrics", "flush cache"]
Expected: [[3, 2]]
```

**Case 2**

```
Input:    lines1 = ["open file", "read file", "close file"]
Input:    lines2 = ["init logger", "read file", "shutdown"]
Expected: [[1, 1]]
```

**Case 3**

```
Input:    lines1 = ["parse args", "load config", "load config"]
Input:    lines2 = ["parse args", "parse args", "run app"]
Expected: [[-1, -1]]
```

**Case 4**

```
Input:    lines1 = ["alpha", "beta", "beta", "gamma"]
Input:    lines2 = ["alpha", "alpha", "beta", "gamma"]
Expected: [[3, 3]]
```

**Case 5**

```
Input:    lines1 = ["a", "b", "c"]
Input:    lines2 = ["b", "c", "a"]
Expected: [[0, 2], [1, 0], [2, 1]]
```

**Case 6**

```
Input:    lines1 = ["foo", "bar"]
Input:    lines2 = ["baz", "qux"]
Expected: [[-1, -1]]
```

**Case 7**

```
Input:    lines1 = ["x"]
Input:    lines2 = ["x"]
Expected: [[0, 0]]
```

**Case 8**

```
Input:    lines1 = ["x"]
Input:    lines2 = ["y"]
Expected: [[-1, -1]]
```
