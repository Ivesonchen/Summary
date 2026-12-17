# Delivery Cost Calculate

| Field | Value |
| --- | --- |
| Company | Rippling |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/rippling/coding-questions/69178aee10632c00111ca206/practice?questionId=69178d9a10632c00111ca20d |

## Problem

Food delivery companies employ tens of thousands of delivery drivers who each submit hundreds of deliveries per week. Delivery details are automatically sent to the system immediately after the delivery. Delivery drivers have different hourly payment rates, depending on their performance. Drivers can take on, and be paid for, multiple deliveries simultaneously.

If a driver is paid $10.00 per hour, and a delivery takes 1 hour and 30 minutes, the driver is paid $15.00 for that delivery.
We are building a dashboard to show a single number, the total cost of all deliveries, on screens in the accounting department offices.

Implement the `DeliveryCost` class:

* `DeliveryCost()` Initializes a new cost tracker with no drivers.

* `void addDriver(int driverId, double usdHourlyRate)` Registers a new driver using the unique integer `driverId` and assigns them an hourly pay rate `usdHourlyRate`. The given driver is guaranteed in the system before.

* `void recordDelivery(int driverId, int startTime, int endTime)` Records a delivery for the driver specified by `driverId`, with start and end times `startTime` and `endTime`, respectively.
  * Both times are **Unix epoch timestamps** in seconds and require at least one-second precision.
  * Each delivery is guaranteed to be recorded immediately after it is completed.

* `double getTotalCost()` Returns the sum of all drivers' delivery costs accumulated so far, as a double-precision floating point value.

**Constraints:**

* `$$1$$` ≤ number of drivers ≤ `$$1000$$`
* `$$1$$` ≤ number of deliveries ≤ `$$1000$$`
* Each `driverId` is an integer in `$$[1, 10^5]$$`
* All `startTime` and `endTime` values are signed 32-bit integers representing seconds since the Unix epoch.

**Example**

> **Input:**
> ["DeliveryCost", "addDriver", "getTotalCost", "recordDelivery", "getTotalCost", "addDriver", "recordDelivery", "getTotalCost", "recordDelivery", "getTotalCost", "addDriver", "recordDelivery", "getTotalCost"]
> [[], [1, 20.0], [], [1, 1000000000, 1000003600], [], [2, 30.0], [2, 1000003600, 1000005400], [], [1, 1000005400, 1000009000], [], [3, 25.0], [3, 1000009000, 1000012600], []]
>
> **Output:**
> [null, null, 0.0, null, 20.0, null, null, 35.0, null, 55.0, null, null, 80.0]
>
> **Explanation:**
>
> * `DeliveryCost dc = new DeliveryCost();`
> * `dc.addDriver(1, 20.0);`
> * `dc.getTotalCost();` // Returns 0.0, no deliveries have been recorded.
> * `dc.recordDelivery(1, 1000000000, 1000003600);` //  Records a 1-hour delivery for driver 1.
> * `dc.getTotalCost();` // Returns 20.0, total cost for 1 hour at $20/hour.
> * `dc.addDriver(2, 30.0);`
> * `dc.recordDelivery(2, 1000003600, 1000005400);` // Records a 0.5-hour delivery for driver 2.
> * `dc.getTotalCost();` // Returns 35.0, sum of $20 (driver 1) and $15 (driver 2).
> * `dc.recordDelivery(1, 1000005400, 1000009000);` // Records another 1-hour delivery for driver 1.
> * `dc.getTotalCost();` // Returns 55.0.
> * `dc.addDriver(3, 25.0);`
> * `dc.recordDelivery(3, 1000009000, 1000012600);` // Records a 1-hour delivery for driver 3.
> * `dc.getTotalCost();` // Returns 80.0

## 推荐算法

**每单按秒折算工时，完成时累加总费用**

重叠配送也要逐单计薪，合并时间段反而会漏算。收到一单就把用时乘时薪折成美元并加进总额，仪表盘不用重放历史。两个时间戳各自能放进 32 位整数，差值却可能超出范围，所以要在相减之前扩宽。

设已有 d 名司机。初始化和查询总额的时间为 O(1)，登记司机和记录一单的平均时间为 O(1)，空间 O(d)。

## 伪代码

```text
初始化司机时薪表，总费用为 0
登记司机时，按司机编号保存美元时薪
收到已登记司机的配送记录时
    用长整数算出结束秒数减开始秒数
    将秒数除以 3600.0 得到小时数，不舍去不足一小时的部分
    把小时数乘以司机时薪，累加到总费用，即使与另一单重叠也照算
查询时返回当前总费用
```

## Solution

```java
import java.util.*;

class DeliveryCost {
    private final Map<Integer, Double> rates = new HashMap<>();
    private double totalCost;

    public DeliveryCost() {
        totalCost = 0.0;
    }

    public void addDriver(int driverId, double hourlyRate) {
        rates.put(driverId, hourlyRate);
    }

    public void recordDelivery(int driverId, int startTime, int endTime) {
        long seconds = (long) endTime - startTime;
        totalCost += seconds / 3600.0 * rates.get(driverId);
    }

    public double getTotalCost() {
        return totalCost;
    }
}
```

## Signature

```java
public void addDriver(int driverId, double hourlyRate)
public void recordDelivery(int driverId, int startTime, int endTime)
public double getTotalCost()
```

## Test cases

**Case 1**

