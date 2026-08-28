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
