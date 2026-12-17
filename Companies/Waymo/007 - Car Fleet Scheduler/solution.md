# Car Fleet Scheduler

| Field | Value |
| --- | --- |
| Company | Waymo |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/waymo/coding-questions/69b784bf8a0eeb9897a8d235/practice?questionId=69b7856c8a0eeb9897a8d239 |

## Problem

*(This question is a variation of the LeetCode question [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given `leases`, an array of car lease reservations. Each reservation uses one car during the half-open time interval `[start, end)`, which means the car is occupied from `start` (inclusive) to `end` (exclusive).

Assign a car ID to every reservation with the following rules:

- Car IDs start from `1`.
- A car can be reused by a reservation that starts at time `t` only if the car's previous reservation ended at time `end` with `t ≥ end`.
- If multiple cars are available at the start time, you must choose the available car with the **smallest** ID.
- If no existing car is available, introduce a new car with the next unused ID.

Return an array `result` where `result[i]` is the assigned car ID for `leases[i]`  .

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`, where `n` is the number of reservations in `leases`
- 0 ≤ `start` < `end` ≤ `$$10^9$$` for each reservation
- The reservations in `leases` are not necessarily sorted

**Example 1:**
> **Input:** leases = [[0, 2], [1, 3], [3, 5], [4, 6]]
> **Output:** [1, 2, 1, 2]
> **Explanation:**
> - Car 1 is assigned to the first reservation.
> - The second reservation overlaps with it, so it receives car 2.
> - When the third reservation starts at time 3, car 1 is already available again, so it is reused.
> - When the fourth reservation starts at time 4, car 1 is still busy, but car 2 is available, so car 2 is assigned.

**Example 2:**
> **Input:** leases = [[0, 2], [3, 5]]
> **Output:** [1, 1]

**Example 3:**
> **Input:** leases = [[0, 5], [0, 5], [0, 5]]
> **Output:** [1, 2, 3]

## 推荐算法

**按开始时间调度，用结束时间堆释放车辆、用有序集合选最小编号**

最早结束的车不一定是空闲车辆中编号最小的。处理一份预约前要先释放所有已到期的车，再从空闲集合中选最小编号。单独排序预约下标，就能把分配结果写回输入次序。

有 n 份预约。排序与堆、集合操作的总时间 O(n log(n + 1))，索引、车辆状态和结果共占空间 O(n)。

## 伪代码

```text
按开始时刻稳定排序预约下标，同起点沿用输入顺序
建立按结束时刻排序的忙车小根堆和空闲编号有序集合，下一新编号从 1 开始
依次处理排序后的预约
    将堆中结束时刻不晚于本次开始时刻的车辆全部移入空闲集合
    若有空闲车，取走最小编号，否则发出下一新编号并自增
    在本预约的原下标写入车号
    把本次结束时刻和车号放入忙车堆
返回按原预约顺序排列的车号数组
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] assignCars(int[][] leases) {
        int n = leases.length;

        // Sort by start time while preserving original indices
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> Integer.compare(leases[a][0], leases[b][0]));

        int[] result = new int[n];

        // Min-heap of [endTime, carId] tracking when each in-use car becomes free
        PriorityQueue<int[]> busyHeap = new PriorityQueue<>(
            (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1])
        );

        TreeSet<Integer> availableCars = new TreeSet<>();
        int nextCarId = 1;

        for (int idx : indices) {
            int start = leases[idx][0];
            int end = leases[idx][1];

            // Release all cars whose lease ends at or before the current start
            while (!busyHeap.isEmpty() && busyHeap.peek()[0] <= start) {
                int[] freed = busyHeap.poll();
                availableCars.add(freed[1]);
            }

            int carId;
            if (!availableCars.isEmpty()) {
                carId = availableCars.first();
                availableCars.remove(carId);
            } else {
                carId = nextCarId;
                nextCarId++;
            }

            result[idx] = carId;
            busyHeap.offer(new int[]{end, carId});
        }

        return result;
    }
}
```

## Signature

```java
public int[] assignCars(int[][] leases)
```

## Test cases

**Case 1**

```
Input:    leases = [[0, 2], [1, 3], [3, 5], [4, 6]]
Expected: [1, 2, 1, 2]
```

**Case 2**

```
Input:    leases = [[0, 2], [3, 5]]
Expected: [1, 1]
```

**Case 3**

```
Input:    leases = [[0, 5], [0, 5], [0, 5]]
Expected: [1, 2, 3]
```

**Case 4**

```
Input:    leases = [[0, 2], [2, 4], [4, 6]]
Expected: [1, 1, 1]
```

**Case 5**

```
Input:    leases = [[3, 5], [0, 2]]
Expected: [1, 1]
```

**Case 6**

```
Input:    leases = [[0, 1], [0, 1], [2, 3]]
Expected: [1, 2, 1]
```

**Case 7**

```
Input:    leases = [[0, 1000000000]]
Expected: [1]
```

**Case 8**

```
Input:    leases = [[0, 3], [0, 3], [1, 2], [4, 6]]
Expected: [1, 2, 3, 1]
```
