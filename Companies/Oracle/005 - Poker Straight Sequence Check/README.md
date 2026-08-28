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
