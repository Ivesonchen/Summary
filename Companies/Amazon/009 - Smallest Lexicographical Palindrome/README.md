# Smallest Lexicographical Palindrome

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6760edb72f1ff3d3c88bf914/practice?questionId=6760ef452f1ff3d3c88bf915 |

## Problem

Given a symmetric string `s`, rearrange the characters and find the smallest lexicographical palindrome possible. 

A palindrome is a string that reads the same backward as forward. The smallest lexicographical palindrome is the one that appears first in dictionary order among all possible palindromic arrangements of the characters in the string.

**Constraints:**
- 1 <= s.length <= `$$10^5$$`
- `s` consists of lowercase English letters.

**Example 1:**

> **Input:** s = "cbcacbc"
> **Output:** "bccaccb"
> **Explanation:** The input string has the characters 'c', 'b', and 'a' with counts 4, 2, and 1 respectively. To form the smallest lexicographical palindrome:
> - Arrange 'a' in the middle since it has an odd count.
> - Place 'b's and 'c's symmetrically around 'a'.
> - The resulting palindrome is "bccaccb".

**Example 2:**
> **Input:** s = "babab"
> **Output:** "abbba"

**Example 3:**
> **Input:** s = "yxxy"
> **Output:** "xyyx"

## Signature

```java
public String findEncryptedPassword(String s)
```

## Test cases

**Case 1**

```
Input:    s = "cbcacbc"
Expected: "bccaccb"
```

**Case 2**

```
Input:    s = "babab"
Expected: "abbba"
```

**Case 3**

```
Input:    s = "yxxy"
Expected: "xyyx"
```

**Case 4**

```
Input:    s = "ded"
Expected: "ded"
```
