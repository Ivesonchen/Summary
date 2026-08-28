# Restore String with Target Digit Sum

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/69ff805d574d87bc49006e91/practice?questionId=69ff8062574d87bc49006e92 |

## Problem

You are given a string `pattern` consisting of digit characters (`'0'` through `'9'`) and wildcard characters (`'?'`). You are also given two integers `targetSum` and `maxVal`. Each `'?'` must be replaced by a **single** digit in the range `[0, maxVal]` (inclusive). Existing digit characters in `pattern` are fixed and are not constrained by `maxVal`. 

Return all possible strings obtained by replacing every `'?'` such that the sum of all digits in the resulting string equals `targetSum`. The order of returned strings does not matter. Return an empty list if no valid replacement exists.

**Constraints:**
- 1 ≤ `pattern.length` ≤ 20
- `pattern` contains only digit characters (`'0'` through `'9'`) and `'?'`
- 0 ≤ `targetSum` ≤ 180
- 0 ≤ `maxVal` ≤ 9

**Example 1:**
> **Input:** pattern = "08??840", targetSum = 24, maxVal = 8
> **Output:** ["0804840", "0813840", "0822840", "0831840", "0840840"]
> **Explanation:** Each output replaces the two wildcards with digits in [0, 8] such that all digits sum to 24. 

**Example 2:**
> **Input:** pattern = "???", targetSum = 6, maxVal = 3
> **Output:** ["033", "123", "132", "213", "222", "231", "303", "312", "321", "330"]

**Example 3:**
> **Input:** pattern = "123456", targetSum = 21, maxVal = 9
> **Output:** ["123456"]

## Signature

```java
public List<String> restoreString(String pattern, int targetSum, int maxVal)
```

## Test cases

**Case 1**

```
Input:    pattern = "08??840"
Input:    targetSum = 24
Input:    maxVal = 8
Expected: ["0804840", "0813840", "0822840", "0831840", "0840840"]
```

**Case 2**

```
Input:    pattern = "???"
Input:    targetSum = 6
Input:    maxVal = 3
Expected: ["033", "123", "132", "213", "222", "231", "303", "312", "321", "330"]
```

**Case 3**

```
Input:    pattern = "123456"
Input:    targetSum = 21
Input:    maxVal = 9
Expected: ["123456"]
```

**Case 4**

```
Input:    pattern = "123456"
Input:    targetSum = 20
Input:    maxVal = 9
Expected: []
```

**Case 5**

```
Input:    pattern = "?????"
Input:    targetSum = 0
Input:    maxVal = 9
Expected: ["00000"]
```

**Case 6**

```
Input:    pattern = "?5?3?7?"
Input:    targetSum = 15
Input:    maxVal = 0
Expected: ["0503070"]
```

**Case 7**

```
Input:    pattern = "?????"
Input:    targetSum = 50
Input:    maxVal = 9
Expected: []
```

**Case 8**

```
Input:    pattern = "9?8?7?"
Input:    targetSum = 27
Input:    maxVal = 1
Expected: ["918171"]
```
