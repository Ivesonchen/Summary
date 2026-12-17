# Calculate Dasher Salary

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/67831497d0faf7ec64cc3ad5/practice?questionId=678314d4d0faf7ec64cc3ad6 |

## Problem

Assuming you are asked to calculate the total salary for a dasher based on their order delivery records. Each record is represented as a string list containing an `orderId`, a `timestamp`, and a `status`. The possible statuses are "ACCEPTED", "CANCELED", and "DELIVERED".

- When an order is "ACCEPTED", it marks the start of the delivery.
- If an order is "DELIVERED", the dasher earns a salary calculated from the "ACCEPTED" timestamp to the "DELIVERED" timestamp, multiplied by a given `salaryRate`.
- If an order is "CANCELED", the dasher receives a fixed compensation of `5`. Canceled orders do not qualify for double pay.

Additionally, there are specific time periods during which the dasher's earnings are doubled. These periods are provided as a list of `[start_time, end_time]` ranges.

You can assume all records are valid, and for the same order, the "DELIVERED" or "CANCELED" timestamp is always greater than the "ACCEPTED" timestamp.

**Constraints:**
- 1 <= number of `records` <= `$$10^5$$`
- 1 <= number of `doublePayPeriods` <= `$$10^4$$`
- 1 <= `timestamp` <= `$$10^5$$`
- `salaryRate` is a positive integer.

**Example 1:**
> **Input:** records = [["order-1", "10", "ACCEPTED"],["order-2", "13", "ACCEPTED"], ["order-1", "15", "DELIVERED"],["order-3", "18", "ACCEPTED"],["order-2", "20", "CANCELED"], ["order-3", "22", "DELIVERED"]], doublePayPeriods = [[10, 20]], salaryRate = 1
>**Output:** 21
> **Explanation:**
> - "order-1": Duration = 15 - 10 = 5. Entire duration is within [10,20], so pay = 5 * 1 * 2 = 10.
> - "order-2": Canceled, dasher got fixed compensation = 5.
> - "order-3": Duration = 22 - 18 = 4. Overlaps with [10,20] from 18 to 20 (2 units). Normal pay = 4 * 1 = 4. Double pay for 2 units: 2 * 1 = 2. Total for "order-3" = 4 + 2 = 6.
> - Total salary = 10 + 5 + 6 = 21.

**Example 2:**
> **Input:** records = [["order-3", "26", "ACCEPTED"],["order-1", "10", "ACCEPTED"],["order-1", "15", "DELIVERED"],["order-2", "18", "ACCEPTED"],["order-2", "25", "DELIVERED"]], doublePayPeriods = [[12, 14],[20, 22]], salaryRate = 3
> **Output:** 48

**Example 3:**
>**Input:** records = [["order-1", "5", "ACCEPTED"],["order-1", "8", "DELIVERED"],["order-2", "2", "ACCEPTED"],["order-2", "4", "CANCELED"]], doublePayPeriods = [[6, 9]], salaryRate = 2
>**Output:** 15

## 推荐算法

**用差分和前缀和计算双薪时段的并集，逐单结算**

送达订单先计正常时长，再额外计一次与双薪区间重合的时长。按双薪而非多倍薪理解，多个活动重叠的同一分钟只加一次。按编号先收齐接单时间，不依赖记录排序；取消单只给固定补偿。

设记录 n 条、双薪区间 p 段、最大记录时刻 T，题设 T 不超过十万。平均时间 O(n + p + T)，空间 O(n + T)。calculateSalaryExact 给出精确总额，原 int 接口越界会报错。

## 伪代码

```text
扫描记录，登记各订单接单时间并找出最大时刻 T
把双薪区间截到 T，按左闭右开处理，起点差分加一，终点差分减一
按时间累加差分，若覆盖数为正，就给截至下一时刻的双薪累计时长多记一单位
再次逐单检查状态
    取消时固定补偿加 5，不参与双薪计算
    送达时取接单时刻 a 和送达时刻 b
        计薪时长加上 b − a，再加上双薪累计时长在 b 和 a 处的差
返回总计薪时长乘以费率再加固定补偿
```

## Solution

```java
import java.util.*;
import java.math.BigInteger;

class Solution {
    public int calculateSalary(List<List<String>> records, List<List<Integer>> doublePayPeriods,
                               int salaryRate) {
        return calculateSalaryExact(records, doublePayPeriods, salaryRate).intValueExact();
    }

    public BigInteger calculateSalaryExact(List<List<String>> records,
                                           List<List<Integer>> doublePayPeriods, int salaryRate) {
        Map<String, Integer> starts = new HashMap<>();
        int limit = 0;
        for (List<String> r : records) {
            int time = Integer.parseInt(r.get(1));
            limit = Math.max(limit, time);
            if (r.get(2).equals("ACCEPTED")) starts.put(r.get(0), time);
        }
        int[] change = new int[limit + 1];
        for (List<Integer> period : doublePayPeriods) {
            int start = Math.min(limit, period.get(0));
            int end = Math.min(limit, period.get(1));
            change[start]++;
            change[end]--;
        }
        int[] bonus = new int[limit + 1];
        int active = 0;
        for (int t = 0; t < limit; t++) {
            active += change[t];
            bonus[t + 1] = bonus[t] + (active > 0 ? 1 : 0);
        }

        long units = 0, fixed = 0;
        for (List<String> r : records) {
            if (r.get(2).equals("CANCELED")) {
                fixed += 5;
            } else if (r.get(2).equals("DELIVERED")) {
                int from = starts.get(r.get(0)), to = Integer.parseInt(r.get(1));
                units += (to - from) + (bonus[to] - bonus[from]);
            }
        }
        return BigInteger.valueOf(units).multiply(BigInteger.valueOf(salaryRate))
                         .add(BigInteger.valueOf(fixed));
    }
}
```

## Signature

```java
public int calculateSalary(List<List<String>> records, List<List<Integer>> doublePayPeriods, int salaryRate)
```

## Test cases

**Case 1**

```
Input:    records = [["order-1", "10", "ACCEPTED"], ["order-2", "13", "ACCEPTED"], ["order-1", "15", "DELIVERED"], ["order-3", "18", "ACCEPTED"], ["order-2", "20", "CANCELED"], ["order-3", "22", "DELIVERED"]]
Input:    doublePayPeriods = [[10, 20]]
Input:    salaryRate = 1
Expected: 21
```

**Case 2**

```
Input:    records = [["order-3", "26", "ACCEPTED"], ["order-1", "10", "ACCEPTED"], ["order-1", "15", "DELIVERED"], ["order-2", "18", "ACCEPTED"], ["order-2", "25", "DELIVERED"]]
Input:    doublePayPeriods = [[12, 14], [20, 22]]
Input:    salaryRate = 3
Expected: 48
```

**Case 3**

```
Input:    records = [["order-1", "5", "ACCEPTED"], ["order-1", "8", "DELIVERED"], ["order-2", "2", "ACCEPTED"], ["order-2", "4", "CANCELED"]]
Input:    doublePayPeriods = [[6, 9]]
Input:    salaryRate = 2
Expected: 15
```
