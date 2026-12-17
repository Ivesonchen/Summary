# Poker Straight Sequence Check

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | EASY |
| Topics | ARRAY, MATH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/68fd5b9347bea664c0bba366/practice?questionId=68fd5b9d47bea664c0bba367 |

## Problem

Given a deck of standard playing cards, you randomly draw **five** cards. You are required to determine if these five cards can form a **straight** (a sequence of five consecutive values, regardless of suit). For this problem:

- Card values are given as strings, each being one of:  `"A"`, `"2"`, `"3"`, …, `"10"`, `"J"`, `"Q"`, `"K"`
- Ace (`"A"`) can be treated as either `1` or `14`, but not both.
- Input contains no duplicates.
- The order of cards does not matter.

Return `true` if these cards can form a straight; otherwise, return `false`.

**Constraints**
* `cards.length` is always 5
* All cards are distinct.

**Example 1:**

> **Input:** cards = ["2", "3", "4", "5", "6"]
> **Output:** true
> **Explanation:** These cards form a consecutive sequence.

**Example 2:**
> **Input:** cards = ["10", "J", "Q", "K", "A"]
> **Output:** true

**Example 3:**
> **Input:** cards = ["A", "2", "3", "4", "5"]
> **Output:** true

## 推荐算法

**把 A 分别作为低点和高点，排序后检查相邻差值**

顺子只看点数，排序后相邻四个差都必须是 1。A 有两种合法取值，每轮只用其中一种，就能接受 A 到 5 和 10 到 A，同时拒绝从 K 经 A 绕到 2 的组合。

固定五张牌，至多排序两次，时间 O(1)，保存点数的空间 O(1)。

## 伪代码

```text
把数字牌转为点数，J、Q、K 分别记为 11、12、13，先把 A 记为 1
将五个点数升序排列，检查所有相邻差
    若每一对都相差 1，返回真
若首轮失败且没有 A，返回假
否则把 A 改当 14，重新排序并返回相邻差是否全为 1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean isStraight(String[] cards) {
        int[] values = new int[5];
        for (int i = 0; i < 5; i++) {
            values[i] = mapCard(cards[i], false); // Ace as 1
        }

        if (checkStraight(values)) {
            return true;
        }

        boolean hasAce = false;
        for (String c : cards) {
            if (c.equals("A")) {
                hasAce = true;
            }
        }

        if (hasAce) {
            int[] valuesHighA = new int[5];
            for (int i = 0; i < 5; i++) {
                valuesHighA[i] = mapCard(cards[i], true); // Ace as 14
            }
            if (checkStraight(valuesHighA)) {
                return true;
            }
        }

        return false;
    }

    private int mapCard(String card, boolean aceHigh) {
        if (card.equals("A")) {
            return aceHigh ? 14 : 1;
        }
        if (card.equals("J")) {
            return 11;
        }
        if (card.equals("Q")) {
            return 12;
        }
        if (card.equals("K")) {
            return 13;
        }
        return Integer.parseInt(card);
    }

    private boolean checkStraight(int[] arr) {
        Arrays.sort(arr);
        for (int i = 1; i < 5; i++) {
            int diff = arr[i] - arr[i - 1];
            if (diff != 1) {
                return false;
            }
        }
        return true;
    }
}
```

## Signature

```java
public boolean isStraight(String[] cards)
```

## Test cases

**Case 1**

```
Input:    cards = ["2", "3", "4", "5", "6"]
Expected: true
```

**Case 2**

```
Input:    cards = ["3", "5", "6", "7", "9"]
Expected: false
```

**Case 3**

```
Input:    cards = ["10", "J", "Q", "K", "A"]
Expected: true
```

**Case 4**

```
Input:    cards = ["A", "2", "3", "4", "5"]
Expected: true
```

**Case 5**

```
Input:    cards = ["A", "4", "5", "6", "7"]
Expected: false
```

**Case 6**

```
Input:    cards = ["7", "8", "9", "10", "Q"]
Expected: false
```

**Case 7**

```
Input:    cards = ["K", "A", "Q", "10", "J"]
Expected: true
```

**Case 8**

```
Input:    cards = ["2", "A", "K", "Q", "5"]
Expected: false
```
