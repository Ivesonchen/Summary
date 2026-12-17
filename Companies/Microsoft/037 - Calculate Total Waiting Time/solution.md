# Calculate Total Waiting Time

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6796f78bb10bc587828f27b1/practice?questionId=6796f907b10bc587828f27b2 |

## Problem

You are given an array of integers `arr`, where each element represents the number of hours needed to complete a task. Tasks are executed in a [round-robin](https://en.wikipedia.org/wiki/Round-robin_scheduling) fashion, with each task receiving **one hour** of processing time per cycle. If a task is not completed within its allocated hour, it is re-added to the queue for the next cycle. Only one task can be processed at a time, and this process continues until all tasks are finished.

Determine the **total waiting time**, which is the sum of the completion times for all tasks. The completion time of a task is the total elapsed time from the start until its completion.

**Constraints:**
- 1 <= `arr.length` <=`$$10^4$$`
- 1 <= `arr[i]` <= `$$10^4$$`

**Example 1:**
> **Input:** arr = [3, 1, 2]
> **Output:** 13
> **Explanation:** The tasks are processed in the following order, with each step taking one hour:
> -   Hour 1: Task-0 (remaining time: 2)
> -   Hour 2: Task-1 (remaining time: 0) → Completed at hour 2
> -   Hour 3: Task-2 (remaining time: 1)
> -   Hour 4: Task-0 (remaining time: 1)
> -   Hour 5: Task-2 (remaining time: 0) → Completed at hour 5
> -   Hour 6: Task-0 (remaining time: 0) → Completed at hour 6
>
> Total waiting time = 6 (Task-0) + 2 (Task-1) + 5 (Task-2) = 13
>

**Example 2:**
> **Input:** arr = [2, 2, 2]
**Output:** 15

**Example 3:**
> **Input:** arr = [1, 3, 2]
**Output:** 12

## 推荐算法

**按固定次序轮转，任务刚完成时累加当前时刻**

每轮按原顺序给未完成任务各一小时，等价于把没做完的任务依次放回队尾。题目要的是完成时刻之和，包含任务自身的执行时间。一万个任务各需一万小时就可能超过 int，因此用 long 计算。

设任务数为 n，最大工时为 H。每轮扫描 n 项，时间 O(nH)，复制剩余工时的空间 O(n)。

## 伪代码

```text
若没有任务，返回 0；否则复制各项工时，记录未完成数
把时钟和总和设为 0
仍有任务时，按原顺序开始一轮
    跳过已完成项，给其余任务各执行一小时，时钟加 1
    某项剩余时间刚变为 0 时，将时钟读数加到总和，未完成数减 1
长整数方法返回总和；原 int 接口在结果越界时抛出算术异常
```

## Solution

```java
class Solution {
    public int calculateTotalWaitingTime(int[] arr) {
        return Math.toIntExact(calculateTotalWaitingTimeLong(arr));
    }

    public long calculateTotalWaitingTimeLong(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int[] remaining = arr.clone();
        int active = remaining.length;
        long now = 0;
        long total = 0;
        while (active > 0) {
            for (int i = 0; i < remaining.length; i++) {
                if (remaining[i] == 0) continue;
                now++;
                if (--remaining[i] == 0) {
                    total += now;
                    active--;
                }
            }
        }
        return total;
    }
}
```

## Signature

```java
public int calculateTotalWaitingTime(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [3, 1, 2]
Expected: 13
```

**Case 2**

```
Input:    arr = [2, 2, 2]
Expected: 15
```

**Case 3**

```
Input:    arr = [1, 3, 2]
Expected: 12
```

**Case 4**

```
Input:    arr = [4, 2, 1, 3]
Expected: 28
```

**Case 5**

```
Input:    arr = [5]
Expected: 5
```
