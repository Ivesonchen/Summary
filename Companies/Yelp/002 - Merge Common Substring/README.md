# Merge Common Substring

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/68007362c48db1937ce88f5b/practice?questionId=6800861ac48db1937ce88f5d |

## Problem

Given two strings `str1` and `str2`, implement a function that concatenates them by merging the longest common substring that appears as a suffix of `str1` and a prefix of `str2`.

**Constraints:**  
- 1 ≤ `str1.length`, `str2.length` ≤ `$$10^5$$`  
- `str1` and `str2` only consist of lowercase English letters.  

**Example 1:**  
> **Input:** str1 = "hello", str2 = "loworld"
**Output:** "helloworld"
**Explanation:** The longest common part for both strings is "lo". So merging gives "helloworld".  

**Example 2:**
> **Input:** str1 = "abc", str2 = "abcdef"
**Output:** "abcdef"  

**Example 3:**  
> **Input:** str1 = "abc", str2 = "xyz"
**Output:** "abcxyz"

## Signature

```java
public String mergeStrings(String str1, String str2)
```

## Test cases

**Case 1**

```
Input:    str1 = "hello"
Input:    str2 = "loworld"
Expected: "helloworld"
```

**Case 2**

```
Input:    str1 = "abc"
Input:    str2 = "abcdef"
Expected: "abcdef"
```

**Case 3**

```
Input:    str1 = "abc"
Input:    str2 = "xyz"
Expected: "abcxyz"
```

**Case 4**

```
Input:    str1 = "abc"
Input:    str2 = "abc"
Expected: "abc"
```

**Case 5**

```
Input:    str1 = "abcabc"
Input:    str2 = "abc"
Expected: "abcabc"
```

**Case 6**

```
Input:    str1 = "titanic"
Input:    str2 = "tanictic"
Expected: "titanictic"
```
