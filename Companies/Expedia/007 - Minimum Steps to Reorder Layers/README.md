# Minimum Steps to Reorder Layers

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | EASY |
| Topics | ARRAY, GREEDY |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/69fff422574d87bc4900732e/practice?questionId=69fff432574d87bc4900732f |

## Problem

You are given two integer arrays `current` and `desired`, both of length `n`, representing two orderings of the same `n` neural network layers. 

Starting from the arrangement `current`, you may repeatedly perform the following operation: Remove the last layer of the array and insert it at any position in the remaining array, including the beginning or the end. 

Return the **minimum** number of operations required to transform `current` into `desired`. It is guaranteed that `desired` is always reachable.

**Constraints:**
- 1 ≤ `n` ≤ 2 × 10<sup>5</sup>
- `current` and `desired` contain the same `n` distinct integers.

**Example 1:**
> **Input:** current = [2, 1, 3, 5, 4], desired = [2, 4, 1, 5, 3]
> **Output:** 2
> **Explanation:** Remove 4 (the last layer) and insert it before 1 to get [2, 4, 1, 3, 5]. Then remove 5 and insert it after 1 to get [2, 4, 1, 5, 3]. 

**Example 2:**
> **Input:** current = [1, 2, 3], desired = [1, 2, 3]
> **Output:** 0

**Example 3:**
> **Input:** current = [1, 5, 2, 3, 4], desired = [1, 2, 3, 4, 5]
> **Output:** 3

## Signature

```java
public int getMinSteps(int[] current, int[] desired)
```

## Test cases

**Case 1**

```
Input:    current = [2, 1, 3, 5, 4]
Input:    desired = [2, 4, 1, 5, 3]
Expected: 2
```

**Case 2**

```
Input:    current = [1, 2, 3]
Input:    desired = [1, 2, 3]
Expected: 0
```

**Case 3**

```
Input:    current = [1, 5, 2, 3, 4]
Input:    desired = [1, 2, 3, 4, 5]
Expected: 3
```

**Case 4**

```
Input:    current = [1, 2, 3, 4]
Input:    desired = [4, 3, 2, 1]
Expected: 3
```

**Case 5**

```
Input:    current = [1, 2, 100, 3, 4, 5, 6, 7, 8, 9]
Input:    desired = [1, 2, 3, 4, 5, 6, 7, 8, 9, 100]
Expected: 7
```

**Case 6**

```
Input:    current = [7, 14, 21, 28, 35, 42, 49]
Input:    desired = [7, 14, 21, 28, 49, 35, 42]
Expected: 1
```

**Case 7**

```
Input:    current = [5]
Input:    desired = [5]
Expected: 0
```

**Case 8**

```
Input:    current = [1, 2, 3, 4, 5]
Input:    desired = [1, 2, 3, 5, 4]
Expected: 1
```
