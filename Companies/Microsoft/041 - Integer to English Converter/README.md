# Integer to English Converter

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/678882de402dc47b67a14949/practice?questionId=6788830e402dc47b67a1494a |

## Problem

*(This question is a variation of the LeetCode question [273. Integer to English Words](https://leetcode.com/problems/integer-to-english-words/description/). If you haven't completed that question yet, it is recommended that you solve it first.)*

Implement a function that converts integers into their corresponding English word representations. The function should handle various ranges with increasing complexity:

Convert a number from 0 to 9 into its English words. Ensure that your design is scalable and can be easily maintained or extended for larger ranges if needed.

**Constraints:**
- The function should handle both positive and negative numbers where applicable.

**Example 1:**
> **Input:** num = 5
**Output:** "Five"

**Example 2:**
> **Input:** num = 3
**Output:** "Three"

**Example 3:**
> **Input:** num = 9
**Output:** "Nine"

## Signature

```java
public String convertSingleDigit(int num)
```

## Test cases

**Case 1**

```
Input:    num = 5
Expected: "Five"
```

**Case 2**

```
Input:    num = 3
Expected: "Three"
```

**Case 3**

```
Input:    num = 9
Expected: "Nine"
```
