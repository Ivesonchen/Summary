# Candlestick Data Generator

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | SORTING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67eb0bdd4c9bb801bfd0ef6a/practice?questionId=67eb0d624c9bb801bfd0ef6b |

## Problem

You are given a list of timestamped prices represented as pairs of `[time, price]`. Your task is to generate candlestick data for fixed intervals of 10 time units. For each interval, produce a candlestick with the following information:

1. **Start Time:** The beginning of the interval (round down the time to the nearest multiple of 10).
2. **Maximum Price:** The highest price recorded within the interval.
3. **Minimum Price:** The lowest price within the interval.
4. **Opening Price:** The price corresponding to the earliest time in the interval.
5. **Closing Price:** The price corresponding to the latest time in the interval.

If there is a gap between consecutive intervals (for example, data exists for intervals 0-9 and 20-29 but not for 10-19), fill the missing intervals with candlestick data using the previous interval's closing price for all fields (max, min, open, and close).

Note that the input may be in any order. And the output should be a list of candlesticks in the format `[<start_time>, <max_price>, <min_price>, <open_price>, <close_price>]`.

**Constraints:**
- Each `time` is an integer in the range [0, 10<sup>9</sup>].
- Each `price` is an integer in the range [0, 10<sup>5</sup>].

**Example 1:**
> **Input:** timePrices = [[1, 2], [3, 4], [9, 8], [5, 10], [13, 18], [34, 32], [55, 44]]
> **Output:**  [[0, 10, 2, 2, 8], [10, 18, 18, 18, 18], [20, 18, 18, 18, 18], [30, 32, 32, 32, 32], [40, 32, 32, 32, 32], [50, 44, 44, 44, 44]]
> **Explanation:**
> - Interval 0 (0-9):
>   - Pairs in this interval are [1, 2], [3, 4], [5, 10], [9, 8].
>   - The opening price is 2 (from time 1) and the closing price is 8 (from time 9).
>   - The minimum price is 2 and the maximum price is 10.
>   - Hence, the candlestick for interval 0 is [0, 10, 2, 2, 8].
> - Interval 10 (10-19):
>   - Only [13,18] falls here. All fields are 18, resulting in [10, 18, 18, 18, 18].
> - Missing intervals:
>   - Since there is no data for time 20-29, the candlestick is filled using the previous interval’s closing price (18), resulting in [20, 18, 18, 18, 18].
> - Subsequent intervals are handled similarly.

**Example 2:**
> **Input:** timePrices = [[0, 5], [3, 6], [9, 7], [10, 10], [11, 9], [15, 12], [19, 5]]
> **Output:** [[0, 7, 5, 5, 7], [10, 12, 5, 10, 5]]

**Example 3:**
> **Input:** timePrices = [[0, 10]]
> **Output:** [[0, 10, 10, 10, 10]]

## 推荐算法

**先按时间排好价格，再按十个时间单位分组并补齐空档**

同一时段里最早和最晚的记录决定开盘价和收盘价，最高价和最低价则与顺序无关。先按时间稳定排序，同一时刻沿用输入次序。只有两个有数据的时段之间需要补空档，连续空档共用上一个收盘价。

设有 n 条报价，含补齐时段共输出 b 根蜡烛。平均时间 O(n log(n+1) + b)，排序与分组占 O(n) 辅助空间，结果占 O(b)。

## 伪代码

