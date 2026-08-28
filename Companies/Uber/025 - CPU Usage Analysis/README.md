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
