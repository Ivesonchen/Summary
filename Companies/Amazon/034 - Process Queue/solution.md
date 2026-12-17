# Process Queue

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | QUEUE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a2d49816a8465483dca726/practice?questionId=67a2d68216a8465483dca727 |

## Problem

Implement a function that simulates a process queue system. You are given an array `wait` where each element indicates the maximum time (in seconds) that a process can wait before it must be removed.  At each second, the process at the front of the queue is processed and removed. Simultaneously, any process with a wait time **less than or equal to** the elapsed time is removed from the queue.

Simulate this process and return an array where each element represents the number of processes remaining in the queue after each second until the queue is empty.

**Constraints:**
- The array `wait` contains non-negative integers.
- The simulation continues until the queue is empty.
- The time always starts from 0.

**Example 1:**

> **Input:** wait = [2,2,3,1]
> **Output:** [3,1,0]
> **Explanation:**
>1. **Time = 0:**
>- The process at the front (with wait time 2) is processed and removed.
> - No other processes have a wait time of 0, so no additional removals occur.
> - Remaining Queue: [2,3,1] (3 processes remain)
>2.  **Time = 1:**
> - The new front process (with wait time 2) is processed and removed.
> - At the same time, any process whose wait time is 1 or less is also removed. Here, the process with wait time 1 meets this condition and is removed.
> - Remaining Queue: [3] (1 process remains)
>3. **Time = 2:**
> - The remaining process (with wait time 3) is processed and removed.
> - No processes are left in the queue.
> - Remaining Queue: [] (0 processes remain)

**Example 2:**
> **Input:** wait = [4,3,1,2,1]
> **Output:** [4,1,0]
>1. **Time = 0:**
>- The process at the front (with wait time 4) is processed and removed.
> - No other process has a wait time of 0, so no additional removals occur.
> - Remaining Queue: [3,1,2,1] (4 processes remain)
>2.  **Time = 1:**
> - The new front process (with wait time 3) is processed and removed.
> - Simultaneously, any process with a wait time of 1 or less is removed.
> - Remaining Queue: [2] (1 process remains)
>3. **Time = 2:**
> - The remaining process (with wait time 2) is processed and removed.
> - Remaining Queue: [] (0 processes remain)

**Example 3:**
> **Input:** wait = [3,4,4,4]
> **Output:** [3,2,1,0]

## 推荐算法

**先算每个进程离队的时刻，再按秒累计剩余数量**

按队列顺序看，前面真正占用处理机会的进程数就是下一个可用时刻。若某进程在这之前已经过期，就在自己的截止秒离队，不占用处理机会。若恰好轮到时才到期，仍按题意在该秒先处理队首。

每个进程只登记一次离队时间，最多输出 n 个时刻。时间 O(n)，空间 O(n)。

## 伪代码

```text
下一次可处理的时刻从 0 开始，按秒准备离队人数表
依次读入各进程的等待上限：
    若上限早于下一空闲时刻，在上限那一秒登记离队，不推进处理时刻
    否则在下一空闲时刻登记离队，并把空闲时刻推迟一秒
从总人数开始，逐秒减去当秒离队人数，记录减完后的数量
返回这串数量，最后一个非空队列处理完后会记录 0
```

## Solution

```java
class Solution {
    public int[] processQueue(int[] wait) {
        int[] leaving = new int[wait.length];
        int time = 0;
        for (int deadline : wait) {
            if (deadline < time) leaving[deadline]++;
            else leaving[time++]++;
        }
        int[] result = new int[time];
        int remaining = wait.length;
        for (int t = 0; t < time; t++) {
            remaining -= leaving[t];
            result[t] = remaining;
        }
        return result;
    }
}
```

## Signature

```java
public int[] processQueue(int[] wait)
```

## Test cases

**Case 1**

```
Input:    wait = [2, 2, 3, 1]
Expected: [3, 1, 0]
```

**Case 2**

```
Input:    wait = [4, 3, 1, 2, 1]
Expected: [4, 1, 0]
```

**Case 3**

```
Input:    wait = [3, 4, 4, 4]
Expected: [3, 2, 1, 0]
```

**Case 4**

```
Input:    wait = [3, 2, 2, 1, 0]
Expected: [3, 1, 0]
```

**Case 5**

```
Input:    wait = [5, 4, 3, 2, 1, 0]
Expected: [4, 2, 0]
```

**Case 6**

```
Input:    wait = [0, 0, 0, 0]
Expected: [0]
```

**Case 7**

```
Input:    wait = [1]
Expected: [0]
```
