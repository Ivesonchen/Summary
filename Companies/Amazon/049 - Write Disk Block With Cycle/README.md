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
