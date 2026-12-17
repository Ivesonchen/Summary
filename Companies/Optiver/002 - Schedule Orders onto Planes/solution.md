# Schedule Orders onto Planes

| Field | Value |
| --- | --- |
| Company | Optiver |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, GREEDY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/optiver/coding-questions/6975228817272b5c868d5e45/practice?questionId=69752cb217272b5c868d5e84 |

## Problem

A shipping company receives orders over time and must load cargo onto a fixed set of planes. Each plane has a fixed, unique departure time and total capacity, and its remaining capacity decreases as items are assigned.

Each order has a ship time and a list of indivisible cargo item sizes. An order may only use planes whose departure time is **strictly after** the order's ship time, and items from the same order may be split across multiple eligible planes.

The system must follow a deterministic allocation rule and apply it to each order: if any item cannot be assigned, the entire order is rejected, and capacities stay unchanged.

Implement the `CargoScheduler` class:
  - `CargoScheduler(List<List<Integer>> planes)`
    Initializes the scheduler with the given planes `planes`.
    Each plane is represented as `[departTime, capacity]`.

  - `boolean processOrder(List<Integer> order)`
    Processes one order `order` following the deterministic policy.
    The order format is `[shipTime, size1, size2, ...]`.
    - Only planes with `departTime` **strictly after** `shipTime` are eligible.
    - For each item, always choose the **earliest** eligible plane (sorted by `departTime`) that has enough remaining capacity.
    - If any item cannot be assigned, return `false` and **revert** all changes for that order.

**Constraints:**
  - 0 ≤ `shipTime`, `departTime`, ≤ `$$10^{3}$$`
  - 0 ≤  `size`,  `capacity` ≤ `$$10^{5}$$`
  - `departTime` is unique per plane
  - You can assume `planes` and `order` are always valid.

 **Example:**
  > **Input:**
  > ["CargoScheduler", "processOrder", "processOrder", "processOrder"]
> [[[10, 7], [12, 4], [13, 6]], [9, 4, 3, 2], [11, 5], [11, 2, 2]]
  > **Output:**
  > [null, true, true, false]
  > **Explanation:**
  > - `CargoScheduler scheduler = new CargoScheduler([[10, 7], [12, 4], [13, 6]]);`
  > - `scheduler.processOrder([9, 4, 3, 2]);` // Returns true. All items fit in eligible planes using the required allocation order (items 4 and 3 to the first plane-1, item 2 to the second plane).
> - `scheduler.processOrder([11, 5]);` // Returns true. The item fits in the next eligible plane (the third plane) with enough capacity.
> - `scheduler.processOrder([11, 2, 2]);` // Returns false. The second item cannot be assigned to any eligible plane due to insufficient remaining capacity.

## 推荐算法

**二分找到首个可用航班，逐件按最早可装原则分配并记录回滚量**

同一订单可分给不同航班，但一件货物不可拆。每件都要从最早可用航班重新找，因为早班装不下大件，仍可能放下后面的小件。只记录本单在各航班扣掉的总量，就能在失败时准确恢复原状。

设航班数 P，本单有 m 件货。初始化时间 O(P log(P+1))，存储空间 O(P)。单次处理平均时间上界 O(1+log(P+1)+mP)，额外空间 O(min(m,P)+1)。

## 伪代码

```text
复制航班资料并按起飞时刻排序，另存有序时刻表
订单没有货物就返回真；否则二分找到起飞时间严格晚于发货时间的首班
若不存在这样的航班，返回假
按订单顺序逐件尝试，从该首班开始向后找
    找到首个余量足够的航班，扣除整件大小，并累计本单在该航班的用量
    若当前这件找不到能装下它的航班，按记录逐班加回本单用量并返回假
全部分配成功则保留新的余量并返回真
```

## Solution

