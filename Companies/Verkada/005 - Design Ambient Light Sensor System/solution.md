# Design Ambient Light Sensor System

| Field | Value |
| --- | --- |
| Company | Verkada |
| Difficulty | MEDIUM |
| Topics | DESIGN, CONCURRENCY |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/verkada/coding-questions/6a14a8477b0582b352787d43/practice?questionId=6a14a84c7b0582b352787d44 |

## Problem

Security cameras use an *Ambient Light Sensor (ALS)* to decide whether to switch into night mode. In production, a background polling thread continuously reads the sensor and sends readings to a wrapper. Other threads should be able to query the wrapper safely without waiting for the sensor.

Each reading has a `status`, `lux`, and `timestamp`.

- `status == 1`: the reading is valid. Record this `(timestamp, lux)` reading.
- `status == 0`: the sensor reports no change. Ignore this reading completely.

You need to implement the `ALSWrapper` class with **thread-safe, non-blocking** query support. In real production, the wrapper may receive frequent records from one or more sensors while other threads are querying it at the same time.

- `ALSWrapper()`
  Initializes the wrapper with no readings.

- `void record(int status, double lux, int timestamp)`
  Records a valid reading. Ignores no-change readings.

- `double getLatestLux()`
  Returns the lux value of the most recent valid reading, or `-1.0` if no valid reading has been recorded.

- `double getLuxAt(int timestamp)`
  Returns the lux value at the given `timestamp` if a valid reading exists and is still within the latest **10-minute window**.

  The window is based on sensor time. If the latest valid timestamp is `T`, then only readings in the inclusive range `[T - 600, T]` can be returned.

  - Return `-2.0` if `timestamp` is greater than the latest valid timestamp recorded so far. This means the query is asking for future sensor data.
  - Return `-1.0` if `timestamp` is not greater than the latest valid timestamp, but no valid lux value is available at that timestamp. This covers both cases where no valid reading was ever recorded at that timestamp and where the old reading has already fallen outside the 10-minute window.

**Constraints:**
- 0.0 ≤ `lux` ≤ 10<sup>6</sup>.
- 0 ≤ `timestamp` ≤ 10<sup>9</sup>.
- Timestamps across consecutive `record` calls are non-decreasing.
- At most one valid reading is recorded for any given `timestamp`.
- The total number of calls across all methods will not exceed 2 × 10<sup>5</sup>.

**Example:**
> **Input:**
> ["ALSWrapper", "getLatestLux", "getLuxAt", "record", "record", "record", "record", "getLatestLux", "getLuxAt", "getLuxAt", "getLuxAt", "getLuxAt", "getLuxAt", "record", "getLuxAt", "getLuxAt"]
>
> [[], [], [0], [1, 3.94383, 1], [0, 0.0, 2], [1, 3.35223, 3], [1, 5.5397, 4], [], [1], [2], [3], [4], [5], [1, 7.2, 700], [1], [700]]
>
> **Output:**
> [null, -1.0, -2.0, null, null, null, null, 5.5397, 3.94383, -1.0, 3.35223, 5.5397, -2.0, null, -1.0, 7.2]
>
> **Explanation:**
> - `ALSWrapper w = new ALSWrapper();`
> - `wrapper.getLatestLux();` // Returns -1.0, because no valid reading has been recorded.
> - `wrapper.getLuxAt(0);` // Returns -2.0. because there is no latest valid timestamp yet.
> - `wrapper.record(1, 3.94383, 1);` // Records lux 3.94383 at timestamp 1.
> - `wrapper.record(0, 0.0, 2);` // Ignored because the status is no change.
> - `wrapper.record(1, 3.35223, 3);` // Records lux 3.35223 at timestamp 3.
> - `wrapper.record(1, 5.5397, 4);` // Records lux 5.5397 at timestamp 4.
> - `wrapper.getLatestLux();` // Returns 5.5397.
> - `wrapper.getLuxAt(1);` // Returns 3.94383.
> - `wrapper.getLuxAt(2);` // Returns -1.0 because timestamp 2 has no valid reading.
> - `wrapper.getLuxAt(3);` // Returns 3.35223.
> - `wrapper.getLuxAt(4);` // Returns 5.5397.
> - `wrapper.getLuxAt(5);` // Returns -2.0, because timestamp 5 is after the latest valid timestamp 4.
> - `wrapper.record(1, 7.2, 700);` // Records lux 7.2 at timestamp 700. The latest window is now [100, 700].
> - `wrapper.getLuxAt(1);` // Returns -1.0, because timestamp 1 is outside the latest window.
> - `wrapper.getLuxAt(700);` // Returns 7.2.

