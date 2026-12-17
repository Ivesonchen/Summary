# Find Common Free Days

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY, PREFIX_SUM |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/680fba682590daeb41a329b4/practice?questionId=680fc0442590daeb41a329b8 |

## Problem

Given a list of time blocks `[person_id, start_day, end_day]` where each block indicates a person's busy days (inclusive), generate an array of days where all people are free.

Each `person_id` is used only to group intervals for the same person, which should be merged accordingly. Days are **1-indexed**, meaning the count starts from day 1.

Find all days when **everyone is simultaneously available**.

**Example 1:**
> **Input:** intervals = [[1, 1, 2], [1, 4, 5]]
> **Output:** [3]
> **Explanation:** Person 1 is busy on days [1, 2] and [4, 5]. Therefore, free days should be [3].

**Example 2:**
> **Input:** intervals = [[1, 1, 3], [2, 2, 4], [3, 3, 5]]
> **Output:** []

**Example 3:**
> **Input:** intervals = [[1, 1, 2], [2, 3, 4], [3, 5, 6]]
> **Output:** []

## 推荐算法

**按天做区间差分，找没有任何忙碌记录的日子**

只需知道某天有没有人忙，不必知道具体几人。同一人重叠的记录即使重复计数，也不改变覆盖数是否为零。题目没有给出日历终点，这里从第 1 天查到最后一个忙碌日。

有 n 段记录，最晚结束日为 D。时间 O(n + D)，差分表和输出总空间 O(D)。

## 伪代码

```text
没有记录就返回空数组，否则找到最晚结束日 D
对每段忙碌记录，不区分人员编号
    在开始日加一，若结束日早于 D，在结束日的次日减一
从第 1 天到第 D 天逐日累加差分，得到当天的忙碌记录数
    计数为零就把当天加入空闲日列表
按升序返回这些日期
```

## Solution

```java
import java.util.*;

public class Solution {

  public int[] everyoneAvailable(int[][] intervals) {
    if (intervals == null || intervals.length == 0) {
      return new int[0];
    }

    int maxDay = 0;
    for (int[] interval : intervals) {
      maxDay = Math.max(maxDay, interval[2]);
    }

    int[] diff = new int[maxDay + 2]; // 1-based indexing up to maxDay + 1

    for (int[] interval : intervals) {
      int start = interval[1];
      int end = interval[2];
      diff[start]++;
      if (end + 1 <= maxDay) {
        diff[end + 1]--;
      }
    }

    List<Integer> freeDays = new ArrayList<>();
    int currentBusy = 0;
    for (int day = 1; day <= maxDay; day++) {
      currentBusy += diff[day];
      if (currentBusy == 0) {
        freeDays.add(day);
      }
    }

    int[] result = new int[freeDays.size()];
    for (int i = 0; i < freeDays.size(); i++) {
      result[i] = freeDays.get(i);
    }
    return result;
  }
}
```

## Signature

```java
public int[] everyoneAvailable(int[][] blocks)
```

## Test cases

**Case 1**

```
Input:    blocks = [[1, 1, 2], [1, 4, 5]]
Expected: [3]
```

**Case 2**

```
Input:    blocks = [[1, 1, 3], [2, 2, 4], [3, 3, 5]]
Expected: []
```

**Case 3**

```
Input:    blocks = [[1, 1, 2], [2, 3, 4], [3, 5, 6]]
Expected: []
```
