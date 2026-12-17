# Merge JSON Event Logs

| Field | Value |
| --- | --- |
| Company | Reddit |
| Difficulty | EASY |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/reddit/coding-questions/695572024a0202df9569e95f/practice?questionId=695572104a0202df9569e960 |

## Problem

You are monitoring a distributed system consisting of multiple servers, where each server generates event logs recording actions performed at specific timestamps.

A JSON data `logs` is provided, in which each key is a `serverId` representing a unique server, and the corresponding value is a list of events describing that server's event history. Each event includes a `"time"` field indicating when the event occurred, a `"type"` field describing the action performed (e.g., `"send"`, `"receive"`, `"idle"`), and an optional `"target"` field specifying the target server when the event involves inter-server communication.


For each server, its event list is guaranteed to be sorted by `"time"` in ascending order.

Your task is to merge all events from all servers into a single global timeline sorted by timestamp in **ascending** order, where each event in the output should be formatted as a string:
- `"{time}: {serverId} {type} {target}"` if `target` exists.
- `"{time}: {serverId} {type}"` if `target` does not exist.

If multiple events occur at the same timestamp, their relative order doesn't matter.

**Constraints:**

* 1 ≤ number of servers ≤ 100
* Each server's event list contains at most 1000 events
* Each timestamp is an integer in the range [1, 2³¹ − 1]
* Each server's event list is already sorted by time in ascending order

**Example:**
> **Input:** logs =
> {
>   &nbsp;"server0": [
>&nbsp;&nbsp;&nbsp;&nbsp;{
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "time": 100,
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "type": "send",
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "target": "server1"
>&nbsp;&nbsp;&nbsp;&nbsp;},
>&nbsp;&nbsp;&nbsp;&nbsp;{
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  "time": 400,
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  "type": "receive",
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  "target": "server1"
>&nbsp;&nbsp;&nbsp;&nbsp;}
>&nbsp;&nbsp;],
>  &nbsp; "server1": [
>&nbsp;&nbsp;&nbsp;&nbsp;{
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  "time": 200,
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  "type": "receive",
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  "target": "server0"
>&nbsp;&nbsp;&nbsp;&nbsp;},
>&nbsp;&nbsp;&nbsp;&nbsp;{
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "time": 300,
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  "type": "send",
>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  "target": "server0"
>&nbsp;&nbsp;&nbsp;&nbsp;}
>&nbsp;&nbsp;]
> }
>
> **Output:**
> [
>&nbsp;&nbsp;"100: server0 send server1",
>&nbsp;&nbsp;"200: server1 receive server0",
>&nbsp;&nbsp;"300: server1 send server0",
>&nbsp;&nbsp;"400: server0 receive server1"
> ]
>
> **Explanation:**
After sorting by time, the events appear in this order:
>  - At time 100: `"server0"` sends to `"server1"` → `"100: server0 send server1"`
>  -  At time 200: `"server1"` receives from `"server0"` → `"200: server1 receive server0"`
>  - At time 300: `"server1"` sends to `"server0"` → `"300: server1 send server0"`
> - At time 400: `"server0"` receives from `"server1"` → `"400: server0 receive server1"`

## 推荐算法

**最小堆维护各服务器尚未输出的第一条事件**

每台服务器的事件已经按时间排好，未输出事件中最早的一条必然是某台服务器当前的第一条。取走它后，只需补进同一台服务器的下一条。这里按题干和 Java 接口使用已解析的事件表，测试中按时间作键的简写须先还原为事件。

设有 s 台服务器、n 个事件，输出文本长 L。按常数时间索引事件计，平均时间 O(s + n log(s+1) + L)，辅助空间 O(s)，结果空间 O(L)。

## 伪代码

