# Build Smallest Number 

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | STRING, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68dd8357fb98b196fa54054a/practice?questionId=68dd8441fb98b196fa54054b |

## Problem

Given an array of single-digit integers `digits`, your task is to use all elements of `digits` exactly once to form the **smallest possible non-negative integer** by concatenating the digits in any order.

* The result must be returned as a string and should not contain any leading zeros unless the result itself is `"0"`.
* You must use every digit from `digits` exactly once.

**Constraints:**

* `$$1$$` ≤ `digits.length` ≤ `$$100$$`
* `$$0$$` ≤ `digits[i]` ≤ `$$9$$`

**Example 1:**

> **Input:** digits = [8, 7, 1]
> **Output:** "178"
> **Explanation:** Concatenating the digits in ascending order gives "178", which is the smallest possible positive number.

**Example 2:**

> **Input:** digits = [0, 4, 0]
> **Output:** "4"

**Example 3:**

> **Input:** digits = [9, 1, 3, 9, 0, 0, 5]
> **Output:** "13599"

## Signature

```java
public String smallestNumber(int[] digits)
```

## Test cases

**Case 1**

```
Input:    digits = [8, 7, 1]
Expected: "178"
```

**Case 2**

```
Input:    digits = [0, 4, 0]
Expected: "4"
```

**Case 3**

```
Input:    digits = [9, 1, 3, 9, 0, 0, 5]
Expected: "13599"
```

**Case 4**

```
Input:    digits = [4, 7, 4, 0, 3, 4, 0, 9, 1]
Expected: "1344479"
```

**Case 5**

```
Input:    digits = [0, 0, 0]
Expected: "0"
```

**Case 6**

```
Input:    digits = [1, 2, 3, 4, 5]
Expected: "12345"
```

**Case 7**

```
Input:    digits = [0, 1, 0, 0]
Expected: "1"
```
