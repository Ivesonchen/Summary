# MinMax Queue

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | QUEUE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68d84f7eae12841706c1fc80/practice?questionId=68d84fa6ae12841706c1fc81 |

## Problem

Design a queue data structure that, in addition to the standard `enqueue` and `dequeue` operations, supports retrieving the **minimum** and **maximum** elements currently in the queue. All operations must be performed in *O(1)*.

Implement the `MinMaxQueue` class:
- `MinMaxQueue()`
  Initializes an empty queue object.
- `void enqueue(int val)`
  Adds the element `val` to the back of the queue.
- `int dequeue()`
  Removes and returns the element from the front of the queue.
- `int getMin()`
  Retrieves the **minimum** element currently in the queue.
- `int getMax()`
  Retrieves the **maximum** element currently in the queue.

**Constraints**

- All operations must run in *O(1)* time.
- 1 ≤ `enqueue.length`, `dequeue.length` ≤`$$10^5$$`.
- `getMin`, `getMax`, and `dequeue` will only be called on non-empty queues.

**Example:**

> **Input:**
> ["MinMaxQueue", "enqueue", "enqueue", "enqueue", "getMin", "getMax", "dequeue", "getMin", "getMax"]
> [[], [4], [2], [1], [], [], [], [], []]
> **Output:**
> [null, null, null, null, 1, 4, 4, 1, 2]
> **Explanation:**
> - `MinMaxQueue q = new MinMaxQueue();`
> - `q.enqueue(4);`                   // Queue: [4]
> - `q.enqueue(2);`                   // Queue: [2, 4]
> - `q.enqueue(1);`                   // Queue: [1, 2, 4]
> - `q.getMin();`                   // Returns 1. The minimum is 1.
> - `q.getMax();`                   // Returns 4. The maximum is 4.
> - `q.dequeue();`                   // Returns 4. Queue: [1, 2].
> - `q.getMin();`                   // Returns 1. The minimum is 1.
> - `q.getMax();`                   // Returns 2. The maximum is 2.

## Signature

```java
public void enqueue(int element)
public int dequeue()
public int getMin()
public int getMax()
```

## Test cases

**Case 1**

```
# MinMaxQueue
Expected: null
# enqueue
Input:    element = 4
Expected: null
# enqueue
Input:    element = 2
Expected: null
# enqueue
Input:    element = 1
Expected: null
# getMin
Expected: 1
# getMax
Expected: 4
# dequeue
Expected: 4
# getMin
Expected: 1
# getMax
Expected: 2
```

**Case 2**

```
# MinMaxQueue
Expected: null
# enqueue
Input:    element = 4
Expected: null
# enqueue
Input:    element = 2
Expected: null
# enqueue
Input:    element = 1
Expected: null
# enqueue
Input:    element = 6
Expected: null
# getMin
Expected: 1
# getMax
Expected: 6
# dequeue
Expected: 4
# getMin
Expected: 1
# dequeue
Expected: 2
# dequeue
Expected: 1
# getMin
Expected: 6
# getMax
Expected: 6
```

**Case 3**

```
# MinMaxQueue
Expected: null
# enqueue
Input:    element = 10
Expected: null
# enqueue
Input:    element = 5
Expected: null
# enqueue
Input:    element = 5
Expected: null
# enqueue
Input:    element = 15
Expected: null
# enqueue
Input:    element = 3
Expected: null
# enqueue
Input:    element = 3
Expected: null
# enqueue
Input:    element = 20
Expected: null
# enqueue
Input:    element = 1
Expected: null
# enqueue
Input:    element = 1
Expected: null
# getMin
Expected: 1
# getMax
Expected: 20
# dequeue
Expected: 10
# dequeue
Expected: 5
# dequeue
Expected: 5
# dequeue
Expected: 15
# getMin
Expected: 1
# getMax
Expected: 20
# dequeue
Expected: 3
# dequeue
Expected: 3
# dequeue
Expected: 20
# getMin
Expected: 1
# getMax
Expected: 1
```

**Case 4**

```
# MinMaxQueue
Expected: null
# enqueue
Input:    element = 1
Expected: null
# enqueue
Input:    element = 2
Expected: null
# enqueue
Input:    element = 3
Expected: null
# enqueue
Input:    element = 4
Expected: null
# enqueue
Input:    element = 5
Expected: null
# getMin
Expected: 1
# getMax
Expected: 5
# enqueue
Input:    element = 10
Expected: null
# enqueue
Input:    element = 9
Expected: null
# enqueue
Input:    element = 8
Expected: null
# enqueue
Input:    element = 7
Expected: null
# enqueue
Input:    element = 6
Expected: null
# getMin
Expected: 1
# getMax
Expected: 10
# dequeue
Expected: 1
# dequeue
Expected: 2
# dequeue
Expected: 3
# dequeue
Expected: 4
# dequeue
Expected: 5
# getMin
Expected: 6
# getMax
Expected: 10
```

**Case 5**

```
# MinMaxQueue
Expected: null
# enqueue
Input:    element = 42
Expected: null
# getMin
Expected: 42
# getMax
Expected: 42
# dequeue
Expected: 42
# enqueue
Input:    element = 7
Expected: null
# enqueue
Input:    element = 7
Expected: null
# enqueue
Input:    element = 7
Expected: null
# getMin
Expected: 7
# getMax
Expected: 7
# enqueue
Input:    element = -5
Expected: null
# enqueue
Input:    element = -10
Expected: null
# getMin
Expected: -10
# getMax
Expected: 7
```
