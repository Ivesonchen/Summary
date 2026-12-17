# Thrilling Teleporters

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68c9aaec212d48d6e0f5977b/practice?questionId=68c9aaf3212d48d6e0f5977c |

## Problem

A board game, called "Thrilling Teleporters",  consists of squares numbered from `0` to `lastSquare`. Some squares contain **teleporters** that instantly move a player to a new square. Each teleporter is described by a string `"from,to"`, where landing on `from` moves the player to `to`, and each `from` is unique.

At the start of a turn, a player is on `currentSquare`. The player rolls a die with `dieSides` faces, numbered from `1` to `dieSides`. The turn proceeds as follows:

- The player **moves forward** by the number shown on the die.
- If this move would land at or past `lastSquare`, the player **stops** at `lastSquare` and does **not** activate any teleporter.
- Otherwise, if the player lands on a square with a teleporter, they are instantly moved to that teleporter's destination. Only **one** teleporter can be activated per turn, even if the destination also contains a teleporter.

Return the set of **distinct** squares the player could end up on **after exactly one turn**. The order of returned values does not matter.

**Constraints:**

* 0 ≤ `currentSquare` ≤ `lastSquare` ≤ 1000
* 1 ≤ `dieSides` ≤ `lastSquare + 1`
* 0 ≤ `teleporters.length` ≤ `lastSquare + 1`
* Each `from` and `to` are integers in the range `[0, lastSquare]`

**Example 1:**
> **Input:** teleporters = \["3,1", "4,2", "5,10"], dieSides = 6, currentSquare = 0, lastSquare = 20
> **Output:** \[1, 2, 6, 10]
> **Explanation:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1759191843/production/post/68c9aaec212d48d6e0f5977b/pvftmptyuorjbj1vukkp.png" alt="" height="200" width="800" />
> * Rolling 1 lands on 1 (no teleporter).
> * Rolling 2 lands on 2 (no teleporter).
> * Rolling 3 lands on 3, teleports to 1.
> * Rolling 4 lands on 4, teleports to 2.
> * Rolling 5 lands on 5, teleports to 10.
> * Rolling 6 lands on 6 (no teleporter).
>
> After removing duplicates, the set of distinct possible destinations is {1, 2, 6, 10}.
>

**Example 2:**

> **Input:** teleporters = \[], dieSides = 6, currentSquare = 5, lastSquare = 20
> **Output:** \[6, 7, 8, 9, 10, 11]

**Example 3:**

> **Input:** teleporters = \["18,5"], dieSides = 6, currentSquare = 16, lastSquare = 20
> **Output:** \[17, 5, 19, 20]

## 推荐算法

**枚举一次掷骰的落点，先判终点再传送**

骰子点数超过剩余距离时，所有超出的点数都会停在同一终点。其余点数的落点可以直接查一次传送表，即使传到另一个入口也不继续。不同点数可能落在同一格，用集合合并即可。

传送器数 t，实际枚举点数 r = min(骰面数, 剩余距离)。平均时间 O(t + r + 1)，含结果的空间 O(t + r + 1)。

## 伪代码

```text
解析每个「入口,出口」，建立按入口查出口的表
若起点已在终点，只返回终点
对 1 到 r 的每个点数，计算当前位置加点数
    恰好到达终点就直接记入集合，不触发传送
    其余落点若有传送器就记一次传送后的格子，否则记落点本身
若骰面数大于剩余距离，也把终点加入集合
返回所有不同的可能终点位置
```

## Solution

```java
import java.util.*;

public class Solution {

    public List<Integer> destinations(String[] teleporters, int dieSides, int currentSquare, int lastSquare) {
        // Parse teleporters
        Map<Integer, Integer> tpMap = new HashMap<>();
        for (String teleporter : teleporters) {
            String[] parts = teleporter.split(",");
            int from = Integer.parseInt(parts[0].trim());
            int to = Integer.parseInt(parts[1].trim());
            tpMap.put(from, to);
        }

        // Preserve die-roll order and remove duplicates
        Set<Integer> results = new LinkedHashSet<>();

        // If already at or beyond lastSquare, you stop there
        if (currentSquare >= lastSquare) {
            results.add(lastSquare);
            return new ArrayList<>(results);
        }

        int remaining = lastSquare - currentSquare;
        int rollsToProcess = Math.min(dieSides, remaining);

        for (int roll = 1; roll <= rollsToProcess; roll++) {
            int position = currentSquare + roll;

            // If you land exactly on lastSquare, you stop (no teleporter)
            if (position == lastSquare) {
                results.add(lastSquare);
                continue;
            }

            Integer tpDest = tpMap.get(position);
            results.add(tpDest != null ? tpDest : position);
        }

        // Any roll that would overshoot just lands at lastSquare once
        if (dieSides > remaining) {
            results.add(lastSquare);
        }

        return new ArrayList<>(results);
    }
}
```

## Signature

```java
public List<Integer> destinations(String[] teleporters, int dieSides, int currentSquare, int lastSquare)
```

## Test cases

**Case 1**

```
Input:    teleporters = ["3,1", "4,2", "5,10"]
Input:    dieSides = 6
Input:    currentSquare = 0
Input:    lastSquare = 20
Expected: [1, 2, 6, 10]
```

**Case 2**

```
Input:    teleporters = []
Input:    dieSides = 6
Input:    currentSquare = 5
Input:    lastSquare = 20
Expected: [6, 7, 8, 9, 10, 11]
```

**Case 3**

```
Input:    teleporters = ["18,5"]
Input:    dieSides = 6
Input:    currentSquare = 16
Input:    lastSquare = 20
Expected: [17, 5, 19, 20]
```

**Case 4**

```
Input:    teleporters = ["7,3", "8,1"]
Input:    dieSides = 4
Input:    currentSquare = 5
Input:    lastSquare = 15
Expected: [6, 3, 1, 9]
```

**Case 5**

```
Input:    teleporters = ["5,10", "6,22", "39,40", "40,49", "47,29"]
Input:    dieSides = 6
Input:    currentSquare = 3
Input:    lastSquare = 50
Expected: [4, 10, 22, 7, 8, 9]
```

**Case 6**

```
Input:    teleporters = ["20,5"]
Input:    dieSides = 6
Input:    currentSquare = 20
Input:    lastSquare = 20
Expected: [20]
```

**Case 7**

```
Input:    teleporters = ["3,8", "8,9", "9,3"]
Input:    dieSides = 6
Input:    currentSquare = 1
Input:    lastSquare = 15
Expected: [2, 8, 4, 5, 6, 7]
```

**Case 8**

```
Input:    teleporters = ["19,25"]
Input:    dieSides = 10
Input:    currentSquare = 15
Input:    lastSquare = 20
Expected: [16, 17, 18, 25, 20]
```
