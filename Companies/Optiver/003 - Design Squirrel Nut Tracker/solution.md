# Design Squirrel Nut Tracker

| Field | Value |
| --- | --- |
| Company | Optiver |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/optiver/coding-questions/696bebbc6b040fa4d120bb79/practice?questionId=696bebd76b040fa4d120bb7a |

## Problem

Researchers are observing squirrels that hide nuts in underground storage locations and later retrieve them. You need to implement a tracker `SquirrelResearch` to simulate these actions.

The system manages a set of **storage locations**. Each location consists of multiple **levels**, indexed from `0` (deepest) upward. The capacity of each level follows the [Fibonacci sequence](https://en.wikipedia.org/wiki/Fibonacci_sequence) (`0, 1, 1, 2, 3, ...`) starting from the 3rd value:
- Level 0 (deepest): capacity 1
- Level 1: capacity 2
- Level 2: capacity 3
- Level 3: capacity 5
- Level 4: capacity 8
- ... and so on

Implement the `SquirrelResearch` class:

- `SquirrelResearch(List<String> locationIds, List<Integer> locationLevels)`
  Initializes the system with the given locations.
  - `locationIds` is a list of strings representing the IDs of the locations.
  - `locationLevels` is a list of integers where `locationLevels[i]` is the number of levels for `locationIds[i]`.

- `boolean HideNut(double timestamp, String locationId, String nutId, double nutWeight, double timeToExpire)`   Attempts to store a nut in the specified location. Returns `true` if successful, or `false` otherwise.
  - Locations are filled from the **deepest** level upward. A higher level is used only when all deeper levels are full.
  - Fails to store if:
    - The location ID is invalid or the location is completely full.
    - `nutId` already exists.
  - A nut expires strictly after `timestamp + timeToExpire`.

- `List<String> RetrieveNuts(double timestamp, String locationId, int maxCapacity)`  Retrieves up to `maxCapacity` nuts from a location,  and returns a list of retrieved `nutIds`  by following the rules below:
  - Nuts are retrieved starting from the **topmost non-empty level**.
  - Within a level, retrieve the **heaviest** nut first. Break ties with the lexicographically smaller `nutId`.
  - **50% Rule**: If the current topmost level is **strictly less than 50% full**, the squirrel can peek at the next lower level. If the lower level contains a nut **heavier** than the best nut in the topmost level, the squirrel retrieves from the lower level instead.
  - **Falling Nut Rule**: If a nut is removed from a level that is **not** the current topmost non-empty level (due to the 50% rule), the **lightest** nut from the level immediately above falls down to fill the empty slot.
  - Expired nuts are discarded immediately upon retrieval attempt and do not count toward `maxCapacity`.

**Constraints:**
- 1 ≤ `levels` < 32
- 1 ≤ `locations.length` < `$$2^{20}$$`
- All timestamps are floating-point and strictly increasing.
- 0 < `nutWeight` < 20

**Example 1:**
> **Input:**
> ["SquirrelResearch", "HideNut", "HideNut", "HideNut", "HideNut", "HideNut", "HideNut", "HideNut", "HideNut", "RetrieveNuts", "RetrieveNuts"]
> [[["locB"], [4]], [10, "locB", "n1", 10.0, 999], [10, "locB", "n2", 10.0, 999], [10, "locB", "n3", 10.0, 999], [10, "locB", "n4", 10.0, 999], [10, "locB", "n5", 10.0, 999], [10, "locB", "n6", 10.0, 999], [10, "locB", "n7", 2.0, 999], [10, "locB", "n8", 20.0, 5], [20, "locB", 1], [20, "locB", 1]]
>
> **Output:**
> [null, true, true, true, true, true, true, true, true, ["n4"], ["n5"]]
>
> **Explanation:**
> - `SquirrelResearch tracker = new SquirrelResearch(["locB"], [4]);` // Returns null. Initializes locB with 4 levels (capacities 1, 2, 3, 5).
> - `tracker.HideNut(10, "locB", "n1", 10.0, 999);` // Returns true. Fills Level 0 (full).
> - `tracker.HideNut(10, "locB", "n2", 10.0, 999);` // Returns true. Fills Level 1.
> - `tracker.HideNut(10, "locB", "n3", 10.0, 999);` // Returns true. Fills Level 1 (full).
> - `tracker.HideNut(10, "locB", "n4", 10.0, 999);` // Returns true. Fills Level 2.
> - `tracker.HideNut(10, "locB", "n5", 10.0, 999);` // Returns true. Fills Level 2.
> - `tracker.HideNut(10, "locB", "n6", 10.0, 999);` // Returns true. Fills Level 2 (full).
> - `tracker.HideNut(10, "locB", "n7", 2.0, 999);` // Returns true. Fills Level 3.
> - `tracker.HideNut(10, "locB", "n8", 20.0, 5);` // Returns true. Fills Level 3. "n8" expires at timestamp 15.
> - `tracker.RetrieveNuts(20, "locB", 1);` // Returns ["n4"]. "n8" (best in top level) is expired and discarded. Then Level 3 has only "n7". 50% rule applies (1 < 2.5), so we peek Level 2. Since "n4" (10g) > "n7" (2g), so "n4" is retrieved. And "n7" falls to Level 2.
> - `tracker.RetrieveNuts(20, "locB", 1);` // Returns ["n5"].  Level 2 contains "n5", "n6", "n7". "n5" is the heaviest/lexicographically first.

## 推荐算法

**按层维护重量有序集合，取出时检查半满规则和下落补位**

每层既要取最重的，又可能让最轻的下落，所以按重量降序、编号升序排列。只有顶层严格不到半满且下一层最重者更重时才能跨层。过期只在取出时判断，恰好到期仍可拿走；取走或丢弃都会腾出位置并释放编号。

设所有地点共 H 层，存有 N 颗，当前地点 h 层，单层至多 c 颗，一次实际移出 r 颗含过期项。按固定编号长度计，初始化平均时间 O(H)，存入平均时间 O(h+log(c+2))，取回平均时间 O(h+r log(c+2))，总空间 O(H+N)。

## 伪代码

```text
从深到浅按 1、2、3、5 依次相加得到容量，为每层建有序集合，全局记录占用中的编号
存入时，若地点无效、编号已占用或所有层已满，返回假
    从最深层起找首个有空位的层，按序插入重量、编号和到期时刻，登记编号并返回真
取回时，地点无效返回空列表；否则从最上方的非空层开始
还未取够且仍有存货时，重复以下步骤
    先选顶层最重者，同重选编号字典序较小的
    若顶层数量的两倍小于容量，且紧邻下层最重者严格更重，改选下层那颗
    移出所选项并释放编号，若当前时刻不晚于到期时刻才加入结果
    若从下层移出，让顶层末项落入下层并按序插好，顶层为空就向下找
返回取到的编号列表，丢弃的过期项不占取回名额
```

## Solution

```java
import java.util.*;

class SquirrelResearch {
    private record Nut(String id, double weight, double expiry) {}
    private final Comparator<Nut> order =
        Comparator.comparingDouble(Nut::weight).reversed().thenComparing(Nut::id);
    private final int[] capacity = new int[32];
    private final Map<String, List<NavigableSet<Nut>>> locations = new HashMap<>();
    private final Set<String> active = new HashSet<>();

    public SquirrelResearch(List<String> locationIds, List<Integer> locationLevels) {
        capacity[0] = 1;
        capacity[1] = 2;
        for (int i = 2; i < capacity.length; i++) {
            capacity[i] = capacity[i - 1] + capacity[i - 2];
        }
        for (int i = 0; i < locationIds.size(); i++) {
            List<NavigableSet<Nut>> levels = new ArrayList<>();
            for (int j = 0; j < locationLevels.get(i); j++) levels.add(new TreeSet<>(order));
            locations.put(locationIds.get(i), levels);
        }
    }

    public boolean HideNut(double timestamp, String locationId, String nutId,
                           double nutWeight, double timeToExpire) {
        List<NavigableSet<Nut>> levels = locations.get(locationId);
        if (levels == null || active.contains(nutId)) return false;
        for (int i = 0; i < levels.size(); i++) {
            if (levels.get(i).size() < capacity[i]) {
                levels.get(i).add(new Nut(nutId, nutWeight, timestamp + timeToExpire));
                active.add(nutId);
                return true;
            }
        }
        return false;
    }

    public List<String> RetrieveNuts(double timestamp, String locationId, int maxCapacity) {
        List<String> result = new ArrayList<>();
        List<NavigableSet<Nut>> levels = locations.get(locationId);
        if (levels == null) return result;
        int i = levels.size() - 1;
        while (result.size() < maxCapacity) {
            while (i >= 0 && levels.get(i).isEmpty()) i--;
            if (i < 0) break;
            NavigableSet<Nut> top = levels.get(i);
            NavigableSet<Nut> chosen = top;
            if (i > 0 && top.size() * 2 < capacity[i]) {
                NavigableSet<Nut> lower = levels.get(i - 1);
                if (!lower.isEmpty() && lower.first().weight() > top.first().weight()) chosen = lower;
            }
            Nut nut = chosen.pollFirst();
            active.remove(nut.id());
            if (timestamp <= nut.expiry()) result.add(nut.id());
            if (chosen != top) chosen.add(top.pollLast());
        }
        return result;
    }
}
```

## Signature

```java
public boolean HideNut(double timestamp, String locationId, String nutId, double nutWeight, double timeToExpire)
public List<String> RetrieveNuts(double timestamp, String locationId, int maxCapacity)
```

## Test cases

**Case 1**

```
# SquirrelResearch
Input:    arg0 = ["locB"]
Input:    arg1 = [4]
Expected: null
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n1"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n2"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n3"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n4"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n5"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n6"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n7"
Input:    nutWeight = 2
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n8"
Input:    nutWeight = 20
Input:    timeToExpire = 5
Expected: true
# RetrieveNuts
Input:    timestamp = 20
Input:    locationId = "locB"
Input:    maxCapacity = 1
Expected: ["n4"]
# RetrieveNuts
Input:    timestamp = 20
Input:    locationId = "locB"
Input:    maxCapacity = 1
Expected: ["n5"]
```

**Case 2**

```
# SquirrelResearch
Input:    arg0 = ["locA"]
Input:    arg1 = [3]
Expected: null
# HideNut
Input:    timestamp = 100
Input:    locationId = "locA"
Input:    nutId = "n1"
Input:    nutWeight = 10
Input:    timeToExpire = 1000
Expected: true
# HideNut
Input:    timestamp = 101
Input:    locationId = "locA"
Input:    nutId = "n2"
Input:    nutWeight = 20
Input:    timeToExpire = 1000
Expected: true
# HideNut
Input:    timestamp = 102
Input:    locationId = "locA"
Input:    nutId = "n3"
Input:    nutWeight = 15
Input:    timeToExpire = 1000
Expected: true
# RetrieveNuts
Input:    timestamp = 200
Input:    locationId = "locA"
Input:    maxCapacity = 1
Expected: ["n2"]
```

**Case 3**

```
# SquirrelResearch
Input:    arg0 = ["locC"]
Input:    arg1 = [2]
Expected: null
# HideNut
Input:    timestamp = 100
Input:    locationId = "locC"
Input:    nutId = "n1"
Input:    nutWeight = 10
Input:    timeToExpire = 50
Expected: true
# RetrieveNuts
Input:    timestamp = 151
Input:    locationId = "locC"
Input:    maxCapacity = 1
Expected: []
```

**Case 4**

```
# SquirrelResearch
Input:    arg0 = ["locD"]
Input:    arg1 = [2]
Expected: null
# HideNut
Input:    timestamp = 10
Input:    locationId = "locD"
Input:    nutId = "nA"
Input:    nutWeight = 10
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locD"
Input:    nutId = "nC"
Input:    nutWeight = 20
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locD"
Input:    nutId = "nB"
Input:    nutWeight = 20
Input:    timeToExpire = 100
Expected: true
# RetrieveNuts
Input:    timestamp = 20
Input:    locationId = "locD"
Input:    maxCapacity = 1
Expected: ["nB"]
```

**Case 5**

```
# SquirrelResearch
Input:    arg0 = ["locE"]
Input:    arg1 = [3]
Expected: null
# HideNut
Input:    timestamp = 0
Input:    locationId = "locE"
Input:    nutId = "n1"
Input:    nutWeight = 10
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 0
Input:    locationId = "locE"
Input:    nutId = "n2"
Input:    nutWeight = 20
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 0
Input:    locationId = "locE"
Input:    nutId = "n3"
Input:    nutWeight = 20
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 0
Input:    locationId = "locE"
Input:    nutId = "n4"
Input:    nutWeight = 1
Input:    timeToExpire = 100
Expected: true
# RetrieveNuts
Input:    timestamp = 10
Input:    locationId = "locE"
Input:    maxCapacity = 1
Expected: ["n2"]
# RetrieveNuts
Input:    timestamp = 10
Input:    locationId = "locE"
Input:    maxCapacity = 1
Expected: ["n3"]
```
