# Employee Shift Timeline Table

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | SORTING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67fd4d7dd2adf72ba62b0ec3/practice?questionId=67fd508ed2adf72ba62b0ec4 |

## Problem

You are given a 2D list `schedules` representing employees' shift schedules. Each element is represented as a triplet containing the employee’s **name**, a **start time**, and an **end time**.

Your task is to merge overlapping shifts and generate a timeline of intervals. Each interval should display the start time, end time, and the list of employees working during that period. In the final output, employee names must appear in the order they first appeared in the input.

**Constraints:**
- Each shift is given as `[<name>, <start_time>, <end_time>]` with `start_time` and `end_time` as integers.
- Shifts may overlap, be adjacent, or separate.
- An employee may have multiple shifts.
- The output should exclude intervals with no active employees.

**Example 1:**
> **Input:** schedules = [["Alice","1","5"],["Bob","2","6"],["Charlie","4","7"]]
> **Output:** [["1","2","Alice"],["2","4","Alice","Bob"],["4","5","Alice","Bob","Charlie"],["5","6","Bob","Charlie"],["6","7","Charlie"]]
> **Explanation:** The merged intervals are as follows:
> - The first interval [1,2] starts with only Alice working.
> - At time 2, Bob’s shift begins, so the interval [2,4] has both Alice and Bob.
> - At time 4, Charlie starts, which the interval [4,5] with all three employees.
> - When Alice’s shift ends at 5, the interval [5,6] consists of Bob and Charlie.
> - Finally, when Bob leaves at 6, the interval [6,7] shows only Charlie working.

**Example 2:**
> **Input:** schedules = [["Alice","1","5"],["Bob","2","6"],["Alice","7","8"]]
> **Output:** [["1","2","Alice"],["2","5","Alice","Bob"],["5","6","Bob"],["7","8","Alice"]]

**Example 3:**
> **Input:** schedules = [["Charlie","1","5"],["Alice","2","6"],["Bob","4","7"]]
> **Output:** [["1","2","Charlie"],["2","4","Charlie","Alice"],["4","5","Charlie","Alice","Bob"],["5","6","Alice","Bob"],["6","7","Bob"]]

## 推荐算法

**按上下班时刻扫描，用计数维护在岗名单**

两个相邻事件时刻之间名单不变。同一员工可能有两段重叠班次，一段结束时不能直接把人删掉。用在岗班次数判断去留，按姓名首次出现在输入中的顺序列人，班次起点计入、终点不计入。

班次有 n 段，输出各段共列出 R 人次。按姓名长度有界计，时间 O(n log n + R)，工作空间 O(n)，输出空间 O(R)。

## 伪代码

```text
读入每个班次，给新姓名分配首次出现的序号
把上班记作加一事件，下班记作减一事件，按时刻升序排序
用按姓名序号排序的表记录每人的在岗班次数
依次处理每个不同的时刻
    合并这个时刻的所有增减，次数归零就移出在岗表
    若还有下一时刻且有人在岗，就新建一行，先写当前和下一时刻
    按首次出现的序号将每个在岗姓名写入一次
返回按时刻排列的所有非空行
```

## Solution

```java
import java.util.*;

public class Solution {
    private record Event(int time, String name, int delta) {}

    public List<List<String>> processShifts(List<List<String>> schedules) {
        Map<String, Integer> rank = new HashMap<>();
        List<Event> events = new ArrayList<>();
        for (List<String> shift : schedules) {
            String name = shift.get(0);
            rank.putIfAbsent(name, rank.size());
            events.add(new Event(Integer.parseInt(shift.get(1)), name, 1));
            events.add(new Event(Integer.parseInt(shift.get(2)), name, -1));
        }
        events.sort(Comparator.comparingInt(Event::time));
        Map<String, Integer> active = new TreeMap<>(Comparator.comparingInt(rank::get));
        List<List<String>> result = new ArrayList<>();
        int i = 0;
        while (i < events.size()) {
            int start = events.get(i).time;
            while (i < events.size() && events.get(i).time == start) {
                Event e = events.get(i++);
                if (active.merge(e.name, e.delta, Integer::sum) == 0) {
                    active.remove(e.name);
                }
            }
            if (active.isEmpty() || i == events.size()) continue;
            List<String> row = new ArrayList<>();
            row.add(String.valueOf(start));
            row.add(String.valueOf(events.get(i).time));
            row.addAll(active.keySet());
            result.add(row);
        }
        return result;
    }
}
```

## Signature

```java
public List<List<String>> processShifts(List<List<String>> schedules)
```

## Test cases

**Case 1**

```
Input:    schedules = [["Alice", "1", "5"], ["Bob", "2", "6"], ["Charlie", "4", "7"]]
Expected: [["1", "2", "Alice"], ["2", "4", "Alice", "Bob"], ["4", "5", "Alice", "Bob", "Charlie"], ["5", "6", "Bob", "Charlie"], ["6", "7", "Charlie"]]
```

**Case 2**

```
Input:    schedules = [["Alice", "1", "5"], ["Bob", "2", "6"], ["Alice", "7", "8"]]
Expected: [["1", "2", "Alice"], ["2", "5", "Alice", "Bob"], ["5", "6", "Bob"], ["7", "8", "Alice"]]
```

**Case 3**

```
Input:    schedules = [["Charlie", "1", "5"], ["Alice", "2", "6"], ["Bob", "4", "7"]]
Expected: [["1", "2", "Charlie"], ["2", "4", "Charlie", "Alice"], ["4", "5", "Charlie", "Alice", "Bob"], ["5", "6", "Alice", "Bob"], ["6", "7", "Bob"]]
```

**Case 4**

```
Input:    schedules = [["Alice", "1", "10"], ["Bob", "3", "7"], ["Charlie", "4", "6"]]
Expected: [["1", "3", "Alice"], ["3", "4", "Alice", "Bob"], ["4", "6", "Alice", "Bob", "Charlie"], ["6", "7", "Alice", "Bob"], ["7", "10", "Alice"]]
```

**Case 5**

```
Input:    schedules = [["Alice", "1", "10"], ["Bob", "1", "10"], ["Charlie", "1", "10"]]
Expected: [["1", "10", "Alice", "Bob", "Charlie"]]
```
