# CPU Usage Analysis

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | STACK |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/67870efee20f8f324213c294/practice?questionId=6787150fe20f8f324213c295 |

## Problem

Given a list of log events represented as a 2D string array `logs`, where each log entry contains three elements: `task_name`, an action (`"enter"` or `"exit"`), and a `timestamp`:

- `"enter"` indicates the start of a task.
- `"exit"` indicates the completion of a task.

Calculate the total time the CPU spends executing each task. Return the results as a list of strings in the format `"task_name: total_time"`, sorted alphabetically by task names.

Note that the CPU is single-threaded, meaning it can only process one task at a time. Tasks may overlap, and when the CPU completes a task, if multiple tasks are waiting, it always resumes the **most recently** added task.

**Constraints:**
- Every `"enter"` action has a corresponding `"exit"` action.
- The log records are unordered; a task cannot exit before it has entered.
- 1  <= `logs.length` <= `$$10^4$$`
- 1 <= `task_name.length` <= 20
- 0 <= `timestamp` <= `$$10^9$$`

**Example 1:**
> **Input:** logs = [["print", "enter", "10"], ["malloc", "enter", "12"], ["malloc", "exit", "14"], ["write", "enter", "16"], ["write", "exit", "18"], ["write", "enter", "20"], ["write", "exit", "22"], ["print", "exit", "24"]]
> **Output:** ["malloc: 2", "print: 8", "write: 4"]
> **Explanation:**
![](https://res.cloudinary.com/algro/image/upload/v1736907470/preprod/post/67870efee20f8f324213c294/xmg0xn7lb8xtx6ceowzr.jpg)
> - "malloc" runs on [12, 14], totaling 2 units of CPU time.
> - "print" runs on [10, 12], [14, 16], [18, 20], and [22, 24], totaling 8 units of CPU time.
> - "write" runs on [16, 18] and [20, 22], totaling 4 units of CPU time.

**Example 2:**
> **Input:** logs = [["task1", "enter", "0"], ["task3", "exit", "6"], ["task2", "exit", "8"], ["task2", "enter", "2"], ["task3", "enter", "4"], ["task1", "exit", "10"]]
**Output:** ["task1: 4", "task2: 4", "task3: 2"]

**Example 3:**
> **Input:** [["taskA", "enter", "0"], ["taskA", "exit", "5"], ["taskA", "enter", "6"], ["taskA", "exit", "10"], ["taskB", "enter", "10"], ["taskB", "exit", "15"]]
**Output:** ["taskA: 9", "taskB: 5"]

## 推荐算法

**按时间排序事件，用调用栈累计任务独占时长**

相邻事件之间只有当前栈顶占用 CPU。新任务进入时原任务暂停，退出时恢复最近暂停的任务，故每段时间只算给一项任务。按样例假设事件正确嵌套，时间相同的记录沿用输入顺序。

事件数 n，不同任务数 u，名称长度有界。时间 O(n log n + u log u)，排序、栈和计时表的空间 O(n + u)。

## 伪代码

```text
把日志按整数时间戳稳定升序排列，准备空任务栈和累计时长表
依次处理时刻 t 的事件
    若栈非空，把从上一事件到 t 的时长加给当前栈顶任务
    若是 enter，将新任务压栈；若是 exit，弹出刚完成的栈顶
    将上一事件时刻更新为 t，不对空闲间隔计费
将累计表中的任务名按字典序排列
按「任务名: 总时长」逐项生成字符串并返回列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> calculateTaskTimes(String[][] logs) {
        Map<String, Integer> totalTimePerTask = new HashMap<>();
        Stack<String> stack = new Stack<>();
        int lastTimestamp = 0;

        // Sort logs by timestamp
        Arrays.sort(logs, (a, b) -> {
            int t1 = Integer.parseInt(a[2]);
            int t2 = Integer.parseInt(b[2]);
            return Integer.compare(t1, t2);
        });

        for (String[] log : logs) {
            String taskName = log[0];
            String action = log[1];
            int timestamp = Integer.parseInt(log[2]);

            if (action.equals("enter")) {
                if (!stack.isEmpty()) {
                    String task = stack.peek();
                    int duration = timestamp - lastTimestamp;
                    totalTimePerTask.put(task, totalTimePerTask.getOrDefault(task, 0) + duration);
                }
                stack.push(taskName);
                lastTimestamp = timestamp;
            } else if (action.equals("exit")) {
                if (!stack.isEmpty()) {
                    String task = stack.pop();
                    int duration = timestamp - lastTimestamp;
                    totalTimePerTask.put(task, totalTimePerTask.getOrDefault(task, 0) + duration);
                    lastTimestamp = timestamp;
                }
            }
        }

        // Prepare the result
        List<String> result = new ArrayList<>();
        List<String> taskNames = new ArrayList<>(totalTimePerTask.keySet());
        Collections.sort(taskNames);

        for (String task : taskNames) {
            int time = totalTimePerTask.get(task);
            result.add(task + ": " + time);
        }

        return result;
    }
}
```

## Signature

```java
public List<String> calculateTaskTimes(String[][] logs)
```

## Test cases

**Case 1**

```
Input:    logs = [["print", "enter", "10"], ["malloc", "enter", "12"], ["malloc", "exit", "14"], ["write", "enter", "16"], ["write", "exit", "18"], ["write", "enter", "20"], ["write", "exit", "22"], ["print", "exit", "24"]]
Expected: ["malloc: 2", "print: 8", "write: 4"]
```

**Case 2**

```
Input:    logs = [["task1", "enter", "0"], ["task3", "exit", "6"], ["task2", "exit", "8"], ["task2", "enter", "2"], ["task3", "enter", "4"], ["task1", "exit", "10"]]
Expected: ["task1: 4", "task2: 4", "task3: 2"]
```

**Case 3**

```
Input:    logs = [["taskA", "enter", "0"], ["taskA", "exit", "5"], ["taskA", "enter", "6"], ["taskA", "exit", "10"], ["taskB", "enter", "10"], ["taskB", "exit", "15"]]
Expected: ["taskA: 9", "taskB: 5"]
```

**Case 4**

```
Input:    logs = [["quickTask", "enter", "0"], ["quickTask", "exit", "1"], ["quickTask", "enter", "2"], ["quickTask", "exit", "3"]]
Expected: ["quickTask: 2"]
```

**Case 5**

```
Input:    logs = [["task1", "enter", "0"], ["task2", "enter", "5"], ["task3", "enter", "10"], ["task3", "exit", "12"], ["task2", "exit", "15"], ["task1", "exit", "16"], ["task2", "enter", "18"], ["task2", "exit", "25"]]
Expected: ["task1: 6", "task2: 15", "task3: 2"]
```
