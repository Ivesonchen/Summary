# Count Reversing Triples

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/67840acad0faf7ec64cc3ada/practice?questionId=67840e27d0faf7ec64cc3adb |

## Problem

*(This question is a variation of the LeetCode question [334. Increasing Triplet Subsequence](https://leetcode.com/problems/increasing-triplet-subsequence/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an integer array `nums`, count the number of triplets `(i, j, k)` such that `i < j < k`, and `nums[i] > nums[j] > nums[k]`. Return the total count of such triplets.

**Constraints:**
- 0 ≤ `nums.length` ≤ `$$10^4$$ `
- `$$-10^5$$` ≤ `nums[i]` ≤ `$$10^5$$`

**Example 1:**
> **Input:** nums = [4, 1, 5, 3, 2]
**Output:** 2
**Explanation:** Only subarray [4, 3, 2] and [5, 3, 2] meet the requirement above.

**Example 2:**
> **Input:** nums = [5, 4, 3, 2, 1]
**Output:** 10

**Example 3:**
> **Input:** nums = [2, 4, 1, 3, 5]
**Output:** 0

## 推荐算法

**固定中间位置，用树状数组统计两边的合法选择**

每个严格递减三元组只有一个中间下标。对位置 j，左边更大的数和右边更小的数可以任意搭配，所以贡献是两者数量的乘积。把相等值映射到相同排名，查询时排除相等值。长数组的答案可能超过 int，需要完整计数时调用 countExact。

设数组长 n。排序和两趟树状数组统计的时间 O(n log n)，空间 O(n)。

## 伪代码

```text
将数值排序并确定排名，相同值使用同一排名
从左往右扫描每个位置：
    左边更大数的个数 ← 已见总数 − 已见的不大于当前值的个数
    记录结果，把当前排名加入树状数组
清空树状数组，从右往左扫描：
    查询比当前排名严格小的已见元素数量
    把左右两侧的数量乘积累加到长整数答案，再登记当前排名
返回总数；原 int 接口额外检查可表示范围
```

## Solution

```java
import java.util.*;

class Solution {
    public int countReversingTriples(List<Integer> array) {
        return Math.toIntExact(countExact(array));
    }

    public long countExact(List<Integer> array) {
        int[] a = array.stream().mapToInt(Integer::intValue).toArray();
        int[] sorted = a.clone();
        Arrays.sort(sorted);
        int[] left = new int[a.length];
        int[] freq = new int[a.length + 1];
        for (int j = 0; j < a.length; j++) {
            int rank = Arrays.binarySearch(sorted, a[j]) + 1;
            left[j] = j - prefix(freq, rank);
            add(freq, rank);
        }
        Arrays.fill(freq, 0);
        long count = 0;
        for (int j = a.length - 1; j >= 0; j--) {
            int rank = Arrays.binarySearch(sorted, a[j]) + 1;
            count += (long) left[j] * prefix(freq, rank - 1);
            add(freq, rank);
        }
        return count;
    }

    private int prefix(int[] tree, int i) {
        int count = 0;
        for (; i > 0; i -= i & -i) count += tree[i];
        return count;
    }

    private void add(int[] tree, int i) {
        for (; i < tree.length; i += i & -i) tree[i]++;
    }
}
```

## Signature

```java
public int countReversingTriples(List<Integer> array)
```

## Test cases

**Case 1**

```
Input:    array = [4, 1, 5, 3, 2]
Expected: 2
```

**Case 2**

```
Input:    array = [5, 4, 3, 2, 1]
Expected: 10
```

**Case 3**

```
Input:    array = [2, 4, 1, 3, 5]
Expected: 0
```

**Case 4**

```
Input:    array = [1, 2, 3, 4, 5]
Expected: 0
```

**Case 5**

```
Input:    array = [5, 10, 3, 9, 6, 8, 1, 7]
Expected: 12
```
