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
