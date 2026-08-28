# Minimum Coin Combination Counts

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/69646161b481f959f9e384ec/practice?questionId=69646297b481f959f9e384ee |

## Problem

*(This question is a variation of the LeetCode question [322. Coin Change](https://leetcode.com/problems/coin-change/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an array coins containing **distinct** positive integers, where each element represents the denomination of a coin type. You also have an integer target, representing the desired amount to assemble. There is an **unlimited supply** of each coin type.

Return an array `counts` of length equal to the provided `coins` array, where `counts[i]` is the number of coins of denomination `coins[i]` used in a solution that forms the target using the **minimum** total number of coins.

If it is impossible to form a target using the given coin denominations, return an empty array.

**Constraints:**

* 1 ≤ `coins.length` ≤ 12
* 1 ≤ `coins[i]` ≤ 10⁴
* 0 ≤ `target` ≤ 10⁶
* All values in coins are distinct.

**Example 1:**

> **Input:** coins = [1, 2, 5], target = 11
> **Output:** [1, 0, 2]
> **Explanation:** You can use two $5 coins and one $1 coin to form $11. 

**Example 2:**

> **Input:** coins = [2], target = 3
> **Output:** []

**Example 3:**

> **Input:** coins = [1], target = 0
> **Output:** [0]

## Signature

```java
public List<Integer> minCoinCounts(List<Integer> coins, int target)
```

## Test cases

**Case 1**

```
Input:    coins = [1, 2, 5]
Input:    target = 11
Expected: [1, 0, 2]
```

**Case 2**

```
Input:    coins = [2]
Input:    target = 3
Expected: []
```

**Case 3**

```
Input:    coins = [1]
Input:    target = 0
Expected: [0]
```

**Case 4**

```
Input:    coins = [5, 1, 2]
Input:    target = 11
Expected: [2, 1, 0]
```

**Case 5**

```
Input:    coins = [1, 3, 4]
Input:    target = 100
Expected: [0, 0, 25]
```

**Case 6**

```
Input:    coins = [7]
Input:    target = 14
Expected: [2]
```

**Case 7**

```
Input:    coins = [6, 10, 15]
Input:    target = 7
Expected: []
```
