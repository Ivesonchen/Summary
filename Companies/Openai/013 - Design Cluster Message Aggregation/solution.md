# Design Cluster Message Aggregation

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | DESIGN |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/6916140a3f8671d8f7a56641/practice?questionId=691614103f8671d8f7a56642 |

## Problem

You are implementing a message-based protocol for a distributed system organized as a rooted **n-ary tree**. Each node in this system represents a machine, identified by a unique string ID from `0` to `n - 1`. Each node also stores its parent's ID (`-1` for the root) and a list of its children's IDs.

Nodes communicate **only** with their immediate parent and children using a provided messaging API. Communication is bi-directional. You need to support the following two operations, both triggered by an external client sending a message to the **root node**:

1. **Counting all nodes in the cluster**: Triggered by sending a `"count"` message to the root node.
2. **Reconstructing the cluster's topology as a string**: Triggered by sending a `"topology"` message to the root node.

The **node structure** is defined as follows:

```java
class Node {
    String nodeId;
    String parentId;
    List<String> children; // List of child node IDs

    /**
     * This method is automatically invoked when a message is received by this node.
     * You need to implement this method.
     */
    void receiveMessage(String fromId, String message);
}
```

You are also provided with the following asynchronous messaging API:

```java
class Cluster {
   /**
    * Sends a message asynchronously to the target node.
    * This API is already implemented for you.
    */
    void sendAsyncMessage(String targetId, String message, String fromId);
}
```

You need to extend the `Node` class as necessary and implement the `receiveMessage` method:

* `void receiveMessage(int fromId, String message)`

  * Invoked automatically when a message arrives at this node from the node specified by `fromId`.
  * If the message is initiated by an external client (the initial command to the root), `fromId` will be `-1`.
  * This method must handle two types of operations, both initiated at the root:

    1. **`"count"` operation**
       When the root receives the message `"count"`, it should initiate a distributed counting process. When the process finishes, only the **root node** should print the final total node count.

    2. **`"topology"` operation**
       When the root receives the message `"topology"`, it should initiate a process to reconstruct the tree's topology as a string. When the process finishes, only the **root node** should print the final reconstructed string. The required string format is:

       * For a **leaf node**: its own ID (e.g., `"4"`).
       * For an **internal node**: `"ID(<child1_topology>,<child2_topology>,...)"`.
       * Children must be listed in the order provided in the `children` list.

**Note:** All inter-node communication must be done via `sendAsyncMessage` and `receiveMessage`. Your solution should ensure that message passing, aggregation, and coordination are correctly managed for both operations.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^4$$`
- Each `nodeId` is a unique string.
- The initial `"count"` or `"topology"` message is only sent to the root and has `fromId` as `-1`.

**Example:**
> **Input:**
><img src="https://res.cloudinary.com/algro/image/upload/v1763069610/production/post/6916140a3f8671d8f7a56641/srerceoj8hc7g6zwmwtk.png" alt="" height="200" width="270" />
> ["sendAsyncMessage", "sendAsyncMessage"]
> [[1, "count", -1], [1, "topology", -1]]
>
> **Output:**
> [null, null]
>
> **Explanation:**
> - `sendAsyncMessage(1, "count", -1);` // This action is expected to cause the root node (1) to print the total number of nodes: "7".
> - `sendAsyncMessage(1, "topology", -1);` // This action is expected to cause the root node (1) to print the cluster topology: "1(2(4),3(5,6(7)))".

## 推荐算法

**沿树下发请求，等所有孩子回报后再向父节点汇总**

每棵子树只需向父节点返回一个结果。计数可按任意到达顺序累加，拓扑必须先按孩子编号保存，再按给定孩子顺序拼接。用本地队列模拟消息传递，长链上的转发不再嵌套调用。每种请求按轮处理，不重叠发起同类请求。

设节点数 n，最终拓扑长 L，各子树的拓扑长度之和为 S，编号有界。每轮 O(n) 条消息，计数平均时间和空间 O(n)，拓扑平均时间 O(n+S)，及时释放已合并片段后存活空间 O(n+L)。

## 伪代码

```text
登记每个节点的父编号和有序孩子列表，将发给根的请求放入消息队列
逐条取消息交给目标节点，处理过程中产生的新消息排到队尾
    收到 count 时先算自己 1 个，记下待回复数；收到 topology 时清空孩子结果表
    若是叶子，直接给出 1 或自己的编号，否则把请求分别转给孩子
    收到 COUNT 回复就累加并减去一个待回复数，收齐后给出总数
    收到 TOPOLOGY 回复就按来源编号保存，收齐后按孩子列表顺序取出
        用逗号连接孩子的结果，组成「本节点编号(各孩子拓扑)」，清空临时表
    给出结果时，非根节点只回给父节点，只有根打印 Total nodes 或 Cluster topology 及结果
```

## Solution

```java
import java.util.*;

class Node {
    private final int id;
    private final int parentId;
    private final List<Integer> children;
    private final Cluster cluster;
    private int total;
    private int pending;
    private final Map<Integer, String> parts = new HashMap<>();

    public Node(int id, int parentId, List<Integer> childIds, Cluster cluster) {
        this.id = id;
        this.parentId = parentId;
        this.children = childIds == null ? List.of() : List.copyOf(childIds);
        this.cluster = cluster;
    }

    public void receiveMessage(int fromId, String message) {
        if (message.equals("count") || message.equals("topology")) {
            boolean counting = message.equals("count");
            if (counting) {
                total = 1;
                pending = children.size();
            } else {
                parts.clear();
            }
            if (children.isEmpty()) {
                reply(counting, counting ? "1" : Integer.toString(id));
            } else {
                for (int child : children) cluster.sendAsyncMessage(child, message, id);
            }
        } else if (message.startsWith("COUNT:")) {
            total += Integer.parseInt(message.substring(6));
            if (--pending == 0) reply(true, Integer.toString(total));
        } else if (message.startsWith("TOPOLOGY:")) {
            parts.put(fromId, message.substring(9));
            if (parts.size() == children.size()) {
                StringJoiner joined = new StringJoiner(",", id + "(", ")");
                for (int child : children) joined.add(parts.get(child));
                parts.clear();
                reply(false, joined.toString());
            }
        } else {
            throw new IllegalArgumentException("Unknown message format: " + message);
        }
    }

    private void reply(boolean counting, String value) {
        if (parentId == -1) {
            System.out.println((counting ? "Total nodes: " : "Cluster topology: ") + value);
        } else {
            cluster.sendAsyncMessage(parentId, (counting ? "COUNT:" : "TOPOLOGY:") + value, id);
        }
    }
}

public class Cluster {
    private record Message(int target, String text, int source) {}
    private final Map<Integer, Node> nodes = new HashMap<>();
    private final Deque<Message> messages = new ArrayDeque<>();
    private boolean delivering;

    public Cluster(int rootId) {}

    public void addNode(int id, int parentId, List<Integer> childIds) {
        nodes.put(id, new Node(id, parentId, childIds, this));
    }

    public void sendAsyncMessage(int targetId, String message, int fromId) {
        messages.addLast(new Message(targetId, message, fromId));
        if (delivering) return;
        delivering = true;
        try {
            while (!messages.isEmpty()) {
                Message next = messages.removeFirst();
                Node target = nodes.get(next.target());
                if (target != null) target.receiveMessage(next.source(), next.text());
            }
        } finally {
            delivering = false;
        }
    }
}
```
