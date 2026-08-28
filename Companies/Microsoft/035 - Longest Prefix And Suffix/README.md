# Longest Prefix And Suffix

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67a92032ea201244f8fae260/practice?questionId=67a922ffea201244f8fae261 |

## Problem

Given a string s, find the length of the longest substring that appears as both a proper prefix and a proper suffix of **s**. A prefix is the leading part of the string, and a proper prefix excludes the entire string. Similarly, a suffix is the trailing part, and a proper suffix excludes the entire string.

If there is a prefix-suffix match, return the maximum length, if no such non-empty prefix-suffix match exists, return 0.  

> A **prefix** of a string is any leading contiguous part of s. For example, the string "codility" has the following prefixes: "c", "co", "cod", "codi", "codil", "codili", "codilit" and "codility". **A prefix of s is called proper only if it is shorter than the original string.**
> 
> A **suffix** of a string is any trailing contiguous part of s. For example, the string "codility" has the following suffixes: "y", "ty", "ity", "lity", "ility", "dility", "odility" and "codility". **A suffix of s is called proper if it is shorter than the original string**.
> 
   
**Constraints:**  
- 1 ≤ `s.length` ≤ 1,000,000  
- `s` consists only of lowercase letters ("a" - "z").  

**Example 1:**  
> **Input:** s = "abbabba"
> **Output:** 4 
> **Explanation:**
> - Proper prefixes: "", "a", "ab", "abb", "abba", "abbab", "abbabb"
> - Proper suffixes: "", "a", "ba", "bba", "abba" , "babba", "bbabba"  
> - "abba"  is the longest common string between the two sets (length 4).  

**Example 2:**  
> **Input:** s = "codility"
> **Output:** 0  

**Example 3:**  
> **Input:** s = "abcabca"
> **Output:** 4

## Signature

```java
public int computePrefixSuffix(String s)
```

## Test cases

**Case 1**

```
Input:    s = "abbabba"
Expected: 4
```

**Case 2**

```
Input:    s = "codility"
Expected: 0
```

**Case 3**

```
Input:    s = "abcabca"
Expected: 4
```

**Case 4**

```
Input:    s = "xyzxy"
Expected: 2
```

**Case 5**

```
Input:    s = "aaaa"
Expected: 3
```
