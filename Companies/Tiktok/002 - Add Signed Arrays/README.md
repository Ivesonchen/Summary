# Add Signed Arrays

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | EASY |
| Topics | STRING, MATH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/6862ec86eb0810914237aaef/practice?questionId=6862ed30eb0810914237aaf3 |

## Problem

Given two character arrays, each representing a signed base-10 integer (with an optional leading `'-'` for negative values), write a function that parses each array into its corresponding integer and returns the sum of these two integers.

**Constraints:**

* Each input array length is between 1 and 4.
* Parsed values are within \[-100, 100].
* Valid characters are `'0'` - `'9'` and an optional leading `'-'`.

**Example 1:**
> **Input:** num1 = \["1","2"], num2 = \["5"]
> **Output:** 17
> **Explanation:** 12 + 5 = 17.

**Example 2:**
> **Input:** num1 = \["-","1","0"], num2 = \["4"]
> **Output:** -6

**Example 3:**
> **Input:** num1 = \["0"], num2 = \["0"]
> **Output:** 0

## Signature

```java
public int addSignedArrays(char[] num1, char[] num2)
```

## Test cases

**Case 1**

```
Input:    num1 = ["1", "2"]
Input:    num2 = ["5"]
Expected: 17
```

**Case 2**

```
Input:    num1 = ["-", "1", "0"]
Input:    num2 = ["4"]
Expected: -6
```

**Case 3**

```
Input:    num1 = ["0"]
Input:    num2 = ["0"]
Expected: 0
```

**Case 4**

```
Input:    num1 = ["-", "2", "5"]
Input:    num2 = ["-", "3", "0"]
Expected: -55
```

**Case 5**

```
Input:    num1 = ["9", "9"]
Input:    num2 = ["-", "1", "0", "0"]
Expected: -1
```
