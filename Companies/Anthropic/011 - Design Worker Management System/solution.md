# Design Worker Management System

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/68a4bbdfc11d63d6052ea306/practice?questionId=68a4bbecc11d63d6052ea307 |

## Problem

Introduce operations for adding workers, registering their entering or leaving the office and retrieving information about the amount of time that they have worked.

* `boolean addWorker(String workerId, String position, int compensation)` — should add the `workerId` to the system and save additional information about them: their `position` and `compensation`.

  * If the `workerId` already exists, nothing happens and this operation should return `"false"`.
  * If the `workerId` was successfully added, return `"true"`.
  * `workerId` and `position` are guaranteed to contain only English letters and spaces.

* `String registerWorker(String workerId, int timestamp)` — should register the time when the `workerId` entered or left the office. The time is represented by the `timestamp`.  Note that `registerWorker` operation calls are given in the increasing order of the `timestamp` parameter.
  * If the `workerId` doesn't exist within the system, nothing happens and this operation should return `"invalid_request"`.
  * If the `workerId` is not in the office, this operation registers the time when the `workerId` entered the office.
  * If the `workerId` is already in the office, this operation registers the time when the `workerId` left the office.
  * If the `workerId`'s entering or leaving time was successfully registered, return `"registered"`.

* `int get(String workerId)` — should return a number representing the total calculated amount of time that the `workerId` spent in the office.
  * The amount of time is calculated using finished working sessions only. It means that if the worker has entered the office but hasn't left yet, this visit is not considered in the calculation.
  -  If the `workerId` doesn't exist within the system, return `-1`.

**Example:**

> **Input:**
> ["OfficeManager", "addWorker", "addWorker", "registerWorker", "registerWorker", "get", "registerWorker", "registerWorker", "registerWorker", "get", "get", "registerWorker"]
> [[], ["Ashley", "Middle Developer", 150], ["Ashley", "Junior Developer", 100], ["Ashley", 10], ["Ashley", 25], ["Ashley"], ["Ashley", 40], ["Ashley", 67], ["Ashley", 100], ["Ashley"], ["Walter"], ["Walter", 120]]
>
> **Output:**
> [null, true, false, "registered", "registered", 15, "registered", "registered", "registered", 42, -1, "invalid_request"]
>
> **Explanation:**
>
> * `OfficeManager officeManager = new OfficeManager();`
> * `officeManager.addWorker("Ashley", "Middle Developer", 150);` // Returns true.
> * `officeManager.addWorker("Ashley", "Junior Developer", 100);` // Returns false. The same worker ID already exists within the system.
> * `officeManager.registerWorker("Ashley", 10);` // Returns "registered". "Ashley" entered the office at timestamp 10.
> * `officeManager.registerWorker("Ashley", 25);` // Returns "registered". "Ashley" left the office at timestamp 25.
> * `officeManager.get("Ashley");` // Returns 15. "Ashley" spent 25 - 10 = 15 time units in the office.
> * `officeManager.registerWorker("Ashley", 40);` // Returns "registered".
> * `officeManager.registerWorker("Ashley", 67);` // Returns "registered".
> * `officeManager.registerWorker("Ashley", 100);` // Returns "registered".
> * `officeManager.get("Ashley");` // Returns 42. "Ashley" spent (25 - 10) + (67 - 40) = 42 time units in the office.
> * `officeManager.get("Walter");` // Returns -1. id "Walter" was never added to the system.
> * `officeManager.registerWorker("Walter", 120);` // Returns "invalid\_request". "Walter" was never added to the system.

## 推荐算法

**每名员工独立切换进出状态，只结算完整班次**

打卡按时间递增，同一员工的相邻两次有效打卡依次表示进入和离开。不必保存所有历史时刻，只需保留尚未配对的进入时间和已完成的总工时。查询期间不计算正在进行的班次。

员工数 n，按固定长度标识计。新增、打卡和查询的平均时间均为 O(1)，每人一条记录，空间 O(n)。

## 伪代码

