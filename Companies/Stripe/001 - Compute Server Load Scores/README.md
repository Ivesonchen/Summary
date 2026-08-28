# Compute Server Load Scores

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/69753e1a17272b5c868d5eb2/practice?questionId=69753e2817272b5c868d5eb3 |

## Problem

A cloud infrastructure provider is developing a load-balancing system to monitor server stress levels and optimize resource allocation. To support this goal, you are given a dataset representing all incoming requests for a single day, along with a load rule for each request and a list of servers with their base load scores. Your task is to compute the **load score** for every server after processing all requests according to specific rules.

Each server's load score is calculated by applying three independent categories of stress evaluation to every request:

1.  **Heavy Payload Multiplication:**  
   For a given request, if the `payloadSize` is **greater** than the corresponding rule's **minimum payload size** (`minPayloadSize`), multiply the server's current score by the rule's **CPU multiplier** (`cpuMultiplier`).

2.  **Sticky Session Overhead:**  
  For every server-client pair, once the **third** or subsequent request occurs (counting all such requests made by the same client to the same server on that day), add the corresponding rule's **memory overhead** (`memoryOverhead`) to the server's score for **each** request made so far for that pair, including the current request. When the third request occurs, the memory overheads from the first, second, and third requests are applied together. After that, each additional request increases the score by **only** its own memory overhead.

3.  **Traffic Burst Adjustment:**  
   For every server-client-hour group, when the **third** or subsequent request occurs within the same hour, apply the rule's `bandwidthPenalty` as follows:

    * If the hour is between `12` and `17` (inclusive), **add** the penalty for each request in this group so far (representing peak traffic surge).
    * If the hour is between `9` and `11` (inclusive) or `18` and `21` (inclusive), **subtract** the penalty for each request in this group so far (representing optimization during maintenance windows).
    * If the hour is outside these ranges, **no penalty** is applied.

All categories are applied to every request, and each server's score is updated in the order described above.

The input data contains:

* `requestsList`: Each element is a comma-separated string `"<serverId>,<payloadSize>,<clientId>,<hour>"` with the following fields:

  * `serverId`: ID of the server receiving the request
  * `payloadSize`: Size of the request payload (integer).
  * `clientId`: ID of the client making the request.
  * `hour`: Hour of the request (integer).

* `rulesList`: Each element corresponds to a request in `requestsList` and is a comma-separated string formatted as: `"<minPayloadSize>,<cpuMultiplier>,<memoryOverhead>,<bandwidthPenalty>"`.

  * `minPayloadSize`: Minimum payload size to trigger the multiplier rule (integer).
  * `cpuMultiplier`: Multiplicative factor used in the rule (integer).
  * `memoryOverhead`: Additive factor used in the rule (integer).
  * `bandwidthPenalty`: Penalty/adjustment applied if the rule conditions are met (integer).

* `serversList`: Each element is a string formatted as: `"<serverId>,<baseScore>"`.

  * `serverId`: ID of the server as mentioned above.
  * `baseScore`: Base load score of the server (integer).

Return a list of comma-separated strings, where each string is in the format `"<serverId>,<loadScore>"`. The result must be ordered by `serverId` in **lexicographical** order.

**Constraints:**

* 1 ≤ `requestsList.length`, `rulesList.length`, `serversList.length` ≤ 1000
* 1 ≤ `baseScore` ≤ 50
* 0 ≤ `hour` ≤ 23
* No integer overflow will occur.
* All server and client IDs are non-empty strings. All sizes, factors, and penalties are integers.

**Example 1:**

> **Input:** requestsList = ["server1,1200,client1,10", 
&nbsp;                      "server1,500,client1,10", 
&nbsp;                      "server2,2400,client1,15", 
&nbsp;                      "server1,800,client1,16", 
&nbsp;                      "server1,1000,client2,17", 
&nbsp;                      "server1,1400,client1,10"], 
rulesList = ["1000,2,8,15", "1400,5,3,19", "2300,3,17,3", "1800,2,9,6", "1000,4,8,2", "1200,3,11,7"], 
serversList = ["server1,10", "server2,20"]
> **Output:** ["server1,50", "server2,60"]
> **Explanation:** "server1" starts with a base score of 10 and "server2" with 20. As each request is processed, the rules are applied to update their scores according to the three stress categories described above. 

