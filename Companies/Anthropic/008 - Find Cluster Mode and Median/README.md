# Find Cluster Mode and Median

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | HARD |
| Topics | DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/6935ba711553144e303f6769/practice?questionId=6935ba921553144e303f676a |

## Problem

A large analytics company distributes a massive integer dataset across `k` workers (indexed from `0` to `k - 1`), where each worker can only access its own unsorted and evenly partitioned slice of the data.

Your task is to design a distributed algorithm to compute the ***mode* (most frequently occurring integer)** for the entire dataset, while ensuring that no worker ever receives all raw data and that network usage is minimized. In the event of a tie (multiple integers share the highest frequency), return the **smallest** such integer.

Workers must communicate exclusively via a provided API. Each worker's only way to exchange data is through message passing, not shared memory or direct data access.

Each worker can only communicate using the following API, provided by the `Worker` class:
```java
class Worker {

   /* 
    * Sends a string-represented payload data to the specified worker asynchronously. 
    * You should NOT modify this method.
    */ 
   public void sendAsyncMessage(int targetWorkerId, String payload) {...}

   /* 
    * Receives a string-represented payload data from the worker's mailbox.
    * You should NOT modify this method.
    */ 
   public String receive() {...}
    ...
}
```

You may extend the `Worker` class as needed, and your task is to implement the `findMode()` method inside the `Cluster` class.
* `int findMode()`
  Starts the distributed algorithm you designed and returns the **global mode**. Only the worker with `workerId` equal to  `0` should output the result.

**Constraints:**

* 1 ≤ `k`≤ `$$10^3$$`
* 1 ≤ `data.size()` ≤ `$$10^6$$`
* All elements in `data` are within [`$$-10^9$$`, `$$10^9$$`]
* All message passing is reliable, and the input dataset is guaranteed to be non-empty.

**Example:**
>
> **Input:**
> ["Cluster", "findMode"]
> [[1, 2, 2, 3, 3, 3, 4, 4, 4, 4], 3], []]
>
> **Output:**
> [null, 4]
>
> **Explanation:**
> - `Cluster cluster = new Cluster([1, 2, 2, 3, 3, 3, 4, 4, 4, 4], 3);` // Initialize a cluster and split data 3 workers.
> - `cluster.findMode();` // Returns 4. Integer 4 appears most frequently (4 times) in the global dataset.
