# Count Valid Binary Combinations

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING, MEMOIZATION |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/6784482e0e1dbb6a0938577e/practice?questionId=67844afb0e1dbb6a0938577f |

## Problem

Given an integer array and a pattern string containing characters `'0'`, `'1'`, and `'?'`, determine the number of valid string combinations that can be formed by replacing each `'?'` in the pattern with either `'0'` or `'1'`.

The array `arr` specifies the exact lengths of consecutive `'1'` segments that must appear in the string. For example:

- A value of `1` in array corresponds to one consecutive `'1'`, which can be part of strings like `"100"`, `"010"`, or `"001"`.
- The sequence of `'1'`s in the string must match the order and lengths specified in the array. For example:
  - `"1101"` matches array `[2, 1]`.
  - `"1101"` does **not** match array `[1, 2]`.

Return the total count of valid combinations where the pattern matches the sequence of consecutive `'1'`s defined by an array.

**Constraints:**
- 1 <= arr.length <= 100
- 1 <= arr[i] <= pattern.length
- 1 <= pattern.length <= 1000
- Pattern consists only of characters `'0'`, `'1'`, and `'?'`.

**Example 1:**
> **Input:** pattern = "?0??10", arr = [1,2]
> **Output:** 1
> **Explanation:** There is only one valid string that matches the pattern and satisfies the array constraints which is "100110".

**Example 2:**
> **Input:** pattern = "?00??", arr = [1,1]
> **Output:** 2
> **Explanation:** Valid strings are "10010" and "10001".

**Example 3:**
> **Input:** pattern = "10?11??0", arr = [1,3,2]
> **Output:** 0

## Signature

```java
public int countValidCombinations(String pattern, int[] arr)
```

## Test cases

**Case 1**

```
Input:    pattern = "?0??10"
Input:    arr = [1, 2]
Expected: 1
```

**Case 2**

```
Input:    pattern = "?00??"
Input:    arr = [1, 1]
Expected: 2
```

**Case 3**

```
Input:    pattern = "10?11??0"
Input:    arr = [1, 3, 2]
Expected: 0
```

**Case 4**

```
Input:    pattern = "??????1"
Input:    arr = [2, 1]
Expected: 4
```

**Case 5**

```
Input:    pattern = "??00?1?1??"
Input:    arr = [1, 2, 1, 1]
Expected: 2
```

**Case 6**

```
Input:    pattern = "10?0"
Input:    arr = [1, 2, 1, 1]
Expected: 0
```