**Example 2:**
> **Input:** requestsList = ["server1,1200,client1,10"], rulesList = ["1000,2,8,15"], serversList = ["server1,10"]
> **Output:** ["server1,20"]

**Example 3:**

> **Input:** requestsList = ["server1,500,client1,10", "server1,500,client1,10", "server1,500,client1,10"], rulesList = ["1000,2,5,10", "1000,2,5,10", "1000,2,5,10"], serversList = ["server1,10"]
> **Output:** ["server1,-5"]

## Signature

```java
public List<String> serverLoadScoreCheck(List<String> requestsList, List<String> rulesList, List<String> serversList)
```

## Test cases

**Case 1**

```
Input:    requestsList = ["server1,1200,client1,10", "server1,500,client1,10", "server2,2400,client1,15", "server1,800,client1,16", "server1,1000,client2,17", "server1,1400,client1,10"]
Input:    rulesList = ["1000,2,8,15", "1400,5,3,19", "2300,3,17,3", "1800,2,9,6", "1000,4,8,2", "1200,3,11,7"]
Input:    serversList = ["server1,10", "server2,20"]
Expected: ["server1,50", "server2,60"]
```

**Case 2**

```
Input:    requestsList = ["server1,1200,client1,10"]
Input:    rulesList = ["1000,2,8,15"]
Input:    serversList = ["server1,10"]
Expected: ["server1,20"]
```

**Case 3**

```
Input:    requestsList = ["server1,500,client1,10", "server1,500,client1,10", "server1,500,client1,10"]
Input:    rulesList = ["1000,2,5,10", "1000,2,5,10", "1000,2,5,10"]
Input:    serversList = ["server1,10"]
Expected: ["server1,-5"]
```

**Case 4**

```
Input:    requestsList = ["server1,500,client1,15", "server1,500,client1,15", "server1,500,client1,15"]
Input:    rulesList = ["1000,2,5,10", "1000,2,5,10", "1000,2,5,10"]
Input:    serversList = ["server1,100"]
Expected: ["server1,145"]
```

**Case 5**

```
Input:    requestsList = ["server1,500,client1,10", "server1,500,client1,10", "server1,500,client1,10"]
Input:    rulesList = ["1000,2,5,10", "1000,2,5,10", "1000,2,5,10"]
Input:    serversList = ["server1,100"]
Expected: ["server1,85"]
```

**Case 6**

```
Input:    requestsList = ["serverB,2000,client1,14", "serverA,500,client1,10", "serverB,1500,client1,14", "serverA,1500,client1,10", "serverB,1800,client1,14", "serverA,800,client1,10"]
Input:    rulesList = ["1500,3,10,5", "1000,2,3,8", "1000,2,7,5", "1000,2,3,8", "1000,2,7,5", "1000,2,3,8"]
Input:    serversList = ["serverA,20", "serverB,30"]
Expected: ["serverA,25", "serverB,399"]
```

**Case 7**

```
Input:    requestsList = ["server1,1000,client1,10"]
Input:    rulesList = ["500,2,5,10"]
Input:    serversList = ["server1,10", "server2,50", "server3,100"]
Expected: ["server1,20", "server2,50", "server3,100"]
```

**Case 8**

```
Input:    requestsList = ["s1,500,c1,10", "s1,500,c1,10", "s1,500,c1,10", "s1,500,c1,10", "s1,500,c1,10"]
Input:    rulesList = ["1000,2,10,5", "1000,2,10,5", "1000,2,10,5", "1000,2,10,5", "1000,2,10,5"]
Input:    serversList = ["s1,100"]
Expected: ["s1,125"]
```
