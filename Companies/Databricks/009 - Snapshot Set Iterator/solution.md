# Snapshot Set Iterator

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | HARD |
| Topics | HEAP, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/68504e6d839fbdf76404b1d0/practice?questionId=68504f81839fbdf76404b1d1 |

## Problem

Design a data structure `SnapshotSet` that functions as a set of integers and supports four operations: adding an element, removing an element, checking for existence, and creating a snapshot iterator.

When an iterator is created, it must iterate over exactly the elements present in the set at that time, preserving the **insertion order** as they were added to the set. Changes to the set after the iterator's creation **must not** affect the iterator.

Implement the `SnapshotSet` class with the following methods:

* `boolean add(int n)`: Adds `n` to the set if not already present. Returns `true` if the element was newly added, or `false` if it already existed.
* `boolean remove(int n)`: Removes `n` from the set if present. Returns `true` if the element was removed, or `false` if it was not found.
* `boolean contains(int n)`: Returns `true` if `n` is currently in the set, otherwise returns `false`.
* `Iterator getIterator()`: Returns an iterator that traverses the elements present in the set at the time this method is called, in the order they were added. Subsequent modifications to the set must not affect this iterator.

Each iterator returned by `getIterator()` must support the following methods:

* `hasNext()`: Returns `true` if there are remaining elements to iterate, or `false` otherwise.
* `next()`: Returns the next element in the snapshot in insertion order. Throw an exception if the next element doesn't exist.

**Additional Requirement:**
1. Your design must allow multiple iterators to exist independently, each reflecting the set's state at its own creation time.
2. All primary operations should run in **amortized** `$$O(1)$$` time.
3. Space complexity should not exceed `$$O(N + M)$$`, where `$$N$$` is the current number of elements added to the set, `$$M$$` is the number of iterators created. This ensures efficient space usage even if many iterators are created.

**Example:**
> **Input:**
> ["SnapshotSet", "add", "add", "add", "add", "add", "getIterator", "remove", "remove", "remove", "getIterator"]
> [[], [1], [2], [3], [4], [1], [], [1], [3], [5], []]
> **Output:**
> [null, true, true, true, true, false, [1, 2, 3, 4], true, true, false, [2, 4]]
> **Explanation:**
>
> * `SnapshotSet set = new SnapshotSet();`
> * `set.add(1);` // Returns true.
> * `set.add(2);` // Returns true.
> * `set.add(3);` // Returns true.
> * `set.add(4);` // Returns true.
> * `set.add(1);` // Returns false.
> * `Iterator<Integer> it1 = set.getIterator();` // Returns a snapshot iterator over elements: [1, 2, 3, 4].
> * `set.remove(1);` // Returns true.
> * `set.remove(3);` // Returns true.
> * `set.remove(5);` // Returns false.
> * `Iterator<Integer> it2 = set.getIterator();` // Returns a snapshot iterator over elements: [2, 4].
> * By calling `it1.hasNext()` and `it1.next()` alternately, the iterator should return [1, 2, 3, 4].
> * By calling `it2.hasNext()` and `it2.next()` alternately, the iterator should return [2, 4].

## 推荐算法

**给链表后继保留一个带版本号的改动，快照只记头和版本**

当前集合用哈希表定位节点，链表保存插入顺序。旧迭代器只向前走，所以前驱只服务于当前集合。每个节点可记一次后继变化，再改时复制该节点，向前修正连接。旧快照继续沿原节点走，不必逐项跳过已删除的记录。

设 A 为历次成功插入数，M 为快照数。每次更新最多新增一个已用改动位，每次复制消去一个，故增删平均摊还时间 O(1)。查询平均时间 O(1)，建快照和每步迭代时间 O(1)，总空间 O(A + M)。旧快照可能保留已删除值，不能只按当前在集合中的个数计。

## 伪代码

```text
用哈希表保存当前节点，用链表记插入顺序，版本从 0 开始
添加已有值或删除不存在的值返回假，否则版本加一
    添加时在尾部接入新节点，删除时让前驱跳到被删节点的当前后继
    更新当前节点表和首尾，返回真；成员查询只查当前表
需要更改某个前驱的后继时
    若该前驱已经记过改动，复制它并直接接上新后继，更新当前表及反向连接
    继续向前把复制出的节点接回去，直到能记下本版的新后继，或直接改表头
建立快照时保存当时的头节点和版本，当前位置非空就还有下一项
取值时若已到末尾则抛异常，否则返回当前值并前进
    快照版本早于改动就走原后继，否则走改过的后继
```

## Solution

```java
import java.util.*;

public class SnapshotSet {
    private static class Node {
        final int value;
        final Node originalNext;
        Node prev, changedNext;
        long changedAt = Long.MAX_VALUE;

        Node(int value, Node next) {
            this.value = value;
            originalNext = next;
        }

        Node nextAt(long version) {
            return version < changedAt ? originalNext : changedNext;
        }
    }

    private final Map<Integer, Node> live = new HashMap<>();
    private Node head, tail;
    private long version;

    public boolean add(int n) {
        if (live.containsKey(n)) return false;
        version++;
        Node node = new Node(n, null);
        link(tail, node);
        tail = node;
        live.put(n, node);
        return true;
    }

    public boolean remove(int n) {
        Node node = live.remove(n);
        if (node == null) return false;
        version++;
        link(node.prev, node.nextAt(version));
        return true;
    }

    public boolean contains(int n) {
        return live.containsKey(n);
    }

    private void link(Node before, Node after) {
        // An exhausted change slot requires a new node in the current version.
        while (before != null && before.changedAt != Long.MAX_VALUE) {
            Node copy = new Node(before.value, after);
            live.put(copy.value, copy);
            if (after == null) tail = copy;
            else after.prev = copy;
            after = copy;
            before = before.prev;
        }
        if (before == null) {
            head = after;
        } else {
            before.changedNext = after;
            before.changedAt = version;
        }
        if (after == null) tail = before;
        else after.prev = before;
    }

    public Iterator<Integer> getIterator() {
        return new Iterator<Integer>() {
            private final long snapshot = version;
            private Node current = head;

            public boolean hasNext() {
                return current != null;
            }

            public Integer next() {
                if (!hasNext()) throw new NoSuchElementException();
                int value = current.value;
                current = current.nextAt(snapshot);
                return value;
            }
        };
    }
}
```
