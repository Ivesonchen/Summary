# Apply Binary Array Operations

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | EASY |
| Topics | ARRAY, STRING |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a35ccd6e73e4abccc9bfb6/practice?questionId=69a35cd56e73e4abccc9bfb7 |

## Problem

You are given a binary array `arr` containing only `0`s and `1`s, along with an array of string operations `ops`. Each operation modifies the array in one of two ways:

- Operation type `"1"`： Find the **leftmost** `0` in the array and set it to `1`. If no `0` exists, do nothing.
- Operation type `"2 <idx>"`: Set the element at index `idx` to `0` (0-indexed).

Apply all operations in order from left to right and return the final state of the array as a string, where each element is concatenated without separators.

**Constraints:**
- 1 ≤ `arr.length` ≤ `$$10^5$$`
- 0 ≤ `ops.length` ≤ `$$10^5$$`
- Each element of `arr` is `0` or `1`
- For operation `"2 idx"`, `idx` is always a valid index

**Example 1:**
> **Input:** arr = [0, 1, 0, 0, 1], ops = ["1", "2 3", "1", "2 0"]
> **Output:** "01101"
> **Explanation:** The operations are applied step by step:
> - "1": The leftmost 0 is at index 0, set it to 1. Array becomes [1, 1, 0, 0, 1].
> - "2 3": Set index 3 to 0. It is already 0, so the array remains [1, 1, 0, 0, 1].
> - "1": The leftmost 0 is at index 2, set it to 1. Array becomes [1, 1, 1, 0, 1].
> - "2 0": Set index 0 to 0. Array becomes [0, 1, 1, 0, 1].
> The final array [0, 1, 1, 0, 1] is returned as "01101".

**Example 2:**
> **Input:** arr = [0, 0, 0], ops = ["1", "1"]
> **Output:** "110"

**Example 3:**
> **Input:** arr = [1, 1, 1], ops = ["2 1", "2 2"]
> **Output:** "100"

## Signature

```java
public String applyBinaryArrayOperations(int[] arr, String[] ops)
```

## Test cases

**Case 1**

```
Input:    arr = [0, 1, 0, 0, 1]
Input:    ops = ["1", "2 3", "1", "2 0"]
Expected: "01101"
```

**Case 2**

```
Input:    arr = [0, 0, 0]
Input:    ops = ["1", "1"]
Expected: "110"
```

**Case 3**

```
Input:    arr = [1, 1, 1]
Input:    ops = ["2 1", "2 2"]
Expected: "100"
```

**Case 4**

```
Input:    arr = [1, 1, 1]
Input:    ops = ["1", "1"]
Expected: "111"
```

**Case 5**

```
Input:    arr = [1, 0, 1]
Input:    ops = ["2 0", "1", "1"]
Expected: "111"
```

**Case 6**

```
Input:    arr = [0, 1, 0]
Input:    ops = []
Expected: "010"
```

**Case 7**

```
Input:    arr = [0]
Input:    ops = ["1", "2 0", "1"]
Expected: "1"
```
