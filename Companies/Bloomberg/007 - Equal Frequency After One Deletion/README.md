# Equal Frequency After One Deletion

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | EASY |
| Topics | HASH_TABLE, STRING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68d9755f79db2fbcd7d7db73/practice?questionId=68d9756679db2fbcd7d7db74 |

## Problem

You are given a string `s` containing only lowercase English letters. Your task is to determine if it's possible to make the string "good" by removing **at most one** character.

A string is considered "good" if every character that appears in it has the same frequency of occurrence. For example, `"aabb"` is good because both `'a'` and `'b'` appear twice, whereas `"abac"` is not good because `'a'` appears twice, while `'b'` and `'c'` appear once.

Return `true` if `s` is already good or can become good by removing a single character, and `false` otherwise.

**Constraints:**
- 1 ≤ `s.length` ≤ `$$10^5$$`
- `s` consists of only lowercase English letters.

**Example 1:**
> **Input:** s = "xyyzz"
> **Output:** true
> **Explanation:** The character frequencies are {'x': 1, 'y': 2, 'z': 2}. By removing the single 'x', the string becomes "yyzz", which is a "good" string.

**Example 2:**
> **Input:** s = "xyyz"
> **Output:** true

**Example 3:**
> **Input:** s = "xxxxyyzz"
> **Output:** false

## Signature

```java
public boolean equalFrequency(String s)
```

## Test cases

**Case 1**

```
Input:    s = "xyyzz"
Expected: true
```

**Case 2**

```
Input:    s = "xyyz"
Expected: true
```

**Case 3**

```
Input:    s = "xxxxyyzz"
Expected: false
```

**Case 4**

```
Input:    s = "aabbc"
Expected: true
```

**Case 5**

```
Input:    s = "a"
Expected: true
```

**Case 6**

```
Input:    s = "zzzyy"
Expected: true
```

**Case 7**

```
Input:    s = "aaaaa"
Expected: true
```

**Case 8**

```
Input:    s = "abcdefg"
Expected: true
```
