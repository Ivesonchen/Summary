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

## Test cases

**Case 1**

```
Input:    arg0 = null
Input:    arg1 = 100
Input:    arg2 = 1
Expected: null
```
