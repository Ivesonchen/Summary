# Poker Hand Game Checker

| Field | Value |
| --- | --- |
| Company | Scaleai |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/scaleai/coding-questions/695d6a6368e2c0dd046c4aff/practice?questionId=695d6a6a68e2c0dd046c4b00 |

## Problem

You are given a `hand` of exactly 5 cards drawn from a standard 52-card deck. Each card is described by a string in the format: `"<RANK> of <SUIT>"`, where `<RANK>` is one of `"2"` to `"10"`, `"J"`, `"Q"`, `"K"`, or `"A"`, and `<SUIT>` is one of `"hearts"`, `"diamonds"`, `"clubs"`, or `"spades"`.

A `hand` is considered valid if it matches **at least one** of the following classic poker patterns:

* **Royal Flush**: The cards are `"10"`, `"J"`, `"Q"`, `"K"`, `"A"` and all share the same suit.
* **Straight Flush**: Five cards with consecutive ranks and the same suit (other than Royal Flush).
* **Four of a Kind**: Four cards share the same rank, plus any fifth card.
* **Full House**: Three cards share the same rank, and the remaining two cards share another rank.
* **Flush**: All five cards share the same suit, but do not form a straight.
* **Straight**: Five cards with consecutive ranks, regardless of suit. The Ace may be treated as either the lowest or highest rank for this pattern (so `"A-2-3-4-5"` and `"10-J-Q-K-A"` are both valid straights).

All cards in the hand are **distinct**, and there are **no Jokers or wildcards**.

Return `true` if the hand is valid by these rules, or `false` otherwise.

**Constraints:**

* The list `hand` contains exactly 5 cards.
* Each string in `hand` is a valid, unique card as described above.

**Example 1:**
> **Input:** hand = ["10 of spades", "J of spades", "Q of spades", "K of spades", "A of spades"]
> **Output:** true
> **Explanation:** All cards are spades and form the sequence "10-J-Q-K-A", which is a Royal Flush.

**Example 2:**
> **Input:** hand = ["3 of hearts", "3 of spades", "3 of clubs", "3 of diamonds", "6 of spades"]
> **Output:** true

**Example 3:**
> **Input:** hand = ["K of hearts", "K of diamonds", "K of spades", "7 of clubs", "7 of hearts"]
> **Output:** true

## 推荐算法

**分开检查花色、连续点数和重复点数的组合**

只需判断是否命中一种牌型，不用比较牌型大小。同花顺和皇家同花顺已经包含在同花或顺子的判断里。其余能通过的重复点数组合只有四张同点和三带二，一对、两对或单独三张都不够。

固定五张牌，排序的元素数和计数表大小都不超过 5，时间 O(1)，空间 O(1)。

## 伪代码

```text
若不是五张牌，返回假
逐张拆出点数和花色
    把 J、Q、K、A 映射成 11、12、13、14，统计各点数的张数
若五张花色相同，返回真
把点数从小到大排列，若相邻都差 1，返回真
若排序结果为 [2,3,4,5,14]，把 A 当作 1，也返回真
若某点数有四张，或同时存在三张一组和两张一组，返回真
其余情况返回假
```

## Solution

```java
import java.util.*;

public class Solution {
    public boolean isValidHand(List<String> hand) {
        if (hand.size() != 5) {
            return false;
        }

        List<Integer> ranks = new ArrayList<>();
        List<String> suits = new ArrayList<>();

        for (String card : hand) {
            String[] parts = card.split(" of ");
            ranks.add(getRankValue(parts[0]));
            suits.add(parts[1]);
        }

        // Check patterns
        boolean isFlush = checkFlush(suits);
        boolean isStraight = checkStraight(ranks);
        Map<Integer, Integer> rankCount = getRankCount(ranks);

        // Straight
        if (isStraight) {
            // If it's a straight, check if it's also a special flush case
            if (isFlush) {
                // Royal Flush: flush + straight with Ace and 10
                if (ranks.contains(14) && ranks.contains(10)) {
                    return true;
                }
                // Straight Flush: flush + straight
                return true;
            }
            return true;
        }

        // Flush
        if (isFlush) {
            return true;
        }

        // Full House
        if (rankCount.containsValue(3) && rankCount.containsValue(2)) {
            return true;
        }

        // Four of a Kind
        if (rankCount.containsValue(4)) {
            return true;
        }

        return false;
    }

    private int getRankValue(String rank) {
        switch (rank) {
        case "A":
            return 14;
        case "K":
            return 13;
        case "Q":
            return 12;
        case "J":
            return 11;
        default:
            return Integer.parseInt(rank);
        }
    }

    private boolean checkFlush(List<String> suits) {
        String firstSuit = suits.get(0);
        for (String suit : suits) {
            if (!suit.equals(firstSuit)) {
                return false;
            }
        }
        return true;
    }

    private boolean checkStraight(List<Integer> ranks) {
        List<Integer> sorted = new ArrayList<>(ranks);
        Collections.sort(sorted);

        // Check normal consecutive sequence
        boolean isConsecutive = true;
        for (int i = 1; i < sorted.size(); i++) {
            if (sorted.get(i) != sorted.get(i - 1) + 1) {
                isConsecutive = false;
                break;
            }
        }

        if (isConsecutive) {
            return true;
        }

        // Check for A-2-3-4-5 (wheel straight)
        if (sorted.equals(Arrays.asList(2, 3, 4, 5, 14))) {
            return true;
        }

        return false;
    }

    private Map<Integer, Integer> getRankCount(List<Integer> ranks) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int rank : ranks) {
            if (!count.containsKey(rank)) {
                count.put(rank, 0);
            }
            count.put(rank, count.get(rank) + 1);
        }
        return count;
    }
}
```

## Signature

```java
public boolean isValidHand(List<String> hand)
```

## Test cases

**Case 1**

```
Input:    hand = ["10 of spades", "J of spades", "Q of spades", "K of spades", "A of spades"]
Expected: true
```

**Case 2**

```
Input:    hand = ["3 of hearts", "3 of spades", "3 of clubs", "3 of diamonds", "6 of spades"]
Expected: true
```

**Case 3**

```
Input:    hand = ["K of hearts", "K of diamonds", "K of spades", "7 of clubs", "7 of hearts"]
Expected: true
```

**Case 4**

```
Input:    hand = ["2 of diamonds", "5 of diamonds", "9 of diamonds", "J of diamonds", "K of diamonds"]
Expected: true
```

**Case 5**

```
Input:    hand = ["7 of hearts", "8 of clubs", "9 of diamonds", "10 of spades", "J of hearts"]
Expected: true
```

**Case 6**

```
Input:    hand = ["5 of clubs", "6 of clubs", "7 of clubs", "8 of clubs", "9 of clubs"]
Expected: true
```

**Case 7**

```
Input:    hand = ["A of spades", "2 of hearts", "3 of diamonds", "4 of clubs", "5 of spades"]
Expected: true
```

**Case 8**

```
Input:    hand = ["2 of clubs", "5 of spades", "8 of hearts", "J of diamonds", "K of spades"]
Expected: false
```

**Case 9**

```
Input:    hand = ["2 of clubs", "3 of spades", "4 of hearts"]
Expected: false
```
