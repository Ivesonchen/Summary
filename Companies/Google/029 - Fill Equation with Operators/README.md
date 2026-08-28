# Fill Equation with Operators

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | HARD |
| Topics | RECURSION, MEMOIZATION |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67c76c906c89e288437c3030/practice?questionId=67c76f386c89e288437c3031 |

## Problem

*(This question is a variation of the LeetCode question [282. Expression Add Operators](https://leetcode.com/problems/expression-add-operators/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an equation with no operators, you need to insert operators `'+'`, `'*'`, and parentheses `'('`, `')'` only where necessary to form a valid expression that evaluates to the target value, and following standard arithmetic rules (parentheses, then multiplication, then addition).

 The numbers must remain in their original order, and you can insert the operators anywhere between them. If at least one valid expression exists, return any one of them in the format of `"<expression>=<target>"`.  The output expression should be formatted with minimal parentheses (do not include unnecessary brackets). If no valid arrangement of operators yields the target, return `""`.

**Constraints:**
- The left-hand side consists of one or more numbers.
- You may use only the symbols `'('`, `')'`, `'+'`, and `'*'` in addition to the given numbers.
- The original order of numbers must not be altered.
- Parentheses `'('` and `')'` may be added to override standard operator precedence, but they should only be included when required.

**Example 1:**
> **Input:** numbers = [1,2,3,4,5], target = 105
> **Output:** "(1+2)\*(3+4)\*5=105"
> **Explanation:** (1 + 2) \* (3 + 4) \* 5 = 3 \* 7 \* 5 = 105. Other answers like "(1+((2+3)\*4))\*5=105" and "(1+2)*((3+4)*5)=105" are also correct.

**Example 2:**
> **Input:** numbers = [2,3,4], target = 20
**Output:** "(2+3)*4=20"

**Example 3:**
> **Input:** numbers = [2,3,5], target = 100
**Output:** ""

## Signature

```java
public String solveEquation(int[] numbers, int target)
```

## Test cases

**Case 1**

```
Input:    numbers = [1, 2, 3, 4, 5]
Input:    target = 105
Expected: ["(1+2)*(3+4)*5=105", "(1+((2+3)*4))*5=105", "(1+2)*((3+4)*5)=105"]
```

**Case 2**

```
Input:    numbers = [2, 3, 4]
Input:    target = 20
Expected: ["(2+3)*4=20"]
```

**Case 3**

```
Input:    numbers = [2, 3, 5]
Input:    target = 100
Expected: [""]
```

**Case 4**

```
Input:    numbers = [2, 2, 2]
Input:    target = 8
Expected: ["2*2*2=8", "(2+2)*2=8", "2*(2+2)=8"]
```
