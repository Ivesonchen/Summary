# Design Infinite Queue with GetRandom O(1)

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | MEDIUM |
| Topics | LINKED_LIST, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/677df6bb052a260e0165706b/practice?questionId=677df76b052a260e0165706c |

## Problem

An **infinite queue** is a data structure that dynamically expands to hold an unlimited number of elements. Implement an infinite queue specifically for integers, supporting the following operations:

- `offer(int val)`: Add an integer to the tail of the queue.
- `int poll()`: Removes and returns the integer at the front of the queue. If the queue is empty, returns -1.
- `int getRandom()`: Returns a random integer from the queue. If the queue is empty, returns -1.

All operations must be implemented to run in **O(1)** time.

**Constraints:**
- The number of operations will not exceed 10<sup>5</sup>.
- All integers are within the range [-10<sup>9</sup>, 10<sup>9</sup>].

**Example 1:**
> **Input:**
["InfiniteQueue", "offer", "offer", "offer", "offer", "offer", "getRandom", "getRandom", "getRandom", "poll", "poll", "poll", "poll", "poll"]
> [[], [1], [2], [3], [4], [5], [], [], [], [], [], [], [], []]
>
>**Output:**
>[null, null, null, null, null, null, 3, 1, 5, 1, 2, 3, 4, 5]
>
> **Explanation:**
> - `InfiniteQueue queue = new InfiniteQueue();`
> - `queue.offer(1);` // Queue: [1]
> - `queue.offer(2);` // Queue: [1,2]
> - `queue.offer(3);` // Queue: [1, 2, 3]
> - `queue.offer(4);` // Queue: [1, 2, 3, 4]
> - `queue.offer(5);` // Queue: [1, 2, 3, 4, 5]
> - `queue.getRandom();` // Return a ramdom number from 1 to 5
> - `queue.getRandom();`
> - `queue.getRandom();`
> - `queue.poll();` // Return 1, Queue: [2, 3, 4, 5]
> - `queue.poll();` // Return 2, Queue: [3, 4, 5]
> - `queue.poll();` // Return 3, Queue: [4, 5]
> - `queue.poll();` // Return 4, Queue: [5]
> - `queue.poll();` // Return 5, Queue: []
> - `queue.poll();` // Return -1

## 推荐算法

**用双向链表维护先后顺序，用紧凑数组随机取样**

链表只负责谁先出队，随机抽取的数组不必有序。出队后用数组末项补空位，就不必移动后面所有元素。下标表按节点而不是按数值建索引，所以重复值也各占一次抽中的机会。

设队列最多同时容纳 n 项。入队平均摊还时间 O(1)，出队和随机取值平均时间 O(1)，空间 O(n)。

## 伪代码

```text
准备双向链表、节点数组和「节点 → 数组下标」的表
入队时为该值新建节点，插到链表头，追加到数组并登记下标
出队时，若数组为空则返回 -1
    移除链表尾部最早入队的节点，查出它的数组下标
    用数组末节点填到这个位置，同步修改末节点的下标
    删掉数组末项和出队节点的下标记录，返回出队值
随机取值时，空队列返回 -1，否则等概率选一个数组下标并返回节点值，不移除节点
```

## Solution

```java
import java.util.*;

class InfiniteQueue {
    private Dll dll; // Double linked list
    private Map<Node, Integer> map; // Key: Node; Value: index
    private List<Node> list;
    private Random rand;

    public InfiniteQueue() {
        this.dll = new Dll();
        this.map = new HashMap<>();
        this.list = new ArrayList<>();
        this.rand = new Random();
    }

    public void offer(int val) {
        Node node = new Node(val);
        int idx = list.size();

        dll.addFirst(node);
        map.put(node, idx);
        list.add(node);
    }

    public int poll() {
        if (list.isEmpty()) {
            return -1;
        }

        Node node = dll.removeLast();
        int idx = map.get(node);

        // Delete node in the list in O(1): Replace current node with the last node in the list
        int lastIdx = list.size() - 1;
        Node lastNode = list.get(lastIdx);
        list.set(idx, lastNode);
        map.put(lastNode, idx);

        // Remove current node from both map and list
        list.remove(lastIdx);
        map.remove(node);

        return node.val;
    }

    public int getRandom() {
        if (list.isEmpty()) {
            return -1;
        }

        int n = rand.nextInt(list.size());
        return list.get(n).val;
    }
}

class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
    }
}

class Dll {
    Node head, tail;
    int size;

    Dll() {
        head = new Node(-1);
        tail = new Node(-1);
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    public Node addFirst(Node node) {
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        node.prev = head;
        size++;
        return node;
    }

    private Node remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
        return node;
    }

    public Node removeLast() {
        return this.remove(tail.prev);
    }
}

public class Solution {
    public static void main(String[] args) {
        InfiniteQueue queue = new InfiniteQueue();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        queue.offer(4);
        queue.offer(5);

        System.out.println("Below are random outputs:");
        System.out.println(queue.getRandom());
        System.out.println(queue.getRandom());
        System.out.println(queue.getRandom());
        System.out.println("Below are fixed outputs:");
        System.out.println(queue.poll()); // Expected output: 1
        System.out.println(queue.poll()); // Expected output: 2
        System.out.println(queue.poll()); // Expected output: 3
        System.out.println(queue.poll()); // Expected output: 4
        System.out.println(queue.poll()); // Expected output: 5
        System.out.println(queue.poll()); // Expected output: -1
    }
}
```
