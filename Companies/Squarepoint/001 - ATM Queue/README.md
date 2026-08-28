# ATM Queue

| Field | Value |
| --- | --- |
| Company | Squarepoint |
| Difficulty | EASY |
| Topics | QUEUE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/squarepoint/coding-questions/69bf14e321f6ab4226963da1/practice?questionId=69bf17cc21f6ab4226963dc2 |

## Problem

There are `n` people standing in a queue at an ATM.

You are given an integer array `amounts`, where `amounts[i]` is the amount of money the `$$(i+1)^{\text{th}}$$` person wants to withdraw, and an integer `k`, which is the maximum amount the ATM allows in one turn.

During each turn, the person at the front of the queue withdraws **at most** `k` dollars. If they still need more money, they move to the back of the queue. Otherwise, they leave the queue permanently.

Return an array containing the order in which people leave the queue. Each person should be identified by their original **1-based** position.

**Constraints:**
- 1 ≤ `amounts.length` ≤ `$$10^3$$`
- 1 ≤ `amounts[i]` ≤ `$$10^5$$`
- 1 ≤ `k` ≤ `$$10^5$$`

**Example 1:**
> **Input:** amounts = [2, 7, 4], k = 3
> **Output:** [1, 3, 2]
> **Explanation:**
> - Person 1 needs only one turn, so they leave first.
> - Person 2 and person 3 both return to the back of the queue after partial withdrawals.
> - Person 3 finishes before person 2, so the final order is [1, 3, 2].

**Example 2:**
> **Input:** amounts = [5], k = 3
> **Output:** [1]

**Example 3:**
> **Input:** amounts = [1, 2, 3, 4, 5], k = 1
> **Output:** [1, 2, 3, 4, 5]

## Signature

```java
public List<Integer> atm_queue(List<Integer> amounts, int k)
```

## Test cases

**Case 1**

```
Input:    amounts = [2, 7, 4]
Input:    k = 3
Expected: [1, 3, 2]
```

**Case 2**

```
Input:    amounts = [5]
Input:    k = 3
Expected: [1]
```

**Case 3**

```
Input:    amounts = [1, 2, 3, 4, 5]
Input:    k = 1
Expected: [1, 2, 3, 4, 5]
```

**Case 4**

```
Input:    amounts = [6, 1, 8]
Input:    k = 3
Expected: [2, 1, 3]
```

**Case 5**

```
Input:    amounts = [8, 2, 8, 2]
Input:    k = 3
Expected: [2, 4, 1, 3]
```

**Case 6**

```
Input:    amounts = [3, 3, 3, 3]
Input:    k = 3
Expected: [1, 2, 3, 4]
```

**Case 7**

```
Input:    amounts = [2, 1, 4]
Input:    k = 10
Expected: [1, 2, 3]
```
