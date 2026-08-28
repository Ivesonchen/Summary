# Find Free Bucket ID Ranges

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | ARRAY, SIMULATION |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6a7cd36cd713d873ca7ac6ee/practice?questionId=6a7cd372d713d873ca7ac6ef |

## Problem

An ID allocator manages the inclusive integer ID space from `0` through `999`. Each allocated range belongs to a named bucket, and allocations never overlap.

You are given `bucketRanges`, an array whose entries have the form `[bucketName, startId, endId]`. `startId` and `endId` are **inclusive** decimal strings. Entries may be unsorted, and a bucket may own multiple ranges.

Return every **maximal** contiguous range that is not allocated to any bucket. Each returned range has the form `[startId, endId]`, ordered by increasing `startId`.

**Constraints:**

- 0 ≤ `bucketRanges.size()` ≤ 1000.
- 0 ≤ `startId` ≤ `endId` ≤ 999.

**Example 1:**

> **Input:** bucketRanges = [["x", "800", "849"], ["y", "100", "250"], ["x", "300", "399"], ["z", "0", "0"], ["y", "401", "450"], ["x", "451", "500"]]
> **Output:** [[1, 99], [251, 299], [400, 400], [501, 799], [850, 999]]
> **Explanation:** The allocated IDs are 0, 100 through 250, 300 through 399, 401 through 500, and 800 through 849. The remaining maximal unallocated ranges are [1, 99], [251, 299], [400, 400], [501, 799], and [850, 999].

**Example 2:**

> **Input:** bucketRanges = [["control", "0", "99"], ["enabled1", "100", "199"], ["enabled2", "300", "349"]]
> **Output:** [[200, 299], [350, 999]]

**Example 3:**

> **Input:** bucketRanges = [["full", "0", "999"]]
> **Output:** []

## Signature

```java
public List<List<Integer>> findUnallocatedRanges(List<List<String>> bucketRanges)
```

## Test cases

**Case 1**

```
Input:    bucketRanges = [["x", "800", "849"], ["y", "100", "250"], ["x", "300", "399"], ["z", "0", "0"], ["y", "401", "450"], ["x", "451", "500"]]
Expected: [[1, 99], [251, 299], [400, 400], [501, 799], [850, 999]]
```

**Case 2**

```
Input:    bucketRanges = [["control", "0", "99"], ["enabled1", "100", "199"], ["enabled2", "300", "349"]]
Expected: [[200, 299], [350, 999]]
```

**Case 3**

```
Input:    bucketRanges = [["full", "0", "999"]]
Expected: []
```

**Case 4**

```
Input:    bucketRanges = []
Expected: [[0, 999]]
```

**Case 5**

```
Input:    bucketRanges = [["middle", "100", "199"], ["start", "0", "99"], ["next", "200", "250"]]
Expected: [[251, 999]]
```

**Case 6**

```
Input:    bucketRanges = [["middle", "2", "499"], ["end", "501", "998"], ["start", "0", "0"]]
Expected: [[1, 1], [500, 500], [999, 999]]
```

**Case 7**

```
Input:    bucketRanges = [["center", "400", "599"]]
Expected: [[0, 399], [600, 999]]
```
