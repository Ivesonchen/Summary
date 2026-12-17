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

## 推荐算法

**先整组检测并拆分失败组，再用已知正常节点作对照**

一组通过就证明整组正常，不必继续检查。失败组拆到只剩两个节点时，不能再单测。若没有任何组通过，再跨组试出一对正常节点。可唯一确定的保证排除了只有一个正常节点的情形，否则所有合法测试都会失败。

有 n 个节点。整组正常只调用 1 次，拆分中找到对照时至多 O(n) 次调用，扫描批次的时间 O(n log n)。需跨组找正常对时最坏调用次数和时间都是 O(n²)，空间 O(n)。

## 伪代码

```text
按编号组成初始批次，所有测试串行执行，只测试至少两个不同节点
检查一批时，若只有一个节点就暂缓判断
    若整批通过，标记这批节点都正常，停止拆分
    若失败且只有两个节点，记下这对搭档至少有一个异常
    其余失败批次从中间分成两半，分别检查
若还没有已知正常节点，枚举未判失败的不同节点对，直到一对通过
选一个已知正常节点作为对照，逐个检查尚未确定的节点
    若其失败搭档已知正常，直接判为异常
    否则与对照一起测试，通过则标为正常，失败则记为异常
返回所有异常节点编号
```

## Solution

```java
import java.util.*;

class TestServer {
    private final boolean[] badNodes;
    private int callCount;

    public TestServer(int n, List<Integer> badList) {
        badNodes = new boolean[n];
        for (int idx : badList) badNodes[idx] = true;
    }

    public boolean test(List<Integer> nodes) {
        if (nodes.size() < 2) {
            throw new IllegalArgumentException("Each batch must contain at least two nodes.");
        }
        callCount++;
        for (int idx : nodes) {
            if (badNodes[idx]) return false;
        }
        return true;
    }

    public int getCallCount() {
        return callCount;
    }
}

public class Solution {
    private final TestServer server;

    public Solution(TestServer server) {
        this.server = server;
    }

    public List<Integer> findBadNodes(int n) {
        List<Integer> nodes = new ArrayList<>(n);
        for (int i = 0; i < n; i++) nodes.add(i);
        boolean[] good = new boolean[n];
        int[] failedWith = new int[n];
        Arrays.fill(failedWith, -1);
        checkBatch(nodes, 0, n, good, failedWith);
        int reference = findReference(good, failedWith);
        List<Integer> bad = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (good[i]) continue;
            int partner = failedWith[i];
            if (partner >= 0 && good[partner]) {
                bad.add(i);
            } else if (server.test(List.of(reference, i))) {
                good[i] = true;
            } else {
                bad.add(i);
            }
        }
        return bad;
    }

    private void checkBatch(List<Integer> nodes, int start, int end, boolean[] good, int[] failedWith) {
        if (end - start < 2) return;
        if (server.test(nodes.subList(start, end))) {
            Arrays.fill(good, start, end, true);
        } else if (end - start == 2) {
            failedWith[start] = start + 1;
            failedWith[start + 1] = start;
        } else {
            int mid = (start + end) / 2;
            checkBatch(nodes, start, mid, good, failedWith);
            checkBatch(nodes, mid, end, good, failedWith);
        }
    }

    private int findReference(boolean[] good, int[] failedWith) {
        for (int i = 0; i < good.length; i++) {
            if (good[i]) return i;
        }
        for (int i = 0; i < good.length; i++) {
            for (int j = i + 1; j < good.length; j++) {
                if (failedWith[i] != j && server.test(List.of(i, j))) {
                    good[i] = good[j] = true;
                    return i;
                }
            }
        }
        throw new IllegalStateException("No good pair found.");
    }
}
```
