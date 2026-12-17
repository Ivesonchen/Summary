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

## 推荐算法

**用最高频次和并列任务数计算最短调度长度**

设最高频次为 f，有 t 种任务都出现 f 次。同种任务两次开始至少相隔 n + 1 个时段，前 f − 1 轮各要留出这么长，最后一轮还要排下这 t 种任务。其余任务可以填入间隔，填满后就不必空等。因此取这个下限与任务总数中较大的一个。

共有 m 个任务、u 种类型。时间平均 O(m)，额外空间 O(u)。

## 伪代码

```text
若没有任务，返回 0
统计每种任务的出现次数，令 f 和 t 初始为 0
逐一检查每种任务的出现次数：
	若打破最高频次，更新 f，并把 t 重新设为 1
	否则若与 f 相等，把 t 加一
用长整数计算冷却约束所需长度 (f − 1) × (n + 1) + t
返回该长度与任务总数的较大值，若超出 int 则报告溢出
```

## Solution

```java
import java.util.*;

class Solution {
	public int leastInterval(char[] tasks, int n) {
		if (tasks.length == 0) return 0;
		Map<Character, Integer> count = new HashMap<>();
		for (char task : tasks) count.merge(task, 1, Integer::sum);
		int maxFrequency = 0, tied = 0;
		for (int frequency : count.values()) {
			if (frequency > maxFrequency) {
				maxFrequency = frequency;
				tied = 1;
			} else if (frequency == maxFrequency) {
				tied++;
			}
		}
		long required = (maxFrequency - 1L) * (n + 1L) + tied;
		return Math.toIntExact(Math.max(required, tasks.length));
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：答案由出现次数最多的任务决定，不需要真的去模拟调度。 设最大频次为 maxFrequency，共有 maxFrequencyCount 个任务达到这个频次。 把最频繁的任务排成 (maxFrequency - 1) 个长度为 (n + 1) 的"格子"， 最后再补上那 maxFrequencyCount 个收尾任务：

```text
    (maxFrequency - 1) * (n + 1) + maxFrequencyCount
```

如果任务种类足够多、格子被填满了没有空闲，答案就退化成 tasks.length， 所以取两者的最大值。

Time  O(n) - one pass to count frequencies. Space O(1) - 26 counters.

### 原始代码（仅供对照）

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
