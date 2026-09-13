# Split Array Largest Sum

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Given an integer array nums and an integer k, split nums into k non-empty contiguous subarrays so that the largest subarray sum is minimised. Return that minimised largest sum.

```text
Example: nums = [7,2,5,10,8], k = 2 -> 18  ([7,2,5] and [10,8])
```

思路：二分"答案"，不是二分数组。

```text
候选答案的范围是 [max(nums), sum(nums)]：至少要装得下最大的单个元素，
```

最多就是不切分。对某个候选上限 limit，贪心地从左往右塞元素， 塞不下就新开一段，数出需要多少段。 需要的段数 <= k 说明 limit 够大（可行），可以继续缩小；否则必须放大。 可行性关于 limit 是单调的，所以二分成立。

Time  O(n * log(sum - max)) - each feasibility check is a linear scan. Space O(1)

## Solution

```java
public class Solution {
    public int splitArray(int[] nums, int k) {
        long low = 0;
        long high = 0;
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        while (low < high) {
            long limit = low + (high - low) / 2;

            // Greedily count how many chunks are needed if no chunk may exceed `limit`.
            int chunksNeeded = 1;
            long currentChunkSum = 0;
            for (int num : nums) {
                if (currentChunkSum + num > limit) {
                    chunksNeeded++;
                    currentChunkSum = num;
                } else {
                    currentChunkSum += num;
                }
            }

            if (chunksNeeded <= k) {
                high = limit;
            } else {
                low = limit + 1;
            }
        }

        return (int) low;
    }
}
```
