# Split Array Largest Sum

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Given an integer array nums and an integer k, split nums into k non-empty contiguous subarrays so that the largest subarray sum is minimised. Return that minimised largest sum.

```text
Example: nums = [7,2,5,10,8], k = 2 -> 18  ([7,2,5] and [10,8])
```

## 推荐算法

**二分最大段和的上限，检查能否恰好分成 k 段**

上限提高后，原来可行的切法仍然可行。元素非负时，每段尽量往后延伸能让段数最少，不足 k 段还可细分。题面没排除负数，此时后面的数能抵消前面的和，不能一超限就切。改按段数递推，末段和等于当前前缀和减去切点前缀和，所以只需保留可用切点中最大的前缀和。

设 S 为各元素绝对值之和。全非负时，时间 O(n log(S + 2))，额外空间 O(1)。含负数时，时间 O(kn log(S + 2))，额外空间 O(n)。

## 伪代码

```text
若 k 不在 1 到 n 之间，报告无法分段
上界取所有正数之和；下界在有负数时取所有负数之和，否则取最大元素
当两界不等时，试用中点作为每段和的上限：
	若所有数非负，从左向右累加，加入下一个数会超限就从它另起一段
		若所需段数 ≤ k，判为可行
	若有负数，最初只有空前缀能分成 0 段
		对段数 g 从 1 到 k，依次考察每个非空前缀的末尾 i：
			把刚到达的切点 i − 1 纳入考察，只在能分成 g − 1 段的切点中维护最大前缀和
			若存在这样的切点且当前前缀和减去最大前缀和不超限，标记前 i 项能分成 g 段
		以全部 n 项能否分成 k 段作为判定结果
	可行则把右界降到中点，否则把左界升到中点加一
返回最终上限，若超出 int 则报告溢出
```

## Solution

```java
class Solution {
	public int splitArray(int[] nums, int k) {
		if (k < 1 || k > nums.length) throw new IllegalArgumentException("Invalid segment count");
		long low = 0, high = 0;
		int largest = Integer.MIN_VALUE;
		for (int x : nums) {
			if (x < 0) low += x;
			else high += x;
			largest = Math.max(largest, x);
		}
		boolean hasNegative = low < 0;
		if (!hasNegative) low = largest;
		while (low < high) {
			long limit = low + (high - low) / 2;
			boolean possible = hasNegative
					? canSplitSigned(nums, k, limit)
					: minimumParts(nums, limit) <= k;
			if (possible) high = limit;
			else low = limit + 1;
		}
		return Math.toIntExact(low);
	}

	private int minimumParts(int[] nums, long limit) {
		int parts = 1;
		long sum = 0;
		for (int x : nums) {
			if (sum + x > limit) {
				parts++;
				sum = 0;
			}
			sum += x;
		}
		return parts;
	}

	private boolean canSplitSigned(int[] nums, int k, long limit) {
		boolean[] previous = new boolean[nums.length + 1];
		previous[0] = true;
		for (int parts = 1; parts <= k; parts++) {
			boolean[] current = new boolean[nums.length + 1];
			long prefix = 0, bestCut = Long.MIN_VALUE;
			for (int i = 1; i <= nums.length; i++) {
				if (previous[i - 1]) bestCut = Math.max(bestCut, prefix);
				prefix += nums[i - 1];
				current[i] = bestCut != Long.MIN_VALUE && prefix - bestCut <= limit;
			}
			previous = current;
		}
		return previous[nums.length];
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：二分"答案"，不是二分数组。

```text
候选答案的范围是 [max(nums), sum(nums)]：至少要装得下最大的单个元素，
```

最多就是不切分。对某个候选上限 limit，贪心地从左往右塞元素， 塞不下就新开一段，数出需要多少段。 需要的段数 <= k 说明 limit 够大（可行），可以继续缩小；否则必须放大。 可行性关于 limit 是单调的，所以二分成立。

Time  O(n * log(sum - max)) - each feasibility check is a linear scan. Space O(1)

### 原始代码（仅供对照）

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
