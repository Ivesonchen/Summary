# Find Minimum Score Threshold

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | GREEDY, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ae72afc8631a6568126db2/practice?questionId=68ae7b5ec8631a6568126dbe |

## Problem

You are given a dataset of games as a list `games`, where each element is a list of two strings: The first string represents the integer score, and the second string indicates the game result (either `"win`" or `"lose"`). You are also given a decimal `threshold` representing the **minimum** proportion of `"lose"` games required, as a floating number in the range \[0, 1].

Find the **smallest non-negative integer** target score `s` such that, among all games with a game score greater than or equal to `s`, the proportion of games with result `"lose"` is **at least** the provided threshold.

* The value of `s` you return **does not** need to match any game's actual score in the input.
* If no such `s` can meet the requirement, return `-1`.
* You may assume that the smallest possible value of `s` is `0`.

Notice the dataset may contain thousands of records. Therefore, your solution should efficiently identify the target score.

**Constraints:**

* 1 ≤ `games.length` ≤ `$$10^5$$`
* Each `games[i][0]` is a string representing a non-negative integer in the range \[0, `$$10^9$$`].
* Each `games[i][1]` is either "win" or "lose".
* 0 ≤ `threshold` ≤ 1

**Example 1:**

> **Input:** games = [["40", "lose"], ["20", "win"], ["50", "lose"], ["30", "win"],["40", "lose"]], threshold = 0.65
> **Output:** 21
> **Explanation:** The games with scores greater than or equal to 21 are ["40", "lose"], ["50", "lose"], ["30", "win"],["40", "lose"]. Among these, three are "lose" out of four games, which is 75%. This meets the 65% requirement. Any lower score would include more "win" games and reduce the proportion. Any score between 21 and 30 (inclusive) produces the same set, so 21 is the smallest valid score.

**Example 2:**

> **Input:** games = \[\["10", "lose"], \["20", "lose"] , threshold = 0.5
> **Output:** 0

**Example 3:**

> **Input:** games = \[\["10", "win"], \["20", "win"]], threshold = 0.5
> **Output:** -1

## 推荐算法

**从低到高整组移除分数，只检查剩余样本发生变化的门槛**

门槛升高时，败局比例可能升也可能降，不能直接对比例二分。门槛从分数 x 提高到 x+1，恰好排除所有 x 分的比赛。此后直到下一个分数都不会再改变样本，所以只需按顺序检查 0 和每个 x+1。

设有 n 场比赛、k 个不同分数。平均时间 O(n + k log(k+1))，空间 O(k)。

## 伪代码

```text
按分数分别统计场次和败局数，同时统计全体场次和败局数
若全体败局比例已达到要求，返回最小门槛 0
按分数从小到大逐组处理，记当前分数为 x
    从剩余场次和败局数中扣除整组的对应计数
    若已没有比赛就停止，空集合不算达标
    若剩余败局数除以剩余场次达到要求，立即返回 x+1
没有任何门槛满足要求就返回 −1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findMinScore(List<List<String>> games, double threshold) {
        Map<Integer, int[]> map = new HashMap<>(); // Key: score, value: [totalCount, loseCount]
        int totalCount = 0, loseCount = 0;

        // Count games and "lose" games for each score
        for (List<String> game : games) {
            int gameScore = Integer.parseInt(game.get(0));
            String result = game.get(1);

            int[] countArray;
            if (map.containsKey(gameScore)) {
                countArray = map.get(gameScore);
            } else {
                countArray = new int[2];
                map.put(gameScore, countArray);
            }

            countArray[0] += 1;

            if ("lose".equals(result)) {
                countArray[1] += 1;
                loseCount += 1;
            }
            totalCount += 1;
        }

        if (totalCount > 0 && (double) loseCount / totalCount >= threshold) {
            return 0;
        }

        List<Integer> sortedScores = new ArrayList<>(map.keySet());
        Collections.sort(sortedScores);

        int remainingGameCount = totalCount;
        int remainingLoseCount = loseCount;

        // Scan thresholds in increasing score order
        for (int score : sortedScores) {
            int[] countsForScore = map.get(score);
            remainingGameCount -= countsForScore[0];
            remainingLoseCount -= countsForScore[1];

            if (remainingGameCount == 0) {
                break; // No games left at or above this threshold
            }

            double loseRatio = (double) remainingLoseCount / remainingGameCount;
            if (loseRatio >= threshold) {
                return score + 1;
            }
        }
        return -1;
    }
}
```

## Signature

```java
public int findMinScore(List<List<String>> games, double threshold)
```

## Test cases

**Case 1**

```
Input:    games = [["40", "lose"], ["20", "win"], ["50", "lose"], ["30", "win"], ["40", "lose"]]
Input:    threshold = 0.65
Expected: 21
```

**Case 2**

```
Input:    games = [["10", "lose"], ["20", "lose"]]
Input:    threshold = 0.5
Expected: 0
```

**Case 3**

```
Input:    games = [["10", "win"], ["20", "win"]]
Input:    threshold = 0.5
Expected: -1
```

**Case 4**

```
Input:    games = [["30", "win"], ["30", "lose"], ["30", "lose"]]
Input:    threshold = 0.6
Expected: 0
```

**Case 5**

```
Input:    games = [["10", "win"], ["20", "lose"]]
Input:    threshold = 1
Expected: 11
```

**Case 6**

```
Input:    games = [["35", "lose"], ["55", "win"], ["15", "win"], ["45", "lose"], ["25", "lose"], ["65", "lose"], ["35", "win"], ["25", "win"], ["55", "lose"], ["35", "lose"]]
Input:    threshold = 0.75
Expected: 36
```

**Case 7**

```
Input:    games = [["60", "lose"], ["40", "win"], ["90", "lose"], ["20", "win"], ["50", "lose"], ["70", "win"], ["10", "win"], ["80", "lose"], ["30", "lose"], ["40", "lose"]]
Input:    threshold = 0.9
Expected: 71
```
