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

思路：又是"二分答案"。速度范围 [1, max(piles)]。
给定速度 speed，吃完第 i 堆需要 ceil(piles[i] / speed) 小时，
用整数写法 (piles[i] + speed - 1) / speed 避免浮点误差。
```

总小时数随 speed 单调不增，所以可以二分找最小的可行速度。

Time  O(n log(max(piles))) Space O(1)

## Solution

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
