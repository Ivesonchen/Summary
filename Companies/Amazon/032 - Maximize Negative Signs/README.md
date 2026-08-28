# Maximize Negative Signs

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | HEAP |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a4d3262a9ed767fa215432/practice?questionId=67a4d4ca2a9ed767fa215433 |

## Problem

Given a sequence of *n* natural numbers `$$a_1, a_2, ..., a_n$$`, you are to assign a sign ("+" or "-") to each `$$a_i$$` such that the cumulative sum of the signed `$$a_1 + a_2 + ... + a_i$$` remains positive for each `$$i$$` in `$$1 ≤ i ≤ n$$`. Your task is to maximize the number of assigned negative signs, while still satisfying the above condition.

**Constraints:**

- `$$1 ≤ n ≤ 100000$$`
- `$$1 ≤ a_i ≤ 10^9$$`

**Example 1:**  
> **Input:** arr = [3, 2, 1, 1, 1, 1] 
> **Output:** 4 
> **Explanation:** In the given example, an optimal way to assign the signs could be: "+3", "+2", "-1", "-1", "-1", "-1". This assignment keeps all prefix sums positive, while still maximizing the number of negative signs.

**Example 2:**  
> **Input:** arr = [5, 4, 3, 2, 1]
> **Output:** 3

**Example 3:**  
> **Input:** arr = [10, 1, 1, 1, 1]
> **Output:** 4

## Signature

```java
public int maximizeNegativeSigns(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [3, 2, 1, 1, 1, 1]
Expected: 4
```

**Case 2**

```
Input:    arr = [5, 4, 3, 2, 1]
Expected: 3
```

**Case 3**

```
Input:    arr = [10, 1, 1, 1, 1]
Expected: 4
```

**Case 4**

```
Input:    arr = [1, 1, 1, 1, 1]
Expected: 2
```

**Case 5**

```
Input:    arr = [7, 2, 3, 1, 1]
Expected: 4
```

**Case 6**

```
Input:    arr = [1, 1000000000, 1, 1, 1]
Expected: 3
```

**Case 7**

```
Input:    arr = [100, 50, 30, 20, 10]
Expected: 3
```
