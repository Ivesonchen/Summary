# Assign Random Ads

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a19fec7c81f779dc6a2370c/practice?questionId=6a19fed3c81f779dc6a2370d |

## Problem

You are building a simple ads platform that assigns ads to browser positions for a specific user.

You are given the following inputs:

* `browserPositions`: a list of browser position names. Positions must be considered in the given order.
* `candidateAds`: a list of ads that may be shown during this call.
* `userAdState`: a map from `adId` to the number of times the user has already seen that ad.

  * An `adId` missing from `userAdState` has a display count of `0`.
  * Entries in `userAdState` for ads not included in `candidateAds` do not affect the result.

You are also given a custom data structure `Ad`:

```java
class Ad {
    String adId;
    int maxDisplay;
}
```

* `adId` is the unique identifier of the ad.
* `maxDisplay` is the maximum number of times the ad may be shown to this user.

You must assign at most one ad to each browser position.

An ad may be assigned only when its current display count is **strictly less than** its `maxDisplay`. Each successful assignment immediately increases that ad's display count by `1`, and the updated count applies to all remaining positions in the same call.

The following selection rules apply:

* Ads that have not yet been selected during the current call are preferred.
* As long as at least one eligible ad has not been used in the current call, the selected ad must come from those unused eligible ads.
* Once every currently eligible ad has been used at least once, eligible ads may be selected again.
* Whenever multiple ads satisfy the applicable rule, choose one of them **uniformly at random**.
* An ad must never be assigned after reaching its `maxDisplay`.
* If no ad is eligible for a position, leave that position unfilled.

Return a list of successful assignments in the same order as their corresponding positions. Each assignment must use the following format:
`"<adId>:<position>"`. Unfilled positions are omitted from the result.

Because ad selection is random, the same input may produce different valid outputs. Any output is correct if it follows all eligibility, display-limit, unused-ad preference, randomness, and ordering rules.

**Constraints:**

* 1 ≤ `browserPositions.size()` ≤ 100
* 1 ≤ `candidateAds.size()` ≤ 1000
* Every `adId` in `candidateAds` is non-empty and distinct.
* 1 ≤ `maxDisplay` ≤ 1000 for every ad.
* All counts in `userAdState` are non-negative integers.

**Example:**

> **Input:** browserPositions = ["top", "bottom", "sidebar"], candidateAds = [Ad("ad-1", 5), Ad("ad-2", 5), Ad("ad-3", 5)], userAdState = {}
>
> **Output (one possible result):** ["ad-3:top", "ad-2:bottom", "ad-1:sidebar"]
>
> **Explanation:** All three ads are initially eligible. Since an unused eligible ad must be preferred for each position, the three positions receive three different ads. The order is random, so any permutation of the three ads is valid.

## Signature

```java
public List<List<Integer>> assignAds(List<String> positions, List<String> candidateAds, List<Integer> limits, List<Integer> counts)
```

## Test cases

**Case 1**

```
Input:    positions = ["top", "bottom", "middle"]
Input:    candidateAds = ["A", "B", "C"]
Input:    limits = [2, 1, 3]
Input:    counts = [1, 1, 0]
Expected: [[0, 2, -1], [2, 1, 1]]
```

**Case 2**

```
Input:    positions = ["p1", "p2", "p3", "p4"]
Input:    candidateAds = ["X", "Y", "Z", "W"]
Input:    limits = [1, 2, 1, 3]
Input:    counts = [1, 0, 1, 2]
Expected: [[1, 3, -1, -1], [1, 1, 1, 3]]
```

**Case 3**

```
Input:    positions = ["x", "y", "z"]
Input:    candidateAds = ["A", "B", "C", "D", "E"]
Input:    limits = [1, 1, 1, 2, 5]
Input:    counts = [1, 1, 1, 1, 4]
Expected: [[3, 4, -1], [1, 1, 1, 2, 5]]
```

**Case 4**

```
Input:    positions = ["p1", "p2", "p3"]
Input:    candidateAds = ["A", "B", "C"]
Input:    limits = [1, 2, 3]
Input:    counts = [1, 2, 3]
Expected: [[-1, -1, -1], [1, 2, 3]]
```

**Case 5**

```
Input:    positions = ["a", "b", "c", "d"]
Input:    candidateAds = ["P", "Q"]
Input:    limits = [10, 10]
Input:    counts = [3, 7]
Expected: [[0, 1, -1, -1], [4, 8]]
```

**Case 6**

```
Input:    positions = ["only"]
Input:    candidateAds = ["X"]
Input:    limits = [1]
Input:    counts = [0]
Expected: [[0], [1]]
```

**Case 7**

```
Input:    positions = ["s1", "s2", "s3"]
Input:    candidateAds = ["A", "B", "C", "D", "E"]
Input:    limits = [1, 1, 3, 2, 1]
Input:    counts = [0, 1, 2, 2, 0]
Expected: [[0, 2, 4], [1, 1, 3, 2, 1]]
```

**Case 8**

```
Input:    positions = ["top", "bottom"]
Input:    candidateAds = ["A", "B", "C", "D"]
Input:    limits = [5, 5, 5, 5]
Input:    counts = [0, 1, 2, 3]
Expected: [[0, 1], [1, 2, 2, 3]]
```
