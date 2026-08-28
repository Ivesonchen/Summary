# Find the Most Common Ads

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6a7f6a37d713d873ca7adb3a/practice?questionId=6a7f6aa4d713d873ca7adb44 |

## Problem

*(This question is a variation of the LeetCode question [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/). If you haven't completed that question yet, it is recommended to solve it first.)*

An advertising log contains impression records. Each record in `impressions` has the format `[timestamp, adId]`, where `timestamp` is a decimal string representing an integer timestamp and `adId` identifies the displayed advertisement.

Rank ads by decreasing impression count. If two ads have the same count, the lexicographically larger `adId` ranks higher. Return the first `k` IDs in this ranking order, or every distinct ad ID in ranking order if fewer than `k` appear.

The timestamp does not affect the ranking.

**Constraints:**

- 1 ≤ `impressions.size()` ≤ 10<sup>5</sup>
- Every impression has exactly two non-empty strings: `[timestamp, adId]`.
- Each `timestamp` represents an integer from 0 through 10<sup>9</sup>.
- 1 ≤ `adId.length()` ≤ 100
- 1 ≤ `k` ≤ 10<sup>5</sup>

**Example 1:**

> **Input:** impressions = [["1", "adA"], ["2", "adB"], ["3", "adA"], ["4", "adC"], ["5", "adB"], ["6", "adA"]], k = 2
> **Output:** ["adA", "adB"]
> **Explanation:** "adA" appears three times, "adB" appears twice, and "adC" appears once. Therefore, "adA" and "adB" are the two most frequently displayed ads.

**Example 2:**

> **Input:** impressions = [["10", "ad1"], ["11", "ad2"], ["12", "ad2"], ["13", "ad3"], ["14", "ad2"]], k = 1
> **Output:** ["ad2"]

**Example 3:**

> **Input:** impressions = [["1", "adA"], ["2", "adA"], ["3", "adA"], ["4", "adB"], ["5", "adB"], ["6", "adC"], ["7", "adC"], ["8", "adD"]], k = 2
> **Output:** ["adA", "adC"]

## Signature

```java
public List<String> getCommonAds(List<List<String>> impressions, int k)
```

## Test cases

**Case 1**

```
Input:    impressions = [["1", "adA"], ["2", "adB"], ["3", "adA"], ["4", "adC"], ["5", "adB"], ["6", "adA"]]
Input:    k = 2
Expected: ["adA", "adB"]
```

**Case 2**

```
Input:    impressions = [["10", "ad1"], ["11", "ad2"], ["12", "ad2"], ["13", "ad3"], ["14", "ad2"]]
Input:    k = 1
Expected: ["ad2"]
```

**Case 3**

```
Input:    impressions = [["1", "adA"], ["2", "adA"], ["3", "adA"], ["4", "adB"], ["5", "adB"], ["6", "adC"], ["7", "adC"], ["8", "adD"]]
Input:    k = 2
Expected: ["adA", "adC"]
```

**Case 4**

```
Input:    impressions = [["1", "adA"], ["2", "adA"], ["3", "adA"], ["4", "adB"], ["5", "adB"], ["6", "adC"], ["7", "adC"]]
Input:    k = 2
Expected: ["adA", "adC"]
```

**Case 5**

```
Input:    impressions = [["30", "adA"], ["10", "adB"], ["20", "adC"]]
Input:    k = 2
Expected: ["adC", "adB"]
```

**Case 6**

```
Input:    impressions = [["1", "only"], ["5", "only"], ["9", "only"]]
Input:    k = 3
Expected: ["only"]
```
