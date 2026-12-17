# Koko Eating Bananas

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

```text
There are n piles of bananas; piles[i] is the size of pile i. Koko eats at a
```

speed of s bananas per hour: each hour she picks one pile and eats up to s bananas from it (if the pile has fewer, she finishes it and waits out the hour). Return the minimum integer speed s such that she finishes all piles within h hours.

```text
Example: piles = [3,6,7,11], h = 8 -> 4
```

## 推荐算法

**二分能在时限内吃完的最低速度**

每小时只能吃一堆，所以要对每堆的耗时分别向上取整，再求和。速度越大，总耗时越短或不变。用 long 做取整前的加法和累计，避免大堆或多堆导致溢出。

令 M 为最大堆大小（至少按 1 计）。时间 O(n log(M + 1))，额外空间 O(1)。

## 伪代码

```text
统计非空堆数，速度下界取 1，上界取最大堆大小且不小于 1
若时限比非空堆数还小，无解，这里返回 -1
当速度范围尚未缩成一个数时：
	取中间速度 s，总时长清零
	对每堆计算 ⌈堆大小 ÷ s⌉，累加到总时长
	若总时长不超过 h，把速度上界降到 s
	否则把速度下界升到 s + 1
返回剩下的最低可行速度
```

## Solution

```java
class Solution {
	public int minEatingSpeed(int[] piles, int h) {
		int low = 1, high = 1, nonempty = 0;
		for (int pile : piles) {
			if (pile > 0) nonempty++;
			high = Math.max(high, pile);
		}
		if (nonempty > h) return -1;
		while (low < high) {
			int speed = low + (high - low) / 2;
			long hours = 0;
			for (int pile : piles) hours += ((long) pile + speed - 1) / speed;
			if (hours <= h) high = speed;
			else low = speed + 1;
		}
		return low;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
思路：又是"二分答案"。速度范围 [1, max(piles)]。
给定速度 speed，吃完第 i 堆需要 ceil(piles[i] / speed) 小时，
用整数写法 (piles[i] + speed - 1) / speed 避免浮点误差。
```

总小时数随 speed 单调不增，所以可以二分找最小的可行速度。

Time  O(n log(max(piles))) Space O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 1;
        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        while (low < high) {
            int speed = low + (high - low) / 2;

            long hoursNeeded = 0;
            for (int pile : piles) {
                hoursNeeded += (pile + speed - 1) / speed;
            }

            if (hoursNeeded <= h) {
                high = speed;
            } else {
                low = speed + 1;
            }
        }

        return low;
    }
}
```
