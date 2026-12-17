# Target Sum

| Field | Value |
| --- | --- |
| Category | DP2 |

## Problem

You are given an integer array nums and an integer target. Put a '+' or '-' in front of each number and concatenate them into an expression. Return the number of different expressions that evaluate to target.

```text
Example: nums = [1,1,1,1,1], target = 3 -> 5
```

## 推荐算法

**统计每个前缀加减后得到各个和的方案数**

空前缀只有一种表达式，和为 0。对新数 x，每个旧表达式都能分别接上 `+x` 和 `−x`。把两种结果的计数累加到新表，读完旧表才换表，确保每个数恰好使用一次。即使 x 是 0，两次选择也分别计数。直接保存带符号的和，不要求输入元素非负。

设每轮最多有 R 种不同的和。哈希操作平均为常数时，时间 O(nR+1)，额外空间 O(R)。R 至多为 2ⁿ。计数超过 `int` 时只需记为上限加一，后续非负累加不会把它变小。

## 伪代码

```text
计数表 ← {和 0 对应 1 种方案}
依次取出每个数 x：
    新建空计数表，未出现的和按 0 种计，每个和最多记到 int 上限加一
    对旧表中的每个和 s 及其方案数 c：
        给新表中 s+x 的计数增加 c
        给新表中 s−x 的计数也增加 c
    把新表作为下一轮的计数表
若目标和没有记录则返回 0，否则把对应计数转成 int 返回
```

## Solution

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
	public int findTargetSumWays(int[] nums, int target) {
		Map<Long, Long> count = new HashMap<>();
		count.put(0L, 1L);
		for (int x : nums) {
			Map<Long, Long> next = new HashMap<>();
			for (Map.Entry<Long, Long> entry : count.entrySet()) {
				long sum = entry.getKey(), ways = entry.getValue();
				add(next, sum + x, ways);
				add(next, sum - x, ways);
			}
			count = next;
		}
		return Math.toIntExact(count.getOrDefault((long) target, 0L));
	}

	private void add(Map<Long, Long> count, long sum, long ways) {
		long limit = (long) Integer.MAX_VALUE + 1;
		count.put(sum, Math.min(limit, count.getOrDefault(sum, 0L) + ways));
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：把符号问题转成子集和问题。 设加正号的那部分和为 positiveSum，加负号的那部分和为 negativeSum：

```text
    positiveSum - negativeSum = target
    positiveSum + negativeSum = totalSum
```

两式相加得 positiveSum = (target + totalSum) / 2。 于是问题变成"有多少个子集的和等于 positiveSum"，标准 0/1 背包计数。 若 target + totalSum 是奇数或为负，说明无解。 内层依然从大到小遍历，保证每个数只用一次。

Time  O(n * positiveSum) Space O(positiveSum)

### 原始代码（仅供对照）

```java
public class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        int doubledPositiveSum = target + totalSum;
        if (doubledPositiveSum < 0 || doubledPositiveSum % 2 != 0) {
            return 0;
        }
        int positiveSum = doubledPositiveSum / 2;

        int[] waysToReach = new int[positiveSum + 1];
        waysToReach[0] = 1;

        for (int num : nums) {
            for (int sum = positiveSum; sum >= num; sum--) {
                waysToReach[sum] += waysToReach[sum - num];
            }
        }

        return waysToReach[positiveSum];
    }
}
```
