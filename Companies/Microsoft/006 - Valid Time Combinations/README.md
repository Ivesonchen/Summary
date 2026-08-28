# Valid Time Combinations

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING, DEPTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6796b99ab10bc587828f27af/practice?questionId=6796ba03b10bc587828f27b0 |

## Problem

Given four integers A, B, C, and D representing digits, determine the number of valid times that can be displayed on a 24-hour digital clock using each digit exactly once, where the valid time range spans from "00:00" to "23:59".

**Constraints:**
- A, B, C, and D are integers within the range [0, 9].

**Example 1:**
> **Input:** A = 1, B = 8, C = 3, D = 2 
**Output:** 6 
**Explanation:** The valid times are "12:38", "13:28", "18:23", "18:32", "21:38", and "23:18".

**Example 2:**
> **Input:** A = 2, B = 3, C = 3, D = 2 
**Output:** 3 
**Explanation:** The valid times are "22:33", "23:23", and "23:32".

**Example 3:**
> **Input:** A = 6, B = 2, C = 4, D = 7 
**Output:** 0

## Signature

```java
public int validTime(int a, int b, int c, int d)
```

## Test cases

**Case 1**

```
Input:    a = 1
Input:    b = 8
Input:    c = 3
Input:    d = 2
Expected: 6
```

**Case 2**

```
Input:    a = 2
Input:    b = 3
Input:    c = 3
Input:    d = 2
Expected: 3
```

**Case 3**

```
Input:    a = 6
Input:    b = 2
Input:    c = 7
Input:    d = 7
Expected: 0
```

**Case 4**

```
Input:    a = 1
Input:    b = 1
Input:    c = 1
Input:    d = 2
Expected: 4
```

**Case 5**

```
Input:    a = 2
Input:    b = 3
Input:    c = 5
Input:    d = 9
Expected: 1
```
