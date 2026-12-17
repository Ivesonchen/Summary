# Job Scheduler

| Field | Value |
| --- | --- |
| Company | Lyft |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/lyft/coding-questions/679f05d8e818521cacd22470/practice?questionId=679f09b9e818521cacd22471 |

## Problem

Given a list of jobs stored by start time. Each job consists of three parts:
- **Job ID:** A unique identifier (e.g., "J1").
- **Start Time:** A 24-hour time in "HHMM" format (e.g., "0023" represents 00:23).
- **Duration:** The time in minutes required to complete the job.

Your task is to assign each job to a machine following these rules:

- A machine can work on only one job at a time.
- A machine becomes available once its current job's finish time is less than or equal to the start time of a new job.
- When multiple machines are free, assign the job to the machine with the smallest index.
- If no machine is available at the new job's start time, allocate a new machine with the maximum index + 1.

Return a list where each element represents a job and its assigned machine (machine numbers are prefixed by "M") in the format `["job_id", "machine_id"]`.

**Constraints:**
- Jobs are sorted by the start time when given.
- Jobs are processed in the order provided.
- Start times are given in "HHMM" format.
- Duration is provided in minutes.
- All jobs are scheduled for the same day.

**Example 1:**
> **Input:** jobs = [["J1", "0023", "45"], ["J2", "0025", "10"], ["J3", "0100", "60"], ["J4", "0300", "10"]]
> **Output:** [["J1", "M1"], ["J2", "M2"], ["J3", "M2"], ["J4", "M1"]]
> **Explanation:**
> - J1: starts at 00:23. Machine M1 is allocated, and J1 will finish at 00:23 + 45 min = 00:68.
> - J2: starts at 00:25. Since M1 is busy until 00:68, a new machine M2 is allocated. J2 finishes at 00:25 + 10 min = 00:35.
> - J3: starts at 01:00. At this time, M2 (which finished at 00:35) is free, so J3 is assigned to M2.
> - J4: starts at 03:00. At this time, M1 (which finished at 01:08) and M2 (which finished at 02:00) are both free, so J4 is assigned to M1 due to the smaller index.

**Example 2:**
> **Input:** jobs = [["J1", "0000", "30"], ["J2", "0030", "15"], ["J3", "0045", "20"]]
> **Output:** [["J1", "M1"], ["J2", "M1"], ["J3", "M1"]]

**Example 3:**
> **Input:** jobs = [["J1", "0100", "50"], ["J2", "0105", "30"], ["J3", "0110", "20"], ["J4", "0120", "30"]]
> **Output:** [["J1", "M1"], ["J2", "M2"], ["J3", "M3"], ["J4", "M4"]]

## 推荐算法

**用两个小根堆分别管理完工时刻和空闲机器编号**

最早完工的机器不一定是空闲机器里编号最小的。作业按开始时刻给出，每次先释放所有已经完工的机器，再从空闲编号中挑最小的。时间统一换成分钟计算，按用例把 0060 也折算成第 60 分钟。

有 n 个作业，最多使用 p 台机器。每个作业至多各进出堆常数次，时间 O(n log(p + 1))，堆占 O(p) 空间，分配结果占 O(n) 空间。

## 伪代码

```text
建立按完工分钟排序的忙碌堆和按编号排序的空闲堆，机器数从 0 开始
按输入顺序处理作业，将开始时刻换成小时乘 60 再加分钟
    从忙碌堆取出所有完工时刻不晚于当前开始时刻的机器，编号加入空闲堆
    若有空闲机器，取出最小编号，否则新建一台，编号从 1 递增
    记录作业编号和带 M 前缀的机器编号
    把开始分钟加上工时作为完工时刻，连同机器编号放入忙碌堆
按作业原顺序返回分配列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> jobScheduler(List<List<String>> jobs) {
        List<List<String>> result = new ArrayList<>();
        // Heap for busy machines: each element is (finish_time, machine_id)
        PriorityQueue<int[]> busyHeap = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });
        // Heap for available machines: stores machine_id (ensuring smallest id comes out first)
        PriorityQueue<Integer> availableHeap = new PriorityQueue<>();
        // Counter for machine numbers
        int machineCount = 0;

        for (List<String> job : jobs) {
            String jobId = job.get(0);
            String startStr = job.get(1);
            String durationStr = job.get(2);

            // Convert start time (HHMM) to minutes
            int hour = Integer.parseInt(startStr.substring(0, 2));
            int minute = Integer.parseInt(startStr.substring(2));
            int startTime = hour * 60 + minute;

            int duration = Integer.parseInt(durationStr);
            int finishTime = startTime + duration;

            // Move machines from busy_heap to available_heap if they are now free.
            while (!busyHeap.isEmpty() && busyHeap.peek()[0] <= startTime) {
                int[] busy = busyHeap.poll();
                int mId = busy[1];
                availableHeap.offer(mId);
            }

            // If an available machine exists, choose the one with the lowest machine id.
            int mId;
            if (!availableHeap.isEmpty()) {
                mId = availableHeap.poll();
            } else {
                // Otherwise, allocate a new machine.
                machineCount++;
                mId = machineCount;
            }

            // Record the assignment.
            List<String> assignment = new ArrayList<>();
            assignment.add(jobId);
            assignment.add("M" + mId);
            result.add(assignment);
            // Add the machine back into the busy_heap with its updated finish time.
            busyHeap.offer(new int[]{finishTime, mId});
        }
        return result;
    }
}
```

## Signature

```java
public List<List<String>> jobScheduler(List<List<String>> jobs)
```

## Test cases

**Case 1**

```
Input:    jobs = [["J1", "0023", "45"], ["J2", "0025", "10"], ["J3", "0100", "60"], ["J4", "0300", "10"]]
Expected: [["J1", "M1"], ["J2", "M2"], ["J3", "M2"], ["J4", "M1"]]
```

**Case 2**

```
Input:    jobs = [["J1", "0000", "30"], ["J2", "0030", "15"], ["J3", "0045", "20"]]
Expected: [["J1", "M1"], ["J2", "M1"], ["J3", "M1"]]
```

**Case 3**

```
Input:    jobs = [["J1", "0100", "50"], ["J2", "0105", "30"], ["J3", "0110", "20"], ["J4", "0120", "30"]]
Expected: [["J1", "M1"], ["J2", "M2"], ["J3", "M3"], ["J4", "M4"]]
```

**Case 4**

```
Input:    jobs = [["J1", "0000", "60"], ["J2", "0030", "20"], ["J3", "0050", "10"], ["J5", "0055", "30"], ["J4", "0060", "20"]]
Expected: [["J1", "M1"], ["J2", "M2"], ["J3", "M2"], ["J5", "M3"], ["J4", "M1"]]
```

**Case 5**

```
Input:    jobs = [["J1", "0100", "30"], ["J2", "0100", "20"], ["J3", "0100", "10"]]
Expected: [["J1", "M1"], ["J2", "M2"], ["J3", "M3"]]
```
