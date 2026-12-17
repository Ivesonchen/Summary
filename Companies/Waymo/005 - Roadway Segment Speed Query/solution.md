# Roadway Segment Speed Query

| Field | Value |
| --- | --- |
| Company | Waymo |
| Difficulty | HARD |
| Topics | SEGMENT_TREE |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/waymo/coding-questions/69c1e00c21f6ab4226964e06/practice?questionId=69c1e01c21f6ab4226964e08 |

## Problem

You are building a simple traffic indicator system for a straight roadway represented as a number line starting at position `0` and extending to the right. Each speed report applies to a **half-open** segment `[start, end)`, meaning it affects every point `p` where `start ≤ p < end`. Multiple speed reports may overlap.

Implement a tracker that supports adding a speed report, removing a previously added report, and querying the average speed at a specific point.

Implement the `RoadwaySpeedTracker` class:
- `RoadwaySpeedTracker()`
  Initializes an empty tracker with no speed records.

- `void addRecord(int start, int end, int speed)`
  Adds one speed record for segment `[start, end)`, which affects every point `p` where `start ≤ p < end`, with speed `speed`.

- `void removeRecord(int start, int end, int speed)`
  Removes exactly one previously added record that matches the same `(start, end, speed)`.
  If the same record was added multiple times, each remove operation removes only one copy.

- `double getAverageSpeed(int point)`
  Returns the average speed at `point`, defined as the sum of all speeds from records that cover `point`, divided by the number of records that cover `point`. If no record covers `point`, return `0`.

- **Constraints:**
  - 0 ≤ `start` < `end` ≤ `$$10^9$$`
  - 1 ≤ `speed` ≤ `$$10^4$$`
  - 0 ≤ `point` ≤ `$$10^9$$`
  - The total number of method calls is at most `$$10^5$$`.
  - Each `removeRecord` call is guaranteed to match a record that was previously added and not fully deleted yet.

**Example:**
> **Input:**
> ["RoadwaySpeedTracker", "addRecord", "addRecord", "getAverageSpeed", "getAverageSpeed", "getAverageSpeed", "addRecord", "getAverageSpeed", "removeRecord", "getAverageSpeed"]
> [[], [5, 10, 20], [7, 15, 30], [6], [8], [25], [20, 30, 15], [25], [5, 10, 20], [6]]
>
> **Output:**
> [null, null, null, 20.0, 25.0, 0.0, null, 15.0, null, 0.0]
>
> **Explanation:**
> - `RoadwaySpeedTracker tracker = new RoadwaySpeedTracker();`
> - `tracker.addRecord(5, 10, 20);`
> - `tracker.addRecord(7, 15, 30);`
> - `tracker.getAverageSpeed(6);` // Returns 20.0. Only the first record covers point 6.
> - `tracker.getAverageSpeed(8);` // Returns 25.0. Two records cover point 8, so the average is (20 + 30) / 2.
> - `tracker.getAverageSpeed(25);` // Returns 0.0. No record covers point 25.
> - `tracker.addRecord(20, 30, 15);`
> - `tracker.getAverageSpeed(25);` // Returns 15.0. Only the new record covers point 25.
> - `tracker.removeRecord(5, 10, 20);`
> - `tracker.getAverageSpeed(6);` // Returns 0.0. Point 6 is no longer covered by any record.

## 推荐算法

**两棵动态线段树分别维护速度总和与覆盖次数**

平均速度不能直接相加，但总速度和记录数都能做区间加减。用两棵树只为用到的区间建节点，整段覆盖的增量留在本节点。查单点时沿根到该点的路径累加，恰好统计所有覆盖该点的记录。

坐标域大小为 U，累计更新 q 次。添加、删除和查询的时间均为 O(log U)（哈希记账取平均），两棵树和重数表空间上界 O(1 + q log U)。

## 伪代码

```text
初始化两棵范围为 [0, 10⁹] 的空树，以及按起点、终点、速度索引的重数表
添加记录时，在整数区间 [start, end − 1] 给两棵树分别加速度和 1，重数加一
删除一份已有记录时，在同一区间减去速度和 1，重数减一，归零就删键
执行区间增减时
    若当前段被完全覆盖，只累加节点增量并停止下降
    否则只为相交的子段按需建点并继续更新
查询位置 p 时，沿包含 p 的分支累加节点增量，缺失分支贡献 0
    先查覆盖次数，若为 0 就返回 0
    否则查速度总和，做浮点除法返回平均值
```

## Solution

