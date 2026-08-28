# Lowercase Before Uppercase Count

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67fbd93f216af53465a721a1/practice?questionId=67fbdd34216af53465a721a5 |

## Problem

Given a string `s` contains both uppercase and lowercase letters, determine how many **distinct** letters (case insensitive) fulfill the rule that every lowercase occurrence of a letter only appears before any uppercase occurrence of the same letter. If a letter appears solely in lowercase or only in uppercase, it automatically satisfies this condition.

**Constraints:**  
- 1 ≤ `s.length` ≤ `$$10^{5}$$`
- The string contains only English letters. 

**Example 1:**
> **Input:** s = "aaAbcCABBcDe" 
> **Output:** 4 
> **Explanation:** There are 3 distinct letters, but only 'a', 'b', 'D' and 'e' meet the criteria.
> - 'a': lowercase "aa" appears at indices 0, 1 before uppercase 'A' at index 2, so it qualifies.  
> - 'b': lowercase 'b' at index 3 comes before uppercase 'B' at indices 6, 7, so it qualifies.  
> - 'c': lowercase 'c' at index 10 appears after uppercase 'C' at index 5, so it fails.  
> - 'D': uppercase 'D' only appears once, which automatically satisfies the condition.
> - 'e': lowercase 'e' only appears once, which automatically satisfies the condition.

**Example 2:**
> **Input:** s = "abcxyz" 
> **Output:** 6  

**Example 3:**
> **Input:** s = "aaabbbCCCdddEEE" 
> **Output:** 5

## Signature

```java
public int countValidChars(String s)
```

## Test cases

**Case 1**

```
Input:    s = "aaAbcCABBcDe"
Expected: 4
```

**Case 2**

```
Input:    s = "abcxyz"
Expected: 6
```

**Case 3**

```
Input:    s = "aaabbbCCCdddEEE"
Expected: 5
```

**Case 4**

```
Input:    s = "ABCXYZ"
Expected: 6
```

**Case 5**

```
Input:    s = "zZyYxXaAa"
Expected: 3
```

**Case 6**

```
Input:    s = "abcXYZcba"
Expected: 6
```

**Case 7**

```
Input:    s = "AaBbCcDD"
Expected: 1
```
