# Find Eligible Order Sequence

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | HARD |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/678439bb0e1dbb6a0938577c/practice?questionId=67843d1e0e1dbb6a0938577d |

## Problem

A restaurant chef processes food orders in a specific sequence. The orders are represented as an array of unique integers named `orderIds`. The chef processes one eligible `orderId` at a time and removes it from the array once it is processed.

An `orderId` is considered **eligible** if it meets the following conditions:  

- If it is the first element, it must be greater than its right neighbor.  
- If it is the last element, it must be greater than its left neighbor.  
- If it is any other element, it must be greater than both its immediate left and right neighbors.

If multiple `orderIds` are eligible, the chef processes the **smallest** `orderId` first. This process continues until all orders are processed. Return the sequence in which the orders are processed.

**Constraints:**
- 1 <= `orderIds.length` <= `$$10^5$$`
- 1 <= `orderIds[i]` <= `$$10^5$$`
- All `orderIds` are unique.

**Example 1:**
> **Input:** orderIds = [3,1,5,4,2]
>**Output:** [3,5,4,2,1]
>**Explanation:**
> - Initially, orders 3 and 5 are eligible (greater than their neighbors). Since 3 < 5, process 3, remaining: [1,5,4,2].
> - Only order 5 is eligible. Process 5, remaining: [1,4,2].
> - Only order 4 is eligible. Process 4, remaining: [1,2].  
> - Only order 2 is eligible. Process 2, remaining: [1].  
> - Finally, process order 1.

**Example 2:**
> **Input:** orderIds = [1,5,3,4,2]
**Output:** [4,5,3,2,1]

**Example 3:**
> **Input:** orderIds = [20,30,50,70,12,40,5,10]
**Output:** [10,40,70,50,30,20,12,5]

## Signature

```java
public List<Integer> process(List<Integer> orders)
```

## Test cases

**Case 1**

```
Input:    orders = [3, 1, 5, 4, 2]
Expected: [3, 5, 4, 2, 1]
```

**Case 2**

```
Input:    orders = [1, 5, 3, 4, 2]
Expected: [4, 5, 3, 2, 1]
```

**Case 3**

```
Input:    orders = [20, 30, 50, 70, 12, 40, 5, 10]
Expected: [10, 40, 70, 50, 30, 20, 12, 5]
```

**Case 4**

```
Input:    orders = [1, 2, 3, 4, 5]
Expected: [5, 4, 3, 2, 1]
```

**Case 5**

```
Input:    orders = [30, 10, 70, 40, 20, 50, 15, 16]
Expected: [16, 30, 50, 70, 40, 20, 15, 10]
```
