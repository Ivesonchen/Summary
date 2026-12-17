# Datapoint Window Sum by Tag

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/696c4ca06b040fa4d120bc98/practice?questionId=696c54fe6b040fa4d120bca7 |

## Problem

In a monitoring or logging system, each record represents a datapoint collected over time. Every datapoint contains:

* `tags`: a list of strings describing metadata (e.g., environment or category),
* `timestamp`: an integer representing when the datapoint was recorded,
* `value`: an integer metric associated with the datapoint.

You are given an array `datapoints`, along with a target string `tag` and an integer `k`.

Consider only the records whose `tags` contain `tag`. When these records are arranged in ascending order of `timestamp`, return an array containing the sum of `value` for every group of exactly `k` consecutive records in this order. If fewer than `k` such records exist, return an empty array.

**Constraints:**

* 1 ≤ `datapoints.length` ≤ 10<sup>5
* 1 ≤ `k` ≤ 10<sup>5
* Each `tags` list is non-empty and contains only non-empty strings

**Example 1:**
> **Input:**
datapoints = [
> &nbsp;              {"tags": ["env:dev"], "timestamp": 1, "value": 10},
> &nbsp;              {"tags": ["env:prod"], "timestamp": 2, "value": 20},
> &nbsp;              {"tags": ["env:dev"], "timestamp": 3, "value": 30},
> &nbsp;              {"tags": ["env:dev"], "timestamp": 4, "value": 40}
> &nbsp;            ],
>tag = "env:dev", k = 2
> **Output:** [40, 70]
> **Explanation:** Only datapoints whose tags include "env:dev" are considered, which leaves the datapoints with values 10, 30, and 40. After sorting them by timestamp, each consecutive window of size 2 is summed: 10 + 30 = 40 and 30 + 40 = 70.

**Example 2:**
> **Input:**
> datapoints = [
> &nbsp;              {"tags": ["a"], "timestamp": 5, "value": 3},
> &nbsp;              {"tags": ["a"], "timestamp": 1, "value": 7}
> &nbsp;            ],
> tag = "a", k = 2
> **Output:** [10]

**Example 3:**
> **Input:**
> datapoints = [
> &nbsp;              {"tags": ["x"], "timestamp": 1, "value": 5},
> &nbsp;              {"tags": ["y"], "timestamp": 2, "value": 6}
> &nbsp;            ],
> tag = "z", k = 1
> **Output:**  []

## 推荐算法

**先按标签过滤并稳定排序，再滑动固定长度的窗口**

连续指筛选后按时间排列的连续 k 条记录，不是连续 k 分钟。先过滤可以避免无关数据占用窗口位置。相邻窗口只差一进一出，因此第一个窗口之后不必重算整段和。

设所有记录共 T 个标签，命中 m 条。按一次标签比较耗时 O(1) 计，时间 O(T + m log(m + 1))，空间 O(m)。整数接口假设各窗口和在 int 范围内。

## 伪代码

```text
逐条检查标签列表，含目标标签的记录只收一次
记录不足 k 条就返回空列表
按时间戳升序稳定排序，同一时刻保持输入次序，依次取出数值
把前 k 个值的和记作第一项结果
依次读入剩下的值
    从当前和中减去向前数 k 个位置的值，再加上新值，把新和追加到结果
返回各个完整窗口的和
```

## Solution

