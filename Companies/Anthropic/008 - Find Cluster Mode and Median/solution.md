# Find Cluster Mode and Median

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | HARD |
| Topics | DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/6935ba711553144e303f6769/practice?questionId=6935ba921553144e303f676a |

## Problem

A large analytics company distributes a massive integer dataset across `k` workers (indexed from `0` to `k - 1`), where each worker can only access its own unsorted and evenly partitioned slice of the data.

Your task is to design a distributed algorithm to compute the ***mode* (most frequently occurring integer)** for the entire dataset, while ensuring that no worker ever receives all raw data and that network usage is minimized. In the event of a tie (multiple integers share the highest frequency), return the **smallest** such integer.

Workers must communicate exclusively via a provided API. Each worker's only way to exchange data is through message passing, not shared memory or direct data access.

Each worker can only communicate using the following API, provided by the `Worker` class:
```java
class Worker {

   /*
    * Sends a string-represented payload data to the specified worker asynchronously.
    * You should NOT modify this method.
    */
   public void sendAsyncMessage(int targetWorkerId, String payload) {...}

   /*
    * Receives a string-represented payload data from the worker's mailbox.
    * You should NOT modify this method.
    */
   public String receive() {...}
    ...
}
```

You may extend the `Worker` class as needed, and your task is to implement the `findMode()` method inside the `Cluster` class.
* `int findMode()`
  Starts the distributed algorithm you designed and returns the **global mode**. Only the worker with `workerId` equal to  `0` should output the result.

**Constraints:**

* 1 ≤ `k`≤ `$$10^3$$`
* 1 ≤ `data.size()` ≤ `$$10^6$$`
* All elements in `data` are within [`$$-10^9$$`, `$$10^9$$`]
* All message passing is reliable, and the input dataset is guaranteed to be non-empty.

**Example:**
>
> **Input:**
> ["Cluster", "findMode"]
> [[1, 2, 2, 3, 3, 3, 4, 4, 4, 4], 3], []]
>
> **Output:**
> [null, 4]
>
> **Explanation:**
> - `Cluster cluster = new Cluster([1, 2, 2, 3, 3, 3, 4, 4, 4, 4], 3);` // Initialize a cluster and split data 3 workers.
> - `cluster.findMode();` // Returns 4. Integer 4 appears most frequently (4 times) in the global dataset.

## 推荐算法

**先在各分片计数，再按数值分工汇总众数**

本题接口只要求众数。一个数可能在每个分片都排第二，合起来却排第一，所以不能只上传各片的众数。按数值取非负余数分配汇总节点，同一个数的频次才会汇到一起，最后只需比较各节点的优胜者。

总元素数 n，节点数 k，各片不同数的个数之和为 D。消息数 O(D + k²)，其中 k² 来自结束通知。按模拟邮箱实现，总平均时间 O(n + k²)，分片和邮箱空间 O(n + k²)。

## 伪代码

```text
把数据尽量均分给 k 个节点，各自在本片统计每个值的次数
每个节点对每个不同值 v 发送一次 (v, 次数)，收件人为 floorMod(v, k)
    发完后向每个节点各发一条 DONE
各节点按邮箱顺序累加收到的次数，收齐 k 条 DONE 才结束
    在负责的值中选次数最多、同次数时数值最小的一项，空组不选
除 0 号外的节点把候选项发给 0 号，空组也要发结束通知
0 号从自己的候选开始比较，收齐其余 k−1 条结束通知后返回全局众数
```

## Solution

