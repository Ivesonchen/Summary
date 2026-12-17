# Flatten 2D Array With Remove

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | DESIGN, ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68dd920dfb98b196fa540557/practice?questionId=68dd9212fb98b196fa540558 |

## Problem

*(This question is a variation of the LeetCode question [251. Flatten 2D Vector](https://leetcode.com/problems/flatten-2d-vector/). If you haven't completed that question yet, it is recommended to solve it first.)*

Design an iterator to flatten a 2D vector so that all its integers can be accessed sequentially, row by row. In addition to standard iteration, the iterator must support **removing the last returned element** and provide access to the snapshot of the current vector state after any number of removals.

Implement the `Vector2D` class:

* `Vector2D(List<List<Integer>> vec2d)`
  Initializes the iterator with a 2D vector `vec2d`.

* `int next()`
  Returns the next integer in the flattened sequence.

* `boolean hasNext()`
  Returns `true` if there is at least one more integer left to return, otherwise `false`.

* `void remove()`
  Removes the last element returned by `next()` from the underlying 2D vector.

* `List<List<Integer>> getVectorSnapshot()`
Returns a **snapshot** of the current internal 2D vector, accurately reflecting all previous `remove()` operations up to this moment. Both the outer list and each nested list should maintain their original order, but any elements deleted by `remove()` are omitted.

**Constraints:**

* `$$1$$` ≤ total number of integers ≤ `$$1000$$`
* `$$0$$` ≤ `vec2d.size()` ≤ `$$1,000$$`
* `$$0$$` ≤ `vec2d[i].size()` ≤ `$$1,000$$`
* All integers in `vec2d` are in the range of a 32-bit signed integer.

**Example:**

> **Input:**
> ["Vector2D", "hasNext", "next", "hasNext", "next", "remove", "getVectorSnapshot", "hasNext", "next", "hasNext", "next", "hasNext"]
> [[[[1, 2], [3, 4]]], [], [], [], [], [], [], [], [], [], [], []]
>
> **Output:**
> [null, true, 1, true, 2, null, [[1], [3, 4]], true, 3, true, 4, false]
>
> **Explanation:**
>
> * `Vector2D it = new Vector2D([[1, 2], [3, 4]]);`
> * `it.hasNext();`         // Returns true.
> * `it.next();`            // Returns 1.
> * `it.hasNext();`         // Returns true.
> * `it.next();`            // Returns 2.
> * `it.remove();`          // Removes 2 from the current state.
> * `it.getVectorSnapshot();` // Returns [[1], [3, 4]]. The vector now excludes the removed element.
> * `it.hasNext();`         // Returns true.
> * `it.next();`            // Returns 3.
> * `it.hasNext();`         // Returns true.
> * `it.next();`            // Returns 4.
> * `it.hasNext();`         // Returns false.

## 推荐算法

**用两个坐标分开记录“接下来读哪格”和“刚才读了哪格”**

读完一行的末尾时，下一次读取位置可能已经跨过多个空行。删除必须针对上一次返回的位置，而非当前游标。只有在同一行发生左移时才需要回退列号，并且每次读取最多删除一次。

设有 R 行、N 个元素。复制与快照时间 O(R + N)，hasNext 时间 O(1)，连续读取总时间 O(R + N)，单次删除最多移动一行的元素。内部空间 O(R + N)。

## 伪代码

```text
复制各行，游标指向首个非空位置，暂不允许删除
查询是否还有下一项，只需判断游标是否仍在行范围内
读取时若已结束就报错，否则记住当前位置和值
    列号加一，跳过耗尽的行和空行，允许删除刚才返回的项
删除时，若没有可删项就结束；否则在记录的位置删除
    若游标还在被删除的那一行，列号退一格以免漏读
    再次对齐游标并取消删除资格
请求快照时复制每一行，保留空行
```

## Solution

```java
import java.util.*;

public class Vector2D {
    private final List<List<Integer>> vec;
    private int row = 0, col = 0;
    private int lastRow = -1, lastCol = -1;
    private boolean canRemove = false; // ensure at most one remove per next

    public Vector2D(List<List<Integer>> vec2d) {
        // deep copy
        vec = new ArrayList<>(vec2d.size());
        for (List<Integer> r : vec2d)
            vec.add(new ArrayList<>(r));
        advance();
    }

    public int next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more elements to iterate.");
        }

        int val = vec.get(row).get(col);
        lastRow = row;
        lastCol = col;

        col++;
        advance();

        canRemove = true;
        return val;
    }

    public boolean hasNext() {
        return row < vec.size();
    }

    public void remove() {
        if (!canRemove)
            return;
        vec.get(lastRow).remove(lastCol);
        if (row == lastRow && lastCol < col)
            col--;
        advance();
        canRemove = false;
    }

    public List<List<Integer>> getVectorSnapshot() {
        List<List<Integer>> snapshot = new ArrayList<List<Integer>>();
        for (List<Integer> row : vec) {
            snapshot.add(new ArrayList<Integer>(row));
        }
        return snapshot;
    }

    private void advance() {
        while (row < vec.size() && col >= vec.get(row).size()) {
            row++;
            col = 0;
        }
    }
}
```

## Signature

```java
public int next()
public boolean hasNext()
public void remove()
public List<List<Integer>> getVectorSnapshot()
```

## Test cases

**Case 1**

```
# Vector2D
Input:    arg0 = [[1, 2], [3, 4]]
Expected: null
# hasNext
Expected: true
# next
Expected: 1
# hasNext
Expected: true
# next
Expected: 2
# remove
Expected: null
# getVectorSnapshot
Expected: [[1], [3, 4]]
# hasNext
Expected: true
# next
Expected: 3
# hasNext
Expected: true
# next
Expected: 4
# hasNext
Expected: false
```

**Case 2**

```
# Vector2D
Input:    arg0 = [[1, 2], [3]]
Expected: null
# hasNext
Expected: true
# next
Expected: 1
# hasNext
Expected: true
# next
Expected: 2
# hasNext
Expected: true
# next
Expected: 3
# hasNext
Expected: false
```

**Case 3**

```
# Vector2D
Input:    arg0 = [[], [1, 2, 3], [], [4, 5], [], [6]]
Expected: null
# hasNext
Expected: true
# next
Expected: 1
# hasNext
Expected: true
# next
Expected: 2
# remove
Expected: null
# getVectorSnapshot
Expected: [[], [1, 3], [], [4, 5], [], [6]]
# hasNext
Expected: true
# next
Expected: 3
# hasNext
Expected: true
# next
Expected: 4
# hasNext
Expected: true
# next
Expected: 5
# remove
Expected: null
# getVectorSnapshot
Expected: [[], [1, 3], [], [4], [], [6]]
# hasNext
Expected: true
# next
Expected: 6
# hasNext
Expected: false
```

**Case 4**

```
# Vector2D
Input:    arg0 = [[7]]
Expected: null
# hasNext
Expected: true
# next
Expected: 7
# remove
Expected: null
# getVectorSnapshot
Expected: [[]]
# hasNext
Expected: false
```
