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
