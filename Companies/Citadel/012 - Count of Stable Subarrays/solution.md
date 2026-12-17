# Count of Stable Subarrays

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | PREFIX_SUM |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68f561de577eec16d6b9c926/practice?questionId=68f82cd8d7ff180d0ab950c7 |

## Problem

A data center operates a series of servers arranged in a line, each with a specific processing capacity. Engineers need to identify "stable" segments of consecutive servers for load balancing and maintenance planning.

You are given an array of integers `capacity` representing the capacity of `n` servers in a line. A contiguous subarray (or subsegment) of servers, from index `l` to `r`, is defined as **stable** if it satisfies two conditions:

1. Its length is **3 or more** servers.
2. The capacity of each **endpoint** server (at positions `l` and `r`) is equal to the sum of the capacities of all the **interior** servers (between positions `l` and `r`, exclusive). Formally, `capacity[l] == capacity[r] == sum(capacity[i])` for all `l < i < r`.

Your task is to find the total number of stable subsegments in the given array.

**Constraints:**
- 1 ≤ `capacity.length` ≤ 10<sup>5</sup>
- -10<sup>9</sup> ≤ `capacity[i]` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** capacity = [3, 1, 2, 3, 1, 2, 3]
> **Output:** 2
> **Explanation:** The subarray [3, 1, 2, 3] from index 0 to 3 and from index 3 to 6 appears twice and is stable, because capacity[0] == capacity[3] == 3, and the sum of interior elements (1 + 2) equals 3. Therefore, the final output is 2.

**Example 2:**
> **Input:** capacity = [2, 1, 1, 2]
> **Output:** 1

**Example 3:**
> **Input:** capacity = [1, 2, 3, 4, 5]
> **Output:** 0

## 推荐算法

**把端点值和左前缀和配成键，按右端点累计次数**

令 P[i] 表示下标 i 之前所有元素之和。区间内部和为 P[r]−P[l+1]，所以固定右端 r 后，只要左端值等于当前值 x，且 P[l+1] 等于 P[r]−x，区间就稳定。把左端推迟两格登记，长度自然至少为 3，负数和零也适用。

数组长 n。前缀和与哈希统计平均时间 O(n)，空间 O(n)。用 long 保存前缀和与答案，若答案超出 int 则抛出 ArithmeticException。

## 伪代码

```text
计算前缀和 P，令 P[0] = 0，准备空的键频次表
从下标 2 开始，依次固定右端 r
    把刚够长度的左端 l = r−2 加入候选
    给键 (左端值, P[l+1]) 的次数加 1，以前的候选也继续保留
    令 x 为右端值，查键 (x, P[r]−x) 出现的次数
    把查到的次数加到答案，未出现就加 0
返回累计数，长度不足 3 时为 0
```

## Solution

```java
import java.util.*;

class Solution {
    private record Key(int value, long sumThroughLeft) {}

    public int countStableSubarrays(List<Integer> capacity) {
        int[] a = capacity.stream().mapToInt(Integer::intValue).toArray();
        long[] prefix = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) prefix[i + 1] = prefix[i] + a[i];
        Map<Key, Integer> frequency = new HashMap<>();
        long count = 0;
        for (int right = 2; right < a.length; right++) {
            int left = right - 2;
            frequency.merge(new Key(a[left], prefix[left + 1]), 1, Integer::sum);
            Key need = new Key(a[right], prefix[right] - a[right]);
            count += frequency.getOrDefault(need, 0);
        }
        return Math.toIntExact(count);
    }
}
```

## Signature

```java
public int countStableSubarrays(List<Integer> capacity)
```

## Test cases

**Case 1**

```
Input:    capacity = [3, 1, 2, 3, 1, 2, 3]
Expected: 2
```

**Case 2**

```
Input:    capacity = [2, 1, 1, 2]
Expected: 1
```

**Case 3**

```
Input:    capacity = [1, 2, 3, 4, 5]
Expected: 0
```

**Case 4**

```
Input:    capacity = [0, 0, 0, 0]
Expected: 3
```

**Case 5**

```
Input:    capacity = [5, 2, 3, 5, 2, 3, 5]
Expected: 2
```

**Case 6**

```
Input:    capacity = [1, 1]
Expected: 0
```

**Case 7**

```
Input:    capacity = [-3, -1, -2, -3, 5, -4, 1, 5]
Expected: 1
```

**Case 8**

```
Input:    capacity = [1, 2, 3, 10, 5, 5, 10, 4]
Expected: 1
```

**Case 9**

```
Input:    capacity = [9, 3, 3, 3, 9]
Expected: 2
```
