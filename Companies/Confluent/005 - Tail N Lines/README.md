# Tail N Lines

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | EASY |
| Topics | QUEUE, SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/677c6ae45cbaff553b53b06b/practice?questionId=677c6cdc5cbaff553b53b06c |

## Problem

Design and implement a function that replicates the behavior of the Linux `tail -n` command.  Given a large file represented as a list of strings, efficiently retrieve the last `n` lines. If the file contains fewer than `n` lines, return all of them. 

Assume the file contains millions of lines, and your solution should use minimal space.

**Constraints:**
- The number of lines in the file can be up to 10<sup>7</sup>.
- 1 <= n <= 10<sup>6</sup>

**Example 1:**
> **Input:** lines = ["This is the first line","This is the second line","This is the third line","This is the fourth line","This is the fifth line"], n = 3
> **Output:** ["This is the third line", "This is the fourth line", "This is the fifth line"] 
> **Explanation:** Only the last 3 lines of the file are returned in the original order.

**Example 2:**
> **Input:** lines = ["This is the first line","This is the second line","This is the third line","This is the fourth line","This is the fifth line"], n = 10
> **Output:** ["This is the first line","This is the second line","This is the third line","This is the fourth line","This is the fifth line"]

**Example 3:**
> **Input:** lines = ["This is the first line","This is the second line","","",""], n = 4
> **Output:** ["This is the second line","","",""]

## Signature

```java
public List<String> tailN(String[] lines, int n)
```

## Test cases

**Case 1**

```
Input:    lines = ["This is the first line", "This is the second line", "This is the third line", "This is the fourth line", "This is the fifth line"]
Input:    n = 3
Expected: ["This is the third line", "This is the fourth line", "This is the fifth line"]
```

**Case 2**

```
Input:    lines = ["This is the first line", "This is the second line", "This is the third line", "This is the fourth line", "This is the fifth line"]
Input:    n = 10
Expected: ["This is the first line", "This is the second line", "This is the third line", "This is the fourth line", "This is the fifth line"]
```

**Case 3**

```
Input:    lines = ["This is the first line", "This is the second line", "", "", ""]
Input:    n = 4
Expected: ["This is the second line", "", "", ""]
```
