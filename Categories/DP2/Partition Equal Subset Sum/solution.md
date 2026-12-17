# Partition Equal Subset Sum

| Field | Value |
| --- | --- |
| Category | DP2 |

## Problem

Partition Equal Subset Sum (0/1 Knapsack)

Given an integer array nums, return true if you can partition the array into two subsets such that the sum of the elements in both subsets is equal.

```text
Example: nums = [1,5,11,5] -> true  ([1,5,5] and [11])
         nums = [1,2,3,5]  -> false
```

## 推荐算法

**用集合记录每个前缀能凑出的子集和**

两组和相等，当且仅当一组的和是总和的一半，另一组取剩下的元素。总和为奇数时无解。空前缀只能凑出 0。读到 x 后，旧集合中的每个和都可以保留，也可以加上 x。只从旧集合转移，保证每个下标最多用一次。题面未限定元素为正，用集合也能保存负的中间和。

令 R 为可达子集和的总种数，最多为 2ⁿ，也不超过所有元素绝对值之和加一。哈希操作平均为常数时，时间 O(nR+1)，额外空间 O(R)。

## 伪代码

```text
求数组总和，若为奇数则返回假
目标 ← 总和的一半，可达集合 ← {0}
依次处理每个数 x：
    把现有可达集合复制为新集合，表示不选 x
    对旧集合中的每个和 s，把 s+x 加入新集合
    用新集合替换旧集合
返回目标是否在可达集合中
```

## Solution

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
	public boolean canPartition(int[] nums) {
		long total = 0;
		for (int x : nums) total += x;
		if (total % 2 != 0) return false;
		long target = total / 2;
		Set<Long> reachable = new HashSet<>();
		reachable.add(0L);
		for (int x : nums) {
			Set<Long> next = new HashSet<>(reachable);
			for (long sum : reachable) next.add(sum + x);
			reachable = next;
		}
		return reachable.contains(target);
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：转化为 0/1 背包的可行性问题。

```text
两个子集和相等 <=> 存在一个子集的和恰好是 totalSum / 2。
```

总和为奇数时直接返回 false。

```text
状态：canReach[sum] = 用已考虑过的数字能否凑出 sum。
转移：canReach[sum] |= canReach[sum - num]。
```

每个数字只能用一次，所以内层循环必须从大到小遍历 —— 从小到大会让同一个 num 被重复使用，那就变成完全背包了。

Time  O(n * totalSum / 2) Space O(totalSum / 2)

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        if (totalSum % 2 != 0) {
            return false;
        }

        int targetSum = totalSum / 2;
        boolean[] canReach = new boolean[targetSum + 1];
        canReach[0] = true;

        for (int num : nums) {
            for (int sum = targetSum; sum >= num; sum--) {
                if (canReach[sum - num]) {
                    canReach[sum] = true;
                }
            }
        }

        return canReach[targetSum];
    }
}
```
