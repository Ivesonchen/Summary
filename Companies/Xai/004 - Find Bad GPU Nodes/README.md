# Find Bad GPU Nodes

| Field | Value |
| --- | --- |
| Company | Xai |
| Difficulty | MEDIUM |
| Topics | DIVIDE_AND_CONQUER |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/xai/coding-questions/695d3da168e2c0dd046c4aa1/practice?questionId=695d3f8768e2c0dd046c4aa3 |

## Problem

You are managing a cluster of `n` GPU nodes labeled from `0` to `n - 1`. Each node is either **good** or **bad**, but you do not know their actual states.

To help identify the bad nodes, you can interact with a predefined server called `TestServer`, which provides the following method:

```java
class TestServer {
    /**
     * @param nodes A list of node indices to test.
     * @return true if all nodes in the list are good; false if at least one node is bad.
     */
    public boolean test(List<Integer> nodes);
}
```

When you call `test` with a list of node indices, it returns `true` if **all** nodes in that list are good, and `false` if **any** node in the list is bad. You cannot test a single node; every call to `test` must use a list containing **at least 2 nodes**. In addition, a node may participate in only one test at any given time.

It is guaranteed that at least one good node exists and that the set of bad nodes can always be uniquely determined using the API.

Your task is to implement a function that finds **all** bad node indices using as **few calls as possible** to the `test` function. And you may return the result in any order.

**Constraints:**

* `$$2$$` ≤ `n` ≤ `$$10^5$$`
* A node's status (good or bad) is fixed and does not change during the testing process.

**Example 1:**

> **Input:** n = 4, hiddenBadNodes: [1, 3] (unknown to your function)
> **Output:** [1, 3]
> **Explanation:** Nodes 1 and 3 are the only bad nodes in the cluster. 

**Example 2:**

> **Input:** n = 5, hiddenBadNodes: [2] (unknown to your function)
> **Output:** [2]

**Example 3:**

> **Input:** n = 2, hiddenBadNodes[] (unknown to your function)
> **Output:** []