## 推荐算法

**按秒循环存放读数，用不可变快照支持无锁查询**

有效窗口 [T − 600, T] 包含 601 个整数秒，窗口内的时间对 601 取余不会冲突。写入方复制一份槽表，填好时间和值后再整体发布。查询只读一次快照，不用等待写入，也不会把旧槽中的同余时间误当作当前时间。

令 W = 601。有效记录复制表的时间 O(W)，无变化记录及两种查询时间 O(1)，当前快照和单次写入辅助空间均为 O(W)。

## 伪代码

```text
初始快照没有最新读数，所有时间槽为空
记录状态不是 1 就忽略，最新时间也不推进
有效写入之间串行更新，令 T 为已知的最大有效时间
    若读数早于 T − 600 则丢弃，否则复制旧槽表
    在时间戳对 601 取余的位置写入完整时间和值，连同最新读数一起发布
查询最新亮度时，若没有有效读数返回 -1，否则取快照中的最新值
按时间 t 查询时，只查看同一份快照
    若尚无读数或 t 大于 T，返回 -2
    若 t 小于 T − 600、对应槽为空或槽中时间不等于 t，返回 -1
    否则返回该槽中的亮度
```

## Solution

```java
class ALSWrapper {
    private static final int WIDTH = 601;
    private record Reading(int timestamp, double lux) {}
    private record Snapshot(Reading latest, Reading[] slots) {}
    private volatile Snapshot current = new Snapshot(null, new Reading[WIDTH]);

    public void record(int status, double lux, int timestamp) {
        if (status == 1) publish(new Reading(timestamp, lux));
    }

    private synchronized void publish(Reading reading) {
        Snapshot old = current;
        Reading latest = old.latest();
        if (latest == null || reading.timestamp() > latest.timestamp()) latest = reading;
        if (reading.timestamp() < latest.timestamp() - 600) return;
        Reading[] next = old.slots().clone();
        next[reading.timestamp() % WIDTH] = reading;
        current = new Snapshot(latest, next);
    }

    public double getLatestLux() {
        Reading latest = current.latest();
        return latest == null ? -1.0 : latest.lux();
    }

    public double getLuxAt(int timestamp) {
        Snapshot snapshot = current;
        Reading latest = snapshot.latest();
        if (latest == null || timestamp > latest.timestamp()) return -2.0;
        if (timestamp < latest.timestamp() - 600) return -1.0;
        Reading reading = snapshot.slots()[timestamp % WIDTH];
        return reading != null && reading.timestamp() == timestamp ? reading.lux() : -1.0;
    }
}
```

## Signature

```java
public void record(int status, double lux, int timestamp)
public double getLatestLux()
public double getLuxAt(int timestamp)
```

## Test cases

**Case 1**

```
# ALSWrapper
Expected: null
# getLatestLux
Expected: -1
# getLuxAt
Input:    timestamp = 0
Expected: -2
# record
Input:    status = 1
Input:    lux = 3.94383
Input:    timestamp = 1
Expected: null
# record
Input:    status = 0
Input:    lux = 0
Input:    timestamp = 2
Expected: null
# record
Input:    status = 1
Input:    lux = 3.35223
Input:    timestamp = 3
Expected: null
# record
Input:    status = 1
Input:    lux = 5.5397
Input:    timestamp = 4
Expected: null
# getLatestLux
Expected: 5.5397
# getLuxAt
Input:    timestamp = 1
Expected: 3.94383
# getLuxAt
Input:    timestamp = 2
Expected: -1
# getLuxAt
Input:    timestamp = 3
Expected: 3.35223
# getLuxAt
Input:    timestamp = 4
Expected: 5.5397
# getLuxAt
Input:    timestamp = 5
Expected: -2
```

