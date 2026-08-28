# Price Percentile Cutoff

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | EASY |
| Topics | ARRAY, SORTING |
| Interview stage | OA, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a4fb12e665efda9311f561a/practice?questionId=6a4fb137665efda9311f561b |

## Problem

A large retailer collects weekly transaction data from thousands of stores. You are given an array of `records`, where each record is a string `"price,count"` representing a batch of transactions: `price` is a transaction price in cents and `count` is the number of transactions at that price.

The same price may appear in multiple records, and their counts should be combined.

Return the **80th percentile price**, which is the **smallest price** such that at least 80% of all transactions have a price less than or equal to it.

**Constraints:**
- 1 ≤ `records.length` ≤ 10<sup>4</sup>
- Each `records[i]` has the format `"price,count"` with no leading zeros and no extra whitespace.
- 1 ≤ `price` ≤ 10<sup>6</sup> (in cents)
- 1 ≤ `count` ≤ 10<sup>6</sup>
- Total transactions `T` satisfies 1 ≤ `T` ≤ 10<sup>9</sup>.
- The answer is guaranteed to exist.

**Example 1:**
> **Input:** records = ["999,345", "1250,515", "595,7000"]
> **Output:** 595
> **Explanation:** Total T = 345 + 515 + 7000 = 7860. Threshold = ceil(80 × 7860 / 100) = 6288. Sorted prices are [595, 999, 1250]. The cumulative count at price 595 is 7000, which is at least 6288, so return 595.

**Example 2:**
> **Input:** records = ["100,4", "200,4", "300,2"]
> **Output:** 200

**Example 3:**
> **Input:** records = ["500,600", "500,100", "1000,100", "200,200"]
> **Output:** 500

## Signature

```java
public int pricePercentile(String[] records)
```

## Test cases

**Case 1**

```
Input:    records = ["999,345", "1250,515", "595,7000"]
Expected: 595
```

**Case 2**

```
Input:    records = ["100,4", "200,4", "300,2"]
Expected: 200
```

**Case 3**

```
Input:    records = ["500,600", "500,100", "1000,100", "200,200"]
Expected: 500
```

**Case 4**

```
Input:    records = ["100,3", "200,5", "300,3"]
Expected: 300
```

**Case 5**

```
Input:    records = ["750,10000"]
Expected: 750
```

**Case 6**

```
Input:    records = ["50,80", "100,20"]
Expected: 50
```

**Case 7**

```
Input:    records = ["1,500000", "2,500001"]
Expected: 2
```
