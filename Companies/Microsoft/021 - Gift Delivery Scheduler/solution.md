# Gift Delivery Scheduler

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | HEAP, GREEDY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67fc81bc216af53465a72220/practice?questionId=67fda0b6d2adf72ba62b0ed9 |

## Problem

Given a two-dimensional array `intervals`, where each element `[start, end]` specifies the hours during which an employee (gift recipient) is available, within the range of `9:00` to `17:00`. You are provided with `n` delivery agents to schedule the gift deliveries.

* A delivery can only be made when the employee is present in the office.
* Each delivery takes exactly one hour.
* Up to `n` deliveries can take place simultaneously at any given hour.
* If any deliveries remain after `17:00`, deliveries will continue on the next day, with the same availability constraints.

Return the clock hour (for example, 10 for `10:00`, 14 for `14:00`) at which all deliveries are completed on the final day, ignoring the actual day number.

**Constraints:**
- Each interval `[start, end]` is within [9, 17].
- 1 ≤ `intervals.length` ≤ 100
- 1 ≤ `n` ≤ 100

**Example 1:**
> **Input:** intervals = [[9, 10], [11, 15], [9, 17]], n = 2
> **Output:** 12
> **Explanation:** The delivery schedule is as follows:
> - At hour 9, deliver to employees [9, 10] and [9, 17] (2 parallel deliveries), they finish at hour 10.
> - At hour 11, deliver to the remaining employee [11, 15], this finishes at hour 12.

**Example 2:**
> **Input:** intervals = [[9, 10], [9, 10], [9, 10]], n = 1
> **Output:** 10
> **Explanation:** The gifts will be delivered on the third day at 10:00.

**Example 3:**
> **Input:** intervals = [[9, 12], [13, 17]], n = 2
> **Output:** 14

## 推荐算法

**逐日模拟整点派送，优先安排最早离开的收件人**

每次派送占满一小时，结束时刻等于离开时刻也可以。当天可选的人中，越早离开，后面可用的时段越少，所以先给他们派送。题目只要最后一天的钟点，不累计过夜时间。假设每个区间至少有一小时。

设收件人数为 m，实际用 D 天。每天最多 8 轮，每轮重新建堆，时间上界 O(8Dm log(m+1))，空间 O(m)。

## 伪代码

```text
给每位收件人编号并标为未送达，完成数设为 0
只要还有未送达的人，每天从 9 点到 16 点逐小时安排
    在整点 h 新建按离开时刻升序排列的堆
    把未送达且满足 到达时刻 ≤ h < 离开时刻 的人放入堆
    从堆中取出至多 n 人，分别标记送达并增加完成数
    这一轮有人收到礼物，就把最近完成时刻记为 h+1
    全部送达时停止；否则当天结束后，第二天从 9 点接着送
返回最近完成时刻
```

## Solution

```java
import java.util.*;
import java.math.*;

class Employee {
    int start;
    int end;
    int id; // Unique identifier for the employee/delivery

    Employee(int s, int e, int i) {
        start = s;
        end = e;
        id = i;
    }
}

class Solution {
    public int giftDeliveryScheduler(int[][] intervals, int n) {
        int total = intervals.length;
        boolean[] delivered = new boolean[total];  // Mark which delivery has been completed.
        int finished = 0;
        int finishingHour = 9; // Record the hour when the last delivery finished (actual finish is hour + 1)
        Employee[] employees = new Employee[total];

        // Create Employee objects from the intervals.
        for (int i = 0; i < total; i++) {
            employees[i] = new Employee(intervals[i][0], intervals[i][1], i);
        }

        int day = 1;
        // Simulate day-by-day scheduling until all deliveries are finished
        while (finished < total) {
            for (int hour = 9; hour < 17 && finished < total; hour++) {
                // For the current hour, select orders that are not yet delivered and within their available window.
                // Create a priority queue to process orders by earliest available end time.
                PriorityQueue<Employee> available = new PriorityQueue<>(Comparator.comparingInt(e -> e.end));
                for (Employee emp : employees) {
                    if (!delivered[emp.id] && emp.start <= hour && hour < emp.end) {
                        available.offer(emp);
                    }
                }

                // Process up to n deliveries in the current hour.
                int capacity = n;
                int deliveredThisHour = 0;
                while (!available.isEmpty() && capacity > 0) {
                    Employee emp = available.poll();
                    delivered[emp.id] = true;  // Mark this order as delivered
                    finished++;
                    capacity--;
                    deliveredThisHour++;
                }

                // Update the finishing hour if any deliveries occurred this hour.
                if (deliveredThisHour > 0) {
                    finishingHour = hour + 1;
                }
            }
            // If not all deliveries are done, move to the next day.
            if (finished < total) {
                day++;
            }
        }
        return finishingHour;
    }
}
```

## Signature

```java
public int giftDeliveryScheduler(int[][] intervals, int n)
```

## Test cases

**Case 1**

```
Input:    intervals = [[9, 10], [11, 15], [9, 17]]
Input:    n = 2
Expected: 12
```

**Case 2**

```
Input:    intervals = [[9, 10], [9, 10], [9, 10]]
Input:    n = 1
Expected: 10
```

**Case 3**

```
Input:    intervals = [[9, 12], [13, 17]]
Input:    n = 2
Expected: 14
```

**Case 4**

```
Input:    intervals = [[9, 12], [9, 12], [10, 12]]
Input:    n = 2
Expected: 11
```

**Case 5**

```
Input:    intervals = [[9, 17], [9, 17], [9, 17], [9, 17], [9, 17]]
Input:    n = 2
Expected: 12
```

**Case 6**

```
Input:    intervals = [[9, 12], [9, 12], [9, 12], [12, 15], [12, 15]]
Input:    n = 2
Expected: 13
```

**Case 7**

```
Input:    intervals = [[9, 10], [10, 11], [15, 17], [15, 17]]
Input:    n = 1
Expected: 17
```

**Case 8**

```
Input:    intervals = [[9, 12], [9, 12], [13, 14]]
Input:    n = 5
Expected: 14
```
