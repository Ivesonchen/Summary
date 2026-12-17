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

## 推荐算法

**分段保存极值，每次入队或出队只整理两个节点**

已整理的前段在每个节点记着从它到段尾的最小值和最大值，出队只需换一个起点。新尾段比前段多一个时，固定这段尾巴并从后往前重算。若前段有 p 项，本轮最多整理 2p+1 项，从本次起每次整理两项，在前段耗尽前就能接上。

队列长度为 n。双向链表在两端增删，每次最多向前更新两个节点。入队、出队、取最小值和取最大值的最坏时间都是 O(1)，空间 O(n)。

## 伪代码

```text
用双向链表排队，另记新增尾段的长度和极值
入队时把新节点接在末尾，更新新增尾段的长度和极值
出队时取下首节点，保留它的值供返回
每次入队或出队后做以下整理
    若没有正在进行的扫描，且新增段比前段长，就从此刻的队尾开始扫描
        暂存这批尾段的极值，清空新增段统计，后续入队另算
    从扫描位置向队首最多走两格，把沿途累计的最小值和最大值写到对应节点
    扫描完成就清除暂存极值，出队操作返回先前取出的值
查最小值或最大值时，合并队首所记的极值、暂存极值和新增段极值，忽略空段
```

## Solution

```java
class MinMaxQueue {
    private static class Node {
        final int value;
        Node prev, next;
        int min, max;
        Node(int value) { this.value = this.min = this.max = value; }
    }

    private static class Range {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        void add(int x) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
    }

    private Node head, tail, cursor;
    private int size, newCount;
    private Range appended = new Range();
    private Range frozen = new Range();
    private Range suffix;

    public MinMaxQueue() {}

    public void enqueue(int val) {
        Node node = new Node(val);
        node.prev = tail;
        if (tail == null) head = node;
        else tail.next = node;
        tail = node;
        size++;
        newCount++;
        appended.add(val);
        rebuildTwo();
    }

    public int dequeue() {
        int value = head.value;
        head = head.next;
        if (head == null) tail = null;
        else head.prev = null;
        size--;
        rebuildTwo();
        return value;
    }

    private void rebuildTwo() {
        // 新尾段比已整理的前段多一个时，固定本轮扫描的右端。
        if (cursor == null && newCount > size - newCount) {
            cursor = tail;
            suffix = new Range();
            frozen = appended;
            appended = new Range();
            newCount = 0;
        }
        for (int step = 0; step < 2 && cursor != null; step++) {
            suffix.add(cursor.value);
            cursor.min = suffix.min;
            cursor.max = suffix.max;
            cursor = cursor.prev;
            if (cursor == null) frozen = new Range();
        }
    }

    public int getMin() {
        return Math.min(head.min, Math.min(frozen.min, appended.min));
    }

    public int getMax() {
        return Math.max(head.max, Math.max(frozen.max, appended.max));
    }
}
```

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
