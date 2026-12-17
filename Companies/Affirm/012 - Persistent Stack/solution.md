# Persistent Stack

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | LINKED_LIST |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/677f4d556fee41e51af73dd5/practice?questionId=677f4db36fee41e51af73dd6 |

## Problem

Implement a persistent stack data structure - `PStack`, that supports the following operations with each operation executing in *O(1)* time:

- `PStack()`: Initializes an empty stack.
- `int size()`: Returns the number of elements in the stack.
- `int peek()`: Returns the most recently pushed element without removing it.
- `PStack push(int val)`: Returns a new instance of `PStack` with the element `val` added on top.
- `PStack pop()`: Returns a new instance of `PStack` with the top element removed.

Each `push` and `pop` operation should create a **new instance** of the stack without modifying the original, ensuring that all versions of the stack remain accessible.

**Constraints:**
- All operations must run in *O(1)* time.
- The stack should handle a large number of operations efficiently.
- You can assume that `pop` and `peek` operations are called on non-empty stacks.

**Example:**
> **Input:**
["PStack", "push", "push", "push", "size", "peek", "pop"]
[[], [10], [20], [30], [], [], []]
**Output:**
[[], [10], [20, 10], [30, 20, 10], 3, 30, [20, 10]]
**Explanation:**
> - `PStack stack1 = new PStack();` // Return a new empty stack: []
> - `PStack stack2 = stack1.push(10)` // Return a new stack: [10]
> - `PStack stack3 = stack2.push(20);`  // Return a new stack: [20, 10]
> - `PStack stack4 = stack3.push(30);`  // Return a new stack: [30, 20, 10]
> - `stack4.size()` // Return 3
> - `stack4.peek()` // Return 30
> - `PStack stack5 = stack4.pop();` // Return a new stack: [20, 10]

## 推荐算法

**用不可变节点共享历史版本**

每次操作只改变“从哪个节点开始看”。压栈时建立一个新节点指向旧栈顶，弹栈时让新版本跳过第一个节点。节点从不改写，因此从同一版本出发的两条操作序列互不影响。

每个操作时间 O(1)，每次更新只增加 O(1) 空间。保留 v 个操作产生的所有版本需要 O(v) 空间。

## 伪代码

```text
空版本保存空栈顶和长度 0
压入 x 时，创建指向旧栈顶的新节点，返回长度加一的新版本
弹出时，取旧栈顶的后继作为新栈顶，返回长度减一的新版本
查看时只读当前版本的栈顶值，计数时只读当前版本的长度
所有操作都不修改历史版本的节点
```

## Solution

```java
public final class PStack {
    private record Node(int value, Node next) {}
    private final Node head;
    private final int count;

    public PStack() { this(null, 0); }

    private PStack(Node head, int count) {
        this.head = head;
        this.count = count;
    }

    public PStack push(int value) { return new PStack(new Node(value, head), count + 1); }
    public PStack pop() { return new PStack(head.next(), count - 1); }
    public int peek() { return head.value(); }
    public int size() { return count; }
    public boolean isEmpty() { return count == 0; }
}
```

## Test cases

**Case 1**

```
Input:    arg0 = null
Input:    arg1 = 100
Input:    arg2 = 1
Expected: null
```
