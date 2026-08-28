# Find Common Free Days

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY, PREFIX_SUM |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/680fba682590daeb41a329b4/practice?questionId=680fc0442590daeb41a329b8 |

## Problem

Given a list of time blocks `[person_id, start_day, end_day]` where each block indicates a person's busy days (inclusive), generate an array of days where all people are free.

Each `person_id` is used only to group intervals for the same person, which should be merged accordingly. Days are **1-indexed**, meaning the count starts from day 1.

Find all days when **everyone is simultaneously available**.

**Example 1:** 
> **Input:** intervals = [[1, 1, 2], [1, 4, 5]]
> **Output:** [3]
> **Explanation:** Person 1 is busy on days [1, 2] and [4, 5]. Therefore, free days should be [3].  

**Example 2:** 
> **Input:** intervals = [[1, 1, 3], [2, 2, 4], [3, 3, 5]]
> **Output:** []

**Example 3:** 
> **Input:** intervals = [[1, 1, 2], [2, 3, 4], [3, 5, 6]]
> **Output:** []

## Signature

```java
public int[] everyoneAvailable(int[][] blocks)
```

## Test cases

**Case 1**

```
Input:    blocks = [[1, 1, 2], [1, 4, 5]]
Expected: [3]
```

**Case 2**

```
Input:    blocks = [[1, 1, 3], [2, 2, 4], [3, 3, 5]]
Expected: []
```

**Case 3**

```
Input:    blocks = [[1, 1, 2], [2, 3, 4], [3, 5, 6]]
Expected: []
```
