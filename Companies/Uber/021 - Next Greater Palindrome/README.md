# Next Greater Palindrome

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/67883de3e20f8f324213c2a1/practice?questionId=67883eb4e20f8f324213c2a2 |

## Problem

*(This question is a variation of the LeetCode question [564. Find the Closest Palindrome](https://leetcode.com/problems/find-the-closest-palindrome/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a string `n` representing a positive integer, find the **smallest** palindrome that is greater than `n`. The result should also be returned as a string.

**Constraints:**
- 1 <= `n.length` <= 18
- `n` consists of only digits.
- `n` does not have leading zeros except for the number "0" itself.

**Example 1:**
> **Input:** n = "123"
**Output:** "131"
**Explanation:** The smallest palindrome greater than "123" is "131".

**Example 2:**
> **Input:** n = "999"
**Output:** "1001"

**Example 3:**
> **Input:** n = "4567"
**Output:** "4664"

## Signature

```java
public String nextPalindrome(String n)
```

## Test cases

**Case 1**

```
Input:    n = "123"
Expected: "131"
```

**Case 2**

```
Input:    n = "999"
Expected: "1001"
```

**Case 3**

```
Input:    n = "4567"
Expected: "4664"
```

**Case 4**

```
Input:    n = "1221"
Expected: "1331"
```

**Case 5**

```
Input:    n = "987654321"
Expected: "987656789"
```

**Case 6**

```
Input:    n = "0"
Expected: "1"
```
