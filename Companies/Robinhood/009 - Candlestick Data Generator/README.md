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