```text
将报价按时间从早到晚稳定排序
对时间 t 的报价，取 10 × ⌊t/10⌋ 为所在时段的起点
    本段首条报价同时作为最高、最低、开盘和收盘价
    后续报价只更新最高、最低和收盘价
按起点升序遍历有报价的时段
    从上个起点加 10 开始，每隔 10 补一条直到当前起点之前，四种价格都填上次收盘价
    写出当前段的 [起点，最高，最低，开盘，收盘]
返回按时间排好的记录，没有报价则返回空列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> getCandlesticks(List<List<Integer>> timedPrices) {
        // Sort timedPrices by the time value (first element)
        Collections.sort(timedPrices, new Comparator<List<Integer>>() {
            public int compare(List<Integer> a, List<Integer> b) {
                return Integer.compare(a.get(0), b.get(0));
            }
        });

        // Group by floor(time/10)*10 and track max, min, open, close
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (List<Integer> pricePoint : timedPrices) {
            int t = pricePoint.get(0);
            int p = pricePoint.get(1);
            int key = (t / 10) * 10;
            if (!groups.containsKey(key)) {
                List<Integer> candlestick = new ArrayList<>();
                candlestick.add(p); // max
                candlestick.add(p); // min
                candlestick.add(p); // open
                candlestick.add(p); // close
                groups.put(key, candlestick);
            } else {
                List<Integer> candlestick = groups.get(key);
                if (p > candlestick.get(0)) {
                    candlestick.set(0, p);
                }
                if (p < candlestick.get(1)) {
                    candlestick.set(1, p);
                }
                candlestick.set(3, p);
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> sortedKeys = new ArrayList<>(groups.keySet());
        Collections.sort(sortedKeys);
        Integer prevKey = null;

        for (Integer key : sortedKeys) {
            if (prevKey != null && key != prevKey + 10) {
                // Fill in missing intervals with previous closing price
                int fillTime = prevKey + 10;
                while (fillTime < key) {
                    int lastPrice = groups.get(prevKey).get(3);
                    List<Integer> fillCandlestick = new ArrayList<>();
                    fillCandlestick.add(fillTime);
                    fillCandlestick.add(lastPrice);
                    fillCandlestick.add(lastPrice);
                    fillCandlestick.add(lastPrice);
                    fillCandlestick.add(lastPrice);
                    result.add(fillCandlestick);
                    fillTime += 10;
                }
            }
            // Append actual candlestick data
            List<Integer> candlData = groups.get(key);
            List<Integer> candlestick = new ArrayList<>();
            candlestick.add(key);
            candlestick.add(candlData.get(0));
            candlestick.add(candlData.get(1));
            candlestick.add(candlData.get(2));
            candlestick.add(candlData.get(3));
            result.add(candlestick);
            prevKey = key;
        }

        return result;
    }
}
```

## Signature

```java
public List<List<Integer>> getCandlesticks(List<List<Integer>> timedPrices)
```

## Test cases

**Case 1**

```
Input:    timedPrices = [[1, 2], [3, 4], [9, 8], [5, 10], [13, 18], [34, 32], [55, 44]]
Expected: [[0, 10, 2, 2, 8], [10, 18, 18, 18, 18], [20, 18, 18, 18, 18], [30, 32, 32, 32, 32], [40, 32, 32, 32, 32], [50, 44, 44, 44, 44]]
```

**Case 2**

```
Input:    timedPrices = [[0, 5], [3, 6], [9, 7], [10, 10], [11, 9], [15, 12], [19, 5]]
Expected: [[0, 7, 5, 5, 7], [10, 12, 5, 10, 5]]
```

**Case 3**

```
Input:    timedPrices = [[0, 10]]
Expected: [[0, 10, 10, 10, 10]]
```

**Case 4**

```
Input:    timedPrices = [[31, 10], [4, 7], [24, 6], [20, 5], [25, 8], [2, 3]]
Expected: [[0, 7, 3, 3, 7], [10, 7, 7, 7, 7], [20, 8, 5, 5, 8], [30, 10, 10, 10, 10]]
```

**Case 5**

```
Input:    timedPrices = [[0, 2], [1, 5], [10, 7], [12, 6], [40, 8], [42, 9]]
Expected: [[0, 5, 2, 2, 5], [10, 7, 6, 7, 6], [20, 6, 6, 6, 6], [30, 6, 6, 6, 6], [40, 9, 8, 8, 9]]
```
