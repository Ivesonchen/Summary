# Heap Offer Operation

| Field | Value |
| --- | --- |
| Category | Heap |
| Group | 1 - Basic |

## Problem

Given a binary min heap in array format. The last cell of the array is not used.

Now offer a new element into the heap.

**Assumptions**

- The given array is not null and has length >= 1

**Examples**

```text
array = {2, 3, 4, 0}, offer(1) --> {1, 2, 4, 3}
```

## 推荐算法

**从末尾空位向根上浮，给新元素找位置**

数组最后一格没有使用，原来的值不属于堆。插入新数后，只有新位置到根之间的父子关系可能失序。把比新数大的父结点逐个下移，遇到不大于新数的父结点就可以停了。

时间 O(log n)，额外空间 O(1)。

## 伪代码

```text
空位 ← 数组最后一个下标
只要空位不在根：
	父下标 ← (空位 − 1) 整除 2
	若父值不大于新数，停止上浮
	把父值移到空位，原来的父位置成为新空位
把新数放进最终空位
返回原数组
```

## Solution

```java
class Solution {
	public int[] offerHeap(int[] array, int ele) {
		int hole = array.length - 1;
		while (hole > 0) {
			int parent = (hole - 1) / 2;
			if (array[parent] <= ele) break;
			array[hole] = array[parent];
			hole = parent;
		}
		array[hole] = ele;
		return array;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] offerHeap(int[] array, int ele) {
      // Write your solution here
      int len = array.length;
  
      array[len - 1] = ele;
      // swap(array, 0, len - 1);
  
      for(int i = len; i >= 0; i--){
        int leftIndex = i * 2 + 1;
        int rightIndex = i * 2 + 2;
  
        if(leftIndex < len && array[i] > array[leftIndex]){
          swap(array, i, leftIndex);
        }
  
        if(rightIndex < len && array[i] > array[rightIndex]){
          swap(array, i, rightIndex);
        }
      }
      return array;
    }
  
    public void swap(int[] array, int i, int j){
      int temp = array[i];
      array[i] = array[j];
      array[j] = temp;
    }
  }
```
