# Evaluate String Expression

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | STACK |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67872156e20f8f324213c296/practice?questionId=67872240e20f8f324213c297 |

## Problem

*(This question is a variation of the LeetCode question [224. Basic Calculator](https://leetcode.com/problems/basic-calculator/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Implement a function to evaluate a string expression containing nested `"add"` and `"sub"` functions. The `"add"` function adds its arguments, while the `"sub"` function subtracts the second argument from the first. Parse the expression and compute the correct integer result.

Note that the expression may include negative integers and spaces. 

**Constraints:**
- The input expression consists of only `"add"`, `"sub"` functions, integers, parentheses `"()"`, commas `","`, and spaces.
- The expression is always valid.
- The numbers in the expression are all integers and in the range of [-10<sup>5</sup>, 10<sup>5</sup>].

**Example 1:**
> **Input:** "add(add(1,3), sub(1,3))"
**Output:** 2
**Explanation:** It computes (1 + 3) + (1 - 3) = 2.

**Example 2:**
> **Input:** "sub(1,3)"
**Output:** -2

**Example 3:**
> **Input:** "add(-1, 3)"
**Output:** 2

## Signature

```java
public int evaluate(String expression)
```

## Test cases

**Case 1**

```
Input:    expression = "add(add(1,3), sub(1,3))"
Expected: 2
```

**Case 2**

```
Input:    expression = "sub(1,3)"
Expected: -2
```

**Case 3**

```
Input:    expression = "add(-1, 3)"
Expected: 2
```

**Case 4**

```
Input:    expression = "sub(add(5, sub(-2, -3)), add(-1,4))"
Expected: 3
```

**Case 5**

```
Input:    expression = " add(  add( -10 , sub(20, 5) ), sub( -5, add(3,2) ) ) "
Expected: -5
```
