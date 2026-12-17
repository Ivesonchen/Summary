# Camera Log Relay Server

| Field | Value |
| --- | --- |
| Company | Verkada |
| Difficulty | EASY |
| Topics | QUEUE, DESIGN |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/verkada/coding-questions/6a121524653f4ff494e2c7e9/practice?questionId=6a121534653f4ff494e2c7ea |

## Problem

You are building the middleware layer for a camera monitoring system. The server relays communication between users, who request camera logs for a timestamp, and cameras, which poll the server for pending commands and later send logs back.

Implement the `CameraLogServer` class. All APIs must be **thread-safe and non-blocking**, allowing users and cameras to interact with the server concurrently without waiting on each other:
- `CameraLogServer()`
  Initializes an empty command queue and an empty log queue.

- `String getLogs(int time)` Handles a user request for logs at timestamp `time`. Each call creates one pending command in the format `"GET_LOGS <time>"` for cameras to poll, and returns the next available log from the log queue. Return `""` if no log is available.

- `void sendLog(String log)`
  Pushes the non-empty log content `log` into the log queue.

- `String pollForCommand()`
  Called by a camera to retrieve the next pending user request. It returns the next command from the command queue in FIFO order, or `""` if no command is pending.

The command queue is *FIFO (First-In-First-Out)*, so cameras observe commands in the order they were created by `getLogs` calls. The log queue is also FIFO, so `getLogs` calls consume logs in the order they were pushed by `sendLog`.

**Constraints:**
- 0 ≤ `time` ≤ 2 × 10<sup>9</sup>
- 1 ≤ `log.length` ≤ 1000

**Example:**
> **Input:**
> ["CameraLogServer", "sendLog", "getLogs", "pollForCommand", "pollForCommand"]
> [[], ["motion detected"], [100], [], []]
>
> **Output:**
> [null, null, "motion detected", "GET_LOGS 100", ""]
>
> **Explanation:**
> - `CameraLogServer server = new CameraLogServer();` // Initializes an empty command queue and an empty log queue.
> - `server.sendLog("motion detected");` // Adds "motion detected" to the log queue.
> - `server.getLogs(100);` // Returns "motion detected" after enqueuing "GET_LOGS 100".
> - `server.pollForCommand();` // Returns "GET_LOGS 100", the pending command created by the user request.
> - `server.pollForCommand();` // Returns "" because no command is pending.

## 推荐算法

**用两条独立的并发先进先出队列中转命令和日志**

一次请求包含两个动作：提交新命令和领取已有日志。取到的日志不一定对应刚发出的命令，不能按请求时间配对。两条队列分别维护顺序，空队列立即返回，不让读写双方等待对方提供数据。

待取命令数 c、日志数 l，时间戳位数固定。无竞争时三个操作的均摊时间均为 O(1)，并发竞争时可能重试，队列节点和引用空间 O(c + l)。

## 伪代码

```text
初始化两条空的非阻塞队列，分别保存命令和日志
收到 getLogs(t) 时
    先将 GET_LOGS、一个空格和时间 t 拼成一条命令，放入命令队尾
    再从日志队首取一条并返回，若队列为空则返回空串
收到 sendLog 时，将整条日志追加到日志队尾
收到 pollForCommand 时，取出并返回最早的待取命令
    若没有待取命令，立即返回空串
```

## Solution

```java
import java.util.concurrent.ConcurrentLinkedQueue;

class CameraLogServer {
    private final ConcurrentLinkedQueue<String> commands = new ConcurrentLinkedQueue<>();
    private final ConcurrentLinkedQueue<String> logs = new ConcurrentLinkedQueue<>();

    public CameraLogServer() {}

    public String getLogs(int time) {
        commands.offer("GET_LOGS " + time);
        String log = logs.poll();
        return log == null ? "" : log;
    }

    public void sendLog(String log) {
        logs.offer(log);
    }

    public String pollForCommand() {
        String command = commands.poll();
        return command == null ? "" : command;
    }
}
```

## Signature

```java
public String getLogs(int time)
public void sendLog(String log)
public String pollForCommand()
```

## Test cases

**Case 1**

```
# CameraLogServer
Expected: null
# sendLog
Input:    log = "motion detected"
Expected: null
# getLogs
Input:    time = 100
Expected: "motion detected"
# pollForCommand
Expected: "GET_LOGS 100"
# pollForCommand
Expected: ""
```

**Case 2**

```
# CameraLogServer
Expected: null
# sendLog
Input:    log = "a"
Expected: null
# sendLog
Input:    log = "b"
Expected: null
# sendLog
Input:    log = "c"
Expected: null
# getLogs
Input:    time = 1
Expected: "a"
# getLogs
Input:    time = 2
Expected: "b"
# getLogs
Input:    time = 3
Expected: "c"
# pollForCommand
Expected: "GET_LOGS 1"
# pollForCommand
Expected: "GET_LOGS 2"
# pollForCommand
Expected: "GET_LOGS 3"
# pollForCommand
Expected: ""
```

**Case 3**

```
# CameraLogServer
Expected: null
# sendLog
Input:    log = "x"
Expected: null
# getLogs
Input:    time = 10
Expected: "x"
# pollForCommand
Expected: "GET_LOGS 10"
# sendLog
Input:    log = "y"
Expected: null
# sendLog
Input:    log = "z"
Expected: null
# getLogs
Input:    time = 20
Expected: "y"
# getLogs
Input:    time = 30
Expected: "z"
# pollForCommand
Expected: "GET_LOGS 20"
# pollForCommand
Expected: "GET_LOGS 30"
# pollForCommand
Expected: ""
```

**Case 4**

```
# CameraLogServer
Expected: null
# pollForCommand
Expected: ""
# sendLog
Input:    log = "zero"
Expected: null
# pollForCommand
Expected: ""
# getLogs
Input:    time = 0
Expected: "zero"
# pollForCommand
Expected: "GET_LOGS 0"
# pollForCommand
Expected: ""
```

**Case 5**

```
# CameraLogServer
Expected: null
# sendLog
Input:    log = "first"
Expected: null
# sendLog
Input:    log = "second"
Expected: null
# sendLog
Input:    log = "third"
Expected: null
# getLogs
Input:    time = 300
Expected: "first"
# getLogs
Input:    time = 100
Expected: "second"
# getLogs
Input:    time = 2000000000
Expected: "third"
# pollForCommand
Expected: "GET_LOGS 300"
# pollForCommand
Expected: "GET_LOGS 100"
# pollForCommand
Expected: "GET_LOGS 2000000000"
# pollForCommand
Expected: ""
```
