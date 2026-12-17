# Search Insert Position

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 1 - Basic |

## Problem

Given a sorted array and a target value, return the index where it would be if it were inserted in order.

**Assumptions**

- If there are multiple elements with value same as target, we should insert the target before the first existing element.

**Examples**

```text
[1,3,5,6], 5 → 2

[1,3,5,6], 2 → 1

[1,3,5,6], 7 → 4

[1,3,3,3,5,6], 3 → 1

[1,3,5,6], 0 → 0
```

## 推荐算法

**二分统计严格小于目标的元素个数**

插入点前面只能有比目标小的数。把相等的数也划到右侧，就会插在所有重复值之前。与查找已有元素不同，0 和数组长度都是合法的插入点。

时间 O(log(n + 1))，额外空间 O(1)。

## 伪代码

```text
若输入为 null，返回 0
把所有可能的插入点设为从 0 到 n 的闭区间
只要还有多个候选位置：
	取偏左的中点 m
	若下标 m 处的值 ≥ 目标，插入点最晚是 m，右界收至 m
	否则插入点至少是 m + 1，左界移至 m + 1
返回唯一剩下的插入点
```

## Solution

```java
class Solution {
	public int searchInsert(int[] input, int target) {
		if (input == null) return 0;
		int left = 0, right = input.length;
		while (left < right) {
			int mid = left + (right - left) / 2;
			if (input[mid] >= target) right = mid;
			else left = mid + 1;
		}
		return left;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int searchInsert(int[] input, int target) {
      // Write your solution here
  
      int left = 0;
      int right = input.length - 1;
      while(left <= right){
          int mid = (right - left) / 2 + left;
          if(input[mid] == target){
              right = mid - 1;
          } else if (input[mid] > target){
              right = mid - 1;
          } else if (input[mid] < target){
              left = mid + 1;
          }
      }
      return left;
    }
}

public int searchInsert(int[] input, int target) {
    if(input == null || input.length == 0) return 0;

    int left = 0;
    int right = input.length - 1;

    while(left < right - 1){
        int mid = (left + right) / 2;

        if(input[mid] == target){
            right = mid;
        } else if (input[mid] < target){
            left = mid;
        } else {
            right = mid;
        }
    }
    if(target <= input[left]) return left;
    if(input[right] < target) return right + 1;

    return right;
}
```
