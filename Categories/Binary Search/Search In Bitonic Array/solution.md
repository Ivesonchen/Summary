# Search In Bitonic Array

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Search for a target number in a bitonic array, return the index of the target number if found in the array, or return -1.

A bitonic array is a combination of two sequence: the first sequence is a monotonically increasing one and the second sequence is a monotonically decreasing one.

**Assumptions**

- The array is not null.

**Examples**

```text
array = {1, 4, 7, 11, 6, 2, -3, -8}, target = 2, return 5.
```

## 推荐算法

**沿斜率二分找峰顶，再按两段各自的顺序查找**

上坡时峰顶在右边，下坡时峰顶可能就在中点。确定峰顶后，先在包含峰顶的递增段查找，再在递减段反向比较。若允许相邻值相等，平坦处不能判断坡向，这时改用顺序查找。

两段严格单调时，时间 O(log(n + 1))；遇到无法判向的平坦段时最坏时间 O(n)。额外空间 O(1)。

## 伪代码

```text
空数组返回 -1
在整个数组中找峰顶，左右界未重合时比较中点与右邻：
	上坡就舍弃中点及其左边，下坡就把右界收至中点
	两值相等时顺序扫描全数组，返回首个匹配下标，找不到返回 -1
先查 [0, 峰顶] 的递增段，未命中再查峰顶右侧的递减段
	每段都在闭区间内二分，命中立即返回下标
	递增段中点偏小或递减段中点偏大，就查中点右边
	否则查中点左边
两段都没有目标，返回 -1
```

## Solution

```java
class Solution {
	public int search(int[] array, int target) {
		if (array.length == 0) return -1;
		int lo = 0, hi = array.length - 1;
		while (lo < hi) {
			int mid = lo + (hi - lo) / 2;
			if (array[mid] < array[mid + 1]) {
				lo = mid + 1;
			} else if (array[mid] > array[mid + 1]) {
				hi = mid;
			} else {
				for (int i = 0; i < array.length; i++) {
					if (array[i] == target) return i;
				}
				return -1;
			}
		}
		int found = find(array, target, 0, lo, true);
		if (found != -1) return found;
		return find(array, target, lo + 1, array.length - 1, false);
	}

	private int find(int[] a, int target, int lo, int hi, boolean ascending) {
		while (lo <= hi) {
			int mid = lo + (hi - lo) / 2;
			if (a[mid] == target) return mid;
			if (ascending ? a[mid] < target : a[mid] > target) lo = mid + 1;
			else hi = mid - 1;
		}
		return -1;
	}
}
```

## 原有笔记与解法

### 原始笔记

先找出 max 值的位置  然后 分两边 来进行binary search

### 原始代码（仅供对照）

```java
public class Solution {
    public int search(int[] array, int target) {
      // Write your solution here
      if(array.length == 0) return -1;
      int max = findMax(array);
      int left = 0;
      int right = array.length - 1;
      if(target == array[max]) return max;
  
      int resLeft = bsa(array, target, left, max);
      int resRight = bsd(array, target, max, right);
  
      if(resLeft == -1) return resRight;
      else return resLeft;
    }
  
    private int bsa(int[] array, int target, int left, int right){
      while(left <= right){
        int mid = left + (right - left) / 2;
  
        if(array[mid] == target){
          return mid;
        } else if(array[mid] < target){
          left = mid + 1;
        } else {
          right = mid - 1;
        }
      }
      return -1;
    }
    private int bsd(int[] array, int target, int left, int right){
      while(left <= right){
        int mid = left + (right - left) / 2;
  
        if(array[mid] == target){
          return mid;
        } else if(array[mid] < target){
          right = mid - 1;
        } else {
          left = mid + 1;
        }
      }
      return -1;
    }
  
    private int findMax(int[] array){
      int left = 0;
      int right = array.length - 1;
  
      while(left <= right){
        int mid = left + (right - left) / 2;
  
        if(mid == 0 || mid == array.length - 1) return mid;
  
        if(array[mid - 1] < array[mid] && array[mid] < array[mid + 1]){
          left = mid + 1;
        } else if(array[mid - 1] > array[mid] && array[mid] > array[mid + 1]){
          right = mid - 1;
        } else {
          return mid;
        }
      }
      return Math.min(left, right);
    }
  }
```