```java
import java.util.HashMap;
import java.util.Map;

class SegCell {
    long lazy;
    SegCell leftCell;
    SegCell rightCell;
}

class RangeAdder {
    private final int minPos;
    private final int maxPos;
    private final SegCell root;

    RangeAdder(int minPos, int maxPos) {
        this.minPos = minPos;
        this.maxPos = maxPos;
        this.root = new SegCell();
    }

    void addRange(int left, int right, long delta) {
        update(root, minPos, maxPos, left, right, delta);
    }

    long queryPoint(int point) {
        return query(root, minPos, maxPos, point);
    }

    private void update(SegCell cell, int curLeft, int curRight, int tarLeft, int tarRight, long delta) {
        if (tarLeft > curRight || tarRight < curLeft) {
            return;
        }

        if (tarLeft <= curLeft && curRight <= tarRight) {
            cell.lazy += delta;
            return;
        }

        int mid = curLeft + (curRight - curLeft) / 2;
        if (tarLeft <= mid) {
            if (cell.leftCell == null) {
                cell.leftCell = new SegCell();
            }
            update(cell.leftCell, curLeft, mid, tarLeft, tarRight, delta);
        }
        if (tarRight > mid) {
            if (cell.rightCell == null) {
                cell.rightCell = new SegCell();
            }
            update(cell.rightCell, mid + 1, curRight, tarLeft, tarRight, delta);
        }
    }

    private long query(SegCell cell, int curLeft, int curRight, int point) {
        if (cell == null) {
            return 0L;
        }

        if (curLeft == curRight) {
            return cell.lazy;
        }

        int mid = curLeft + (curRight - curLeft) / 2;
        if (point <= mid) {
            return cell.lazy + query(cell.leftCell, curLeft, mid, point);
        }
        return cell.lazy + query(cell.rightCell, mid + 1, curRight, point);
    }
}

class RoadwaySpeedTracker {
    private static final int MIN_POS = 0;
    private static final int MAX_POS = 1_000_000_000;

    private final RangeAdder speedTree;
    private final RangeAdder countTree;
    // Tracks how many copies of each (start, end, speed) tuple exist,
    // so removeRecord can verify the record was actually added.
    private final Map<String, Integer> recordCount;

    public RoadwaySpeedTracker() {
        this.speedTree = new RangeAdder(MIN_POS, MAX_POS);
        this.countTree = new RangeAdder(MIN_POS, MAX_POS);
        this.recordCount = new HashMap<>();
    }

    public void addRecord(int start, int end, int speed) {
        // Convert half-open [start, end) to closed [start, end-1] for the segment tree
        speedTree.addRange(start, end - 1, speed);
        countTree.addRange(start, end - 1, 1);

        String key = toKey(start, end, speed);
        int freq = recordCount.getOrDefault(key, 0);
        recordCount.put(key, freq + 1);
    }

    public void removeRecord(int start, int end, int speed) {
        String key = toKey(start, end, speed);
        int freq = recordCount.getOrDefault(key, 0);

        // Subtract via negative delta
        speedTree.addRange(start, end - 1, -speed);
        countTree.addRange(start, end - 1, -1);

        if (freq == 1) {
            recordCount.remove(key);
        } else {
            recordCount.put(key, freq - 1);
        }
    }

    public double getAverageSpeed(int point) {
        long carCount = countTree.queryPoint(point);
        if (carCount == 0L) {
            return 0.0;
        }

        long totalSpeed = speedTree.queryPoint(point);
        return (double) totalSpeed / carCount;
    }

    private String toKey(int start, int end, int speed) {
        return start + "#" + end + "#" + speed;
    }
}
```

## Signature

```java
public void addRecord(int start, int end, int speed)
public void removeRecord(int start, int end, int speed)
public double getAverageSpeed(int point)
```

## Test cases

**Case 1**

```
# RoadwaySpeedTracker
Expected: null
# addRecord
Input:    start = 5
Input:    end = 10
Input:    speed = 20
Expected: null
# addRecord
Input:    start = 7
Input:    end = 15
Input:    speed = 30
Expected: null
# getAverageSpeed
Input:    point = 6
Expected: 20
# getAverageSpeed
Input:    point = 8
Expected: 25
# getAverageSpeed
Input:    point = 25
Expected: 0
# addRecord
Input:    start = 20
Input:    end = 30
Input:    speed = 15
Expected: null
# getAverageSpeed
Input:    point = 25
Expected: 15
# removeRecord
Input:    start = 5
Input:    end = 10
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 6
Expected: 0
```

**Case 2**

```
# RoadwaySpeedTracker
Expected: null
# addRecord
Input:    start = 0
Input:    end = 5
Input:    speed = 40
Expected: null
# getAverageSpeed
Input:    point = 2
Expected: 40
# addRecord
Input:    start = 2
Input:    end = 4
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 3
Expected: 30
# removeRecord
Input:    start = 0
Input:    end = 5
Input:    speed = 40
Expected: null
# getAverageSpeed
Input:    point = 3
Expected: 20
# getAverageSpeed
Input:    point = 0
Expected: 0
```

**Case 3**

```
# RoadwaySpeedTracker
Expected: null
# addRecord
Input:    start = 10
Input:    end = 20
Input:    speed = 10
Expected: null
# addRecord
Input:    start = 15
Input:    end = 25
Input:    speed = 30
Expected: null
# getAverageSpeed
Input:    point = 16
Expected: 20
# removeRecord
Input:    start = 10
Input:    end = 20
Input:    speed = 10
Expected: null
# getAverageSpeed
Input:    point = 16
Expected: 30
# addRecord
Input:    start = 12
Input:    end = 18
Input:    speed = 50
Expected: null
# getAverageSpeed
Input:    point = 16
Expected: 40
# getAverageSpeed
Input:    point = 11
Expected: 0
```

**Case 4**

```
# RoadwaySpeedTracker
Expected: null
# getAverageSpeed
Input:    point = 0
Expected: 0
# getAverageSpeed
Input:    point = 1000000000
Expected: 0
# addRecord
Input:    start = 0
Input:    end = 1000000000
Input:    speed = 60
Expected: null
# getAverageSpeed
Input:    point = 0
Expected: 60
# getAverageSpeed
Input:    point = 999999999
Expected: 60
```

**Case 5**

```
# RoadwaySpeedTracker
Expected: null
# addRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 20
Expected: null
# addRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 4
Expected: 20
# removeRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 4
Expected: 20
# removeRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 4
Expected: 0
# addRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 50
Expected: null
# getAverageSpeed
Input:    point = 4
Expected: 50
```
