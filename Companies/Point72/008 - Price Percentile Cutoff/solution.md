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

## 推荐算法

**合并同价交易，按价格累计到第 80 百分位**

百分位看的是交易笔数，不是记录条数。把交易按价格展开后，要找的是从 1 开始的第 ⌈4T/5⌉ 笔。这个名次也等于 T−⌊T/5⌋，既不用展开批次，也避免了先乘 4 的整数溢出。

设记录数为 n、不同价格数为 k、总笔数为 T。平均时间 O(n + k log k)，空间 O(k)，不随交易展开后的长度增长。

## 伪代码

```text
将每条记录拆成价格和笔数，同价累加，同时统计总笔数 T
令目标名次为 T 减去 T 整除 5 的商
将不同价格从低到高排列，累计笔数从 0 开始
依次处理每个价格
    将这个价格的全部笔数加入累计值
    累计值第一次达到或超过目标名次时，返回当前价格
```

## Solution

```java
import java.util.*;

class Solution {
    public int pricePercentile(String[] records) {
        Map<Integer, Integer> freq = new HashMap<>();
        int total = 0;

        for (String record : records) {
            String[] parts = record.split(",");
            int price = Integer.parseInt(parts[0]);
            int count = Integer.parseInt(parts[1]);

            freq.put(price, freq.getOrDefault(price, 0) + count);
            total += count;
        }

        int threshold = total - total / 5;

        List<Integer> prices = new ArrayList<>(freq.keySet());
        Collections.sort(prices);

        int cumulative = 0;

        for (int price : prices) {
            cumulative += freq.get(price);

            if (cumulative >= threshold) {
                return price;
            }
        }

        return prices.get(prices.size() - 1);
    }
}
```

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
