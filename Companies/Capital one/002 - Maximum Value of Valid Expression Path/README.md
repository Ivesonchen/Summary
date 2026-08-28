# Maximum Value of Valid Expression Path

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a361a36e73e4abccc9bfcf/practice?questionId=69a361ab6e73e4abccc9bfd0 |

## Problem

You are given an `matrix` where each cell contains either a single digit (`'0'` to `'9'`) or an arithmetic operator (`'+'` or `'-'`). Starting from any cell, you may move only **right** or **down** to form a path. The characters along the path are concatenated to form an arithmetic expression.

An expression is **valid** if digits and operators **alternate** along the path, which means no two consecutive digits and no two consecutive operators are allowed. The expression must also start and end with a digit. A single digit by itself is a valid expression.

Each valid expression is evaluated using standard left-to-right arithmetic (addition and subtraction only). Return the **maximum** evaluation result among all valid expression paths.

**Constraints:**
- 1 ≤ `matrix.length`, `matrix[0].length` ≤ 100
- Each cell contains exactly one character: a digit `'0'`-`'9'`, `'+'`, or `'-'`
- A single digit is a valid expression
- Expressions are evaluated left to right

**Example 1:**
> **Input:** matrix = [["1", "+", "3"], 
> &nbsp;                ["-", "2", "+"], 
> &nbsp;                ["4", "-", "5"]]
> **Output:** 9
> **Explanation:** The path (0,0)→(0,1)→(0,2)→(1,2)→(2,2) forms the expression "1+3+5", which evaluates to 9. This is the maximum among all valid paths.

**Example 2:**
> **Input:** matrix = [["7"]]
> **Output:** 7

**Example 3:**
> **Input:** matrix = [["5", "-", "2", "+", "8"]]
> **Output:** 11

## Signature

```java
public int maxValidExpressionPath(char[][] matrix)
```

## Test cases

**Case 1**

```
Input:    matrix = [["1", "+", "3"], ["-", "2", "+"], ["4", "-", "5"]]
Expected: 9
```

**Case 2**

```
Input:    matrix = [["7"]]
Expected: 7
```

**Case 3**

```
Input:    matrix = [["5", "-", "2", "+", "8"]]
Expected: 11
```

**Case 4**

```
Input:    matrix = [["9", "-", "1"], ["+", "+", "-"], ["3", "-", "0"]]
Expected: 12
```

**Case 5**

```
Input:    matrix = [["3"], ["+"], ["4"], ["-"], ["1"]]
Expected: 7
```

**Case 6**

```
Input:    matrix = [["0", "+", "0"], ["+", "0", "+"], ["0", "+", "9"]]
Expected: 9
```
