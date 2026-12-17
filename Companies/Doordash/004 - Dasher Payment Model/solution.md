# Dasher Payment Model

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | MEDIUM |
| Topics | STRING, ARRAY |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/678470750e1dbb6a09385780/practice?questionId=678472f60e1dbb6a09385781 |

## Problem

Implement a payment model for delivery dashers. The payment is based on the time spent on each order and the number of concurrent deliveries. Given a sequence of order activities for a dasher within a single day, calculate the total pay according to the following rules:

**Payment Rules:**
1. **Base Pay Rate:** $0.3 per minute.
2. **Multi-Order Pay Rate:** Number of ongoing deliveries multiplied by the base pay rate.

**Assumptions:**
- All order activities occur within the same calendar day.
- The sequence of order activities is valid:
  - No duplicate orders.
  - No fulfillment before pickup.
  - All orders are fulfilled by the end of the day.

**Input:**
A list of order activities, where each activity is represented as a list containing:
- **Timestamp:** In "HH:MM" string format.
- **Action:** Either `"ACCEPTED"` or `"FULFILLED"`.
- **Order ID:** A unique string identifier for the order.

**Output:**
The total pay for the dasher.

**Example 1:**
> **Input:** activities = [["06:15", "ACCEPTED", "order-A"],["06:18", "ACCEPTED", "order-B"],["06:36", "FULFILLED", "order-A"],["06:45", "FULFILLED", "order-B"]]
> **Output:** 14.4
> **Explanation:**
> - 06:15 - 06:18: 1 order is active. Pay = 3 minutes * $0.3 = $0.9
> - 06:18 - 06:36: 2 orders are active. Pay = 18 minutes * 2 * $0.3 = $10.8
> - 06:36 - 06:45: 1 order is active. Pay = 9 minutes * $0.3 = $2.7
> - Total Pay: $0.9 + $10.8 + $2.7 = $14.4

**Example 2:**
> **Input:** activities = [["08:00", "ACCEPTED", "order-1"],["08:10", "ACCEPTED", "order-2"],["08:20", "FULFILLED", "order-1"],["08:30", "ACCEPTED", "order-3"],["08:40", "FULFILLED", "order-2"],["08:50", "FULFILLED", "order-3"]]
> **Output:** 21.0

**Example 3:**
> **Input:** activities = [["00:00", "ACCEPTED", "order-X"],["23:59", "FULFILLED", "order-X"],["01:00", "ACCEPTED", "order-Y"],["02:00", "FULFILLED", "order-Y"]]
> **Output:** 449.7

## 推荐算法

**按时间扫描接单与完成事件，累计并行订单的分钟数**

两个事件之间的在途订单数不变。先用旧的订单数结算刚过去的时间段，再处理当前事件。这样一段时间内若有两单就计两份，发生在同一分钟的事件之间不会多算费用。

设有 n 条活动记录。复制并排序耗时 O(n log(n + 1))，扫描平均时间 O(n)，副本及在途订单集合占 O(n) 空间。

## 伪代码

```text
复制记录，把时分换算成当天第几分钟，按时间升序排序
在途订单集合为空，上一时刻和累计订单分钟数都置零
按时间顺序查看每条记录
    累计量加上在途订单数乘以本次与上次的分钟差
    ACCEPTED 时加入订单编号，FULFILLED 时移除编号
    把上一时刻更新为本次时刻
返回累计量乘以每分钟 0.3，空记录得到 0
```

## Solution

```java
import java.util.*;

class Solution {
    public double calculateDasherPay(List<List<String>> activities) {
        List<List<String>> events = new ArrayList<>(activities);
        events.sort(Comparator.comparingInt(row -> minutes(row.get(0))));
        Set<String> ongoing = new HashSet<>();
        long orderMinutes = 0;
        int previous = 0;
        for (List<String> event : events) {
            int now = minutes(event.get(0));
            orderMinutes += (long) ongoing.size() * (now - previous);
            if (event.get(1).equals("ACCEPTED")) ongoing.add(event.get(2));
            else ongoing.remove(event.get(2));
            previous = now;
        }
        return 0.3 * orderMinutes;
    }

    private int minutes(String time) {
        return Integer.parseInt(time.substring(0, 2)) * 60 + Integer.parseInt(time.substring(3));
    }
}
```

## Signature

```java
public double calculateDasherPay(List<List<String>> activities)
```

## Test cases

**Case 1**

```
Input:    activities = [["06:15", "ACCEPTED", "order-A"], ["06:18", "ACCEPTED", "order-B"], ["06:36", "FULFILLED", "order-A"], ["06:45", "FULFILLED", "order-B"]]
Expected: 14.4
```

**Case 2**

```
Input:    activities = [["08:00", "ACCEPTED", "order-1"], ["08:10", "ACCEPTED", "order-2"], ["08:20", "FULFILLED", "order-1"], ["08:30", "ACCEPTED", "order-3"], ["08:40", "FULFILLED", "order-2"], ["08:50", "FULFILLED", "order-3"]]
Expected: 21
```

**Case 3**

```
Input:    activities = [["00:00", "ACCEPTED", "order-X"], ["23:59", "FULFILLED", "order-X"], ["01:00", "ACCEPTED", "order-Y"], ["02:00", "FULFILLED", "order-Y"]]
Expected: 449.7
```
