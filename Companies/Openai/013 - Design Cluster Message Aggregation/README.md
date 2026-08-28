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
