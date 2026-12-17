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

## 推荐算法

**用占用标记表覆盖闭区间，再扫描连续的空闲段**

编号只有 0 到 999，直接按编号标记比先整理桶名更直接。每遇到一段空闲区就一直走到首个已占用编号或上界之外，因此得到的每个区间都不能再延长，且天然按起点升序排列。

设有 n 条分配记录，编号总数 U=1000。已分配区间不重叠，标记与扫描总时间 O(n+U)，空间 O(U)，在固定编号范围内为常数。

## 伪代码

```text
为 0 到 999 的编号建立全部空闲的标记表
逐条解析起止编号，把两端及之间的编号都标为已占用
从编号 0 向右扫描
    遇到已占用编号就前进一步
    遇到空闲编号就记作起点，连续跳过所有空闲编号，最远到 1000
    追加从起点到当前编号减 1 的闭区间
返回所有空闲区间，全部占用时返回空列表
```

## Solution

```java
import java.util.*;

class Solution {
    private static final int MIN_ID = 0;
    private static final int MAX_ID = 999;

    public List<List<Integer>> findUnallocatedRanges(List<List<String>> bucketRanges) {
        boolean[] allocated = new boolean[MAX_ID + 1];
        for (List<String> bucketRange : bucketRanges) {
            int startId = Integer.parseInt(bucketRange.get(1));
            int endId = Integer.parseInt(bucketRange.get(2));
            for (int id = startId; id <= endId; id++) {
                allocated[id] = true;
            }
        }

        List<List<Integer>> unallocatedRanges = new ArrayList<>();
        int id = MIN_ID;
        while (id <= MAX_ID) {
            if (allocated[id]) {
                id++;
                continue;
            }

            int startId = id;
            while (id <= MAX_ID && !allocated[id]) {
                id++;
            }
            unallocatedRanges.add(Arrays.asList(startId, id - 1));
        }

        return unallocatedRanges;
    }
}
```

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
