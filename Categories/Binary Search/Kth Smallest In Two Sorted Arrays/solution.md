# Kth Smallest In Two Sorted Arrays

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Given two sorted arrays of integers, find the Kth smallest number.

**Assumptions**

- The two given arrays are not null and at least one of them is not empty

- K >= 1, K <= total lengths of the two sorted arrays

**Examples**

```text
A = {1, 4, 6}, B = {2, 3}, the 3rd smallest number is 3.

A = {1, 2, 3, 4}, B = {}, the 2nd smallest number is 2.
```

## 推荐算法

**比较两段前缀的末值，缩小要找的名次**

两边各看前 ⌊k/2⌋ 个数，不够就取完。设两段长度为 p、q。若 A 的第 p 个数不大于 B 的第 q 个数，让 A 在相等时排在前面，它的名次就至多为 p + q − 1，小于 k。因此能跳过 A 的前 p 个数，改找第 k − p 小的数。另一边同理。

时间 O(log(k + 1))，额外空间 O(1)。

## 伪代码

```text
从 A 和 B 的开头开始，k 从 1 计数
只要两边都还有数且 k > 1：
	各取最多 ⌊k/2⌋ 个剩余元素作为待比较的前缀
	若 A 的前缀末值 ≤ B 的前缀末值，跳过 A 的这段前缀
	否则跳过 B 的这段前缀
	从 k 中扣掉实际跳过的个数
若一边已空，返回另一边从当前位置数起的第 k 个数
否则 k = 1，返回当前两个数中的较小值
```

## Solution

```java
class Solution {
	public int kth(int[] a, int[] b, int k) {
		int i = 0, j = 0;
		while (k > 1 && i < a.length && j < b.length) {
			int takeA = Math.min(k / 2, a.length - i);
			int takeB = Math.min(k / 2, b.length - j);
			if (a[i + takeA - 1] <= b[j + takeB - 1]) {
				i += takeA;
				k -= takeA;
			} else {
				j += takeB;
				k -= takeB;
			}
		}
		if (i == a.length) return b[j + k - 1];
		if (j == b.length) return a[i + k - 1];
		return Math.min(a[i], b[j]);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    // merge 的思想 
    public int kth(int[] a, int[] b, int k) {
      // Write your solution here
  
      int i = 0, j = 0, res = Integer.MIN_VALUE;
      for(int m = 0; m < k; m++){
        int com1 = Integer.MAX_VALUE;
        int com2 = Integer.MAX_VALUE;
        if(i < a.length) com1 = a[i];
        if(j < b.length) com2 = b[j];
  
        if(com1 < com2) {
          i++;
          res = com1;
        } else {
          j++;
          res = com2;
        }
      }
  
      return res;
    }

    private int helper(int[] a, int i, int[] b, int j, int k){
      if(i >= a.length) return b[j + k - 1];
      if(j >= b.length) return a[i + k - 1];
  
      if(k == 1) return Math.min(a[i], b[j]);
  
      int amid = i + k/2 - 1;
      int bmid = j + k/2 - 1;
  
      int aval = amid >= a.length ? Integer.MAX_VALUE : a[amid];
      int bval = bmid >= b.length ? Integer.MAX_VALUE : b[bmid];
  
      if(aval >= bval){
        return helper(a, i, b, bmid + 1, k - k/2);
      } else {
        return helper(a, amid + 1, b, j, k - k/2);
      }
    }

    /**
     *            array a [----------------------------------]
     *            array b [----------------------------------]
     *   刚开始 ab 各给 2/k 长度
     *   
     */

    public int kth(int[] a, int[] b, int k){
      int i = 0;
      int j = 0;

      while(k > 1 && i < a.length && j < b.length){
        int amid = i + k/2 - 1;
        int bmid = j + k/2 - 1;
        
        int aval = amid >= a.length ? Integer.MAX_VALUE : a[amid];
        int bval = bmid >= b.length ? Integer.MAX_VALUE : b[bmid];

        if(aval >= bval){
          j = bmid + 1;
          k = k - k/2;
        } else {
          i = amid + 1;
          k = k - k/2;
        }
      }
      if(i >= a.length) return b[j + k - 1];
      if(j >= b.length) return a[i + k - 1];

      return Math.min(a[i], b[j]);
    }
}
```
