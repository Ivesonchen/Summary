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

## 推荐算法

**按剩余件数和固定价次数做期望动态规划，以临界价分段积分**

用一次固定价会减少以后可用的次数，所以不能只比较眼前的市价和固定价。买固定价的总成本是常数 U，按市价买的总成本是 x+B，其中 B 是保留额度后的未来期望。两者在 x=U−B 处相等，取较低的一条再对均匀分布求平均。

设要买 n 件，最多用 k 次固定价。每个状态只算常数个公式，时间 O(n(k+1))，滚动两行的空间 O(k+1)。

## 伪代码

```text
把剩余 0 件时各种额度的期望都设为 0，记均价 μ=(a+b)/2
依次计算还要买 1 件到 n 件的期望，上一行代表少买一件
    额度为 0 时填入 μ 加上一行的无额度期望
    对每种正额度 j，令 U=p+上一行[j−1]，B=上一行[j]，临界价 t=U−B
        若 t≤a，总用固定价，填 U；若 t≥b，总用市价，填 μ+B
        否则低价段面积为 (t²−a²)/2+B(t−a)，高价段面积为 U(b−t)
        将两段面积之和除以 b−a，填入本格
    用本行替换上一行
返回买 n 件且有 k 次额度时的期望，保留计算精度，用例六和七只展示截短的小数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public double minExpectedCost(int n, int k, double a, double b, double p) {
        double[] prevDp = new double[k + 1];
        double expectedX = (a + b) / 2.0;
        double rangeLen = b - a;

        for (int i = 1; i <= n; i++) {
            double[] currDp = new double[k + 1];
            currDp[0] = expectedX + prevDp[0];

            for (int j = 1; j <= k; j++) {
                double costUse = p + prevDp[j - 1];
                double costKeepBase = prevDp[j];

                double threshold = costUse - costKeepBase;
                if (threshold <= a) {
                    currDp[j] = costUse;
                } else if (threshold >= b) {
                    currDp[j] = expectedX + costKeepBase;
                } else {
                    // Integrate min(X + costKeepBase, costUse) over [a, b]
                    double valKeep = (threshold * threshold - a * a) / 2.0 + costKeepBase * (threshold - a);
                    double valUse = costUse * (b - threshold);
                    currDp[j] = (valKeep + valUse) / rangeLen;
                }
            }

            prevDp = currDp;
        }

        return prevDp[k];
    }
}
```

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
