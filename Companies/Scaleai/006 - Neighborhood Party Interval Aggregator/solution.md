# Neighborhood Party Interval Aggregator

| Field | Value |
| --- | --- |
| Company | Scaleai |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/scaleai/coding-questions/69573ac31e6311b59b803d44/practice?questionId=695743551e6311b59b803d6a |

## Problem

A social events platform tracks parties organized in various neighborhoods. Each party is represented by two records, one in `partyWindows` and one in `geoDataList`, both sharing the same `partyId`.

You are given two 2D lists:
- `partyWindows`: each entry is `["<partyId>","<startHour>","<endHour>"]`
- `geoDataList`: each entry is `["<partyId>","<neighborhood>"]`

For each unique `neighborhood`, determine the **minimum** `startHour` and the **maximum** `endHour` from all parties held in that neighborhood. Format each result as a string: `"<neighborhood>:<earliestStartHour>:<latestEndHour>"`, where:

* `earliestStartHour` is the smallest `startHour` among all parties in the neighborhood.
* `latestEndHour` is the largest `endHour` among all parties in the neighborhood.

The returned list of strings can be in any order.

**Constraints:**

* 1 ≤ `partyWindows.size`, `geoDataList.size` ≤ 10<sup>4</sup>
* All `partyId` values found in `geoDataList` are present in `partyWindows`
* 0 ≤ `startHour` < `endHour` ≤ 23
* Each party appears exactly once in each list
* Each party belongs to exactly one neighborhood
* Neighborhood names are globally unique

**Example 1:**
> **Input:** partyWindows = [["p1","13","15"], ["p2","20","22"]], geoDataList = [["p1","TownA"], ["p2","TownA"]]
> **Output:** ["TownA:13:22"]
> **Explanation:** Both parties are in "TownA". Min start is 13, max end is 22.

**Example 2:**
> **Input:** partyWindows = [["a","9","11"], ["b","12","14"]], geoDataList = [["a","TownX"], ["b","TownY"]]
> **Output:** ["TownX:9:11","TownY:12:14"]

**Example 3:**
> **Input:** partyWindows = [["p5","10","12"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p1","8","9"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p3","20","21"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p2","7","14"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p4","13","18"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p6","6","23"]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;geoDataList = [["p1","Alpha"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p2","Alpha"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p3","Beta"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p4","Beta"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p5","Alpha"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["p6","Gamma"]]
> **Output:** ["Alpha:7:14","Beta:13:21","Gamma:6:23"]

## 推荐算法

**用聚会编号关联地点，按社区维护最早开始和最晚结束**

同一场聚会的时间和地点在两张表中的位置未必一致，必须用编号关联。同一社区只输出一个覆盖所有聚会的时间范围，即使两场之间有空档，也不必拆分或排序合并。

设有 n 场聚会、k 个社区，按定长编号和名称计，平均时间 O(n + k)，空间 O(n + k)。

## 伪代码

```text
从地点表建立「聚会编号 → 社区」索引
逐条读取聚会时间，按编号找到社区，把起止小时转为整数
    若社区首次出现，用本场起止时间初始化范围
    否则把起点更新为两个开始时间的较小值，把终点更新为两个结束时间的较大值
每个社区生成一行「社区:最早开始小时:最晚结束小时」
返回这些行，社区之间不要求排序
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<String> getNeighborhoodPartyBlocks(List<List<String>> partyWindows, List<List<String>> geoDataList) {
        // partyId -> neighborhood
        Map<String, String> idToNeighborhood = new HashMap<>();
        for (List<String> row : geoDataList) {
            String partyId = row.get(0);
            String neighborhood = row.get(1);
            idToNeighborhood.put(partyId, neighborhood);
        }

        // neighborhood -> [minStart, maxEnd]
        Map<String, int[]> neighborhoodRange = new HashMap<>();

        for (List<String> row : partyWindows) {
            String partyId = row.get(0);
            String neighborhood = idToNeighborhood.get(partyId);
            if (neighborhood == null) {
                continue;
            }

            int start = Integer.parseInt(row.get(1));
            int end = Integer.parseInt(row.get(2));

            int[] range = neighborhoodRange.get(neighborhood);
            if (range == null) {
                neighborhoodRange.put(neighborhood, new int[] {start, end});
            } else {
                if (start < range[0])
                    range[0] = start;
                if (end > range[1])
                    range[1] = end;
            }
        }

        List<String> out = new ArrayList<>();
        for (Map.Entry<String, int[]> e : neighborhoodRange.entrySet()) {
            String neighborhood = e.getKey();
            int[] range = e.getValue();
            out.add(neighborhood + ":" + range[0] + ":" + range[1]);
        }

        return out;
    }
}
```

## Signature

```java
public List<String> getNeighborhoodPartyBlocks(List<List<String>> partyWindows, List<List<String>> geoDataList)
```

## Test cases

**Case 1**

```
Input:    partyWindows = [["p1", "13", "15"], ["p2", "20", "22"]]
Input:    geoDataList = [["p1", "TownA", "CityX"], ["p2", "TownA", "CityX"]]
Expected: ["TownA:13:22"]
```

**Case 2**

```
Input:    partyWindows = [["a", "9", "11"], ["b", "12", "14"]]
Input:    geoDataList = [["a", "TownX", "CityA"], ["b", "TownY", "CityB"]]
Expected: ["TownX:9:11", "TownY:12:14"]
```

**Case 3**

```
Input:    partyWindows = [["p5", "10", "12"], ["p1", "8", "9"], ["p3", "20", "21"], ["p2", "7", "14"], ["p4", "13", "18"], ["p6", "6", "23"]]
Input:    geoDataList = [["p1", "Alpha", "City1"], ["p2", "Alpha", "City1"], ["p3", "Beta", "City2"], ["p4", "Beta", "City2"], ["p5", "Alpha", "City1"], ["p6", "Gamma", "City3"]]
Expected: ["Alpha:7:14", "Beta:13:21", "Gamma:6:23"]
```

**Case 4**

```
Input:    partyWindows = [["one", "15", "17"]]
Input:    geoDataList = [["one", "SoloTown", "CitySolo"]]
Expected: ["SoloTown:15:17"]
```

**Case 5**

```
Input:    partyWindows = [["n1", "0", "2"], ["n2", "21", "23"]]
Input:    geoDataList = [["n1", "Edge", "BorderCity"], ["n2", "Edge", "BorderCity"]]
Expected: ["Edge:0:23"]
```

**Case 6**

```
Input:    partyWindows = [["x1", "10", "12"], ["x2", "10", "12"], ["x3", "10", "12"]]
Input:    geoDataList = [["x1", "Same", "OneCity"], ["x2", "Same", "OneCity"], ["x3", "Same", "OneCity"]]
Expected: ["Same:10:12"]
```
