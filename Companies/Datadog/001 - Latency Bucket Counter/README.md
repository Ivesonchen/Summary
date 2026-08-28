# Latency Bucket Counter

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/696c20b16b040fa4d120bbfe/practice?questionId=696c25586b040fa4d120bc21 |

## Problem

You are given an array `latencies` containing positive integers and sorted in **ascending order**, where each value represents the latency (in milliseconds) of a request, and an integer `bucketWidth` that represents the latency range covered by each bucket. Your task is to count how many latencies fall into a set of fixed-width buckets. 

You are given the total number of buckets determined by `numOfBuckets` (indexed from `0` to `numOfBuckets - 1`), where the `$$i^{\text{th}}$$` bucket represents the latency range `[i * bucketWidth, (i + 1) * bucketWidth - 1]` (inclusive). The last bucket is an overflow bucket that includes all latencies greater than or equal to its lower bound.

Return an integer array of length `numOfBuckets`, where the `$$i^{\text{th}}$$` element represents the number of `latencies` that fall into the `$$i^{\text{th}}$$` bucket.

**Constraints:**
* 1 ≤ `latencies.length` ≤ 10⁵
* 1 ≤ `latencies[i]` ≤ 10⁹
* 1 ≤ `numOfBuckets` ≤ 10⁴
* 1 ≤ `bucketWidth` ≤ 10⁶

**Example 1:**

> **Input:** latencies = [6, 7, 50, 100, 110], numOfBuckets = 11, bucketWidth = 10
> **Output:** [2, 0, 0, 0, 0, 1, 0, 0, 0, 0, 2]
> **Explanation:**
> * 6 and 7 are in the `$$0^{\text{th}}$$` bucket (0 - 9).
> * 50 is in the `$$5^{\text{th}}$$` bucket (50 - 59).
> * 100 and 110 are in the last bucket (100 or more).
>   All other buckets are empty.

**Example 2:**

> **Input:** latencies = [12, 22, 38, 41, 120, 131, 250], numOfBuckets = 6, bucketWidth = 40
> **Output:** [3, 1, 0, 2, 0, 1]

**Example 3:**

> **Input:** latencies = [1, 2, 3, 4, 5], numOfBuckets = 5, bucketWidth = 10
> **Output:** [5, 0, 0, 0, 0]

## Signature

```java
public int[] countLatenciesInBuckets(int[] latencies, int numOfBuckets, int bucketWidth)
```

## Test cases

**Case 1**

```
Input:    latencies = [6, 7, 50, 100, 110]
Input:    numOfBuckets = 11
Input:    bucketWidth = 10
Expected: [2, 0, 0, 0, 0, 1, 0, 0, 0, 0, 2]
```

**Case 2**

```
Input:    latencies = [12, 22, 38, 41, 120, 131, 250]
Input:    numOfBuckets = 6
Input:    bucketWidth = 40
Expected: [3, 1, 0, 2, 0, 1]
```

**Case 3**

```
Input:    latencies = [1, 2, 3, 4, 5]
Input:    numOfBuckets = 5
Input:    bucketWidth = 10
Expected: [5, 0, 0, 0, 0]
```

**Case 4**

```
Input:    latencies = [100, 200, 300, 400]
Input:    numOfBuckets = 3
Input:    bucketWidth = 50
Expected: [0, 0, 4]
```

**Case 5**

```
Input:    latencies = [0, 9, 10, 19, 20, 29, 30]
Input:    numOfBuckets = 4
Input:    bucketWidth = 10
Expected: [2, 2, 2, 1]
```

**Case 6**

```
Input:    latencies = [5, 15, 25, 35, 45, 55, 65, 75, 85, 95, 500, 1000]
Input:    numOfBuckets = 6
Input:    bucketWidth = 20
Expected: [2, 2, 2, 2, 2, 2]
```

**Case 7**

```
Input:    latencies = [1, 100, 1000]
Input:    numOfBuckets = 1
Input:    bucketWidth = 10
Expected: [3]
```
