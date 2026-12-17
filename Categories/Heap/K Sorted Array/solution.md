# K Sorted Array

| Field | Value |
| --- | --- |
| Category | Heap |
| Group | 2 - Medium |

## Problem

Given an unsorted integer array, each element is at most k step from its position after the array is sorted.

Can you sort this array with time complexity better than O(nlogn)?

**Assumptions**

- The given array is not null and length is n, k < n and k >= 0

## 推荐算法

**用大小不超过 k + 1 的小根堆逐个确定排好序的位置**

每个元素离最终位置最多 k 步。要填写下标 i，读到原数组的 i + k 就足够了，更靠后的数不可能移到 i。先读后写，不会覆盖尚未处理的值。k 远小于 n 时，堆比对全数组排序更省时。

时间 O(n log(k + 2))，额外空间 O(k + 1)，结果写回原数组。

## 伪代码

```text
建立空小根堆，把写指针放在数组开头
从左向右读取原数组：
	先把读到的数入堆
	若堆中已有 k + 1 个候选，弹出最小值写到指针处，指针前进
读完后，只要堆中还有数：
	继续按出堆顺序写满剩余位置
返回原数组
```

## Solution

```java
import java.util.PriorityQueue;

class Solution {
	public int[] ksort(int[] array, int k) {
		PriorityQueue<Integer> candidates = new PriorityQueue<>();
		int write = 0;
		for (int read = 0; read < array.length; read++) {
			candidates.offer(array[read]);
			if (candidates.size() > k) array[write++] = candidates.remove();
		}
		while (!candidates.isEmpty()) array[write++] = candidates.remove();
		return array;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] ksort(int[] array, int k) {
      // Write your solution here
      PriorityQueue<Integer> pq = new PriorityQueue<>();
      int len = array.length;
      for(int i = 0; i < k; i++){
        pq.offer(array[i]);
      }
      int index = 0;
      int start = k;
  
      while(pq.size() > 0){
        if(start < len){
          pq.offer(array[start]);
        }
  
        array[index] = pq.poll();
        start++;
        index++;
      }
      return array;
    }
  }
```
