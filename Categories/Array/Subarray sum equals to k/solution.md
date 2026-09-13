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

## Solution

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
