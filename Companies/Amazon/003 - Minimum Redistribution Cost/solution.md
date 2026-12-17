# Minimum Redistribution Cost

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | PREFIX_SUM |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a31cd365117d1b543567dbd/practice?questionId=6a31cd3f5117d1b543567dbe |

## Problem

You have `n` warehouses arranged in a circle, numbered `0` to `n - 1`, where warehouse `i` connects clockwise to warehouse `(i + 1) % n`. Each warehouse `i` initially holds `products[i]` units. It is guaranteed that the sum of all product units is divisible by `n`. Your goal is to redistribute products so that every warehouse holds the same number of units.

The redistribution must commit to a **single direction**: either all movements go **clockwise** or all movements go **counterclockwise**. Products cannot be routed individually; all movements must follow the same direction. Each time one unit crosses one edge, the cost increases by `1`.

Return the **minimum** total cost over the two direction choices.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 0 ≤ `products[i]` ≤ `$$10^4$$`

**Example 1:**
> **Input:** products = [1, 11, 1, 1, 1]
> **Output:** 20
> **Explanation:** There are 15 total units across 5 warehouses, so each warehouse should end with 3 units. Compared with the target, warehouse 1 (0-indexed) has 8 extra units, while warehouses 0, 2, 3, and 4 each need 2 units. If we move products clockwise from warehouse 1:
>
> - Send 2 units to warehouse 2: cost 2 × 1 = 2
> - Send 2 units to warehouse 3: cost 2 × 2 = 4
> - Send 2 units to warehouse 4: cost 2 × 3 = 6
> - Send 2 units to warehouse 0: cost 2 × 4 = 8
>
> The total clockwise cost is 2 + 4 + 6 + 8 = 20. Moving them counterclockwise also costs 20.

**Example 2:**
> **Input:** products = [7, 0, 0, 0, 3]
> **Output:** 13

**Example 3:**
> **Input:** products = [3, 1, 5, 3, 3, 3]
> **Output:** 2

## 推荐算法

**固定流动方向，用最低前缀差确定起始流量**

每个仓库多出的货必须沿选定方向交给下一站。某条边通过的货量等于起始流量加沿途累计盈余。为使每条边的流量都非负，起始流量至少要抵消最深的亏空。两个方向分别算一次，不能混用。

设仓库数 n。两次扫描的时间 O(n)，额外空间 O(1)。用 long 保存累计费用，结果过大时可直接使用 minimumCostExact。

## 伪代码

```text
求总量和每个仓库应有的平均量
按正序和反序分别执行以下计算：
    累计盈余、累计盈余之和、最低累计盈余都初始化为 0
    经过一站，把该站库存减平均量的差加到累计盈余
    记录新的最低值，同时把当前盈余加入总和
    该方向的费用 ← 盈余总和 − 仓库数 × 最低值
返回两个方向中较小的费用
```

## Solution

```java
class Solution {
    public int minimumRedistributionCost(int[] products) {
        return Math.toIntExact(minimumCostExact(products));
    }

    public long minimumCostExact(int[] products) {
        long total = 0;
        for (int x : products) total += x;
        long average = total / products.length;
        return Math.min(cost(products, average, false), cost(products, average, true));
    }

    private long cost(int[] stock, long average, boolean reverse) {
        long prefix = 0, sum = 0, lowest = 0;
        for (int i = 0; i < stock.length; i++) {
            int j = reverse ? stock.length - 1 - i : i;
            prefix += stock[j] - average;
            sum += prefix;
            lowest = Math.min(lowest, prefix);
        }
        return sum - stock.length * lowest;
    }
}
```

## Signature

```java
public int minimumRedistributionCost(int[] products)
```

## Test cases

**Case 1**

```
Input:    products = [1, 11, 1, 1, 1]
Expected: 20
```

**Case 2**

```
Input:    products = [7, 0, 0, 0, 3]
Expected: 13
```

**Case 3**

```
Input:    products = [3, 1, 5, 3, 3, 3]
Expected: 2
```

**Case 4**

```
Input:    products = [1, 0, 0, 7]
Expected: 9
```

**Case 5**

```
Input:    products = [0, 9, 0, 0, 6]
Expected: 12
```

**Case 6**

```
Input:    products = [4, 4, 4, 4]
Expected: 0
```

**Case 7**

```
Input:    products = [5]
Expected: 0
```

**Case 8**

```
Input:    products = [1000, 0, 0, 0, 0]
Expected: 2000
```
