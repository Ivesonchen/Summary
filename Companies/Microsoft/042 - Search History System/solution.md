# Search History System

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | LINKED_LIST, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/678878d0402dc47b67a14945/practice?questionId=678879df402dc47b67a14946 |

## Problem

When a user opens the search bar, the system should provide the most recent `k` search inputs as keyword recommendations. Each new search input should also be recorded and used for future recommendations. If a keyword is searched multiple times, only the most recent occurrence should be considered.

Implement the `SearchHistory` class:
- `SearchHistory(int capacity)`: Initialize the search history with a positive size `capacity`.
- `void add(String term)`: Add a search history to the cache. If the number of keys exceeds the capacity of this operation, evict the least recently used key.
- `List<String> getTopK(int k)`: Return the most recent `k` search inputs.

**Constraints:**
- 1 ≤ `k` ≤ 10<sup>4</sup>
- 0 ≤ Number of search operations ≤ 10<sup>5</sup>
- Search keywords consist of lowercase and uppercase English letters.

**Example:**
> **Input:**
> ["SearchHistory", "add", "add", "getTopK", "add", "getTopK","add","getTopK"]
>[[3], ["paris"], ["tokyo"], [2], ["beijing"], [3], ["toronto"], [3]]
> **Output:**
>[null, null, null, ["tokyo","paris"], null, ["beijing", "tokyo", "paris"], null, ["toronto", "beijing", "tokyo"]
> **Explanation:**
> - `SearchHistory searchHistory = new SearchHistory(3);` // Initialize with capacity 3
> - `searchHistory.add("paris");`
> - `searchHistory.add("tokyo");`
> - `searchHistory.getTopK(2);` // Returns ["tokyo,"paris"]
> - `searchHistory.add("beijing");`
> - `searchHistory.getTopK(3);` // Returns ["beijing","tokyo","paris"]
> - `searchHistory.add("toronto");`
> - `searchHistory.getTopK(3);` // Returns ["toronto","beijing","tokyo"]. Since the capacity is 3, "pairs" was evicted.

## 推荐算法

**用哈希表和双向链表维护不重复的最近搜索**

链表从头到尾表示从新到旧，哈希表让同一关键词能直接找到原节点。再次搜索时先移走旧节点，再把词放在最前面。查看推荐不会改变搜索顺序，超过容量时只需删掉链尾。

容量为 C，本次实际返回 r 个词。按关键词长度有界计，初始化时间 O(1)，添加平均时间 O(1)，查询时间 O(r + 1)。常驻空间 O(C)，结果空间 O(r)。

## 伪代码

```text
初始化空表、空链表和容量上限
添加关键词时，若表里已有它，就断开原节点并修正首尾指针
    将新节点接到链首，更新关键词到节点的映射
    若词数超过容量，就从链表和表中同时删除尾节点
查询最近 k 个词时，从链首向后读取
    读满 k 个或到达链尾就停止，不移动任何节点
    返回读到的关键词列表
```

## Solution

```java
import java.util.*;

class Node {
    String term;
    Node prev;
    Node next;

    Node(String term) {
        this.term = term;
    }
}

class SearchHistory {
    private int capacity;
    private HashMap<String, Node> map;
    private Node head;
    private Node tail;

    SearchHistory(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = null;
        this.tail = null;
    }

    public void add(String term) {
        if (map.containsKey(term)) {
            // Remove the existing node
            Node existingNode = map.get(term);
            removeNode(existingNode);
        }

        // Create a new node and insert it at the head
        Node newNode = new Node(term);
        insertAtHead(newNode);
        map.put(term, newNode);

        // If capacity is exceeded, remove the tail node
        if (map.size() > capacity) {
            removeTail();
        }
    }

    public List<String> getTopK(int k) {
        List<String> result = new ArrayList<>();
        Node current = head;
        while (current != null && result.size() < k) {
            result.add(current.term);
            current = current.next;
        }
        return result;
    }

    // Inserts a node at the head of the linked list
    void insertAtHead(Node node) {
        node.next = head;
        node.prev = null;
        if (head != null)
            head.prev = node;
        head = node;
        if (tail == null)
            tail = head;
    }

    // Removes a specific node from the linked list
    void removeNode(Node node) {
        if (node.prev != null)
            node.prev.next = node.next;
        else
            head = node.next;

        if (node.next != null)
            node.next.prev = node.prev;
        else
            tail = node.prev;

        map.remove(node.term);
    }

    // Removes the tail node from the linked list
    void removeTail() {
        if (tail != null) {
            map.remove(tail.term);
            if (tail.prev != null) {
                tail.prev.next = null;
                tail = tail.prev;
            } else {
                // Only one node in the list
                head = null;
                tail = null;
            }
        }
    }
}
```

## Signature

```java
public void add(String term)
public List<String> getTopK(int k)
```

## Test cases

**Case 1**

```
# SearchHistory
Input:    arg0 = 3
Expected: null
# add
Input:    term = "paris"
Expected: null
# add
Input:    term = "tokyo"
Expected: null
# getTopK
Input:    k = 2
Expected: ["tokyo", "paris"]
# add
Input:    term = "beijing"
Expected: null
# getTopK
Input:    k = 3
Expected: ["beijing", "tokyo", "paris"]
# add
Input:    term = "toronto"
Expected: null
# getTopK
Input:    k = 3
Expected: ["toronto", "beijing", "tokyo"]
```

**Case 2**

```
# SearchHistory
Input:    arg0 = 3
Expected: null
# add
Input:    term = "Paris"
Expected: null
# add
Input:    term = "Beijing"
Expected: null
# add
Input:    term = "New York"
Expected: null
# add
Input:    term = "Toronto"
Expected: null
# getTopK
Input:    k = 1
Expected: ["Toronto"]
```

**Case 3**

```
# SearchHistory
Input:    arg0 = 3
Expected: null
# add
Input:    term = "Paris"
Expected: null
# add
Input:    term = "Toronto"
Expected: null
# add
Input:    term = "Beijing"
Expected: null
# getTopK
Input:    k = 1
Expected: ["Beijing"]
# getTopK
Input:    k = 3
Expected: ["Beijing", "Toronto", "Paris"]
# add
Input:    term = "New york"
Expected: null
# getTopK
Input:    k = 3
Expected: ["New york", "Beijing", "Toronto"]
```
