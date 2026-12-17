# Organize Books to Shelves

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/677de4ed052a260e01657069/practice?questionId=677de8b2052a260e0165706a |

## Problem

A head librarian is implementing a new system to organize incoming book shipments onto shelves. There are `numShelves` shelves numbered from `0` to `numShelves - 1`, and initially, every shelf is empty (0 books).

The library receives a batch of books to be shelved one by one. For the `$$i^{\text{th}}$$` book in the sequence, there is a restriction `limit[i]`. This book must be placed on the shelf with the **minimum number of books** currently on it, considering only the shelves from index `0` to `limit[i] - 1`.

If there are multiple shelves within that range having the same minimum number of books, the librarian chooses the shelf with the **smallest index**.

Given `numShelves` and the array `limit`, find the shelf index assigned to every book in the shipment.

> **Input:** numShelves = 5, limit = [3, 2, 3, 2, 4]
> **Output:** [0, 1, 2, 0, 3]
> **Explanation:**
> | Book Limit | Shelf Counts (Current) | Assigned To | Remarks |
> | --- | --- | --- | --- |
> | **3** | [0, 0, 0, 0, 0] | 0 | Look at shelves 0 to 2. All have 0 books. Tie-break: choose the lowest index 0. |
> | **2** | [1, 0, 0, 0, 0] | 1 | Look at shelves 0 to 1. Shelf 1 has 0 books (min). Shelf 0 has 1. Choose 1. |
> | **3** | [1, 1, 0, 0, 0] | 2 | Look at shelves 0 to 2. Shelf 2 has 0 books. Choose 2. |
> | **2** | [1, 1, 1, 0, 0] | 0 | Look at shelves 0 to 1. Both have 1 book. Tie-break: choose the lowest index 0. |
> | **4** | [2, 1, 1, 0, 0] | 3 | Look at shelves 0 to 3. Shelf 3 has 0 books. Choose 3. |

**Example 2**

> **Input:** numShelves = 3, limit = [2, 1, 3, 2, 2]
> **Output:** [0, 0, 1, 1, 0]

**Example 3**

> **Input:** numShelves = 5, limit = [4, 3, 5, 1, 4, 5]
> **Output:** [0, 1, 2, 0, 3, 4]

**Constraints:**
- 1 ≤ `numShelves` ≤ `$$10^5$$`
- 1 ≤ `limit.length` ≤ `$$10^5$$`
- 1 ≤ `limit[i]` ≤ `numShelves`

## 推荐算法

**线段树维护每段书架中最合适的编号**

每本书只允许放在一个前缀内，用全局堆会反复取出又放回不合格的书架。把每段的最优书架记在树上，合并两段时只比较两个候选。先看书少的，再看编号小的。

设 s 是书架数，n 是书数。建树和分配总时间 O(s + n log(s + 1))，额外空间 O(s)，结果占 O(n)。

## 伪代码

```text
每个叶子放一个书架编号，所有书架的初始书数都为 0
从下向上建树，父节点保存两个孩子中书更少、同数时编号更小的那个
按顺序分配每本书：
    把允许的范围 [0, limit) 拆成树上互不重叠的区间
    比较各区间的最佳候选，得到本书的书架编号并记入答案
    给选中书架的书数加一，沿父节点一路更新到根
返回分配顺序
```

## Solution

```java
class Solution {
    public int[] assignShelves(int numShelves, int[] limits) {
        int[] books = new int[numShelves];
        int[] tree = new int[2 * numShelves];
        for (int i = 0; i < numShelves; i++) tree[numShelves + i] = i;
        for (int i = numShelves - 1; i > 0; i--) {
            tree[i] = better(tree[2 * i], tree[2 * i + 1], books);
        }
        int[] result = new int[limits.length];
        for (int i = 0; i < limits.length; i++) {
            int left = numShelves, right = numShelves + limits[i], best = 0;
            while (left < right) {
                if ((left & 1) != 0) best = better(best, tree[left++], books);
                if ((right & 1) != 0) best = better(best, tree[--right], books);
                left /= 2;
                right /= 2;
            }
            result[i] = best;
            books[best]++;
            for (int j = (numShelves + best) / 2; j > 0; j /= 2) {
                tree[j] = better(tree[2 * j], tree[2 * j + 1], books);
            }
        }
        return result;
    }

    private int better(int a, int b, int[] books) {
        if (books[a] != books[b]) return books[a] < books[b] ? a : b;
        return Math.min(a, b);
    }
}
```

## Signature

```java
public int[] assignShelves(int numServers, int[] requests)
```

## Test cases

**Case 1**

```
Input:    numServers = 4
Input:    requests = [3, 2, 3, 2, 4]
Expected: [0, 1, 2, 0, 3]
```

**Case 2**

```
Input:    numServers = 3
Input:    requests = [2, 1, 3, 2, 2]
Expected: [0, 0, 1, 1, 0]
```

**Case 3**

```
Input:    numServers = 5
Input:    requests = [4, 3, 5, 1, 4, 5]
Expected: [0, 1, 2, 0, 3, 4]
```

**Case 4**

```
Input:    numServers = 6
Input:    requests = [3, 6, 2, 5, 4, 3, 6]
Expected: [0, 1, 0, 2, 3, 1, 4]
```

**Case 5**

```
Input:    numServers = 4
Input:    requests = [2, 2, 2, 2, 2, 2]
Expected: [0, 1, 0, 1, 0, 1]
```
