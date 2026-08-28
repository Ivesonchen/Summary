# Datapoint Window Sum by Tag

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/696c4ca06b040fa4d120bc98/practice?questionId=696c54fe6b040fa4d120bca7 |

## Problem

In a monitoring or logging system, each record represents a datapoint collected over time. Every datapoint contains:

* `tags`: a list of strings describing metadata (e.g., environment or category),
* `timestamp`: an integer representing when the datapoint was recorded,
* `value`: an integer metric associated with the datapoint.

You are given an array `datapoints`, along with a target string `tag` and an integer `k`.

Consider only the records whose `tags` contain `tag`. When these records are arranged in ascending order of `timestamp`, return an array containing the sum of `value` for every group of exactly `k` consecutive records in this order. If fewer than `k` such records exist, return an empty array.

**Constraints:**

* 1 ≤ `datapoints.length` ≤ 10<sup>5
* 1 ≤ `k` ≤ 10<sup>5
* Each `tags` list is non-empty and contains only non-empty strings

**Example 1:**
> **Input:** 
datapoints = [
> &nbsp;              {"tags": ["env:dev"], "timestamp": 1, "value": 10},
> &nbsp;              {"tags": ["env:prod"], "timestamp": 2, "value": 20},
> &nbsp;              {"tags": ["env:dev"], "timestamp": 3, "value": 30},
> &nbsp;              {"tags": ["env:dev"], "timestamp": 4, "value": 40}
> &nbsp;            ], 
>tag = "env:dev", k = 2
> **Output:** [40, 70]
> **Explanation:** Only datapoints whose tags include "env:dev" are considered, which leaves the datapoints with values 10, 30, and 40. After sorting them by timestamp, each consecutive window of size 2 is summed: 10 + 30 = 40 and 30 + 40 = 70. 

**Example 2:**
> **Input:** 
> datapoints = [
> &nbsp;              {"tags": ["a"], "timestamp": 5, "value": 3},
> &nbsp;              {"tags": ["a"], "timestamp": 1, "value": 7}
> &nbsp;            ], 
> tag = "a", k = 2
> **Output:** [10]

**Example 3:**
> **Input:** 
> datapoints = [
> &nbsp;              {"tags": ["x"], "timestamp": 1, "value": 5},
> &nbsp;              {"tags": ["y"], "timestamp": 2, "value": 6}
> &nbsp;            ], 
> tag = "z", k = 1
> **Output:**  []

## Test cases

**Case 1**

```
Input:    arg0 = [["env:dev", "1", "10"], ["env:prod", "2", "20"], ["env:dev", "3", "30"], ["env:dev", "4", "40"]]
Input:    arg1 = "env:dev"
Input:    arg2 = 2
Expected: [40, 70]
```

**Case 2**

```
Input:    arg0 = [["a", "5", "3"], ["a", "1", "7"]]
Input:    arg1 = "a"
Input:    arg2 = 2
Expected: [10]
```

**Case 3**

```
Input:    arg0 = [["x", "1", "5"], ["y", "2", "6"]]
Input:    arg1 = "z"
Input:    arg2 = 1
Expected: []
```

**Case 4**

```
Input:    arg0 = [["env:test", "1", "10"]]
Input:    arg1 = "env:test"
Input:    arg2 = 2
Expected: []
```

**Case 5**

```
Input:    arg0 = [["t", "2", "4"], ["t", "2", "6"], ["t", "1", "5"]]
Input:    arg1 = "t"
Input:    arg2 = 2
Expected: [9, 10]
```

**Case 6**

```
Input:    arg0 = [["m", "1", "1.5"], ["m", "2", "2"], ["m", "3", "3.5"]]
Input:    arg1 = "m"
Input:    arg2 = 2
Expected: [3.5, 5.5]
```

**Case 7**

```
Input:    arg0 = [["load", "0", "0"], ["load", "1", "1"], ["load", "2", "2"], ["load", "3", "3"], ["load", "4", "4"], ["load", "5", "5"], ["load", "6", "6"], ["load", "7", "7"], ["load", "8", "8"], ["load", "9", "9"]]
Input:    arg1 = "load"
Input:    arg2 = 3
Expected: [3, 6, 9, 12, 15, 18, 21, 24]
```
