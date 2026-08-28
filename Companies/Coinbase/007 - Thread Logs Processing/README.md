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
