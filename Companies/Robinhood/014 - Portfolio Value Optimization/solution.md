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

## 推荐算法

**按每单位资金的未来价值降序购买，最后一笔可买零股**

允许买零股，就可以把同一笔钱从低收益证券换到还没买满的高收益证券，未来总值不会减少。比较的是未来价与现价的比值，而不是每股赚多少钱。现金本身的比值是 1，不必买比它更差的证券。

设有 n 种证券，其中 k 种比值大于 1。时间 O(n + k log(k+1))，空间 O(k)。

## 伪代码

```text
计算每种证券的未来价除以现价，只保留比值大于 1 的证券
按比值从大到小排列，令剩余现金为初始资金，持仓未来价值为 0
逐种考虑买入
    用剩余现金除以现价，得到可买股数，保留小数
    若可买数不超过限额，用完现金，返回已累计价值加上这笔股票的未来价值
    否则买满限额，扣除实际花费，将限额乘未来价累加到持仓价值
所有值得买的证券都买满后，返回持仓未来价值加剩余现金
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public double portValOptimization(int m, List<List<String>> sec) {
        // Preprocess data
        List<double[]> secClean = new ArrayList<>();
        for (List<String> s : sec) {
            String id = s.get(0);
            double spot = Double.parseDouble(s.get(1));
            double sell = Double.parseDouble(s.get(2));
            double cnt = Double.parseDouble(s.get(3));
            double ratio = sell / spot;
            if (ratio > 1) {
                secClean.add(new double[]{spot, sell, cnt, ratio});
            }
        }

        // sort by ratio (element at index 3) in descending order
        Collections.sort(secClean, new Comparator<double[]>() {
            public int compare(double[] a, double[] b) {
                return Double.compare(b[3], a[3]);
            }
        });

        double rslt = 0;
        double mVal = m; // using a double variable for m to support fractional calculations
        for (double[] s : secClean) {
            double mUnits = mVal / s[0];
            if (mUnits > s[2]) {
                mVal -= s[2] * s[0];
                rslt += s[2] * s[1];
            } else {
                rslt += mUnits * s[1];
                return rslt;
            }
        }
        return rslt + mVal;
    }
}
```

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
