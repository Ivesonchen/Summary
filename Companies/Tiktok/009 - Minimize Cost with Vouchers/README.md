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
