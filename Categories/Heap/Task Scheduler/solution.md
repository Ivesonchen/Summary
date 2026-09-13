# Task Scheduler

| Field | Value |
| --- | --- |
| Category | Heap |

## Problem

Given a char array tasks representing CPU tasks and a non-negative cooldown n, the same task must be separated by at least n intervals. Each interval either runs one task or is idle. Return the least number of intervals needed.

```text
Example: tasks = ["A","A","A","B","B","B"], n = 2 -> 8
         (A B idle A B idle A B)
```

思路：答案由出现次数最多的任务决定，不需要真的去模拟调度。 设最大频次为 maxFrequency，共有 maxFrequencyCount 个任务达到这个频次。 把最频繁的任务排成 (maxFrequency - 1) 个长度为 (n + 1) 的"格子"， 最后再补上那 maxFrequencyCount 个收尾任务：

```text
    (maxFrequency - 1) * (n + 1) + maxFrequencyCount
```

如果任务种类足够多、格子被填满了没有空闲，答案就退化成 tasks.length， 所以取两者的最大值。

Time  O(n) - one pass to count frequencies. Space O(1) - 26 counters.

## Solution

```java
public class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] taskCounts = new int[26];
        for (char task : tasks) {
            taskCounts[task - 'A']++;
        }

        int maxFrequency = 0;
        for (int count : taskCounts) {
            maxFrequency = Math.max(maxFrequency, count);
        }

        int maxFrequencyCount = 0;
        for (int count : taskCounts) {
            if (count == maxFrequency) {
                maxFrequencyCount++;
            }
        }

        int slotBasedLength = (maxFrequency - 1) * (n + 1) + maxFrequencyCount;
        return Math.max(slotBasedLength, tasks.length);
    }
}
```
