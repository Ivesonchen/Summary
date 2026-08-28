# Pandigital Sum

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING, MATH |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68fe4a717e1bd8f9501bf147/practice?questionId=6907b46fe1919109b6df119a |

## Problem

A *pandigital sum* is an addition equation where the digits `1` to `9` are used exactly once across all numbers in the equation. Your task is to assign each digit **exactly once** to the nine letters `'A'` through `'I'` to form three 3-digit numbers: `"ABC"`, `"DEF"`, and `"GHI"` (where `'A'`, `'D'`, and `'G'` are the hundreds digits). 

Count how many assignments satisfy the equation:

```
ABC + DEF = GHI
```

Return the **number of valid equations**.

For example, one valid assignment could be `A = 1`, `B = 2`, `C = 4`, `D = 6`, `E = 5`, `F = 9,` `G = 7`, `H = 8,` `I = 3`, which forms the equation `"124 + 659 = 783"`. Each digit from `1` to `9` is used exactly once, and the equation holds true.

**Constraints:**
- Exactly nine positions `A..I`, each assigned a **distinct** digit from 1 to 9.
- All digits are **non-zero**.
- The result fits in a 32-bit signed integer range.

## Signature

```java
public int pandigitalSum()
```

## Test cases

**Case 1**

```
Expected: 336
```
