# Top K Frequent Elements

| Field | Value |
| --- | --- |
| Category | Heap |

## Problem

Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.

```text
Example: nums = [1,1,1,2,2,3], k = 2 -> [1,2]
```

## 推荐算法

**统计频次，用小根堆保留前 k 个数**

每个不同的数只入堆一次。堆满后再加入一个数，淘汰出现次数最少的那个，剩下的就仍是目前最常见的 k 个数。题目不要求输出顺序，不必再排序。

n 个元素中有 u 个不同的数。时间平均 O(n + u log(k + 1))，含结果的额外空间 O(u)。

## 伪代码

```text
若 k ≤ 0，返回空数组
扫描数组，统计每个数出现的次数
建立按出现次数从少到多排列的小根堆
对频次表里的每个数：
	把这个数放入堆
	若堆中多于 k 个数，移除堆顶
把堆中所有数复制到数组并返回
```

## Solution

```java
import java.util.*;

class Solution {
	public int[] topKFrequent(int[] nums, int k) {
		if (k <= 0) return new int[0];
		Map<Integer, Integer> count = new HashMap<>();
		for (int x : nums) count.merge(x, 1, Integer::sum);

		PriorityQueue<Integer> top = new PriorityQueue<>(Comparator.comparingInt(count::get));
		for (int x : count.keySet()) {
			top.offer(x);
			if (top.size() > k) top.poll();
		}

		int[] result = new int[top.size()];
		int i = 0;
		for (int x : top) result[i++] = x;
		return result;
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：先用 HashMap 统计频率，再用一个大小为 k 的最小堆筛选。 堆按频率从小到大排，超过 k 个就弹出堆顶（当前最小频率）， 这样堆里始终保留频率最大的 k 个元素。 只维护 k 个元素而不是全部排序，所以是 O(n log k) 而不是 O(n log n)。

Time  O(n log k) - n insertions into a heap capped at size k. Space O(n) - the frequency map dominates.

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> valueToFrequency = new HashMap<>();
        for (int num : nums) {
            valueToFrequency.put(num, valueToFrequency.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeapByFrequency =
                new PriorityQueue<>((left, right) -> left.getValue() - right.getValue());

        for (Map.Entry<Integer, Integer> entry : valueToFrequency.entrySet()) {
            minHeapByFrequency.offer(entry);
            if (minHeapByFrequency.size() > k) {
                minHeapByFrequency.poll();
            }
        }

        int[] result = new int[minHeapByFrequency.size()];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = minHeapByFrequency.poll().getKey();
        }
        return result;
    }
}
```