```java
import java.util.*;

class DataPoint {
    List<String> tags;
    int timestamp;
    int value;

    DataPoint(List<String> tags, int timestamp, int value) {
        this.tags = tags;
        this.timestamp = timestamp;
        this.value = value;
    }
}

public class Solution {
    public List<Integer> datepointWindowSumByTag(List<DataPoint> datapoints, String tag, int k) {
        List<DataPoint> filtered = new ArrayList<>();
        for (DataPoint point : datapoints) {
            if (point.tags.contains(tag)) {
                filtered.add(point);
            }
        }

        if (filtered.size() < k) {
            return new ArrayList<>();
        }

        filtered.sort(Comparator.comparingInt(p -> p.timestamp));

        List<Integer> values = new ArrayList<>();
        for (DataPoint point : filtered) {
            values.add(point.value);
        }

        List<Integer> result = new ArrayList<>();
        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += values.get(i);
        }
        result.add(windowSum);

        for (int i = k; i < values.size(); i++) {
            windowSum -= values.get(i - k);
            windowSum += values.get(i);
            result.add(windowSum);
        }

        return result;
    }

    public static void test1() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("env:dev"), 1, 10),
            new DataPoint(List.of("env:prod"), 2, 20),
            new DataPoint(List.of("env:dev"), 3, 30),
            new DataPoint(List.of("env:dev"), 4, 40)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "env:dev", 2);

        System.out.println("=== Test1 ===");
        System.out.println(res + "\n");
        // Expected: [40, 70]
    }

    public static void test2() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("a"), 5, 3),
            new DataPoint(List.of("a"), 1, 7)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "a", 2);

        System.out.println("=== Test2 ===");
        System.out.println(res + "\n");
        // Expected: [10]
    }

    public static void test3() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("x"), 1, 5),
            new DataPoint(List.of("y"), 2, 6)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "z", 1);

        System.out.println("=== Test3 ===");
        System.out.println(res + "\n");
        // Expected: []
    }

    public static void test4() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("t"), 2, 4),
            new DataPoint(List.of("t"), 2, 6),
            new DataPoint(List.of("t"), 1, 5)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "t", 2);

        System.out.println("=== Test4 ===");
        System.out.println(res + "\n");
        // Expected: [9, 10]
    }

    public static void test5() {
        List<DataPoint> datapoints = List.of(
            new DataPoint(List.of("env:dev", "service:a"), 1, 5),
            new DataPoint(List.of("env:prod", "service:a"), 2, 10),
            new DataPoint(List.of("env:dev", "service:b"), 3, 15),
            new DataPoint(List.of("env:dev", "service:a"), 4, 20)
        );

        List<Integer> res =
            new Solution().datepointWindowSumByTag(datapoints, "env:dev", 2);

        System.out.println("=== Test5 ===");
        System.out.println(res + "\n");
        // Expected: [20, 35]
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }
}
```

## Test cases

**Case 1**

```
Input:    arg0 = [["env:dev", "1", "10"], ["env:prod", "2", "20"], ["env:dev", "3", "30"], ["env:dev", "4", "40"]]
Input:    arg1 = "env:dev"
Input:    arg2 = 2
Expected: [40, 70]
```

**Case 2**

```
Input:    arg0 = [["a", "5", "3"], ["a", "1", "7"]]
Input:    arg1 = "a"
Input:    arg2 = 2
Expected: [10]
```

**Case 3**

```
Input:    arg0 = [["x", "1", "5"], ["y", "2", "6"]]
Input:    arg1 = "z"
Input:    arg2 = 1
Expected: []
```

**Case 4**

```
Input:    arg0 = [["env:test", "1", "10"]]
Input:    arg1 = "env:test"
Input:    arg2 = 2
Expected: []
```

**Case 5**

```
Input:    arg0 = [["t", "2", "4"], ["t", "2", "6"], ["t", "1", "5"]]
Input:    arg1 = "t"
Input:    arg2 = 2
Expected: [9, 10]
```

**Case 6**

```
Input:    arg0 = [["m", "1", "1.5"], ["m", "2", "2"], ["m", "3", "3.5"]]
Input:    arg1 = "m"
Input:    arg2 = 2
Expected: [3.5, 5.5]
```

**Case 7**

```
Input:    arg0 = [["load", "0", "0"], ["load", "1", "1"], ["load", "2", "2"], ["load", "3", "3"], ["load", "4", "4"], ["load", "5", "5"], ["load", "6", "6"], ["load", "7", "7"], ["load", "8", "8"], ["load", "9", "9"]]
Input:    arg1 = "load"
Input:    arg2 = 3
Expected: [3, 6, 9, 12, 15, 18, 21, 24]
```
