# Minimum Coins to Form All Amounts

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | GREEDY, BINARY_SEARCH |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67803a256fee41e51af73ddb/practice?questionId=67803efe6fee41e51af73ddc |

## Problem

You are given an array of coin denominations and an integer `max`, and you are asked to form every integer amount from 1 up to `max` using these coins.

Find the **minimal** number of coins used while still being able to create every value in the range `[1, max]`. Return `-1` if these coin denominations cannot form any amount in that range.

**Constraints:**
- `$$1 \leq \text{max} \leq 10^5$$`.
- Coin denominations are positive integers.

**Example 1:**

>  **Input:** coins = [1, 2, 5], max = 11
> **Output:** 5
> **Explanation:** With a total of 5 coins (at least 1 $1 coin, 2 $2 coins, and 2 $5 coins), we can cover all amounts from 1 to 11. 
> - $1: 1 * $1 
> - $2: 1 * $2
> - $3: 1 * $1 + 1 * $2
> - $4: 2 * $2
> - $5: 1 * $1 + 2 * $2 
> - $6: 1 * $5 + 1 * $1
> - $7: 1 * $5 + 1 * $2
> - $8: 1 * $1 + 1 * $2 + 1 * $5
> - $9: 1 * $5 + 2 * $2
> - $10: 2 * $5
> - $11: 2 * $5 + 1 * $1 
> 
> Across all these amounts, we only need 5 coins in total.

**Example 2:**
> **Input:** coins = [1, 3, 4], max = 6
**Output:** 4

**Example 3:**
> **Input:** coins = [2, 5], max = 10
**Output:** -1

## Signature

```java
public int findMinimalCoins(int[] coins, int max)
```

## Test cases

**Case 1**

```
Input:    coins = [1, 2, 5]
Input:    max = 11
Expected: 5
```

**Case 2**

```
Input:    coins = [1, 3, 4]
Input:    max = 6
Expected: 4
```

**Case 3**

```
Input:    coins = [2, 5]
Input:    max = 10
Expected: -1
```

**Case 4**

```
Input:    coins = [1, 2, 5, 10]
Input:    max = 27
Expected: 6
```

**Case 5**

```
Input:    coins = [1]
Input:    max = 1
Expected: 1
```

**Case 6**

```
Input:    coins = [1, 2, 4, 8, 16]
Input:    max = 63
Expected: 7
```

**Case 7**

```
Input:    coins = [1, 5, 10, 25]
Input:    max = 100
Expected: 10
```

**Case 8**

```
Input:    coins = [1, 3, 7]
Input:    max = 20
Expected: 6
```