**Case 2**

```
# ALSWrapper
Expected: null
# record
Input:    status = 1
Input:    lux = 0
Input:    timestamp = 5
Expected: null
# getLatestLux
Expected: 0
# getLuxAt
Input:    timestamp = 5
Expected: 0
# getLuxAt
Input:    timestamp = 3
Expected: -1
# record
Input:    status = 0
Input:    lux = 999
Input:    timestamp = 6
Expected: null
# record
Input:    status = 0
Input:    lux = 999
Input:    timestamp = 7
Expected: null
# getLatestLux
Expected: 0
# getLuxAt
Input:    timestamp = 6
Expected: -2
# getLuxAt
Input:    timestamp = 7
Expected: -2
# record
Input:    status = 1
Input:    lux = 100
Input:    timestamp = 10
Expected: null
# record
Input:    status = 0
Input:    lux = 999
Input:    timestamp = 11
Expected: null
# getLatestLux
Expected: 100
# getLuxAt
Input:    timestamp = 7
Expected: -1
# getLuxAt
Input:    timestamp = 11
Expected: -2
```

**Case 3**

```
# ALSWrapper
Expected: null
# record
Input:    status = 1
Input:    lux = 1
Input:    timestamp = 100
Expected: null
# record
Input:    status = 1
Input:    lux = 2
Input:    timestamp = 500
Expected: null
# record
Input:    status = 1
Input:    lux = 3
Input:    timestamp = 700
Expected: null
# getLuxAt
Input:    timestamp = 100
Expected: 1
# getLuxAt
Input:    timestamp = 500
Expected: 2
# getLuxAt
Input:    timestamp = 700
Expected: 3
# getLatestLux
Expected: 3
# record
Input:    status = 1
Input:    lux = 4
Input:    timestamp = 701
Expected: null
# getLuxAt
Input:    timestamp = 100
Expected: -1
# getLuxAt
Input:    timestamp = 500
Expected: 2
# getLuxAt
Input:    timestamp = 701
Expected: 4
# getLatestLux
Expected: 4
# record
Input:    status = 1
Input:    lux = 5
Input:    timestamp = 2000
Expected: null
# getLuxAt
Input:    timestamp = 500
Expected: -1
# getLuxAt
Input:    timestamp = 700
Expected: -1
# getLuxAt
Input:    timestamp = 701
Expected: -1
# getLuxAt
Input:    timestamp = 2000
Expected: 5
# getLatestLux
Expected: 5
```

**Case 4**

```
# ALSWrapper
Expected: null
# record
Input:    status = 0
Input:    lux = 999
Input:    timestamp = 0
Expected: null
# getLatestLux
Expected: -1
# getLuxAt
Input:    timestamp = 0
Expected: -2
# getLuxAt
Input:    timestamp = 100
Expected: -2
# record
Input:    status = 1
Input:    lux = 5
Input:    timestamp = 50
Expected: null
# getLuxAt
Input:    timestamp = 50
Expected: 5
# getLuxAt
Input:    timestamp = 40
Expected: -1
# getLuxAt
Input:    timestamp = 60
Expected: -2
# record
Input:    status = 0
Input:    lux = 999
Input:    timestamp = 60
Expected: null
# record
Input:    status = 0
Input:    lux = 999
Input:    timestamp = 100
Expected: null
# getLuxAt
Input:    timestamp = 60
Expected: -2
# getLatestLux
Expected: 5
```

**Case 5**

```
# ALSWrapper
Expected: null
# record
Input:    status = 1
Input:    lux = 42
Input:    timestamp = 1000
Expected: null
# getLatestLux
Expected: 42
# getLuxAt
Input:    timestamp = 1000
Expected: 42
# record
Input:    status = 1
Input:    lux = 99
Input:    timestamp = 1600
Expected: null
# getLuxAt
Input:    timestamp = 1000
Expected: 42
# getLuxAt
Input:    timestamp = 1600
Expected: 99
# record
Input:    status = 1
Input:    lux = 7
Input:    timestamp = 1601
Expected: null
# getLuxAt
Input:    timestamp = 1000
Expected: -1
# getLuxAt
Input:    timestamp = 1601
Expected: 7
```
