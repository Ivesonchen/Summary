# Write Disk Block With Cycle

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67730896dd9437f8aa275b03/practice?questionId=67730b5ddd9437f8aa275b04 |

## Problem

You are tasked with managing a set of `n` disk blocks. Each block can be written to a maximum of `maximumCycles` times. Implement a system that handles write operations following these rules:

- When a write operation occurs, select the block with the least remaining write cycles.
- If multiple blocks have the same number of remaining cycles, choose the block with the smallest id.
- If the selected block has remaining cycles, perform the write and decrement its remaining cycles by `1`.
- If all blocks are full (i.e., no remaining cycles), return `-1`.

Each block is identified by an integer id in the range `[0, n-1]`. Your function should return the id of the block that was written to for each write operation. If no blocks are available for writing, return `-1`.

**Constraints:**
- 1 <= `n` <= `$$10^5$$`
- 1 <= `maximumCycles` <= `$$10^9$$`
- The number of write operations will not exceed `$$10^6$$`.

**Example 1:**
> **Input:**
["WriteBlockManager", "write", "write", "write", "write", "write", "write", "write"]
[[3, 2], null, null, null, null, null, null, null]
>>
> **Output:**
[null, 0, 1, 2, 0, 1, 2, -1]
>
> **Explanation:**
> - `WriteBlockManager manager = new WriteBlockManager(3, 2);`  // Initialize 3 blocks with ids [0, 1, 2], each with 2 cycles.
> - `manager.write();`  // Write to block 0 (remaining cycles: 1)
> -  `manager.write();`  // Write to block 1 (remaining cycles: 1)
> -  `manager.write();`  // Write to block 2 (remaining cycles: 1)
> -  `manager.write();`  // Write to block 0 again (remaining cycles: 0)
> -  `manager.write();`  // Write to block 1 again (remaining cycles: 0)
> -  `manager.write();`  // Write to block 2 again (remaining cycles: 0)
> -  `manager.write();`  // All blocks are full; return -1

## 推荐算法

**按剩余次数降序、块号升序维护优先队列**

题面写的是剩余次数最少，但样例先写完一轮不同的块，Java 也优先取剩余次数最多的块。这里按样例分配。用完的块不再入队，队列为空就表示所有块都写满了。

块数为 n。初始次数相同且按编号升序插入，不需要上浮，初始化时间 O(n)。单次写入时间 O(log(n + 1))，空间 O(n)。

## 伪代码

```text
为每个块登记相同的剩余次数，按编号从小到大入堆
收到写入请求时，若堆为空就返回 −1
    取出剩余次数最多的块，并列时选编号最小的块
    将它的剩余次数减 1
    若还有剩余次数，就按新次数放回堆
    返回本次写入的块号
```

## Solution

```java
import java.util.*;
import java.math.*;

class Block {
    int id;
    int remainingCycles;

    Block(int id, int remainingCycles) {
        this.id = id;
        this.remainingCycles = remainingCycles;
    }
}

public class WriteBlockManager {
    private PriorityQueue<Block> blockQueue;

    public WriteBlockManager(int n, int maximumCycles) {
        blockQueue = new PriorityQueue<>((a, b) -> {
            if (a.remainingCycles == b.remainingCycles) {
                return a.id - b.id;
            }
            return b.remainingCycles - a.remainingCycles;
        }); // Max heap
        for (int i = 0; i < n; i++) {
            blockQueue.add(new Block(i, maximumCycles));
        }
    }

    public int write() {
        if (blockQueue.isEmpty()) {
            return -1;
        }
        Block block = blockQueue.poll();
        block.remainingCycles--;
        if (block.remainingCycles > 0) {
            blockQueue.add(block);
        }
        return block.id;
    }
}
```

## Signature

```java
public int write()
```

## Test cases

**Case 1**

```
# WriteBlockManager
Input:    arg0 = 3
Input:    arg1 = 2
Expected: null
# write
Expected: 0
# write
Expected: 1
# write
Expected: 2
# write
Expected: 0
# write
Expected: 1
# write
Expected: 2
# write
Expected: -1
```

**Case 2**

```
# WriteBlockManager
Input:    arg0 = 4
Input:    arg1 = 3
Expected: null
# write
Expected: 0
# write
Expected: 1
# write
Expected: 2
# write
Expected: 3
# write
Expected: 0
# write
Expected: 1
# write
Expected: 2
# write
Expected: 3
# write
Expected: 0
```

**Case 3**

```
# WriteBlockManager
Input:    arg0 = 1
Input:    arg1 = 1
Expected: null
# write
Expected: 0
# write
Expected: -1
# write
Expected: -1
```
