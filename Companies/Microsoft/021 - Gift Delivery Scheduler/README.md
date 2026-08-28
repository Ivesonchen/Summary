# Gift Delivery Scheduler

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | HEAP, GREEDY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67fc81bc216af53465a72220/practice?questionId=67fda0b6d2adf72ba62b0ed9 |

## Problem

Given a two-dimensional array `intervals`, where each element `[start, end]` specifies the hours during which an employee (gift recipient) is available, within the range of `9:00` to `17:00`. You are provided with `n` delivery agents to schedule the gift deliveries.

* A delivery can only be made when the employee is present in the office.
* Each delivery takes exactly one hour.
* Up to `n` deliveries can take place simultaneously at any given hour. 
* If any deliveries remain after `17:00`, deliveries will continue on the next day, with the same availability constraints.

Return the clock hour (for example, 10 for `10:00`, 14 for `14:00`) at which all deliveries are completed on the final day, ignoring the actual day number.

**Constraints:**
- Each interval `[start, end]` is within [9, 17].
- 1 ≤ `intervals.length` ≤ 100
- 1 ≤ `n` ≤ 100

**Example 1:**
> **Input:** intervals = [[9, 10], [11, 15], [9, 17]], n = 2 
> **Output:** 12 
> **Explanation:** The delivery schedule is as follows:
> - At hour 9, deliver to employees [9, 10] and [9, 17] (2 parallel deliveries), they finish at hour 10.  
> - At hour 11, deliver to the remaining employee [11, 15], this finishes at hour 12. 

**Example 2:**
> **Input:** intervals = [[9, 10], [9, 10], [9, 10]], n = 1 
> **Output:** 10 
> **Explanation:** The gifts will be delivered on the third day at 10:00.

**Example 3:**
> **Input:** intervals = [[9, 12], [13, 17]], n = 2 
> **Output:** 14

## Signature

```java
public int giftDeliveryScheduler(int[][] intervals, int n)
```

## Test cases

**Case 1**

```
Input:    intervals = [[9, 10], [11, 15], [9, 17]]
Input:    n = 2
Expected: 12
```

**Case 2**

```
Input:    intervals = [[9, 10], [9, 10], [9, 10]]
Input:    n = 1
Expected: 10
```

**Case 3**

```
Input:    intervals = [[9, 12], [13, 17]]
Input:    n = 2
Expected: 14
```

**Case 4**

```
Input:    intervals = [[9, 12], [9, 12], [10, 12]]
Input:    n = 2
Expected: 11
```

**Case 5**

```
Input:    intervals = [[9, 17], [9, 17], [9, 17], [9, 17], [9, 17]]
Input:    n = 2
Expected: 12
```

**Case 6**

```
Input:    intervals = [[9, 12], [9, 12], [9, 12], [12, 15], [12, 15]]
Input:    n = 2
Expected: 13
```

**Case 7**

```
Input:    intervals = [[9, 10], [10, 11], [15, 17], [15, 17]]
Input:    n = 1
Expected: 17
```

**Case 8**

```
Input:    intervals = [[9, 12], [9, 12], [13, 14]]
Input:    n = 5
Expected: 14
```
