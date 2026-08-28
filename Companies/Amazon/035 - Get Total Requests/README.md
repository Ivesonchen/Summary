# Get Total Requests

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a25be7c5f86173882e3d90/practice?questionId=67a26ae89056d103b4aafc72 |

## Problem

Developers have their applications deployed on `n` servers. Initially, the`$$i^{\text{th}}$$` server has an id `server[i]` and can handle `server[i]` requests at a time.
    
For maintenance purposes, some servers are replaced periodically. On a`$$j^{\text{th}}$$`day, all the servers with id equal to `replaced[j]` are replaced with servers with id `newId[j]` that can serve `newId[j]` requests. The total number of requests served on a`$$j^{\text{th}}$$`day is the sum of the IDs of the servers that the application is running on.

Given `server`, `replaced`, and `newId`, find the total number of requests served by the servers each day. 

**Note:** The indices `i` and `j` are assumed to follow 1-based indexing.   

**Constraints**
- `$$1 <= n <= 10^5 $$`
- 1 <= `servers[i]`, `replacedIds[i]`, `newIds[i]` <= `$$10^4 $$`     

**Example 1:**   
> **Input:** servers = [20, 10], replaceds = [10, 20], newIds = [20, 1]
> **Output:** [40, 2]
> **Explanation:**
> | Day | Servers  | Replacement | New Servers | Total Requests |
> |----|----------|------------|-------------|---------------|
> | 1  | [20, 10] | 10 → 20    | [20, 20]    | 20 + 20 = 40  |
> | 2  | [20, 20] | 20 → 1     | [1, 1]      | 1 + 1 = 2     |  
>
> - Day 1: The servers are [20, 10]. Server with id 10 is replaced by a server with id 20. New servers are [20, 20]. Total requests = 20 + 20 = 40.
> 
> - Day 2: The servers are [20, 20]. Server with id 20 is replaced by a server with id 1. New servers are [1, 1]. Total requests = 1 + 1 = 2.  
> Hence, the answer is [40, 2].

**Example 2:**   
> **Input:** servers = [3, 3], replaceds = [3, 1], newIds = [1, 5]
> **Output:** [2, 10]
> **Explanation:**
>- After the first day, the servers are [1, 1].
> - After the second day, the servers are [5, 5].

**Example 3:**

> **Input:** servers = [2, 5, 2], replaceds = [2, 5, 3], newIds = [3, 1, 5]
> **Output:** [11, 7, 11]

## Signature

```java
public int[] getTotalRequests(int[] servers, int[] replaceIds, int[] newIds)
```

## Test cases

**Case 1**

```
Input:    servers = [20, 10]
Input:    replaceIds = [10, 20]
Input:    newIds = [20, 1]
Expected: [40, 2]
```

**Case 2**

```
Input:    servers = [3, 3]
Input:    replaceIds = [3, 1]
Input:    newIds = [1, 5]
Expected: [2, 10]
```

**Case 3**

```
Input:    servers = [2, 5, 2]
Input:    replaceIds = [2, 5, 3]
Input:    newIds = [3, 1, 5]
Expected: [11, 7, 11]
```
