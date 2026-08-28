# Bulk Fruit Order Discount

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | HARD |
| Topics | HASH_TABLE, DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/685c5fa78515b8a3b59d19f8/practice?questionId=685c61e88515b8a3b59d19f9 |

## Problem

An online grocery store wants to reward customers who place multiple orders of the same fruit within a short timeframe by offering bulk discounts. The store records each individual fruit order as an array of strings:`[fruit_name, quantity, timestamp]`

- `fruit_name` is the name of the item (e.g. `"apple"`).
- `quantity` is the number of units ordered.
- `timestamp` is the timestamp of purchase in **milliseconds since epoch**.

Whenever a customer places **two or more orders of the same fruit within 10 minutes (600,000 ms)** of each other, those orders are combined into a single **purchase group** and are eligible for tiered pricing.

Pricing tiers are provided as another list of string arrays: `[fruit_name, tier_quantity, tier_price]`

- `tier_quantity` is the number of units covered by this tier.
- `tier_price` is the total price in **dollars** for exactly `tier_quantity` units.

For example, an apple might have:

```java
["apple", "1", "3"]    // 1 apple = $3
["apple", "3", "7"]    // 3 apples = $7
["apple", "5", "10"]   // 5 apples = $10
```

Your task is to compute the **minimum** total cost of all orders. You may use any tier multiple times. Leftover units that don't fill a larger tier are billed at the 1-unit tier price.

**Constraints:**

- `$$1$$` ≤ `orders.length` ≤ `$$10⁵$$`  
- `$$1$$` ≤ `quantity, tier_quantity`  
- `$$0$$` ≤ `timestamp` < `$$10¹³$$`  

**Example 1:**

> **Input:** orders = [["apple","1","0"],["apple","2","300000"],["orange","3","0"],["orange","2","400000"]], pricingTiers = [["apple","1","3"],["apple","3","7"],["apple","5","10"],["orange","1","2"],["orange","2","3"],["orange","4","5"]]
> **Output:** 14
> **Explanation:**
>
> * **Apple group**: Orders at 0 ms and 300,000 ms fall within 10 minutes. So the quantity = 1 + 2 = 3.
>   Best pricing tier for 3 units is \$7.
> * **Orange group**: Quantity = 3 + 2 = 5. Best pricing is one 4-unit tier (\$5) + one 1-unit tier (\$2) = \$7.
> * **Total cost** = \$7 (apple) + \$7 (orange) = \$14.

**Example 2:**

> **Input:** orders = ["apple","3","0"],["apple","2","100000"]], pricingTiers = [["apple","1","3"],["apple","3","7"],["apple","5","10"]]
> **Output:** 10

**Example 3:**

> **Input:** orders = [["orange","7","0"]], pricingTiers = [["orange","1","2"]]
> **Output:** 14

## Signature

```java
public int computeTotalPrice(String[][] orders, String[][] pricingTiers)
```

## Test cases

**Case 1**

```
Input:    orders = [["apple", "1", "0"], ["apple", "2", "300000"], ["orange", "3", "0"], ["orange", "2", "400000"]]
Input:    pricingTiers = [["apple", "1", "3"], ["apple", "3", "7"], ["apple", "5", "10"], ["orange", "1", "2"], ["orange", "2", "3"], ["orange", "4", "5"]]
Expected: 14
```

**Case 2**

```
Input:    orders = [["apple", "3", "0"], ["apple", "2", "100000"]]
Input:    pricingTiers = [["apple", "1", "3"], ["apple", "3", "7"], ["apple", "5", "10"]]
Expected: 10
```

**Case 3**

```
Input:    orders = [["orange", "7", "0"]]
Input:    pricingTiers = [["orange", "1", "2"]]
Expected: 14
```

**Case 4**

```
Input:    orders = [["apple", "2", "0"], ["apple", "3", "200000"], ["apple", "1", "800000"]]
Input:    pricingTiers = [["apple", "1", "4"], ["apple", "2", "7"], ["apple", "5", "15"]]
Expected: 19
```

**Case 5**

```
Input:    orders = [["apple", "1", "0"], ["apple", "1", "599999"], ["apple", "1", "1200000"], ["banana", "7", "0"], ["orange", "2", "500000"], ["orange", "1", "1100000"]]
Input:    pricingTiers = [["apple", "1", "4"], ["apple", "3", "10"], ["banana", "1", "4"], ["banana", "5", "15"], ["banana", "10", "25"], ["orange", "1", "5"], ["orange", "3", "12"]]
Expected: 47
```

**Case 6**

```
Input:    orders = []
Input:    pricingTiers = [["apple", "1", "3"]]
Expected: 0
```

**Case 7**

```
Input:    orders = [["apple", "100", "0"]]
Input:    pricingTiers = [["apple", "1", "5"]]
Expected: 500
```

**Case 8**

```
Input:    orders = [["apple", "1", "0"], ["apple", "10", "500000"], ["apple", "100", "600001"]]
Input:    pricingTiers = [["apple", "1", "50"], ["apple", "11", "10"], ["apple", "110", "1"]]
Expected: 51
```
