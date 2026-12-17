# Subarray-First Iterator

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | EASY |
| Topics | ARRAY, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/677be9f75cbaff553b53b067/practice?questionId=677bf4df5cbaff553b53b068 |

## Problem

Given two integer arrays, `a` and `b`. Design a custom iterator that iterates through the elements in the following order:
1. First, yield all elements from array `b` in their original order.
2. Then, yield the remaining elements from array `a` that are not present in array `b`, maintaining their original order from `a`.

Note that
- All elements from `b` are prioritized and appear first in the iteration.
- The relative order of elements from both arrays is preserved.

**Constraints:**
- `$$1 \leq \text{a.length} \leq 10^5$$`
- `$$1 \leq \text{b.length} \leq a.length$$`
- `$$0 \leq \text{a[i]}, \text{b[i]} \leq 10^9$$`

**Example 1:**
> **Input:** a = [1, 2, 3, 4, 5], b = [3, 5]
**Output:** [3, 5, 1, 2, 4]
**Explanation:** The iterator first outputs 3 and 5 from `b`, then yields the remaining elements of `a` [1, 2, 4].

**Example 2:**
> **Input:** a = [10, 20, 30, 40], b = [20, 50]
**Output:** [20, 50, 10, 30, 40]

**Example 3:**
> **Input:** a = [7, 8, 9], b = [1, 2, 3]
**Output:** [1, 2, 3, 7, 8, 9]

## 推荐算法

**先遍历 b，再用成员集合过滤 a**

b 的顺序和重复次数都要保留，集合只是用来判断 a 中的值要不要跳过。两个下标分别指向各自未消费的部分，因此反复询问 hasNext 也不会提前取走一个本应返回的数。

a、b 长度分别为 n、m。初始化平均时间 O(m)，一次检查或取值最坏可跳过 O(n) 项，完整迭代平均时间 O(n + m)，额外空间 O(m)。

## 伪代码

```text
保存两个数组，各自下标置零，用 b 的所有值建集合
询问是否还有元素时，若 b 尚未读完，直接返回真
    否则在 a 中跳过所有属于集合的连续元素，停在第一个可返回的位置
    返回 a 的下标是否仍在范围内
取下一个元素时，优先返回 b 的当前值并推进它的下标
    b 耗尽后顺次取出 a 的值，直到找到不在集合中的值并返回
    若两个数组都耗尽，抛出 NoSuchElementException
```

## Solution

```java
import java.util.*;

class Solution implements Iterator<Integer> {

    private int[] a;
    private int[] b;
    private int indexB;
    private int indexA;
    private HashSet<Integer> setB;

    public Solution(int[] a, int[] b) {
        this.a = a;
        this.b = b;
        this.indexB = 0;
        this.indexA = 0;
        this.setB = new HashSet<>();
        // Pre-process array b into a HashSet for O(1) lookups
        for (int val : b) {
            setB.add(val);
        }
    }

    @Override
    public boolean hasNext() {
        if (indexB < b.length) {
            // There are still elements left in array b
            return true;
        }
        // Skip elements in array a that are already in setB to avoid duplicates
        while (indexA < a.length) {
            if (!setB.contains(a[indexA])) {
                return true;
            } else {
                indexA++;
            }
        }
        // No more elements to iterate
        return false;
    }

    @Override
    public Integer next() {
        if (indexB < b.length) {
            // Return the next element from array b
            return b[indexB++];
        }
        // Return the next element from array a that is not in setB
        while (indexA < a.length) {
            int val = a[indexA++];
            if (!setB.contains(val)) {
                return val;
            }
        }
        // If no more elements are available, throw an exception
        throw new NoSuchElementException();
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 4, 5};
        int[] b1 = {3, 5};
        Solution iter1 = new Solution(a1, b1);
        System.out.print("Test Case 1: ");
        while (iter1.hasNext()) {
            System.out.print(iter1.next() + " ");
        }
        System.out.println(); // Expected output: 3 5 1 2 4

        int[] a2 = {10, 20, 30, 40};
        int[] b2 = {20, 50};
        Solution iter2 = new Solution(a2, b2);
        System.out.print("Test Case 2: ");
        while (iter2.hasNext()) {
            System.out.print(iter2.next() + " ");
        }
        System.out.println(); // Expected output: 20 50 10 30 40

        int[] a3 = {7, 8, 9};
        int[] b3 = {1, 2, 3};
        Solution iter3 = new Solution(a3, b3);
        System.out.print("Test Case 3: ");
        while (iter3.hasNext()) {
            System.out.print(iter3.next() + " ");
        }
        System.out.println(); // Expected output: 1 2 3 7 8 9

        int[] a4 = {1, 1, 2, 2};
        int[] b4 = {2, 2};
        Solution iter4 = new Solution(a4, b4);
        System.out.print("Test Case 4: ");
        while (iter4.hasNext()) {
            System.out.print(iter4.next() + " ");
        }
        System.out.println(); // Expected output: 2 2 1 1
    }
}
```

## Test cases

**Case 1**

```
Input:    arg0 = [1, 2, 3, 4, 5]
Input:    arg1 = [3, 5]
Expected: [3, 5, 1, 2, 4]
```

**Case 2**

```
Input:    arg0 = [10, 20, 30, 40]
Input:    arg1 = [20, 40]
Expected: [20, 40, 10, 30]
```

**Case 3**

```
Input:    arg0 = [7, 8, 9]
Input:    arg1 = [1, 2, 3]
Expected: [1, 2, 3, 7, 8, 9]
```

**Case 4**

```
Input:    arg0 = [1, 1, 2, 2]
Input:    arg1 = [2, 2]
Expected: [2, 2, 1, 1]
```
