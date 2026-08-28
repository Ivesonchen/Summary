# Minimum Expected Asset Cost

| Field | Value |
| --- | --- |
| Company | Optiver |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/optiver/coding-questions/696aaceccc483345efb1b29e/practice?questionId=696aacf2cc483345efb1b29f |

## Problem

You are tasked with purchasing `n` units of a specific asset sequentially. For each unit, the market price is determined by a random variable `$$X$$`, which is **uniformly distributed** in the range `[a, b]`.

Upon observing the current market price `x` for a unit, you have two choices:
1. **Buy at Market Price:** Pay the current price `x`.
2. **Buy at Fixed Price:** Pay a predetermined fixed price `p`.
You have a limited number of "Buy at Fixed Price" options that you are allowed to use. You can exercise this option **at most** `k` times in total across all `n` purchases.

Find the **minimum expected total cost** to acquire all `n` units. 

**Notes:**
- The market price `x` is drawn independently and identically from the continuous uniform distribution `$$U[a, b]$$` for each unit.
- You decide on the current unit after seeing its realized market price `x`, but before knowing the market prices of future units.

**Constraints:**
- 1 ≤ `n` ≤ 100
- 0 ≤ `k` ≤ `n`
- 0 ≤ `a` < `b` ≤ 1000
- 0 ≤ `p` ≤ 1000

**Example 1:**
> **Input:** n = 2, k = 1, a = 0.0, b = 1.0, p = 0.2
> **Output:** 0.5648
> **Explanation:** You must buy 2 units and may use the fixed price (0.2) at most once. For the second purchase, if you still have a pass, you would choose the cheaper of the observed market price and 0.2. For the first purchase, after observing its market price, you decide whether to spend the pass immediately or save it for the second purchase. Under the optimal choices allowed by the rules, the minimum expected total cost is 0.5648.

**Example 2:**
> **Input:** n = 1, k = 0, a = 10.0, b = 20.0, p = 5.0
> **Output:** 15.0

**Example 3:**
> **Input:** n = 1, k = 1, a = 10.0, b = 20.0, p = 12.0
> **Output:** 11.8

## Signature

```java
public double minExpectedCost(int n, int k, double a, double b, double p)
```

## Test cases

**Case 1**

```
Input:    n = 2
Input:    k = 1
Input:    a = 0
Input:    b = 1
Input:    p = 0.2
Expected: 0.5648
```

**Case 2**

```
Input:    n = 1
Input:    k = 0
Input:    a = 10
Input:    b = 20
Input:    p = 5
Expected: 15
```

**Case 3**

```
Input:    n = 1
Input:    k = 1
Input:    a = 10
Input:    b = 20
Input:    p = 12
Expected: 11.8
```

**Case 4**

```
Input:    n = 1
Input:    k = 1
Input:    a = 10
Input:    b = 20
Input:    p = 30
Expected: 15
```

**Case 5**

```
Input:    n = 1
Input:    k = 1
Input:    a = 10
Input:    b = 20
Input:    p = 5
Expected: 5
```

**Case 6**

```
Input:    n = 5
Input:    k = 3
Input:    a = 0
Input:    b = 100
Input:    p = 20
Expected: 116.8048
```

**Case 7**

```
Input:    n = 10
Input:    k = 5
Input:    a = 0
Input:    b = 1
Input:    p = 0.4
Expected: 3.422189
```
