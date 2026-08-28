# Coins and Energy

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a4ffdd9665efda9311f57f1/practice?questionId=6a4ffdfb665efda9311f57f2 |

## Problem

Alex visits `n` houses arranged in a line, starting at house `0` with `initialEnergy` energy. Each house `i` offers `energy[i]` energy and `coins[i]` coins.

Alex must visit the houses in order without skipping and may stop at any house. When visiting a house, Alex must choose **exactly one** of:

- Collect `energy[i]`, adding it to the current energy.
- Collect `coins[i]`, adding it to the total coins.

After collecting from the current house, Alex may stop or move to the next house. Moving from one house to the next costs `1` energy. Alex's energy must never become negative.

Return the **maximum** total coins Alex can collect.

**Constraints:**
- 1 ≤ `n` ≤ 1000
- `energy.length == coins.length == n`
- 0 ≤ `initialEnergy` ≤ 10<sup>9</sup>
- 0 ≤ `energy[i]`, `coins[i]` ≤ 1000

**Example 1:**
> **Input:** initialEnergy = 0, energy = [2, 1, 1], coins = [11, 5, 7]
> **Output:** 12
> **Explanation:** An optimal path is:
> - House 0: collect energy[0] = 2. Energy = 2, coins = 0.
> - House 1 (cost 1): collect coins[1] = 5. Energy = 1, coins = 5.
> - House 2 (cost 1): collect coins[2] = 7. Energy = 0, coins = 12.
>
> Taking coins at house 0 would leave energy = 0, making it impossible to reach house 1. That path would collect only 11 coins, which is less than 12.

**Example 2:**
> **Input:** initialEnergy = 10, energy = [1, 1, 1], coins = [3, 4, 5]
> **Output:** 12

**Example 3:**
> **Input:** initialEnergy = 0, energy = [2, 2, 0, 0], coins = [1, 1, 10, 20]
> **Output:** 30

## Signature

```java
public int getRich(int initialEnergy, int[] energy, int[] coins)
```

## Test cases

**Case 1**

```
Input:    initialEnergy = 0
Input:    energy = [2, 1, 1]
Input:    coins = [11, 5, 7]
Expected: 12
```

**Case 2**

```
Input:    initialEnergy = 10
Input:    energy = [1, 1, 1]
Input:    coins = [3, 4, 5]
Expected: 12
```

**Case 3**

```
Input:    initialEnergy = 1
Input:    energy = [0, 3, 0, 0]
Input:    coins = [2, 100, 4, 5]
Expected: 102
```

**Case 4**

```
Input:    initialEnergy = 0
Input:    energy = [2, 2, 0, 0]
Input:    coins = [1, 1, 10, 20]
Expected: 30
```

**Case 5**

```
Input:    initialEnergy = 1
Input:    energy = [3, 5]
Input:    coins = [10, 20]
Expected: 30
```

**Case 6**

```
Input:    initialEnergy = 0
Input:    energy = [3]
Input:    coins = [7]
Expected: 7
```

**Case 7**

```
Input:    initialEnergy = 0
Input:    energy = [0, 5, 5]
Input:    coins = [3, 10, 10]
Expected: 3
```
