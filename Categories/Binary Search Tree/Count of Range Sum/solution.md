# Count of Range Sum

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 3 - Hard |
| Source | <https://leetcode.com/problems/count-of-range-sum/discuss/78006/Summary-of-the-Divide-and-Conquer-based-and-Binary-Indexed-Tree-based-solutions> |

## Problem

```text
Given an integer array nums, return the number of range sums that lie in [lower, upper] inclusive.
```

Range sum S(i, j) is defined as the sum of the elements in nums between indices i and j (i ≤ j), inclusive.

**Note**

- A naive algorithm of O(n2) is trivial. You MUST do better than that.

**Example**

```text
Given nums = [-2, 5, -1], lower = -2, upper = 2,
```

- Return 3.

```text
The three ranges are : [0, 0], [2, 2], [0, 2] and their respective sums are: -2, -1, 2.
```

- https://leetcode.com/problems/count-of-range-sum/discuss/78006/Summary-of-the-Divide-and-Conquer-based-and-Binary-Indexed-Tree-based-solutions

## 推荐算法

**归并前缀和，用两个移动边界统计跨段区间**

设 P[j] 是前 j 项的和。一段非空区间的和就是 P[j] − P[i]，其中 i 在 j 之前。按原下标分成两半，跨段时左半的下标一定更小。两半各自排好序后，对递增的左值，右半中满足闭区间限制的两个边界只会向右移动。

时间 O(n log n)，前缀和与归并缓冲区占 O(n) 空间，递归栈占 O(log n)。累加和与计数用 long，按原接口返回 int，要求最终个数在 int 范围内。

## 伪代码

```text
若下界大于上界，返回 0；否则构造前缀和数组，首项为 0
统计并排序(一段前缀和)：
    段长不足 2，返回 0
    平分本段，递归处理两半，计数 ← 左半结果 + 右半结果
    将 a、b 都放在右半起点
    从小到大遍历左半的每个值 x：
        将 a 推进到右半第一个满足 P[a] − x ≥ 下界的位置，找不到就到段尾之后
        将 b 推进到右半第一个满足 P[b] − x > 上界的位置，找不到就到段尾之后
        计数加上 b − a
    把两半升序归并写回，返回计数
返回对整个前缀和数组的统计结果
```

## Solution

```java
class Solution {
	public int countRangeSum(int[] nums, int lower, int upper) {
		if (lower > upper) return 0;
		long[] prefix = new long[nums.length + 1];
		for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
		long[] buffer = new long[prefix.length];
		return Math.toIntExact(count(prefix, buffer, 0, prefix.length, lower, upper));
	}

	private long count(long[] p, long[] buffer, int lo, int hi, int lower, int upper) {
		if (hi - lo < 2) return 0;
		int mid = lo + (hi - lo) / 2;
		long total = count(p, buffer, lo, mid, lower, upper)
				+ count(p, buffer, mid, hi, lower, upper);
		int a = mid, b = mid;
		for (int i = lo; i < mid; i++) {
			while (a < hi && p[a] - p[i] < lower) a++;
			while (b < hi && p[b] - p[i] <= upper) b++;
			total += b - a;
		}
		int left = lo, right = mid;
		for (int out = lo; out < hi; out++) {
			if (right == hi || (left < mid && p[left] <= p[right])) {
				buffer[out] = p[left++];
			} else {
				buffer[out] = p[right++];
			}
		}
		System.arraycopy(buffer, lo, p, lo, hi - lo);
		return total;
	}
}
```

## 原有笔记与解法

### 原始笔记

To-Do

### 原始代码（仅供对照）

```java
public class Solution {
    int count = 0;
    int lower;
    int upper;
  
    public int countRangeSum(int[] nums, int lower, int upper) {
      // Write your solution here
      long[] sum = new long[nums.length + 1];
      long[] temp = new long[nums.length + 1];
  
      sum[0] = 0;
      this.lower = lower;
      this.upper = upper;
  
      for(int i = 1; i <= nums.length; i++){
        sum[i] = sum[i - 1] + (long) nums[i - 1];
      }
  
      mergesort(sum, 0, sum.length - 1, temp);
      return count;
    }
  
    private void mergesort(long[] sum, int start, int end, long[] temp){
      if(start >= end) return;
  
      int mid = start + (end - start) / 2;
  
      mergesort(sum, start, mid, temp);
      mergesort(sum, mid + 1, end, temp);
      merge(sum, start, mid, end, temp);
    }
  
    private void merge(long[] sum, int start, int mid, int end, long[] temp){
      int right = mid + 1;
      int index = start;
      int low = mid + 1, high = mid + 1;
      for(int left = start; left <= mid; left++){
        while(low <= end && sum[low] - sum[left] < lower) low++;
        while(high <= end && sum[high] - sum[left] <= upper) high++;
        while(right <= end && sum[right] < sum[left]) temp[index++] = sum[right++];
  
        temp[index++] = sum[left];
        count += high - low;
      }
  
      while(right <= end){
        temp[index++] = sum[right++];
      }
  
      for(int i = start; i <= end; i++){
        sum[i] = temp[i];
      }
    }
  }
```
