# Search In Shifted Sorted Array II

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 2 - Medium |

## Problem

Given a target integer T and an integer array A, A is sorted in ascending order first, then shifted by an arbitrary number of positions.

```text
For Example, A = {3, 4, 5, 1, 2} (shifted left by 2 positions). Find the index i such that A[i] == T or return -1 if there is no such index.
```

**Assumptions**

- There could be duplicate elements in the array.
- Return the smallest index if target has multiple occurrence.

**Examples**

```text
A = {3, 4, 5, 1, 2}, T = 4, return 1
A = {3, 3, 3, 1, 3}, T = 1, return 3
A = {3, 1, 3, 3, 3}, T = 1, return 1
```

**Corner Cases**

- What if A is null or A is of zero length? We should return -1 in this case.

## 推荐算法

**优先检查左端，二分追踪最小的命中下标**

同一个值可能被旋转切到数组两端，只从命中的中点往左扫会漏掉开头的那一段。先检查左端，命中就是最小下标。中点命中则记下它，继续查左边。若左端和中点相等却都没命中，只跳过左端，避免误删目标。

每次能排除一半时，时间 O(log(n + 1))；大量重复值会使最坏时间达到 O(n)。额外空间 O(1)。

## 伪代码

```text
若数组为 null 或为空，返回 -1；候选下标 ← -1
从整个数组开始，当闭区间非空时：
	若左端命中，返回左端下标
	若中点命中，记下中点下标，只在中点左边继续找
	否则若左端值等于中点值，左端前进一位
	否则若左端值小于中点值：
		目标在两值之间就查左半边，否则查右半边
	否则右半边有序：
		目标大于中点值且不超过右端值就查右半边，否则查左半边
返回记下的候选下标
```

## Solution

```java
class Solution {
	public int search(int[] array, int target) {
		if (array == null || array.length == 0) return -1;
		int left = 0, right = array.length - 1;
		int best = -1;
		while (left <= right) {
			if (array[left] == target) return left;
			int mid = left + (right - left) / 2;
			if (array[mid] == target) {
				best = mid;
				right = mid - 1;
			} else if (array[left] == array[mid]) {
				left++;
			} else if (array[left] < array[mid]) {
				if (array[left] < target && target < array[mid]) right = mid - 1;
				else left = mid + 1;
			} else {
				if (array[mid] < target && target <= array[right]) left = mid + 1;
				else right = mid - 1;
			}
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public boolean search(int[] nums, int target) {
  int start  = 0, end = nums.length - 1;
  
  //check each num so we will check start == end
  //We always get a sorted part and a half part
  //we can check sorted part to decide where to go next
  while(start <= end){
      int mid = start + (end - start)/2;
      if(nums[mid] == target) return true;
      
      //if left part is sorted
      if(nums[start] < nums[mid]){
          if(target < nums[start] || target > nums[mid]){
              //target is in rotated part
              start = mid + 1;
          }else{
              end = mid - 1;
          }
      }else if(nums[start] > nums[mid]){
          //right part is rotated
          
          //target is in rotated part
          if(target < nums[mid] || target > nums[end]){
              end = mid -1;
          }else{
              start = mid + 1;
          }
      }else{
          //duplicates, we know nums[mid] != target, so nums[start] != target
          //based on current information, we can only move left pointer to skip one cell
          //thus in the worest case, we would have target: 2, and array like 11111111, then
          //the running time would be O(n)
          start ++;
      }
  }
  
  return false;
}

public class Solution {
  public int search(int[] array, int target) {
    // Write your solution here
    if(array == null || array.length == 0) return -1;
    int start = 0, end = array.length - 1;
    while(start <= end){
      int mid = (start + end) / 2;
      if(array[mid] == target){
        // 向左找
        while(mid >= 0 && array[mid] == target){
          mid --;
        }
        return mid + 1;
      }
      // right sorted || array[mid] < array[start]
      // 
      if(array[start] == array[end]) {
        end--;
        continue;
      }
      
      if(array[mid] <= array[end]){       //右边这条线 
        if(array[mid] < target && target <= array[end]){
          start = mid + 1;
        } else {
          end = mid - 1;
        }
      } else { // 左边这条线
        if(array[start] <= target && target < array[mid]){
          end = mid - 1;
        } else {
          start = mid + 1;
        }
      }

    }
    return -1;
  }
}
```
