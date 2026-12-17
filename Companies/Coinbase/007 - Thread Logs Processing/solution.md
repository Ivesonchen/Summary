# Thread Logs Processing

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/69ab8d964b133b6a8f3a699e/practice?questionId=69ab8d9d4b133b6a8f3a699f |

## Problem

A distributed system generates log entries from multiple processes and threads. Each log entry is provided as a colon-separated string in the format `"<processId>:<threadId>:<timestamp>:<content>"`, where:

- `processId` and `threadId` are alphanumeric strings.
- `timestamp` is an integer representing the time in seconds.
- `content` is a string representing the log message.

Your task is to process an array of these log entries `logs` and group them by their `threadId`. The result should be a JSON-like map where each key is a distinct `threadId` and the value is an array of its associated log entries, sorted in **ascending** order based on their `timestamp`.

**Constraints:**
- 1 ≤ `logs.length` ≤ 10<sup>5</sup>
- 1 ≤ `logs[i].length` ≤ 10<sup>3</sup>
- 0 ≤ `timestamp` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** logs = ["p1:t1:10:Task started", "p1:t2:5:Query DB", "p2:t1:2:Initialization", "p1:t1:15:Task finished"]
> **Output:**
>{
&nbsp;&nbsp;"t1": ["p2:t1:2:Initialization", "p1:t1:10:Task started", "p1:t1:15:Task finished"],
&nbsp;&nbsp;"t2": ["p1:t2:5:Query DB"]
}
> **Explanation:** The logs are parsed and grouped by their thread IDs, "t1" and "t2".

**Example 2:**
> **Input:** logs = ["p1:t1:3:Connect", "p1:t1:1:Boot"]
> **Output:** { "t1": ["p1:t1:1:Boot", "p1:t1:3:Connect"] }

**Example 3:**
> **Input:** logs = ["p3:t3:100:Cleanup done", "p1:t1:20:Auth check", "p2:t2:45:Cache miss", "p3:t1:5:Session start", "p2:t3:70:Retry attempt", "p1:t2:30:DB write", "p1:t1:10:Request received", "p2:t2:60:Cache hit", "p3:t3:80:Shutdown initiated"]
> **Output:**
{
&nbsp;&nbsp;"t1": ["p3:t1:5:Session start", "p1:t1:10:Request received", "p1:t1:20:Auth check"],
&nbsp;&nbsp;"t2": ["p1:t2:30:DB write", "p2:t2:45:Cache miss", "p2:t2:60:Cache hit"],
&nbsp;&nbsp;"t3": ["p2:t3:70:Retry attempt", "p3:t3:80:Shutdown initiated", "p3:t3:100:Cleanup done"]
}

## 推荐算法

**按线程分组，再按数值时间戳稳定排序**

不同进程里的同名线程也要合并，所以分组键只取第二段。每行最多拆成四段，正文里的冒号不会干扰解析。排序时把第三段转成整数，时间 2 就排在 10 前面，时间相同则保留输入顺序。

设有 n 条日志，最长 L 个字符。比较时会重新拆分日志，平均哈希开销下总时间上界 O(nL log(n + 1))。若不同线程名共占 S 个字符，保留原文引用和排序所需的峰值额外空间为 O(n + S + L)。

## 伪代码

```text
建立「线程编号 → 原始日志列表」的空表
按输入顺序读每一条日志
    只在前三个冒号处分割，取第二段作为线程编号
    把未改写的整行追加到该线程的列表
逐个列表按第三段的整数值升序稳定排序
返回分组表，不要求线程之间有序
```

## Solution

```java
import java.util.*;

public class Solution {
    public Map<String, List<String>> groupByThread(List<String> logs) {
        Map<String, List<String>> result = new HashMap<>();

        for (String log : logs) {
            String[] parts = log.split(":", 4);
            String threadId = parts[1];

            if (!result.containsKey(threadId)) {
                result.put(threadId, new ArrayList<>());
            }
            result.get(threadId).add(log);
        }

        // Sort each thread's logs by timestamp
        for (String threadId : result.keySet()) {
            List<String> entries = result.get(threadId);
            entries.sort((a, b) -> {
                int timestampA = Integer.parseInt(a.split(":", 4)[2]);
                int timestampB = Integer.parseInt(b.split(":", 4)[2]);
                return timestampA - timestampB;
            });
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        Solution solution = new Solution();
        List<String> logs = List.of("p1:t1:10:Task started", "p1:t2:5:Query DB", "p2:t1:2:Initialization",
                "p1:t1:15:Task finished");
        Map<String, List<String>> result = solution.groupByThread(logs);
        printResult(result);
        // Expected:
        // {
        //   "t1": [
        //     "p2:t1:2:Initialization",
        //     "p1:t1:10:Task started",
        //     "p1:t1:15:Task finished"
        //   ],
        //   "t2": [
        //     "p1:t2:5:Query DB"
        //   ]
        // }
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        Solution solution = new Solution();
        List<String> logs = List.of("p1:t1:3:Connect", "p1:t1:1:Boot");
        Map<String, List<String>> result = solution.groupByThread(logs);
        printResult(result);
        // Expected:
        // {
        //   "t1": [
        //     "p1:t1:1:Boot",
        //     "p1:t1:3:Connect"
        //   ]
        // }
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        Solution solution = new Solution();
        List<String> logs = List.of("p3:t3:100:Cleanup done", "p1:t1:20:Auth check", "p2:t2:45:Cache miss",
                "p3:t1:5:Session start", "p2:t3:70:Retry attempt", "p1:t2:30:DB write", "p1:t1:10:Request received",
                "p2:t2:60:Cache hit", "p3:t3:80:Shutdown initiated");
        Map<String, List<String>> result = solution.groupByThread(logs);
        printResult(result);
        // Expected:
        // {
        //   "t1": [
        //     "p3:t1:5:Session start",
        //     "p1:t1:10:Request received",
        //     "p1:t1:20:Auth check"
        //   ],
        //   "t2": [
        //     "p1:t2:30:DB write",
        //     "p2:t2:45:Cache miss",
        //     "p2:t2:60:Cache hit"
        //   ],
        //   "t3": [
        //     "p2:t3:70:Retry attempt",
        //     "p3:t3:80:Shutdown initiated",
        //     "p3:t3:100:Cleanup done"
        //   ]
        // }
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        Solution solution = new Solution();
        List<String> logs = List.of("p1:t1:10:ERROR: null pointer", "p1:t1:5:INFO: started: ok",
                "p2:t2:8:WARN: timeout: retry:3");
        Map<String, List<String>> result = solution.groupByThread(logs);
        printResult(result);
        // Expected:
        // {
        //   "t1": [
        //     "p1:t1:5:INFO: started: ok",
        //     "p1:t1:10:ERROR: null pointer"
        //   ],
        //   "t2": [
        //     "p2:t2:8:WARN: timeout: retry:3"
        //   ]
        // }
    }

    private static void printResult(Map<String, List<String>> result) {
        List<String> threadIds = new ArrayList<>(result.keySet());
        Collections.sort(threadIds);
        for (String threadId : threadIds) {
            System.out.println(threadId + ": " + result.get(threadId));
        }
    }
}
```
