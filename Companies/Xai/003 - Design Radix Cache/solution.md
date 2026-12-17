# Design Radix Cache

| Field | Value |
| --- | --- |
| Company | Xai |
| Difficulty | HARD |
| Topics | TRIE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/xai/coding-questions/695d647b68e2c0dd046c4af1/practice?questionId=695d73139c1c1f40daea737f |

## Problem

A [radix tree](https://en.wikipedia.org/wiki/Radix_tree) is a compact data structure built on top of a compressed prefix tree, designed for efficient storage and retrieval of integer sequences with shared prefixes. By merging common prefixes into shared nodes, it reduces memory usage while supporting fast exact sequence lookups.

Design a data structure called `RadixCache` to store and query sequences of integers using a radix tree. In this structure, common prefixes among inserted sequences are merged and stored as compressed nodes, enabling efficient storage and search even when the cache contains a large number of sequences with shared prefixes.

Implement the `RadixCache` class:

* `RadixCache()`
  Initializes an empty radix cache.

* `void insert(List<Integer> sequence)`
  Inserts the sequence `sequence` into the cache.
* `boolean exists(List<Integer> sequence)`
  Returns `true` if and only if the **exact** sequence `sequence` was previously inserted; otherwise, returns `false`.
  - Only the full sequence matches are valid; a prefix of an inserted sequence does **not** count as existing.

**Constraints:**

* All values in `sequence` are integers.
* 1 ≤ `sequence.length` ≤ 10⁴
* The total number of inserted sequences is less than 10⁵.
* The sum of lengths of all inserted sequences is less than 10⁶.
* Inserting the same sequence multiple times does not affect the result.

**Example:**
> **Input:**
> ["RadixCache", "insert", "insert", "insert", "exists", "exists", "exists", "exists", "exists"]
> [[], [1, 2, 3], [1, 2, 4], [5, 6], [1, 2, 3], [1, 2, 4], [5, 6], [1, 2], [1, 2, 5]]
>
> **Output:**
> [null, null, null, null, true, true, true, false, false]
>
> **Explanation:**
>
> * `RadixCache cache = new RadixCache();`
> * `cache.insert([1, 2, 3]);`
> * `cache.insert([1, 2, 4]);`
> * `cache.insert([5, 6]);`
> * `cache.exists([1, 2, 3]);` // Returns true.
> * `cache.exists([1, 2, 4]);` // Returns true.
> * `cache.exists([5, 6]);` // Returns true.
> * `cache.exists([1, 2]);` // Returns false. [1, 2] is only a prefix, not a fully inserted sequence.
> * `cache.exists([1, 2, 5]);` // Returns false.
>
>```
>Root
>├── [1, 2] → Compressed Prefix
>│   ├── [3] → Leaf
>│   └── [4] → Leaf
>└── [5, 6] → Leaf
>```

## 推荐算法

**压缩前缀树按公共前缀拆边，用结束标记做精确查询**

一段没有分叉的整数可以共用一个数组标签，按首元素就能找到唯一候选分支。新序列若在标签中间结束或分叉，就要拆出公共部分。路径存在不等于整个序列已插入，因此节点还要记录是否为终点。

本次序列长 L，拆分时复制的旧标签长 B，不拆时为 0，已插入总长度 S。列表可随机访问时，插入平均时间 O(L + B)，查询平均时间 O(L)，树占空间 O(S)，查询额外空间 O(1)。

## 伪代码

```text
建立空标签根节点，每个节点按子标签的首个整数索引孩子
插入非空序列时，从根和首个未消费元素开始
    若找不到孩子，将全部余段做成带结束标记的叶子
    若整个子标签匹配，消耗它并继续下降，刚好用尽时标记当前节点为终点
    若只匹配了标签的一部分，拆出公共前缀作为中间节点
        原孩子改用旧后缀挂回去，保留原来的终点标记和分支
        新序列若已用尽就标记中间节点，否则把新后缀挂成终点叶子
查询时拒绝空序列，从根沿首整数索引逐段核对标签
    缺分支、任一元素不同或序列停在标签中间都返回假
    恰好用尽时，返回所在节点的结束标记
```

## Solution

```java
import java.util.*;
import java.math.*;

class CacheNode {
    int[] label;
    boolean isEnd;
    Map<Integer, CacheNode> next;

    CacheNode(int[] label) {
        this.label = label;
        this.isEnd = false;
        this.next = new HashMap<>();
    }
}

public class RadixCache {
    private CacheNode root;

    public RadixCache() {
        this.root = new CacheNode(new int[0]);
    }

    public void insert(List<Integer> sequence) {
        if (sequence == null || sequence.isEmpty()) {
            return;
        }

        CacheNode current = root;
        int index = 0;

        while (index < sequence.size()) {
            int firstKey = sequence.get(index);
            CacheNode child = current.next.get(firstKey);

            if (child == null) {
                CacheNode leaf = new CacheNode(getRemainingArray(sequence, index));
                leaf.isEnd = true;
                current.next.put(firstKey, leaf);
                return;
            }

            int lcp = 0; // Longest common prefix
            int remaining = sequence.size() - index;
            while (lcp < child.label.length && lcp < remaining && child.label[lcp] == sequence.get(index + lcp)) {
                lcp = lcp + 1;
            }

            if (lcp == child.label.length) {
                current = child;
                index = index + lcp;
            } else {
                splitNode(current, firstKey, child, lcp, sequence, index);
                return;
            }
        }

        current.isEnd = true;
    }

    // Split node at lcpLen and insert the remaining sequence parts
    private void splitNode(CacheNode parent, int firstKey, CacheNode child, int lcpLen, List<Integer> sequence,
            int seqIndex) {
        int[] oldLabel = child.label;

        int[] commonLabel = Arrays.copyOfRange(oldLabel, 0, lcpLen);
        int[] oldRemainder = Arrays.copyOfRange(oldLabel, lcpLen, oldLabel.length);

        CacheNode split = new CacheNode(commonLabel);
        parent.next.put(firstKey, split);

        child.label = oldRemainder;
        split.next.put(oldRemainder[0], child);

        int newSeqIndex = seqIndex + lcpLen;
        if (newSeqIndex == sequence.size()) {
            split.isEnd = true;
        } else {
            int[] newRemainder = getRemainingArray(sequence, newSeqIndex);
            CacheNode newNode = new CacheNode(newRemainder);
            newNode.isEnd = true;
            split.next.put(newRemainder[0], newNode);
        }
    }

    public boolean exists(List<Integer> sequence) {
        if (sequence == null || sequence.isEmpty()) {
            return false;
        }

        CacheNode current = root;
        int index = 0;

        while (index < sequence.size()) {
            int firstKey = sequence.get(index);

            CacheNode child = current.next.get(firstKey);
            if (child == null) {
                return false;
            }

            // Check if remaining sequence matches child label
            if (sequence.size() - index < child.label.length) {
                return false;
            }
            for (int i = 0; i < child.label.length; i++) {
                if (child.label[i] != sequence.get(index + i)) {
                    return false;
                }
            }

            current = child;
            index = index + child.label.length;
        }

        return current.isEnd;
    }

    private int[] getRemainingArray(List<Integer> sequence, int index) {
        int[] arr = new int[sequence.size() - index];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sequence.get(index + i);
        }
        return arr;
    }
}
```

## Signature

```java
public void insert(List<Integer> sequence)
public boolean exists(List<Integer> sequence)
```

## Test cases

**Case 1**

```
# RadixCache
Expected: null
# insert
Input:    sequence = [1, 2, 3]
Expected: null
# insert
Input:    sequence = [1, 2, 4]
Expected: null
# insert
Input:    sequence = [5, 6]
Expected: null
# exists
Input:    sequence = [1, 2, 3]
Expected: true
# exists
Input:    sequence = [1, 2, 4]
Expected: true
# exists
Input:    sequence = [5, 6]
Expected: true
# exists
Input:    sequence = [1, 2]
Expected: false
# exists
Input:    sequence = [1, 2, 5]
Expected: false
```

**Case 2**

```
# RadixCache
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 9, 11]
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 12]
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 5, 6, 13]
Expected: null
# insert
Input:    sequence = [1, 2, 3, 4, 14]
Expected: null
# insert
Input:    sequence = [1, 2, 15]
Expected: null
# exists
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Expected: true
# exists
Input:    sequence = [1, 2, 3, 4, 5, 6, 7, 8, 9]
Expected: false
# exists
Input:    sequence = [1, 2, 15]
Expected: true
# exists
Input:    sequence = [1, 2, 3, 4, 5, 6, 13]
Expected: true
# exists
Input:    sequence = [1, 2, 3, 4]
Expected: false
```

**Case 3**

```
# RadixCache
Expected: null
# insert
Input:    sequence = [1, 2, 3]
Expected: null
# insert
Input:    sequence = [1, 2, 3]
Expected: null
# insert
Input:    sequence = [1, 2, 3]
Expected: null
# exists
Input:    sequence = [1, 2, 3]
Expected: true
# insert
Input:    sequence = [5, 6]
Expected: null
# exists
Input:    sequence = [5, 6]
Expected: true
# exists
Input:    sequence = [1, 2]
Expected: false
```
