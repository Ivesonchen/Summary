# Randomly Partition Array

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ac67651bf7d2097f647efd/practice?questionId=68ac67eb1bf7d2097f647efe |

## Problem

Given an integer array `nums` of length `n` and an integer `k`, your task is to **randomly** split the array into `k` segments, with each segment containing **exactly** `n / k` integers.

Every integer from `nums` must be assigned to exactly one segment, and no integer can appear in more than one segment. The output should contain `k` lists, each of equal size and representing one possible random division.

Since the split must be random, there are potentially multiple valid outputs for the same input. You may assume that `n` is always divisible by `k`.

**Constraints:**

* 1 ≤ `k` ≤ `n` ≤ 1000
* All elements of nums are integers in the range [-1000, 1000].

**Example 1:**

> **Input:** nums = \[1, 2, 3, 4, 5, 6], k = 2
> **Output:** \[\[2, 5, 6], \[1, 3, 4]]
> **Explanation:** This is one of the valid splits because both segments contain 3 elements and together include every value from the input array exactly once.

**Example 2:**

> **Input:** nums = \[1, 2, 3, 4], k = 4
> **Output:** \[\[1], \[2], \[3], \[4]]

**Example 3:**

> **Input:** nums = \[1, 1, 2, 2], k = 2
> **Output:** \[\[2, 1], \[1, 2]]

## 推荐算法

**原地等概率洗牌，再切成等长的 k 段**

每次从还没确定位置的元素中等概率抽一个放到末端，所有排列就有相同的机会。把排列切成互不重叠的等长段，每个输入位置恰好分到一组。若有相同数值，按不同位置的副本分别分配。

设数组长 n。洗牌和切分共用时间 O(n)，原地洗牌的辅助空间 O(1)，返回的 k 个列表共占 O(n) 空间。

## 伪代码

```text
从最后一个位置往前处理到下标 1
    当前下标为 i 时，在 0 到 i 之间等概率选一个下标，包括 i 本身
    交换选中的元素与第 i 个位置的元素，之后不再动这个位置
用数组长度除以 k 得到每组长度
从打乱的数组开头连续取满一组，再从下一位置开始取下一组
返回这 k 组，原数组的顺序也已改变
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<List<Integer>> randomlyPartition(int[] nums, int k) {
        shuffle(nums);

        List<List<Integer>> result = new ArrayList<>();
        int segmentSize = nums.length / k;

        for (int i = 0; i < k; i++) {
            List<Integer> segment = new ArrayList<>();
            for (int j = 0; j < segmentSize; j++) {
                segment.add(nums[i * segmentSize + j]);
            }
            result.add(segment);
        }

        return result;
    }

    // Shuffle the array using Fisher-Yates algorithm
    private void shuffle(int[] nums) {
        Random rand = new Random();
        for (int i = nums.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);

            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

    public static void main(String[] args) {
        System.out.println("====== Test 1 ======");
        List<List<Integer>> res1 = (new Solution()).randomlyPartition(new int[] {1, 2, 3, 4, 5, 6}, 2);
        System.out.println(res1);
        // Expected: Two segments, each with 3 elements, like [1, 5, 6] and [4, 2, 3]

        System.out.println("====== Test 2 ======");
        List<List<Integer>> res2 = (new Solution()).randomlyPartition(new int[] {1, 2, 3, 4}, 4);
        System.out.println(res2); // Expected: Four segments, each with 1 element, like [4], [2], [1], [3]

        System.out.println("====== Test 3 ======");
        List<List<Integer>> res3 = (new Solution()).randomlyPartition(new int[] {1, 1, 2, 2}, 2);
        System.out.println(res3); // Expected: Two segments, each with 2 elements, like [1, 1] and [2, 2]

        System.out.println("====== Test 4 ======");
        List<List<Integer>> res4 = (new Solution()).randomlyPartition(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12},3);
        System.out.println(res4);
        // Expected: Three segments, each with 4 elements, like [1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]

        System.out.println("====== Test 5 ======");
        List<List<Integer>> res5 = (new Solution())
                .randomlyPartition(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16}, 4);
        System.out.println(res5);
        // Expected: Four segments, each with 4 elements, like [1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15, 16]
    }
}
```
