# Maximize Number With K Swaps

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | ONSITE, SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6854b9dcc201117d348a25d0/practice?questionId=6854bafdc201117d348a25d2 |

## Problem

Given a string `s` representing a positive integer and an integer `k`. You can perform an operation `k` times. In one operation, you can choose any digit in `s` that is not "5" and replace it with "5".

Your task is to find the largest possible number that can be obtained by performing **exactly** `k` such operations. If it's impossible to perform exactly `k` operations (for example, if `k` is greater than the number of non-"5" digits), return an empty string.

**Constraints:**
*   1 ≤ `s.length` ≤ 1000
* 0 ≤ `k`  ≤ 1000.
*   String `s` consists only of digits (`'0'` - `'9'`) and does not have leading zeros.

**Example 1:**
> **Input:** s = "165232", k = 3
**Output:** "565552"
**Explanation:** The maximum number we can achieve by replacing 3 numbers with 5 is "565552",  all other alternative plans result in smaller numbers.

**Example 2:**
> **Input:** s = "183955", k = 3
**Output:** "585555"

**Example 3:**
> **Input:** s = "5567855", k = 4
**Output:** ""

## Signature

```java
public String maximizeNumberWithKSwaps(String s, int k)
```

## Test cases

**Case 1**

```
Input:    s = "165232"
Input:    k = 3
Expected: "565552"
```

**Case 2**

```
Input:    s = "183955"
Input:    k = 3
Expected: "585555"
```

**Case 3**

```
Input:    s = "5567855"
Input:    k = 4
Expected: ""
```

**Case 4**

```
Input:    s = "987"
Input:    k = 2
Expected: "955"
```

**Case 5**

```
Input:    s = "123"
Input:    k = 0
Expected: "123"
```
