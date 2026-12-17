# Warehouse Package Allocation

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | ARRAY, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/699926b86e73e4abccc9a375/practice?questionId=699926ca6e73e4abccc9a376 |

## Problem

A logistics company operates a network of fulfillment centers, each with a fixed package-handling capacity. Packages arrive as a stream of daily operations and must be assigned to centers in a round-robin fashion.

You are given `centerCapacity`, an integer array where `centerCapacity[i]` is the **maximum** number of packages center `i` can handle, and `dailyLog`, a string array of operations where each entry is either `"PACKAGE"` (a package needs to be assigned) or `"CLOSURE i"` (center `i` is **permanently** closed).

Packages are assigned in round-robin order starting from center `0`. When assigning a package, skip any center that is closed or already at capacity. If a complete round-robin cycle finds **no** available center (all non-closed centers are full), a **reset** occurs: all non-closed centers have their current load cleared back to `0`, and assignment restarts from center `0`. Closed centers remain closed after a reset.

Return the index of the center that handled the **most** packages in total across all rounds. If multiple centers are tied, return the **largest** such index.

**Constraints:**

- 1 ≤ `centerCapacity.length` ≤ `$$10^4$$`
- 1 ≤ `dailyLog.length` ≤ `$$10^5$$`
- `centerCapacity[i]` ≥ 1
- All `CLOSURE i` entries reference valid indices in range [0, `centerCapacity.length` - 1]
- Each center is closed at most once
- At least one center is never closed

**Example 1:**

> **Input:** centerCapacity = [1, 2, 1, 2, 1], dailyLog = ["PACKAGE", "PACKAGE", "CLOSURE 2", "PACKAGE", "CLOSURE 3", "PACKAGE", "PACKAGE"]
> **Output:** 1
> **Explanation:**
>
> - The first two packages are assigned to centers 0 and 1. Center 2 is then permanently closed.
> - The next package goes to center 3 (center 2 is skipped). Center 3 is then permanently closed.
> - The next package goes to center 4. For the final package, center 0 is full (1/1), so it is skipped; center 1 still has room (1/2) and receives the package.
> - Final totals: center 0 → 1, center 1 → 2, center 4 → 1. The maximum is 2 at index 1.

**Example 2:**

> **Input:** centerCapacity = [3], dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE"]
> **Output:** 0

**Example 3:**

> **Input:** centerCapacity = [1, 1], dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE"]
> **Output:** 0

## 推荐算法

**用轮转指针分配包裹，分开记本轮负载和历史总量**

本轮负载决定还能不能接包裹，历史总量决定最后谁最忙。只有完整找过一圈仍无可用中心，才能清空未关闭中心的本轮负载。关闭不会抹去已经处理的包裹，也不会因重置而撤销。

中心数 n，日志数 q，其中有 p 个包裹。关闭一次时间 O(1)，分配一个最坏 O(n)，总时间 O(n + q + pn)，空间 O(n)。

## 伪代码

```text
把轮转指针设为 0，各中心的本轮负载和累计量清零
按顺序读取日志，遇到 CLOSURE 就永久标记指定中心关闭
遇到 PACKAGE，从指针起至多查一圈，选第一个未关闭且未满的中心
    若没找到，清空所有未关闭中心的本轮负载，从 0 重新查找
    给选中中心的两种计数各加 1，指针移到它的下一位，越过末尾就回到 0
最后从小到大遍历全部编号，累计量大于或等于当前最大值就替换答案
返回累计量最大者的编号，并列时取最大编号
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findBusiestCenter(int[] centerCapacity, String[] dailyLog) {
        int n = centerCapacity.length;
        int[] currentLoad = new int[n];
        int[] totalHandled = new int[n];
        boolean[] closed = new boolean[n];
        int pointer = 0;

        for (String entry : dailyLog) {
            if (entry.startsWith("CLOSURE")) {
                int idx = Integer.parseInt(entry.split(" ")[1]);
                closed[idx] = true;
            } else {
                // Assign PACKAGE to the next available center
                int assigned = assignPackage(n, currentLoad, centerCapacity, closed, pointer);

                if (assigned == -1) {
                    // Reset: all non-closed centers are full
                    for (int i = 0; i < n; i++) {
                        if (!closed[i]) {
                            currentLoad[i] = 0;
                        }
                    }
                    pointer = 0;
                    assigned = assignPackage(n, currentLoad, centerCapacity, closed, pointer);
                }

                totalHandled[assigned] = totalHandled[assigned] + 1;
                currentLoad[assigned] = currentLoad[assigned] + 1;
                // Advance pointer past the assigned center
                pointer = (assigned + 1) % n;
            }
        }

        // Find center with max total, return largest index on tie
        int maxHandled = 0;
        int result = 0;
        for (int i = 0; i < n; i++) {
            if (totalHandled[i] >= maxHandled) {
                maxHandled = totalHandled[i];
                result = i;
            }
        }

        return result;
    }

    private int assignPackage(int n, int[] currentLoad, int[] centerCapacity, boolean[] closed, int startPointer) {
        for (int step = 0; step < n; step++) {
            int idx = (startPointer + step) % n;
            if (!closed[idx] && currentLoad[idx] < centerCapacity[idx]) {
                return idx;
            }
        }
        return -1;
    }

}
```

## Signature

```java
public int findBusiestCenter(int[] centerCapacity, String[] dailyLog)
```

## Test cases

**Case 1**

```
Input:    centerCapacity = [1, 2, 1, 2, 1]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "CLOSURE 2", "PACKAGE", "CLOSURE 3", "PACKAGE", "PACKAGE"]
Expected: 1
```

**Case 2**

```
Input:    centerCapacity = [3]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE"]
Expected: 0
```

**Case 3**

```
Input:    centerCapacity = [1, 1]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE"]
Expected: 0
```

**Case 4**

```
Input:    centerCapacity = [2, 2, 2]
Input:    dailyLog = ["CLOSURE 0", "CLOSURE 1", "PACKAGE", "PACKAGE"]
Expected: 2
```

**Case 5**

```
Input:    centerCapacity = [2, 2]
Input:    dailyLog = ["PACKAGE", "PACKAGE"]
Expected: 1
```

**Case 6**

```
Input:    centerCapacity = [1, 1, 1]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE", "CLOSURE 0", "PACKAGE"]
Expected: 1
```

**Case 7**

```
Input:    centerCapacity = [5, 5, 5]
Input:    dailyLog = ["CLOSURE 0", "CLOSURE 2", "PACKAGE", "PACKAGE", "PACKAGE"]
Expected: 1
```

**Case 8**

```
Input:    centerCapacity = [1, 1]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "CLOSURE 0", "PACKAGE", "PACKAGE"]
Expected: 1
```
