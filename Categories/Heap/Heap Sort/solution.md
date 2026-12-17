# Heap Sort

| Field | Value |
| --- | --- |
| Category | Heap |
| Group | 2 - Medium |

## Problem

Heap Sort is a comparison based sorting algorithm with O(nlogn) time and O(1) space.

Requirements:

You have to do it in place, extra space used is no more than O(1). Time complexity is O(nlogn).

## 推荐算法

**原地建大根堆，反复把堆顶移到未排序区的末尾**

大根堆的根总是当前最大值。把根与末尾交换，末尾就排好了，缩小堆后只需修复从根向下的一条路径。下沉时用循环而非递归，才能满足常数额外空间的要求。

建堆时间 O(n)，总时间 O(n log(n + 1))，额外空间 O(1)。

## 伪代码

```text
从最后一个有孩子的结点到根，依次下沉，建成大根堆
当堆里还剩至少两个数时：
	交换堆顶与堆内最后一个数
	让堆缩小一格，再从根开始下沉
返回排成升序的原数组
下沉一个结点时，只要它有孩子：
	选出较大的孩子；若父值不小于它就停止
	否则交换父子，沿该孩子的位置继续下沉
```

## Solution

```java
class Solution {
	public int[] heapsort(int[] array) {
		for (int i = array.length / 2 - 1; i >= 0; i--) {
			siftDown(array, i, array.length);
		}
		for (int end = array.length - 1; end > 0; end--) {
			swap(array, 0, end);
			siftDown(array, 0, end);
		}
		return array;
	}

	private void siftDown(int[] a, int parent, int size) {
		while (parent < size / 2) {
			int child = 2 * parent + 1;
			if (child + 1 < size && a[child + 1] > a[child]) child++;
			if (a[parent] >= a[child]) break;
			swap(a, parent, child);
			parent = child;
		}
	}

	private void swap(int[] a, int i, int j) {
		int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] heapsort(int[] array) {
      // Write your solution here
      int n = array.length;
  
      for(int i = n/2 - 1; i >= 0; i--){
        heapify(array, n, i);
      }
  
      for(int i = n - 1; i >= 0; i--){
        int temp = array[0];
        array[0] = array[i];
        array[i] = temp;
  
        heapify(array, i, 0);
      }
  
      return array;
    }
  
    public void heapify(int arr[], int n, int i){
      int largest = i;
      int l = 2 * i + 1;
      int r = 2 * i + 2;
  
      if(l < n && arr[l] > arr[largest]) largest = l;
  
      if(r < n && arr[r] > arr[largest]) largest = r;
  
      if(largest != i){
        int swap = arr[i];
        arr[i] = arr[largest];
        arr[largest] = swap;
  
        heapify(arr, n, largest);
      }
    }
  }
```
