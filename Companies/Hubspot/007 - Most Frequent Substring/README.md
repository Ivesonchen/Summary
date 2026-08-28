# Most Frequent Substring

| Field | Value |
| --- | --- |
| Company | Hubspot |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/hubspot/coding-questions/695c6f1968e2c0dd046c4951/practice?questionId=695c711d68e2c0dd046c4955 |

## Problem

A text analysis program needs to identify the **most frequently** occurring substring of a specific length within a given lowercase string.

Given a string `str` and an integer `n`, return the substring of length `n` that appears the most times in `str`. If more than one substring has the highest frequency, return the **lexicographically smallest** one. Return an empty string if no such valid substring is found.

A *substring* is defined as a sequence of contiguous characters in `str`. Overlapping substrings are counted separately; for example, in `"aaaa"` with `n = 2`, the substring `"aa"` appears three times.

**Constraints:**
* 1 ≤ `str.length` ≤ 10<sup>5</sup>
* 1 ≤ `n` ≤ `str.length`
* `str` consists only of lowercase English letters

**Example 1:**
> **Input:** str = "inengineering", n = 2
> **Output:** "in"
> **Explanation:** The substring "in" appears three times, which is the highest frequency among all substrings of length 2.

**Example 2:**
> **Input:** str = "zabzab", n = 2
> **Output:** "ab"

**Example 3:**
> **Input:** str = "aaaaa", n = 1
> **Output:** "a"

## Signature

```java
public String getMaxFrequentSubstring(String s, int n)
```

## Test cases

**Case 1**

```
Input:    s = "inengineering"
Input:    n = 2
Expected: "in"
```

**Case 2**

```
Input:    s = "zabzab"
Input:    n = 2
Expected: "ab"
```

**Case 3**

```
Input:    s = "aaaaa"
Input:    n = 1
Expected: "a"
```

**Case 4**

```
Input:    s = "banana"
Input:    n = 2
Expected: "an"
```

**Case 5**

```
Input:    s = "abc"
Input:    n = 4
Expected: ""
```

**Case 6**

```
Input:    s = "hello"
Input:    n = 5
Expected: "hello"
```
