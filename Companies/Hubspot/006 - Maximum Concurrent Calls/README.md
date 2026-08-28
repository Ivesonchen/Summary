# Maximum Concurrent Calls

| Field | Value |
| --- | --- |
| Company | Hubspot |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/hubspot/coding-questions/696336d8f731aa3969ef52a6/practice?questionId=696336dcf731aa3969ef52a7 |

## Problem

A telecom company charges its customers based on usage of its calling system.
To bill customers correctly, the billing team needs to know the **maximum** number of concurrent calls each customer had **on each day**.

You are given a list of phone `Call` records. Each record represents a single phone call and contains:
- `customerId`: an integer identifying the customer.
- `callId`: a unique string identifying the call.
- `startTimestamp`: the moment the call started, as a Unix timestamp in milliseconds **(inclusive)**.
- `endTimestamp`: the moment the call ended, as a Unix timestamp in milliseconds **(exclusive)**.
 

For each customer and each day where the customer had at least one call in progress, return a `Result` object with the following fields:
- `customerId`: an integer identifying the customer.
- `date`: formatted as `"YYYY-MM-DD"` (using UTC).
- `maxConcurrentCalls`: the largest number of calls the customer had active at the same time during that day.
- `timestamp`: the **earliest** Unix millisecond timestamp within that day when the maximum number of concurrent calls occurred.
- `callIds`: a list of all `callId` strings that were active at that timestamp.

Return a list of such result objects, with **at most one result per customer and date pair**, which indicates the peak call concurrency for that customer on that specific day by summarizing their highest simultaneous call usage on each date.

**Constraints:**
- 1 ≤ `calls.length` ≤ 10<sup>5</sup>
- Each customer has at most 10<sup>4</sup> calls.
- `endTimestamp` > `startTimestamp` for every call.
- Each `callId` is distinct and can contribute to multiple days if it spans midnight.
- All timestamps are in milliseconds since the Unix epoch.
- If a call ends at the exact same millisecond another call starts, they do not overlap.

**Example 1:**
> **Input:** calls = [{customerId: 1, callId: "A", startTimestamp: 1707436800000, endTimestamp: 1707440400000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, callId: "B", startTimestamp: 1707437700000, endTimestamp: 1707441300000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, callId: "C", startTimestamp: 1707438600000, endTimestamp: 1707442200000}]
> **Output:** [{customerId: 1, date: "2024-02-09", maxConcurrentCalls: 3, timestamp: 1707438600000, callIds: ["A", "B", "C"]}]
> **Explanation:** All three calls belong to the same customer and occur on the same day (2024-02-09 in UTC).
> - Call "A" is active from 1707436800000 to 1707440400000.
> - Call "B" is active from 1707437700000 to 1707441300000.
> - Call "C" is active from 1707438600000 to 1707442200000.  

> <img src="https://res.cloudinary.com/algro/image/upload/v1768533043/production/post/696336d8f731aa3969ef52a6/ez3ipcunt1wmake9hvbt.png" alt=""/>

**Example 2:**
> **Input:** calls = [{customerId: 2, callId: "X", startTimestamp: 1707523200000, endTimestamp: 1707609600000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 2, callId: "Y", startTimestamp: 1707696000000, endTimestamp: 1707782400000}]
**Output:** [{customerId: 2, date: "2024-02-10", maxConcurrentCalls: 1, timestamp: 1707523200000, callIds: ["X"]},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 2, date: "2024-02-12", maxConcurrentCalls: 1, timestamp: 1707696000000, callIds: ["Y"]}]

**Example 3:**
> **Input:** calls = [{customerId: 1, callId: "A", startTimestamp: 1707436800000, endTimestamp: 1707609600000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, callId: "B", startTimestamp: 1707523200000, endTimestamp: 1707609600000},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, callId: "C", startTimestamp: 1707480000000, endTimestamp: 1707566400000}]
**Output:** [{customerId: 1, date: "2024-02-09", maxConcurrentCalls: 2, timestamp: 1707480000000, callIds: ["A", "C"]},
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{customerId: 1, date: "2024-02-10", maxConcurrentCalls: 3, timestamp: 1707523200000, callIds: ["A", "B", "C"]}]
