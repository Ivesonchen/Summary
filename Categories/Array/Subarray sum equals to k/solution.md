# Subarray sum equals to k

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an array of integers and an integer k, you need to find the total number of continuous subarrays whose sum equals to k.

Example 1:

```text
Input:nums = [1,1,1], k = 2
```

Output: 2

## 推荐算法

**按右端点查询前缀和的出现次数**

当前前缀和为 S 时，每个更早的 S − k 都对应一个和为 k 的连续段。空前缀的和为 0，预先登记一次才不会漏掉从下标 0 开始的段。先查询再登记当前和，避免 k 为 0 时算入空段。

时间平均 O(n)，哈希表占 O(n) 空间。前缀和与计数都用 long，最终个数按 int 范围检查。

## 伪代码

```text
前缀和 ← 0，答案 ← 0，次数表中先登记一次 0
依次读取每个元素 x：
    前缀和增加 x
    查找 前缀和 − k 先前出现的次数，查不到算 0
    把这个次数加入答案
    记录当前前缀和又出现了一次
返回答案
```

## Solution

```java
import java.util.*;

class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Long, Long> freq = new HashMap<>();
        freq.put(0L, 1L);
        long sum = 0, count = 0;
        for (int x : nums) {
            sum += x;
            count += freq.getOrDefault(sum - k, 0L);
            freq.merge(sum, 1L, Long::sum);
        }
        return Math.toIntExact(count);
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
  public int subarraySum(int[] nums, int k) {
      int count = 0, sum = 0;
      HashMap < Integer, Integer > map = new HashMap < > ();
      map.put(0, 1);
      for (int i = 0; i < nums.length; i++) {
          sum += nums[i];
          if (map.containsKey(sum - k))
              count += map.get(sum - k);
          map.put(sum, map.getOrDefault(sum, 0) + 1);
      }
      return count;
  }
}
```
