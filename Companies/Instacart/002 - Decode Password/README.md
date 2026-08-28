# Decode Password

| Field | Value |
| --- | --- |
| Company | Instacart |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/instacart/coding-questions/6884634c60cda5e06150289d/practice?questionId=6884635760cda5e06150289e |

## Problem

A security system hides a password character within a grid, with its exact location indicated by coordinates.

You are given a list of strings `text` that simulates the password board. The first element of `text` is a coordinate in the format `"[x, y]"`, where `x` and `y` are zero-based integers. Each subsequent element represents a row of the board, composed of uppercase English letters, listed from top to bottom.

The **origin** `(0, 0)` is at the **bottom-left corner** of the grid. The `x` axis increases to the right, and the `y` axis increases upwards.

Your task is to return the letter found at the specified coordinate on the password board.

**Constraints:**

* 1 ≤ `text.length` ≤ 1000
* All board rows have equal length, each between 1 and 1000.
* The coordinate `[x, y]` is always within the board boundaries.
* All characters in the board are uppercase English letters.

**Example 1:**

> **Input:** text = \["\[2, 3]", "ABCDEFG", "HIGKLMN", "OPQRSTU", "VWXYZAB"]
> **Output:** "C"
> **Explanation:** 
> ```
> [2, 3] 
> ABCDEFG 
> HIGKLMN 
> OPQRSTU 
> VWXYZAB 
> ```
> The board's bottom row is "VWXYZAB" (y = 0), so row y = 3 is "ABCDEFG". The character at column x = 2 is "C".

**Example 2:**

> **Input:** text = \["\[0, 0]", "ABCDEFG", "HIGKLMN", "OPQRSTU", "VWXYZAB"]
> **Output:** "V"

**Example 3:**

> **Input:** text = \["\[6, 3]", "ABCDEFG", "HIGKLMN", "OPQRSTU", "VWXYZAB"]
> **Output:** "G"

## Signature

```java
public String decode(String[] text)
```

## Test cases

**Case 1**

```
Input:    text = ["[2, 3]", "ABCDEFG", "HIGKLMN", "OPQRSTU", "VWXYZAB"]
Expected: "C"
```

**Case 2**

```
Input:    text = ["[0, 0]", "ABCDEFG", "HIGKLMN", "OPQRSTU", "VWXYZAB"]
Expected: "V"
```

**Case 3**

```
Input:    text = ["[6, 3]", "ABCDEFG", "HIGKLMN", "OPQRSTU", "VWXYZAB"]
Expected: "G"
```

**Case 4**

```
Input:    text = ["[4, 2]", "ABCDEFG", "HIGKLMN", "OPQRSTU", "VWXYZAB"]
Expected: "L"
```

**Case 5**

```
Input:    text = ["[3, 1]", "ABCDEFG", "HIGKLMN", "OPQRSTU", "VWXYZAB"]
Expected: "R"
```
