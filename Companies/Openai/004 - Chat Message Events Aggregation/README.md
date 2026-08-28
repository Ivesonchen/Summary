# Chat Message Events Aggregation

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | HASH_TABLE |
| Interview stage | ONSITE, SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/6a579fda665efda9311f9374/practice?questionId=6a579fe2665efda9311f9375 |

## Problem

*(This question is a variation of the LeetCode question [362. Design Hit Counter](https://leetcode.com/problems/design-hit-counter/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Design a message-event aggregator for a long-running system. Each event identifies a user and a chat and has a timestamp measured in whole seconds. For any user and query timestamp, report the number of recorded events in the trailing window of `m` seconds. The window is inclusive and equals `[timestamp - m + 1, timestamp]`.

Events for the same user arrive in **strictly increasing** timestamp order. The system must remain **memory-efficient** over an indefinite runtime by discarding history that can no longer affect future queries.

Implement the `ChatEventAggregator` class:

- `ChatEventAggregator(int m)`
  Initializes the aggregator with the positive window length `m`, measured in seconds.

- `void processEvent(String userId, String chatId, int timestamp)`
  Records one event for `userId` in `chatId` at `timestamp`.

- `int getChatCount(String userId, int timestamp)`
  Returns the number of the user's recorded events with timestamps in `[timestamp - m + 1, timestamp]`. Return `0` when the user has no events in that window.

**Constraints:**

- `userId` and `chatId` are non-empty strings.
- A `getChatCount` query is not earlier than that user's most recently processed event.

**Example:**

> **Input:**
> ["ChatEventAggregator", "processEvent", "processEvent", "processEvent", "getChatCount", "getChatCount", "getChatCount", "processEvent", "getChatCount", "processEvent", "getChatCount"]
>
> [[5], ["u-1", "c-101", 10], ["u-1", "c-102", 11], ["u-1", "c-101", 14], ["u-1", 14], ["u-1", 15], ["u-2", 15], ["u-1", "c-103", 16], ["u-1", 16], ["u-1", "c-104", 19], ["u-1", 19]]
>
> **Output:**
> [null, null, null, null, 3, 2, 0, null, 2, null, 2]
>
> **Explanation:**
> - `aggregator = new ChatEventAggregator(5);` // Initializes a five-second window.
> - `aggregator.processEvent("u-1", "c-101", 10);` 
> - `aggregator.processEvent("u-1", "c-102", 11);` 
> - `aggregator.processEvent("u-1", "c-101", 14);` 
> - `aggregator.getChatCount("u-1", 14);` // Returns 3, because timestamps 10, 11, and 14 are in [10, 14].
> - `aggregator.getChatCount("u-1", 15);` // Returns 2, because timestamps 11 and 14 are in [11, 15].
> - `aggregator.getChatCount("u-2", 15);` // Returns 0, because that user has no recorded events.
> - `aggregator.processEvent("u-1", "c-103", 16);` 
> - `aggregator.getChatCount("u-1", 16);` // Returns 2, because timestamps 14 and 16 are in [12, 16].
> - `aggregator.processEvent("u-1", "c-104", 19);` 
> - `aggregator.getChatCount("u-1", 19);` // Returns 2 because timestamps 16 and 19 are in [15, 19].

## Signature

```java
public void processEvent(String userId, String chatId, int timestamp)
public int getChatCount(String userId, int timestamp)
```

## Test cases

**Case 1**

```
# ChatEventAggregator
Input:    arg0 = 5
Expected: null
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-101"
Input:    timestamp = 10
Expected: null
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-102"
Input:    timestamp = 11
Expected: null
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-101"
Input:    timestamp = 14
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 14
Expected: 3
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 15
Expected: 2
# getChatCount
Input:    userId = "u-2"
Input:    timestamp = 15
Expected: 0
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-103"
Input:    timestamp = 16
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 16
Expected: 2
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-104"
Input:    timestamp = 19
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 19
Expected: 2
```

**Case 2**

```
# ChatEventAggregator
Input:    arg0 = 4
Expected: null
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-101"
Input:    timestamp = 1
Expected: null
# processEvent
Input:    userId = "u-2"
Input:    chatId = "c-201"
Input:    timestamp = 2
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 2
Expected: 1
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-102"
Input:    timestamp = 3
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 3
Expected: 2
# processEvent
Input:    userId = "u-2"
Input:    chatId = "c-201"
Input:    timestamp = 5
Expected: null
# getChatCount
Input:    userId = "u-2"
Input:    timestamp = 5
Expected: 2
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-101"
Input:    timestamp = 6
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 6
Expected: 2
# getChatCount
Input:    userId = "u-2"
Input:    timestamp = 6
Expected: 1
```

**Case 3**

```
# ChatEventAggregator
Input:    arg0 = 3
Expected: null
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-101"
Input:    timestamp = 7
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 7
Expected: 1
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-102"
Input:    timestamp = 8
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 8
Expected: 2
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-103"
Input:    timestamp = 9
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 9
Expected: 3
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-104"
Input:    timestamp = 10
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 10
Expected: 3
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 12
Expected: 1
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 10
Expected: 3
```

**Case 4**

```
# ChatEventAggregator
Input:    arg0 = 1
Expected: null
# getChatCount
Input:    userId = "u-missing"
Input:    timestamp = 4
Expected: 0
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-101"
Input:    timestamp = 5
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 5
Expected: 1
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-102"
Input:    timestamp = 6
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 6
Expected: 1
# processEvent
Input:    userId = "u-2"
Input:    chatId = "c-201"
Input:    timestamp = 6
Expected: null
# getChatCount
Input:    userId = "u-2"
Input:    timestamp = 6
Expected: 1
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 7
Expected: 0
# processEvent
Input:    userId = "u-1"
Input:    chatId = "c-103"
Input:    timestamp = 8
Expected: null
# getChatCount
Input:    userId = "u-1"
Input:    timestamp = 8
Expected: 1
```

**Case 5**

```
# ChatEventAggregator
Input:    arg0 = 4
Expected: null
# processEvent
Input:    userId = "u-3"
Input:    chatId = "c-301"
Input:    timestamp = 100
Expected: null
# getChatCount
Input:    userId = "u-3"
Input:    timestamp = 100
Expected: 1
# processEvent
Input:    userId = "u-3"
Input:    chatId = "c-302"
Input:    timestamp = 102
Expected: null
# getChatCount
Input:    userId = "u-3"
Input:    timestamp = 103
Expected: 2
# processEvent
Input:    userId = "u-3"
Input:    chatId = "c-301"
Input:    timestamp = 104
Expected: null
# getChatCount
Input:    userId = "u-3"
Input:    timestamp = 104
Expected: 2
```
