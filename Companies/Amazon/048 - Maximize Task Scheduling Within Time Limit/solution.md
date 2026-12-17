# Maximize Task Scheduling Within Time Limit

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | GREEDY, HEAP |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/677357f932f9cd104fc349d3/practice?questionId=67735a0732f9cd104fc349d4 |

## Problem

You are given `n` machines, each identified by a unique ID ranging from `0` to `n-1`. Each machine can handle up to `m` tasks simultaneously. Additionally, you have a list of tasks where each task requires a certain amount of time to complete, represented as an array of integers (e.g., `[10, 5, 20, 15, 30, 25, …]`). Your goal is to maximize the number of tasks completed within the next **60** minutes.

Return a list of integer pairs `[start_time_of_task, machine_Id]`, indicating the start time and the machine ID on which each task should be scheduled. If multiple machines are available at the same time, prefer assigning the task to the machine with the smaller ID.

**Constraints:**
- 1 <= `n` <= 100
- 1 <= `m` <= 100
- 1 <= `tasks.length` <= `$$10^4$$`
- 1 <= `tasks[i]` <= 60

**Example 1:**
> **Input:** n = 2, m = 1, tasks = [10, 20, 30, 50]
> **Output:** [[0, 0], [0, 1], [10, 0]]
> **Explanation:**
> - `tasks[0]` starts at time 0 on `machine-0`.
> - `tasks[1]` starts at time 0 on `machine-1`.
> - `tasks[2]` starts at time 10 on `machine-0`, after the first task completes.
> - `tasks[3]` cannot be completed in 60 minutes if it starts at time 20.

**Example 2:**
> **Input:** n = 2, m = 2, tasks = [20, 40, 10, 15, 30, 50, 25, 10]
> **Output:** [[0, 0], [0, 0], [0, 1], [0, 1], [10, 0], [10, 0], [15, 1]]
> **Explanation:**
> - `tasks[2]` starts at time 0 on `machine-0`.
> - `tasks[7]` starts at time 0 on `machine-0` (second slot).
> - `tasks[3]` starts at time 0 on `machine-1`.
> - `tasks[0]` starts at time 0 on `machine-1` (second slot).
> - `tasks[6]` starts at time 10 on `machine-0`, after the first task completes
> - `tasks[4]` starts at time 10 on `machine-0` (second slot).
> - `tasks[1]` starts at time 15 on `machine-1`, after the second task completes.
> - `tasks[5]` cannot be completed in 60 minutes if it starts at time 20.

**Example 3:**
> **Input:** n = 1, m = 3, tasks = [10, 1, 5, 3, 20, 40, 30]
**Output:** [[0, 0], [0, 0], [0, 0], [1, 0], [3, 0], [5, 0], [11, 0]]

## 推荐算法

**按耗时升序派工，用小根堆取最早空闲的工位**

按示例采用短任务优先、最早有空就派工的规则。若最短的剩余任务连最早空出的工位都赶不上，当前排法不能再接任务。这不保证任意重排下的全局最优：例 1 若把 10 与 50、20 与 30 分别配对，其实能做完四项。

任务数 t，工位数 s = n × m。排序和堆操作共用时间 O(t log(t + 1) + (s + t) log(s + 1))，含排班表的空间 O(s + t)。

## 伪代码

```text
把任务按耗时从短到长排序
为每台机器放入 m 个初始可用时刻为 0 的工位
堆中先比较可用时刻，同一时刻优先机器编号小的工位
依次取出一个任务和堆顶工位
    若可用时刻加耗时超过 60，停止派工
    记录 [可用时刻, 机器编号]，把工位的可用时刻推到任务结束时再入堆
按派工顺序返回记录
```

## Solution

```java
import java.util.*;
import java.math.*;

public class Solution {
    public int[][] scheduleTasks(int n, int m, int[] tasks) {
        Arrays.sort(tasks);

        PriorityQueue<Slot> pq = new PriorityQueue<>((a, b) -> {
            if (a.nextAvailableTime == b.nextAvailableTime) {
                return a.machineId - b.machineId;
            }
            return a.nextAvailableTime - b.nextAvailableTime;
        });

        // Initialize all machine-slots
        for (int machineId = 0; machineId < n; machineId++) {
            for (int slotIndex = 0; slotIndex < m; slotIndex++) {
                pq.offer(new Slot(machineId, 0));
            }
        }

        List<int[]> schedule = new ArrayList<>();
        for (int duration : tasks) {
            Slot slot = pq.poll();

            // If we can fit the task before or at minute 60
            if (slot.nextAvailableTime + duration <= 60) {
                schedule.add(new int[]{slot.nextAvailableTime, slot.machineId});

                slot.nextAvailableTime += duration;
                pq.offer(slot);
            } else {
                break;
            }
        }

        int[][] result = new int[schedule.size()][2];
        for (int i = 0; i < schedule.size(); i++) {
            result[i] = schedule.get(i);
        }

        return result;
    }
}

class Slot {
    int machineId;
    int nextAvailableTime;

    public Slot(int machineId, int nextAvailableTime) {
        this.machineId = machineId;
        this.nextAvailableTime = nextAvailableTime;
    }
}
```

## Signature

```java
public int[][] scheduleTasks(int n, int m, int[] tasks)
```

## Test cases

**Case 1**

```
Input:    n = 2
Input:    m = 1
Input:    tasks = [10, 20, 30, 50]
Expected: [[0, 0], [0, 1], [10, 0]]
```

**Case 2**

```
Input:    n = 2
Input:    m = 2
Input:    tasks = [20, 40, 10, 15, 30, 50, 25, 10]
Expected: [[0, 0], [0, 0], [0, 1], [0, 1], [10, 0], [10, 0], [15, 1]]
```

**Case 3**

```
Input:    n = 1
Input:    m = 3
Input:    tasks = [10, 1, 5, 3, 20, 40, 30]
Expected: [[0, 0], [0, 0], [0, 0], [1, 0], [3, 0], [5, 0], [11, 0]]
```

**Case 4**

```
Input:    n = 3
Input:    m = 2
Input:    tasks = [5, 5, 10, 10, 10, 15, 15, 20, 20, 30, 40, 50, 50]
Expected: [[0, 0], [0, 0], [0, 1], [0, 1], [0, 2], [0, 2], [5, 0], [5, 0], [10, 1], [10, 1], [10, 2]]
```