```java
import java.util.*;
import java.math.*;

class CargoScheduler {
    private List<List<Integer>> planes;
    private List<Integer> departTimes;

    public CargoScheduler(List<List<Integer>> planes) {
        this.planes = new ArrayList<>();
        for (List<Integer> p : planes) {
            this.planes.add(new ArrayList<>(p));
        }
        this.planes.sort((a, b) -> Integer.compare(a.get(0), b.get(0)));
        this.departTimes = new ArrayList<>();
        for (List<Integer> p : this.planes) {
            this.departTimes.add(p.get(0));
        }
    }

    public boolean processOrder(List<Integer> order) {
        if (order.size() <= 1) {
            return true;
        }
        int shipTime = order.get(0);

        // Find first plane with departTime > shipTime
        int startIdx = binarySearch(this.departTimes, shipTime);
        if (startIdx >= this.planes.size()) {
            return false;
        }

        // Track changes for rollback
        Map<Integer, Integer> touchedIndices = new HashMap<>();
        for (int i = 1; i < order.size(); i++) {
            int size = order.get(i);
            boolean assigned = false;
            for (int j = startIdx; j < this.planes.size(); j++) {
                if (this.planes.get(j).get(1) >= size) {
                    this.planes.get(j).set(1, this.planes.get(j).get(1) - size);
                    touchedIndices.put(j, touchedIndices.getOrDefault(j, 0) + size);
                    assigned = true;
                    break;
                }
            }

            if (!assigned) {
                for (Map.Entry<Integer, Integer> entry : touchedIndices.entrySet()) {
                    int idx = entry.getKey();
                    int used = entry.getValue();
                    this.planes.get(idx).set(1, this.planes.get(idx).get(1) + used);
                }
                return false;
            }
        }

        return true;
    }

    private int binarySearch(List<Integer> arr, int target) {
        int left = 0, right = arr.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

## Signature

```java
public boolean processOrder(List<Integer> order)
```

## Test cases

**Case 1**

```
# CargoScheduler
Input:    arg0 = [[10, 7], [12, 4], [13, 6]]
Expected: null
# processOrder
Input:    order = [9, 4, 3, 2]
Expected: true
# processOrder
Input:    order = [11, 5]
Expected: true
# processOrder
Input:    order = [11, 2, 2]
Expected: false
```

**Case 2**

```
# CargoScheduler
Input:    arg0 = [[5, 3], [7, 2]]
Expected: null
# processOrder
Input:    order = [1, 3]
Expected: true
# processOrder
Input:    order = [6, 2]
Expected: true
# processOrder
Input:    order = [6, 1]
Expected: false
```

**Case 3**

```
# CargoScheduler
Input:    arg0 = [[3, 5], [8, 6], [9, 6], [10, 10]]
Expected: null
# processOrder
Input:    order = [2, 4, 4, 4]
Expected: true
# processOrder
Input:    order = [7, 5, 5]
Expected: true
# processOrder
Input:    order = [7, 1, 1, 1, 1]
Expected: true
```

**Case 4**

```
# CargoScheduler
Input:    arg0 = [[10, 5], [12, 6], [15, 4]]
Expected: null
# processOrder
Input:    order = [9, 5]
Expected: true
# processOrder
Input:    order = [9, 5]
Expected: true
# processOrder
Input:    order = [11, 1, 5]
Expected: false
# processOrder
Input:    order = [11, 1]
Expected: true
# processOrder
Input:    order = [12, 1]
Expected: true
# processOrder
Input:    order = [14, 4]
Expected: false
```

**Case 5**

```
# CargoScheduler
Input:    arg0 = [[2, 3], [4, 5], [6, 4], [8, 6], [10, 3], [12, 7]]
Expected: null
# processOrder
Input:    order = [1, 2, 2, 2, 2, 3]
Expected: true
# processOrder
Input:    order = [5, 3, 3, 2]
Expected: true
# processOrder
Input:    order = [7, 1, 4, 3]
Expected: false
# processOrder
Input:    order = [7, 7]
Expected: true
# processOrder
Input:    order = [11, 1, 1]
Expected: false
```