```
# DeliveryCost
Expected: null
# addDriver
Input:    driverId = 1
Input:    hourlyRate = 20
Expected: null
# getTotalCost
Expected: 0
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000000000
Input:    endTime = 1000003600
Expected: null
# getTotalCost
Expected: 20
# addDriver
Input:    driverId = 2
Input:    hourlyRate = 30
Expected: null
# recordDelivery
Input:    driverId = 2
Input:    startTime = 1000003600
Input:    endTime = 1000005400
Expected: null
# getTotalCost
Expected: 35
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000005400
Input:    endTime = 1000009000
Expected: null
# getTotalCost
Expected: 55
# addDriver
Input:    driverId = 3
Input:    hourlyRate = 25
Expected: null
# recordDelivery
Input:    driverId = 3
Input:    startTime = 1000009000
Input:    endTime = 1000012600
Expected: null
# getTotalCost
Expected: 80
```

**Case 2**

```
# DeliveryCost
Expected: null
# addDriver
Input:    driverId = 1
Input:    hourlyRate = 15
Expected: null
# addDriver
Input:    driverId = 2
Input:    hourlyRate = 20
Expected: null
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000000000
Input:    endTime = 1000007200
Expected: null
# getTotalCost
Expected: 30
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000007200
Input:    endTime = 1000010800
Expected: null
# getTotalCost
Expected: 45
# recordDelivery
Input:    driverId = 2
Input:    startTime = 1000010800
Input:    endTime = 1000012600
Expected: null
# getTotalCost
Expected: 55
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000012600
Input:    endTime = 1000018000
Expected: null
# getTotalCost
Expected: 77.5
# recordDelivery
Input:    driverId = 2
Input:    startTime = 1000018000
Input:    endTime = 1000021600
Expected: null
# getTotalCost
Expected: 97.5
```

**Case 3**

```
# DeliveryCost
Expected: null
# addDriver
Input:    driverId = 1
Input:    hourlyRate = 15
Expected: null
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000000000
Input:    endTime = 1000003600
Expected: null
# getTotalCost
Expected: 15
# addDriver
Input:    driverId = 2
Input:    hourlyRate = 25
Expected: null
# recordDelivery
Input:    driverId = 2
Input:    startTime = 1000003600
Input:    endTime = 1000005400
Expected: null
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000005400
Input:    endTime = 1000009000
Expected: null
# getTotalCost
Expected: 42.5
# addDriver
Input:    driverId = 3
Input:    hourlyRate = 18.5
Expected: null
# recordDelivery
Input:    driverId = 3
Input:    startTime = 1000009000
Input:    endTime = 1000013500
Expected: null
# getTotalCost
Expected: 65.625
# recordDelivery
Input:    driverId = 2
Input:    startTime = 1000013500
Input:    endTime = 1000016200
Expected: null
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000016200
Input:    endTime = 1000023400
Expected: null
# getTotalCost
Expected: 114.375
# addDriver
Input:    driverId = 4
Input:    hourlyRate = 30
Expected: null
# recordDelivery
Input:    driverId = 4
Input:    startTime = 1000023400
Input:    endTime = 1000027000
Expected: null
# recordDelivery
Input:    driverId = 2
Input:    startTime = 1000027000
Input:    endTime = 1000032400
Expected: null
# getTotalCost
Expected: 181.875
```

**Case 4**

```
# DeliveryCost
Expected: null
# addDriver
Input:    driverId = 1
Input:    hourlyRate = 30
Expected: null
# addDriver
Input:    driverId = 2
Input:    hourlyRate = 40
Expected: null
# getTotalCost
Expected: 0
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000000000
Input:    endTime = 1000000005
Expected: null
# getTotalCost
Expected: 0.04166666666666667
# recordDelivery
Input:    driverId = 2
Input:    startTime = 1000000005
Input:    endTime = 1000001805
Expected: null
# getTotalCost
Expected: 20.04166666666667
# addDriver
Input:    driverId = 3
Input:    hourlyRate = 50
Expected: null
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000001805
Input:    endTime = 1000005405
Expected: null
# getTotalCost
Expected: 50.04166666666667
# recordDelivery
Input:    driverId = 3
Input:    startTime = 1000005405
Input:    endTime = 1000016205
Expected: null
# getTotalCost
Expected: 200.0416666666667
```

**Case 5**

```
# DeliveryCost
Expected: null
# addDriver
Input:    driverId = 1
Input:    hourlyRate = 40
Expected: null
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000000000
Input:    endTime = 1000003600
Expected: null
# getTotalCost
Expected: 40
# addDriver
Input:    driverId = 2
Input:    hourlyRate = 35
Expected: null
# addDriver
Input:    driverId = 3
Input:    hourlyRate = 45
Expected: null
# getTotalCost
Expected: 40
# recordDelivery
Input:    driverId = 2
Input:    startTime = 1000003600
Input:    endTime = 1000007200
Expected: null
# recordDelivery
Input:    driverId = 3
Input:    startTime = 1000007200
Input:    endTime = 1000012600
Expected: null
# getTotalCost
Expected: 142.5
# recordDelivery
Input:    driverId = 1
Input:    startTime = 1000012600
Input:    endTime = 1000023399
Expected: null
# getTotalCost
Expected: 262.4888888888889
# recordDelivery
Input:    driverId = 2
Input:    startTime = 1000023399
Input:    endTime = 1000027000
Expected: null
# recordDelivery
Input:    driverId = 3
Input:    startTime = 1000027000
Input:    endTime = 1000030600
Expected: null
# getTotalCost
Expected: 342.4986111111111
```
