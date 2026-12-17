# Minimize Cost with Vouchers

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | EASY |
| Topics | GREEDY, HEAP |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/68682d4c0ed1b6fe83428ac2/practice?questionId=686833a90ed1b6fe83428ac3 |

## Problem

Alex is an influencer who loves shopping online and sharing his latest hauls with his followers. He's planning a big unboxing video featuring `n` products from an e-commerce site. Each product has an original price `price[i]`, and Alex has `vouchersCount` discount vouchers to spend across his purchases.

Each voucher halves the current price of one item, and you are allowed to use multiple vouchers for a single product. For example, if `k` vouchers are applied to a product priced at price `p`, its final cost becomes: `$$p / (2^k)$$`.

Return the **minimum** total cost given for purchasing all items.

**Constraints:**
- `$$1$$` ≤ `n` = `prices.length` ≤ `$$10^5$$`
- `$$0$$` ≤ `vouchersCount` ≤ `$$10^9$$`
-  `k`  ≤ `vouchersCount`
- `$$1$$` ≤ `prices[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** vouchersCount = 2, prices = [10, 20, 30]
> **Output:** 35
> **Explanation:** The minimum total cost is obtained by applying the vouchers to the second item ($20 → $10) and the third item ($30 → $15), using one voucher for each. Then the total cost for all items is $35. Any other way of applying the vouchers will result in a higher overall cost.

**Example 2:**
> **Input:** vouchersCount = 5, prices = [100, 200]
> **Output:** 50

**Example 3:**
> **Input:** vouchersCount = 0, prices = [15, 25, 35]
> **Output:** 75

## 推荐算法

**大根堆优先折半最高价，价格接近后批量处理整轮**

一张券省下当前价格的一半，同件商品后续每次节省额都减半，所以每次取最高价最划算。当最高价不超过最低价的两倍，折半后的最高价不再高于任何未打折商品。此时每 n 张券恰可让全部商品各折半一次。

商品数 n，券数 k，初始最高价与最低价之比 R。整轮外逐张处理至多 O(min(k, n(1 + log R))) 次，总时间 O((n + min(k, n(1 + log R))) log(n + 1))，空间 O(n)。

## 伪代码

```text
将所有原价放入大根堆，记下初始最低价
只要还有券且最高价大于最低价的两倍
    取出最高价，折半后放回，扣掉一张券，此时最低价不变
将剩余券数整除商品数得到整轮数，取余得到零散券数
每张零散券仍取最高价折半并放回
将堆中价格求和，再将总和按整轮数连续折半，用一次二进制缩放完成
返回折后总价，不对单件价格取整
```

## Solution

```java
import java.util.*;

class Solution {
    public double calculateTikTokShoppingCost(int vouchersCount, int[] prices) {
        PriorityQueue<Double> heap = new PriorityQueue<>(Collections.reverseOrder());
        double min = Double.POSITIVE_INFINITY;
        for (int price : prices) {
            heap.offer((double) price);
            min = Math.min(min, price);
        }
        while (vouchersCount > 0 && heap.peek() > 2 * min) {
            heap.offer(heap.remove() / 2);
            vouchersCount--;
        }
        int rounds = vouchersCount / prices.length;
        int extra = vouchersCount % prices.length;
        for (int i = 0; i < extra; i++) {
            heap.offer(heap.remove() / 2);
        }
        double total = 0;
        for (double price : heap) total += price;
        return Math.scalb(total, -rounds);
    }
}
```

## Signature

```java
public double calculateTikTokShoppingCost(int vouchersCount, int[] prices)
```

## Test cases

**Case 1**

```
Input:    vouchersCount = 2
Input:    prices = [10, 20, 30]
Expected: 35
```

**Case 2**

```
Input:    vouchersCount = 5
Input:    prices = [100, 200]
Expected: 50
```

**Case 3**

```
Input:    vouchersCount = 0
Input:    prices = [15, 25, 35]
Expected: 75
```

**Case 4**

```
Input:    vouchersCount = 3
Input:    prices = [1000, 700, 500, 400, 900]
Expected: 2200
```

**Case 5**

```
Input:    vouchersCount = 10
Input:    prices = [1, 1, 1, 1]
Expected: 0.75
```
