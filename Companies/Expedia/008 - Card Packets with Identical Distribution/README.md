# Card Packets with Identical Distribution

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | MEDIUM |
| Topics | MATH, GREEDY |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/69ff9cc5574d87bc49006f97/practice?questionId=69ff9cd5574d87bc49006f98 |

## Problem

A trading card company packages sports cards by type into identical packets. 

Given an integer array `cardTypes` where `cardTypes[i]` represents the current inventory count of card type `i`, determine the **minimum** total number of additional cards required so that there exists an integer `p >= 2` satisfying the following condition:

* For every card type, the final count is divisible by `p`.

Equivalently, after adding cards, each card type can be split evenly into exactly `p` packets with no leftover cards.

**Constraints:**
- 1 ≤ `cardTypes.length` ≤ 10<sup>5</sup>
- 1 ≤ `cardTypes[i]` ≤ 500

**Example 1:**
> **Input:** cardTypes = [4, 7, 5, 11, 15]
> **Output:** 4
> **Explanation:** Creating 2 packets requires adding 0 + 1 + 1 + 1 + 1 = 4 cards, resulting in [4, 8, 6, 12, 16], all divisible by 2. Creating 3 packets would require 6 additional cards. After checking all valid packet counts, the minimum is 4.

**Example 2:**
> **Input:** cardTypes = [3, 8, 7, 6, 4]
> **Output:** 2

**Example 3:**
> **Input:** cardTypes = [4, 8, 12]
> **Output:** 0

## Signature

```java
public int cardPackets(int[] cardTypes)
```

## Test cases

**Case 1**

```
Input:    cardTypes = [4, 7, 5, 11, 15]
Expected: 4
```

**Case 2**

```
Input:    cardTypes = [3, 8, 7, 6, 4]
Expected: 2
```

**Case 3**

```
Input:    cardTypes = [4, 8, 12]
Expected: 0
```

**Case 4**

```
Input:    cardTypes = [7, 11, 13]
Expected: 3
```

**Case 5**

```
Input:    cardTypes = [3, 9, 15, 4]
Expected: 2
```

**Case 6**

```
Input:    cardTypes = [5, 10, 15, 19]
Expected: 1
```

**Case 7**

```
Input:    cardTypes = [7, 14, 21, 27]
Expected: 1
```

**Case 8**

```
Input:    cardTypes = [1]
Expected: 1
```