```text
新增员工时，编号已存在就返回假
    否则登记职位与报酬，初始状态为不在办公室，总工时为 0，返回真
打卡时，若编号不存在就返回 invalid_request
    当前不在办公室就记下进入时刻并标记为在场
    已在场就把当前时刻与进入时刻之差加到总工时，标记为离开
    两种成功打卡都返回 registered
查询时，返回已结算的总工时，未知员工返回 −1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Worker {
    String position;
    int compensation;
    int enterTime;
    int totalWorkTime;
    boolean isInOffice;

    Worker(String position, int compensation) {
        this.position = position;
        this.compensation = compensation;
        this.enterTime = -1; // Use -1 to indicate not in office
        this.totalWorkTime = 0; // Start with 0 work time
        this.isInOffice = false;
    }
}

class OfficeManager {
    private Map<String, Worker> workers;

    public OfficeManager() {
        workers = new HashMap<>();
    }

    public boolean addWorker(String workerId, String position, int compensation) {
        if (workers.containsKey(workerId)) {
            return false;
        } else {
            workers.put(workerId, new Worker(position, compensation));
            return true;
        }
    }

    public String registerWorker(String workerId, int timestamp) {
        Worker worker = workers.get(workerId);
        if (worker == null) {
            return "invalid_request";
        }

        if (!worker.isInOffice) { // Worker is entering the office
            worker.enterTime = timestamp;
            worker.isInOffice = true;
            return "registered";
        } else { // Worker is leaving the office
            int timeSpent = timestamp - worker.enterTime;
            worker.totalWorkTime += timeSpent;
            worker.isInOffice = false; // Worker has left the office
            return "registered";
        }
    }

    public int get(String workerId) {
        Worker worker = workers.get(workerId);
        if (worker == null) {
            return -1; // Worker does not exist
        } else {
            return worker.totalWorkTime;
        }
    }
}
```

## Signature

```java
public boolean addWorker(String workerId, String position, int compensation)
public String registerWorker(String workerId, int timestamp)
public int get(String workerId)
```

## Test cases

**Case 1**

```
# OfficeManager
Expected: null
# addWorker
Input:    workerId = "Ashley"
Input:    position = "Middle Developer"
Input:    compensation = 150
Expected: true
# addWorker
Input:    workerId = "Ashley"
Input:    position = "Junior Developer"
Input:    compensation = 100
Expected: false
# registerWorker
Input:    workerId = "Ashley"
Input:    timestamp = 10
Expected: "registered"
# registerWorker
Input:    workerId = "Ashley"
Input:    timestamp = 25
Expected: "registered"
# get
Input:    workerId = "Ashley"
Expected: 15
# registerWorker
Input:    workerId = "Ashley"
Input:    timestamp = 40
Expected: "registered"
# registerWorker
Input:    workerId = "Ashley"
Input:    timestamp = 67
Expected: "registered"
# registerWorker
Input:    workerId = "Ashley"
Input:    timestamp = 100
Expected: "registered"
# get
Input:    workerId = "Ashley"
Expected: 42
# get
Input:    workerId = "Walter"
Expected: -1
# registerWorker
Input:    workerId = "Walter"
Input:    timestamp = 120
Expected: "invalid_request"
```

**Case 2**

```
# OfficeManager
Expected: null
# addWorker
Input:    workerId = "John"
Input:    position = "Senior Developer"
Input:    compensation = 200
Expected: true
# get
Input:    workerId = "Ashely"
Expected: -1
# registerWorker
Input:    workerId = "John"
Input:    timestamp = 15
Expected: "registered"
# registerWorker
Input:    workerId = "John"
Input:    timestamp = 30
Expected: "registered"
# get
Input:    workerId = "John"
Expected: 15
```

**Case 3**

```
# OfficeManager
Expected: null
# addWorker
Input:    workerId = "Emma"
Input:    position = "Junior Developer"
Input:    compensation = 100
Expected: true
# registerWorker
Input:    workerId = "Emma"
Input:    timestamp = 20
Expected: "registered"
# registerWorker
Input:    workerId = "Emma"
Input:    timestamp = 50
Expected: "registered"
# registerWorker
Input:    workerId = "Emma"
Input:    timestamp = 60
Expected: "registered"
# get
Input:    workerId = "Emma"
Expected: 30
# registerWorker
Input:    workerId = "Emma"
Input:    timestamp = 80
Expected: "registered"
# registerWorker
Input:    workerId = "Emma"
Input:    timestamp = 100
Expected: "registered"
# get
Input:    workerId = "Emma"
Expected: 50
```

**Case 4**

```
# OfficeManager
Expected: null
# addWorker
Input:    workerId = "Oliver"
Input:    position = "Middle Developer"
Input:    compensation = 150
Expected: true
# registerWorker
Input:    workerId = "Oliver"
Input:    timestamp = 25
Expected: "registered"
# registerWorker
Input:    workerId = "Oliver"
Input:    timestamp = 55
Expected: "registered"
# get
Input:    workerId = "Oliver"
Expected: 30
# addWorker
Input:    workerId = "Oliver"
Input:    position = "Middle Developer"
Input:    compensation = 150
Expected: false
```

**Case 5**

```
# OfficeManager
Expected: null
# addWorker
Input:    workerId = "Sophia"
Input:    position = "Senior Developer"
Input:    compensation = 200
Expected: true
# registerWorker
Input:    workerId = "Sophia"
Input:    timestamp = 30
Expected: "registered"
# registerWorker
Input:    workerId = "Sophia"
Input:    timestamp = 60
Expected: "registered"
# registerWorker
Input:    workerId = "Sophia"
Input:    timestamp = 90
Expected: "registered"
# get
Input:    workerId = "Sophia"
Expected: 30
```
