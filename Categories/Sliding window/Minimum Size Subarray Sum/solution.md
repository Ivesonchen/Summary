# Minimum Size Subarray Sum

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 3 - Hard |

## Problem

Given an array of n positive integers and a positive integer s, find the minimal length of a contiguous subarray of which the sum ≥ s. If there isn't one, return 0 instead.

```text
For example, given the array [2,3,1,2,4,3] and s = 7,
the subarray [4,3] has the minimal length under the problem constraint.
```

## 推荐算法

**利用正数的单调性收缩达标窗口**

数组元素都是正数。右边加数只会增大总和，左边删数只会减小总和。达到目标后要一直试着缩短，第一次低于目标时再扩展右端。左端已经舍弃的区间即使再向右延长，也不会比记录过的更短。

数组长为 n，每个数至多加入和移出各一次。时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若数组为 null 或为空，返回 0
左端和长整数窗口和从 0 开始，最短长度设为无穷大
依次把右端的数加入窗口和：
    当窗口和不小于目标时：
        用当前区间长度更新最短长度
        从总和中减去最左的数，再把左端向右移一位
若从未达标，返回 0，否则返回最短长度
```

## Solution

```java
class Solution {
    public int minSubArrayLen(int num, int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int left = 0, best = Integer.MAX_VALUE;
        long sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= num) {
                best = Math.min(best, right - left + 1);
                sum -= nums[left++];
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }
}
```

## 原有笔记与解法

### 原始笔记

时刻紧缩window 紧缩后面的start的时候

### 原始代码（仅供对照）

```java
public class Solution {
    public int minSubArrayLen(int num, int[] nums) {
      // Write your solution here
      if(nums == null || nums.length == 0) return 0;
      int len = nums.length;
      int start = 0, sum = 0;
      int res = Integer.MAX_VALUE;
  
      for(int i = 0; i < len; i++){
        sum += nums[i];
        if(sum >= num){
          res = Math.min(res, i - start + 1);
        }
  
        while(sum >= num){
          res = Math.min(res, i - start + 1);
          sum -= nums[start];
          start++;
        }
      }
  
      
      return res == Integer.MAX_VALUE ? 0 : res;
    }
  }
```
