# F1 Last Lap Improvement

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | ARRAY, STRING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68c32daf1f64f4312b0a3e25/practice?questionId=68c32db81f64f4312b0a3e26 |

## Problem

In a Formula 1 race, each driver completes the **same** number of laps. You are given a list of driver names `drivers` and a 2D list `lapTimes`, where `lapTimes[i][j]` represents the time in seconds that the `$$i^{\\{th}}$$` driver took to finish the `$$j^{\\{th}}$$` lap. All drivers have the same number of laps, and each driver's times are given in order.

A driver's **last-lap improvement** is defined as the difference between their own **average lap time before the last lap** and their last lap time. Specifically, for a driver, calculate the average of all their laps except the last one, then subtract the time of the last lap from this average. A higher positive value means a greater improvement.

Return the name of the driver with the **greatest last-lap improvement**. If multiple drivers have the same improvement, return the one whose name comes first in lexicographical order.

**Constraints:**

* `$$2$$` ≤ `lapTimes[i].length` ≤ `$$10^3$$`
* `$$1$$` ≤ `drivers.length` = `lapTimes.length` ≤ `$$10^3$$`
* All `lapTimes[i][j]` are real numbers in the range `[0, 1000]`
* All driver names are unique and consist of only letters.

**Example 1:**

> **Input:** drivers = \["Hamilton", "Verstappen"], lapTimes = \[\[90.5, 91.0, 88.0], \[89.0, 90.5, 89.5]]
> **Output:** "Hamilton"
> **Explanation:**
>  * Hamilton's previous average is (90.5 + 91.0) / 2 = 90.75, last lap = 88.0, improvement = 2.75.
> * Verstappen's previous average is (89.0 + 90.5) / 2 = 89.75, last lap = 89.5, improvement = 0.25.
> * Hamilton has the greatest improvement.

**Example 2:**

> **Input:** drivers = \["Leclerc", "Russell"], lapTimes = \[\[95.0, 94.0, 91.0], \[92.0, 93.0, 92.5]]
> **Output:** "Leclerc"

**Example 3:**

> **Input:** drivers = \["Alonso", "Sainz", "Norris", "Piastri"], lapTimes = \[\[88.5, 87.0, 89.0, 85.5], \[90.0, 88.5, 87.0, 86.0], \[91.0, 90.0, 89.5, 87.0], \[89.0, 88.0, 90.0, 88.5]]
> **Output:** "Norris"

## 推荐算法

**比较末圈提升量的分子，并列按姓名选取**

所有车手圈数相同。将提升量乘以共同的正分母，就得到此前各圈总用时减去末圈用时乘此前圈数。用十进制数直接比较这个差，避免除法舍入影响并列。即使所有人都变慢，也要选出退步最少的人。

车手数 n，每人 m 圈。在输入数字精度和姓名长度有界、名单可随机访问时，时间 O(nm)，只保留当前合计和最佳候选，辅助空间 O(1)。

## 伪代码

```text
最佳车手先留空，不把提升量的下限设为 0
对每名车手，按十进制累加前 m−1 圈的用时
    算出比较值 = 前面各圈总用时 − 末圈用时 × (m−1)
    若尚无候选或比较值更大，就记录当前车手和比较值
    若比较值相同，保留姓名字典序较小者
返回最佳车手的姓名
```

## Solution

```java
import java.math.BigDecimal;
import java.util.List;

public class Solution {
    public String findBestLastLapImprovement(List<String> drivers, double[][] lapTimes) {
        BigDecimal bestGain = null;
        String bestDriver = null;
        for (int i = 0; i < drivers.size(); i++) {
            String name = drivers.get(i);
            double[] laps = lapTimes[i];
            int last = laps.length - 1;
            BigDecimal sum = BigDecimal.ZERO;
            for (int j = 0; j < last; j++) sum = sum.add(BigDecimal.valueOf(laps[j]));
            BigDecimal gain = sum.subtract(BigDecimal.valueOf(laps[last]).multiply(BigDecimal.valueOf(last)));
            if (bestGain == null || gain.compareTo(bestGain) > 0 ||
                    (gain.compareTo(bestGain) == 0 && name.compareTo(bestDriver) < 0)) {
                bestGain = gain;
                bestDriver = name;
            }
        }
        return bestDriver;
    }
}
```

## Signature

```java
public String findBestLastLapImprovement(List<String> drivers, double[][] lapTimes)
```

## Test cases

**Case 1**

```
Input:    drivers = ["Hamilton", "Verstappen"]
Input:    lapTimes = [[90.5, 91, 88], [89, 90.5, 89.5]]
Expected: "Hamilton"
```

**Case 2**

```
Input:    drivers = ["Leclerc", "Russell"]
Input:    lapTimes = [[95, 94, 91], [92, 93, 92.5]]
Expected: "Leclerc"
```

**Case 3**

```
Input:    drivers = ["Alonso", "Sainz", "Norris", "Piastri"]
Input:    lapTimes = [[88.5, 87, 89, 85.5], [90, 88.5, 87, 86], [91, 90, 89.5, 87], [89, 88, 90, 88.5]]
Expected: "Norris"
```

**Case 4**

```
Input:    drivers = ["Zhou", "Albon"]
Input:    lapTimes = [[95, 94, 92], [93, 91, 89.5]]
Expected: "Albon"
```

**Case 5**

```
Input:    drivers = ["Gasly", "Ocon"]
Input:    lapTimes = [[88, 85], [87, 86]]
Expected: "Gasly"
```

**Case 6**

```
Input:    drivers = ["Tsunoda", "Bottas"]
Input:    lapTimes = [[90, 88], [91, 89]]
Expected: "Bottas"
```

**Case 7**

```
Input:    drivers = ["Stroll", "Hulkenberg"]
Input:    lapTimes = [[89, 88, 92], [90, 91, 89.5]]
Expected: "Hulkenberg"
```

**Case 8**

```
Input:    drivers = ["Hamilton", "Verstappen", "Leclerc", "Russell"]
Input:    lapTimes = [[90.2, 89.8, 91, 90.5, 89.1, 88.5], [88.5, 89, 88.8, 89.2, 88.9, 87], [91, 90.5, 89.8, 90.2, 89.9, 88.2], [89.5, 90, 89.2, 90.1, 89.8, 87.5]]
Expected: "Russell"
```
