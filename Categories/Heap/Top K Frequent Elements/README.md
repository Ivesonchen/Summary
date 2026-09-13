# Top K Frequent Elements

| Field | Value |
| --- | --- |
| Category | Heap |

## Problem

Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.

```text
Example: nums = [1,1,1,2,2,3], k = 2 -> [1,2]
```

思路：先用 HashMap 统计频率，再用一个大小为 k 的最小堆筛选。 堆按频率从小到大排，超过 k 个就弹出堆顶（当前最小频率）， 这样堆里始终保留频率最大的 k 个元素。 只维护 k 个元素而不是全部排序，所以是 O(n log k) 而不是 O(n log n)。

Time  O(n log k) - n insertions into a heap capped at size k. Space O(n) - the frequency map dominates.

## Solution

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