```java
import java.util.*;

class Worker {
    private final int workerId;
    private final int k;
    private final List<Integer> localData;
    private final Cluster cluster;

    public Worker(int workerId, int k, List<Integer> localData, Cluster cluster) {
        this.workerId = workerId;
        this.k = k;
        this.localData = localData;
        this.cluster = cluster;
    }

    /*
     * Sends a string-represented payload data to the specified worker
     * asynchronously. You should NOT modify this method.
     */
    public void sendAsyncMessage(int targetWorkerId, String payload) {
        cluster.sendAsyncMessage(targetWorkerId, payload);
    }

    /*
     * Receives a string-represented payload data from the worker's mailbox. You
     * should NOT modify this method.
     */
    public String receive() {
        return cluster.receive(workerId);
    }

    public void scatterFreq() {
        Map<Integer, Integer> localFreq = new HashMap<>();
        for (int value : localData) {
            localFreq.put(value, localFreq.getOrDefault(value, 0) + 1);
        }

        // Send each (value, count) to its owner based on hash partition
        for (Map.Entry<Integer, Integer> entry : localFreq.entrySet()) {
            int value = entry.getKey();
            int count = entry.getValue();
            int owner = Math.floorMod(value, k);
            cluster.sendAsyncMessage(owner, "DATA " + value + " " + count);
        }

        // Send DONE to all workers to signal end of scatter
        for (int i = 0; i < k; i++) {
            cluster.sendAsyncMessage(i, "DONE");
        }
    }

    public long[] aggregateFreq() {
        Map<Integer, Long> ownedFreq = new HashMap<>();
        int done = 0;

        while (done < k) {
            String msg = cluster.receive(workerId);
            if (msg.startsWith("DATA")) {
                String[] parts = msg.split(" ");
                int value = Integer.parseInt(parts[1]);
                int count = Integer.parseInt(parts[2]);
                ownedFreq.put(value, ownedFreq.getOrDefault(value, 0L) + count);
            } else if (msg.equals("DONE")) {
                done++;
            }
        }

        if (ownedFreq.isEmpty()) {
            return null;
        }

        // Find local mode among owned values (smaller value wins ties)
        int bestValue = Integer.MAX_VALUE;
        long bestCount = 0;
        for (Map.Entry<Integer, Long> entry : ownedFreq.entrySet()) {
            int value = entry.getKey();
            long count = entry.getValue();
            if (count > bestCount || (count == bestCount && value < bestValue)) {
                bestValue = value;
                bestCount = count;
            }
        }

        return new long[] {bestValue, bestCount};
    }

    public void reportLocal(long[] localMode) {
        if (localMode != null) {
            cluster.sendAsyncMessage(0, "DATA " + (int) localMode[0] + " " + (int) localMode[1]);
        }
        cluster.sendAsyncMessage(0, "DONE");
    }

    public int gatherGlobal(long[] myLocalMode) {
        int bestValue = Integer.MAX_VALUE;
        long bestCount = 0;

        if (myLocalMode != null) {
            bestValue = (int) myLocalMode[0];
            bestCount = myLocalMode[1];
        }

        // Drain all messages sent to worker 0 during the gathering stage
        int done = 0;
        while (done < k - 1) {
            String msg = cluster.receive(workerId);
            if (msg.startsWith("DATA")) {
                String[] parts = msg.split(" ");
                int value = Integer.parseInt(parts[1]);
                long count = Long.parseLong(parts[2]);
                if (count > bestCount || (count == bestCount && value < bestValue)) {
                    bestValue = value;
                    bestCount = count;
                }
            } else if (msg.equals("DONE")) {
                done++;
            }
        }

        return bestValue;
    }
}

public class Cluster {
    private final Map<Integer, List<String>> mailboxes;
    private final Map<Integer, Integer> readIndices;

    private final int k;
    private final List<List<Integer>> shards;
    private final Worker[] workers;

    public Cluster(List<Integer> data, int k) {
        this.k = k;

        this.shards = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            shards.add(new ArrayList<>());
        }

        // Distribute data evenly across workers
        int totalSize = data.size();
        int baseSize = totalSize / k;
        int remainder = totalSize % k;

        int index = 0;
        for (int w = 0; w < k; w++) {
            int chunkSize = baseSize + (w < remainder ? 1 : 0);
            for (int j = 0; j < chunkSize; j++) {
                shards.get(w).add(data.get(index));
                index++;
            }
        }

        this.mailboxes = new HashMap<>();
        this.readIndices = new HashMap<>();
        for (int i = 0; i < k; i++) {
            mailboxes.put(i, new ArrayList<>());
            readIndices.put(i, 0);
        }

        this.workers = new Worker[k];
        for (int i = 0; i < k; i++) {
            workers[i] = new Worker(i, k, shards.get(i), this);
        }
    }

    public void sendAsyncMessage(int targetWorkerId, String payload) {
        mailboxes.get(targetWorkerId).add(payload);
    }

    public String receive(int workerId) {
        List<String> myMailbox = mailboxes.get(workerId);
        int idx = readIndices.get(workerId);
        if (idx < myMailbox.size()) {
            readIndices.put(workerId, idx + 1);
            return myMailbox.get(idx);
        }

        return "";
    }

    public int findMode() {
        // All workers scatter local frequencies to value owners
        for (int i = 0; i < k; i++) {
            workers[i].scatterFreq();
        }

        // All workers aggregate counts for their owned values
        long[][] localModes = new long[k][];
        for (int i = 0; i < k; i++) {
            localModes[i] = workers[i].aggregateFreq();
        }

        // Non-zero workers report their local mode to worker 0
        for (int i = 1; i < k; i++) {
            workers[i].reportLocal(localModes[i]);
        }

        // Worker 0 gathers and returns the global mode
        return workers[0].gatherGlobal(localModes[0]);
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        List<Integer> data = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 4, 4, 4);
        Cluster cluster = new Cluster(data, 3);
        System.out.println(cluster.findMode()); // Expected: 4
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        List<Integer> data = Arrays.asList(1, 2, 3, 1, 2, 3);
        Cluster cluster = new Cluster(data, 2);
        System.out.println(cluster.findMode()); // Expected: 1
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        List<Integer> data = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            data.add(7);
        }
        for (int i = 0; i < 50; i++) {
            data.add(3);
        }
        for (int i = 0; i < 30; i++) {
            data.add(11);
        }
        for (int i = 0; i < 20; i++) {
            data.add(5);
        }
        Cluster cluster = new Cluster(data, 10);
        System.out.println(cluster.findMode()); // Expected: 7
    }
}
```
