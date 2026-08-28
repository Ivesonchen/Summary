# Count Alert Triggers

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | EASY |
| Topics | SLIDING_WINDOW |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67ff3b3ca19f45c95d405689/practice?questionId=68001116c48db1937ce88f45 |

## Problem

You are given a list of integers `errors`, where each element represents the number of errors recorded by a service during a specific hour. Additionally, you are provided with an SLO (service level objective) configuration that includes:  

- `threshold`: The maximum allowable errors in any given hour.  
- `duration`: The number of consecutive hours to monitor.
- `percent`: The minimum percentage of time during the monitoring period that the error count must exceed the threshold to trigger an alert.
In other words, an alert is triggered only if errors stay above the threshold for at least this portion of the time.

Implement a function that scans through the error list and returns the total count of alerts triggered. For each specified duration period, calculate the ratio of hours with error values exceeding the threshold. If the ratio is greater than or equal to the provided percentage, that period counts as triggering an alert.

**Constraints:**
- The number of error values is between 1 and 10<sup>5</sup>.
- Each error value is in the range [0, 10<sup>4</sup>].
- `threshold` is between 0 and 10<sup>4</sup>.
- `duration` is at least 1 and no more than the number of error values.
- `percent` is in the range [0.0, 1.0].

**Example 1:**
> **Input:** errors = [1, 5, 7, 3, 6, 8, 2], threshold = 5, duration = 3, percent = 0.66
> **Output:** 3
> **Explanation:** Alerts are triggered in the periods [7, 3, 6], [3, 6, 8], and [6, 8, 2], because:
> - Period [1, 5, 7]: Only 7 exceeds threshold. The ratio is 1/3 ≈ 0.33, which is less than 0.66. No alert is triggered.  
> - Period [5, 7, 3]: Only 7 exceeds threshold. No alert is triggered.
> - Period [7, 3, 6]: Both 7 and 6 exceed the threshold. The ratio is 2/3 ≈ 0.66, meeting the threshold. An alert is triggered.  
> - Period [3, 6, 8]: 6 and 8 exceed 5. An alert is triggered.  
> - Period [6, 8, 2]: 6 and 8 exceed 5. An alert is triggered.  

**Example 2:**
> **Input:** errors = [1, 2, 3, 1, 2, 3], threshold = 5, duration = 3, percent = 0.5
> **Output:** 0

**Example 3:**
> **Input:** errors = [10, 10, 10, 10, 10], threshold = 5, duration = 2, percent = 0.5
> **Output:** 4

## Signature

```java
public int countAlerts(List<Integer> errors, int threshold, int duration, double percent)
```

## Test cases

**Case 1**

```
Input:    errors = [1, 5, 7, 3, 6, 8, 2]
Input:    threshold = 5
Input:    duration = 3
Input:    percent = 0.66
Expected: 3
```

**Case 2**

```
Input:    errors = [1, 2, 3, 1, 2, 3]
Input:    threshold = 5
Input:    duration = 3
Input:    percent = 0.5
Expected: 0
```

**Case 3**

```
Input:    errors = [10, 10, 10, 10, 10]
Input:    threshold = 5
Input:    duration = 2
Input:    percent = 0.5
Expected: 4
```

**Case 4**

```
Input:    errors = [0, 0, 0, 0, 0]
Input:    threshold = 100
Input:    duration = 2
Input:    percent = 0
Expected: 4
```

**Case 5**

```
Input:    errors = [2, 4, 6, 8, 10]
Input:    threshold = 5
Input:    duration = 5
Input:    percent = 0.4
Expected: 1
```