```text
为每台服务器记录读取位置，把每个非空列表的首条事件连同服务器编号放入按时间升序的堆
只要堆中还有候选事件
    取出时间最早的一条，同一时间的先后不限
    写出「时间: 服务器编号 类型」，有目标时再追加一个空格和目标
    将这行文字放入结果，只推进该服务器的读取位置
    若这台服务器还有事件，就把接下来的第一条放进堆
返回按全局时间排列的文本列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class HeapEntry {
    int time;
    String serverId;
    Map<String, Object> event;

    HeapEntry(int time, String serverId, Map<String, Object> event) {
        this.time = time;
        this.serverId = serverId;
        this.event = event;
    }
}

public class Solution {
    public List<String> mergeLogs(Map<String, List<Map<String, Object>>> logs) {
        List<String> result = new ArrayList<>();
        PriorityQueue<HeapEntry> heap = new PriorityQueue<>(new Comparator<HeapEntry>() {
            @Override
            public int compare(HeapEntry a, HeapEntry b) {
                return Integer.compare(a.time, b.time);
            }
        });
        Map<String, Integer> serverIndices = new HashMap<>();

        // Initialize heap with first event from each server
        for (Map.Entry<String, List<Map<String, Object>>> entry : logs.entrySet()) {
            String serverId = entry.getKey();
            List<Map<String, Object>> events = entry.getValue();
            serverIndices.put(serverId, 0);

            if (!events.isEmpty()) {
                Map<String, Object> event = events.get(0);
                int time = (Integer) event.get("time");
                heap.offer(new HeapEntry(time, serverId, event));
            }
        }

        // K-way merge
        while (!heap.isEmpty()) {
            HeapEntry entry = heap.poll();
            result.add(formatEvent(entry.time, entry.serverId, entry.event));

            int currentIdx = serverIndices.get(entry.serverId);
            int nextIdx = currentIdx + 1;
            serverIndices.put(entry.serverId, nextIdx);

            List<Map<String, Object>> serverEvents = logs.get(entry.serverId);
            if (nextIdx < serverEvents.size()) {
                Map<String, Object> nextEvent = serverEvents.get(nextIdx);
                int nextTime = (Integer) nextEvent.get("time");
                heap.offer(new HeapEntry(nextTime, entry.serverId, nextEvent));
            }
        }

        return result;
    }

    private String formatEvent(int time, String serverId, Map<String, Object> event) {
        String type = (String) event.get("type");
        String target = (String) event.get("target");

        if (target != null) {
            return time + ": " + serverId + " " + type + " " + target;
        } else {
            return time + ": " + serverId + " " + type;
        }
    }

    private static Map<String, Object> createEvent(int time, String type, String target) {
        Map<String, Object> event = new HashMap<>();
        event.put("time", time);
        event.put("type", type);
        if (target != null) {
            event.put("target", target);
        }
        return event;
    }

    private static Map<String, Object> createEvent(int time, String type) {
        return createEvent(time, type, null);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        Map<String, List<Map<String, Object>>> logs;
        List<String> res;

        System.out.println("===== Testcase 1 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(100, "send", "server1"), createEvent(400, "receive", "server1")));
        logs.put("server1", Arrays.asList(createEvent(200, "receive", "server0"), createEvent(300, "send", "server0")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["100: server0 send server1", "200: server1 receive server0",
        //            "300: server1 send server0", "400: server0 receive server1"]

        System.out.println("\n===== Testcase 2 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(10, "idle"), createEvent(50, "send", "server1")));
        logs.put("server1", Arrays.asList(createEvent(30, "idle"), createEvent(60, "receive", "server0")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["10: server0 idle", "30: server1 idle",
        //            "50: server0 send server1", "60: server1 receive server0"]

        System.out.println("\n===== Testcase 3 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(100, "send", "server1"), createEvent(400, "send", "server2")));
        logs.put("server1",
                Arrays.asList(createEvent(200, "receive", "server0"), createEvent(300, "forward", "server2")));
        logs.put("server2",
                Arrays.asList(createEvent(350, "receive", "server1"), createEvent(500, "receive", "server0")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["100: server0 send server1", "200: server1 receive server0",
        //            "300: server1 forward server2", "350: server2 receive server1",
        //            "400: server0 send server2", "500: server2 receive server0"]

        System.out.println("\n===== Testcase 4 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(10, "idle"), createEvent(20, "idle"), createEvent(30, "idle")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["10: server0 idle", "20: server0 idle", "30: server0 idle"]

        System.out.println("\n===== Testcase 5 =====");
        logs = new HashMap<>();
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: []

        System.out.println("\n===== Testcase 6 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(100, "send", "server1")));
        logs.put("server1", new ArrayList<>());
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["100: server0 send server1"]

        System.out.println("\n===== Testcase 7 =====");
        logs = new HashMap<>();
        logs.put("server0", Arrays.asList(createEvent(100, "start"), createEvent(500, "end")));
        logs.put("server1", Arrays.asList(createEvent(200, "start"), createEvent(600, "end")));
        logs.put("server2", Arrays.asList(createEvent(300, "start"), createEvent(700, "end")));
        logs.put("server3", Arrays.asList(createEvent(400, "start"), createEvent(800, "end")));
        res = solution.mergeLogs(logs);
        System.out.println(res);
        // Expected: ["100: server0 start", "200: server1 start", "300: server2 start",
        //            "400: server3 start", "500: server0 end", "600: server1 end",
        //            "700: server2 end", "800: server3 end"]
    }
}
```

## Test cases

**Case 1**

```
Input:    arg0 = ["{\"1\": \"start\", \"3\": \"end\"}"]
Expected: ["1: server0 start", "3: server0 end"]
```

**Case 2**

```
Input:    arg0 = ["{\"1\": \"A starts\", \"4\": \"A ends\"}", "{\"2\": \"B starts\", \"3\": \"B ends\"}"]
Expected: ["1: server0 A starts", "2: server1 B starts", "3: server1 B ends", "4: server0 A ends"]
```

**Case 3**

```
Input:    arg0 = ["{\"5\": \"X\"}", "{\"1\": \"Y\"}", "{\"3\": \"Z\"}"]
Expected: ["1: server1 Y", "3: server2 Z", "5: server0 X"]
```

**Case 4**

```
Input:    arg0 = ["{\"10\": \"login\", \"20\": \"query\", \"30\": \"logout\"}", "{\"15\": \"connect\", \"25\": \"transfer\", \"35\": \"disconnect\"}", "{\"5\": \"init\", \"40\": \"shutdown\"}"]
Expected: ["5: server2 init", "10: server0 login", "15: server1 connect", "20: server0 query", "25: server1 transfer", "30: server0 logout", "35: server1 disconnect", "40: server2 shutdown"]
```

**Case 5**

```
Input:    arg0 = ["{\"100\": \"auth\", \"200\": \"process\", \"300\": \"complete\"}", "{\"50\": \"wake\", \"150\": \"sync\", \"250\": \"sleep\"}", "{\"75\": \"check\", \"175\": \"update\"}", "{\"125\": \"ping\"}"]
Expected: ["50: server1 wake", "75: server2 check", "100: server0 auth", "125: server3 ping", "150: server1 sync", "175: server2 update", "200: server0 process", "250: server1 sleep", "300: server0 complete"]
```

**Case 6**

```
Input:    arg0 = ["{}"]
Expected: []
```
