# Racing Points and Winner

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, SORTING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68e41d06319ce0401971957a/practice?questionId=68e8779c80f69c7a01706899 |

## Problem

In a MotoGP racing season, you are given a list `races`, where each element represents the finishing order of riders in a single race. Each race is a list of rider names, arranged from **first** to **last** place.

Riders earn points per race based on their finishing position:

* **1st place:** 15 points
* **2nd place:** 10 points
* **3rd place:** 5 points
* **4th place or lower:** 0 points

After each race, calculate the **overall standings** to show every rider's total points accumulated so far. Standings should be sorted in **descending order of total points**. If two riders have the same number of points, order them **lexicographically** by name.

Return a list representing the standings after each race, where each element is a list of strings in the format `"<riderName>:<points>"`, indicating the cumulative score of every rider up to that point.

**Constraints:**

- 1 ≤ `races.length` ≤ 100
- 1 ≤ `races[i].length` ≤ 100
- Each `races[i][j]` is a non-empty string of lowercase letters

**Example 1:**
> **Input:** races = [["lorenzo", "hayden", "dovizioso", "rossi", "marquez"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["marquez", "hayden", "rossi", "dovizioso", "lorenzo"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["hayden", "marquez", "lorenzo", "dovizioso", "rossi"]]
> **Output:** [["lorenzo:15","hayden:10","dovizioso:5","marquez:0","rossi:0"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["hayden:20","lorenzo:15","marquez:15","dovizioso:5","rossi:5"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["hayden:35","marquez:25","lorenzo:20","dovizioso:5","rossi:5"]]
> **Explanation:** After each race, print every rider and their current season total, sorted by points descending, then name alphabetically.

**Example 2:**
> **Input:** races = [["zara", "alice", "charlie", "bob", "david"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["bob", "david", "alice", "zara", "charlie"]]
> **Output:** [["zara:15","alice:10","charlie:5","bob:0","david:0"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["alice:15","bob:15","zara:15","david:10","charlie:5"]]

**Example 3:**
> **Input:** races = []
> **Output:** []

## 推荐算法

**逐场追加积分，比赛结束后保存一份全赛季排名**

每场比赛只改变本场参赛者的分数，但排名要覆盖截至此时出现过的所有车手，包括第四名以后尚未得分的人。每轮都把当时的排名写成独立字符串，后续加分才不会改变以前的榜单。

设全部参赛记录有 n 条，第 i 场后共有 uᵢ 名车手。按定长姓名计，平均时间 O(n + Σ uᵢ log(uᵢ+1))，辅助空间 O(max uᵢ)，所有榜单占 O(Σ uᵢ) 空间。

## 伪代码

```text
初始化空的赛季积分表，按时间顺序处理各场比赛
    从第一名起读取完赛名单
        前三名分别加 15、10、5 分，其余加 0 分，新车手即使得 0 分也登记
    取出累计表中的所有车手，按总分从高到低、同分按姓名字典序升序排列
    把各项写成「车手名:总分」，组成一份新榜单并存入结果
按比赛顺序返回所有榜单
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<List<String>> printCumulativeStandings(List<List<String>> races) {
        Map<String, Integer> scores = new HashMap<>();
        List<List<String>> result = new ArrayList<>();

        int[] points = {15, 10, 5, 0};

        for (int raceNum = 0; raceNum < races.size(); raceNum++) {
            List<String> race = races.get(raceNum);

            // Award points for this race
            for (int i = 0; i < race.size(); i++) {
                String rider = race.get(i);

                if (rider == null || rider.isEmpty()) {
                    continue;
                }

                int pointsEarned = i < points.length ? points[i] : 0;
                scores.put(rider, scores.getOrDefault(rider, 0) + pointsEarned);
            }

            // Get standings after this race
            List<List<String>> standings = getStandings(scores);
            List<String> raceStandings = new ArrayList<>();
            for (List<String> standing : standings) {
                String entry = standing.get(0) + ":" + standing.get(1);
                raceStandings.add(entry);
            }
            result.add(raceStandings);
        }

        return result;
    }

    private List<List<String>> getStandings(Map<String, Integer> scores) {
        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(scores.entrySet());

        sortedEntries.sort((a, b) -> {
            int pointCompare = b.getValue().compareTo(a.getValue()); // Descending points
            if (pointCompare != 0) {
                return pointCompare;
            }
            return a.getKey().compareTo(b.getKey()); // Ascending name
        });

        List<List<String>> standings = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : sortedEntries) {
            List<String> pair = new ArrayList<>();
            pair.add(entry.getKey());
            pair.add(String.valueOf(entry.getValue()));
            standings.add(pair);
        }

        return standings;
    }
}
```

## Signature

```java
public List<List<String>> printCumulativeStandings(List<List<String>> races)
```

## Test cases

**Case 1**

```
Input:    races = [["lorenzo", "hayden", "dovizioso", "rossi", "marquez"], ["marquez", "hayden", "rossi", "dovizioso", "lorenzo"], ["hayden", "marquez", "lorenzo", "dovizioso", "rossi"]]
Expected: [["lorenzo:15", "hayden:10", "dovizioso:5", "marquez:0", "rossi:0"], ["hayden:20", "lorenzo:15", "marquez:15", "dovizioso:5", "rossi:5"], ["hayden:35", "marquez:25", "lorenzo:20", "dovizioso:5", "rossi:5"]]
```

**Case 2**

```
Input:    races = [["zara", "alice", "charlie", "bob", "david"], ["bob", "david", "alice", "zara", "charlie"]]
Expected: [["zara:15", "alice:10", "charlie:5", "bob:0", "david:0"], ["alice:15", "bob:15", "zara:15", "david:10", "charlie:5"]]
```

**Case 3**

```
Input:    races = [["rider1", "rider2", "rider3", "rider4", "rider5"]]
Expected: [["rider1:15", "rider2:10", "rider3:5", "rider4:0", "rider5:0"]]
```

**Case 4**

```
Input:    races = [["a", "b", "c", "d", "e"], ["b", "c", "d", "e", "a"], ["c", "d", "e", "a", "b"], ["d", "e", "a", "b", "c"], ["e", "a", "b", "c", "d"]]
Expected: [["a:15", "b:10", "c:5", "d:0", "e:0"], ["b:25", "a:15", "c:15", "d:5", "e:0"], ["c:30", "b:25", "a:15", "d:15", "e:5"], ["c:30", "d:30", "b:25", "a:20", "e:15"], ["a:30", "b:30", "c:30", "d:30", "e:30"]]
```

**Case 5**

```
Input:    races = []
Expected: []
```

**Case 6**

```
Input:    races = [["rider1", "rider2", "rider3", "rider4", "rider5", "rider6", "rider7", "rider8"], ["rider8", "rider7", "rider6", "rider5", "rider4", "rider3", "rider2", "rider1"]]
Expected: [["rider1:15", "rider2:10", "rider3:5", "rider4:0", "rider5:0", "rider6:0", "rider7:0", "rider8:0"], ["rider1:15", "rider8:15", "rider2:10", "rider7:10", "rider3:5", "rider6:5", "rider4:0", "rider5:0"]]
```
