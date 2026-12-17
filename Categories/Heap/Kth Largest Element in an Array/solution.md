# Kth Largest Element in an Array

| Field | Value |
| --- | --- |
| Category | Heap |
| Group | 1 - Basic |

## Problem

Find the kth largest element in an unsorted array. Note that it is the kth largest element in the sorted order, not the kth distinct element.

For example,

```text
Given [3,2,1,5,6,4] and k = 2, return 5.
```

**Note**

- You may assume k is always valid, 1 ≤ k ≤ array's length.

## 推荐算法

**用小根堆保留最大的 k 个元素**

堆满时，堆顶就是进入前 k 名的最低值。新数不超过它时无需替换，否则替换堆顶。每个位置都能独立占一个名次，例如两个 5 在只有 5、5、3 的数组里分列前两名。

时间 O(n log(k + 1))，额外空间 O(k)。

## 伪代码

```text
建立空的小根堆
依次读取数组中的每个数：
	若堆中不足 k 个元素，直接加入
	否则只有当新数比堆顶大时：
		弹出堆顶，放入新数
返回堆顶的值，即第 k 大的元素
```

## Solution

```java
import java.util.PriorityQueue;

class Solution {
	public int findKthLargest(int[] nums, int k) {
		PriorityQueue<Integer> largest = new PriorityQueue<>();
		for (int x : nums) {
			if (largest.size() < k) {
				largest.offer(x);
			} else if (x > largest.peek()) {
				largest.poll();
				largest.offer(x);
			}
		}
		return largest.element();
	}
}
```

## 原有笔记与解法

### 原始笔记

k size Min-heap

### 原始代码（仅供对照）

```java
public class Solution {
    public int findKthLargest(int[] nums, int k) {
      // Write your solution here
        PriorityQueue<Integer> pq = new PriorityQueue<>();
    
        for(int i : nums){
          pq.offer(i);
  
          if(pq.size() > k){
            pq.poll();
          }
        }
        
        return pq.peek();
    }
  }
```
