# Portfolio Value Optimization

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | EASY |
| Topics | ARRAY, GREEDY |
| Interview stage | ONSITE, SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67cd0fba3363b83a81fc99a2/practice?questionId=67cd196d3363b83a81fc99a7 |

## Problem

You are given a list of securities. For the `$$i^{\text{th}}$$` security, you are provided with its symbol, current price (*P<sub>i</sub>*), predicted future price (*S<sub>i</sub>*), and a maximum number of shares you are willing to purchase (*A<sub>i</sub>*). With a limited amount of funds, your goal is to maximize the potential future value of your portfolio based on the predicted prices and shares you can buy.

Given an initial fund `m`, you need to calculate the **maximum** portfolio value that can be achieved in the future by optimally buying shares under the security list `sec`. Note that **fractional** share trading is allowed.

**Constraints**
- 1 ≤ number of securities ≤ `$$10^4$$`
- 1 ≤ `$$P_{\text{i}}$$`,`$$S_{\text{i}}$$`≤ `$$10^5$$`
- All input values in `sec` are provided as strings, `m` is provided as a positive integer value.

**Example 1:**  
> **Input:** m = 140, sec = [["AAPL", "15", "45", "3"],["BYND", "40", "50", "3"], ["SNAP", "25", "35", "3"],["TSLA", "30", "25", "4"]]
> **Output:** 265
> **Explanation:** The maximum portfolio value is achieved by buying 3 shares of "AAPL" for $45, 3 shares of "SNAP" for $75, and 0.5 share of "BYND" for $20, using up the entire $140 budget with no cash remaining. This results in a future value of 3 × 45 ("AAPL") + 3 × 35 ("SNAP") + 0.5 × 50 ("BYND") = 135 + 105 + 25 = 265.

**Example 2:**  
> **Input:** m = 100, sec = [["AAPL", "15", "10", "3"], ["BYND", "40", "35", "3"]]
> **Output:** 100
> **Explanation:** No activity because both selling prices are lower than the cost. 

**Example 3:**  
> **Input:** m = 50, sec = [["SNAP", "20", "30", "5"], ["AAPL", "50", "70", "2"]]
> **Output:** 75

## Signature

```java
public double portValOptimization(int m, List<List<String>> sec)
```

## Test cases

**Case 1**

```
Input:    m = 140
Input:    sec = [["AAPL", "15", "45", "3"], ["BYND", "40", "50", "3"], ["SNAP", "25", "35", "3"], ["TSLA", "30", "25", "4"]]
Expected: 265
```

**Case 2**

```
Input:    m = 100
Input:    sec = [["AAPL", "15", "10", "3"], ["BYND", "40", "35", "3"]]
Expected: 100
```

**Case 3**

```
Input:    m = 50
Input:    sec = [["SNAP", "20", "30", "5"], ["AAPL", "50", "70", "2"]]
Expected: 75
```

**Case 4**

```
Input:    m = 50
Input:    sec = [["AAPL", "10", "20", "2"], ["BYND", "5", "7", "4"], ["SNAP", "8", "12", "3"]]
Expected: 84.4
```
