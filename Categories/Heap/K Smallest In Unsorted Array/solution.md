# K Smallest In Unsorted Array

| Field | Value |
| --- | --- |
| Category | Heap |
| Group | 1 - Basic |

## Problem

Find the K smallest numbers in an unsorted integer array A. The returned numbers should be in ascending order.

**Assumptions**

- A is not null
- K is >= 0 and smaller than or equal to size of A
- Return

- an array with size K containing the K smallest numbers in ascending order

**Examples**

```text
A = {3, 4, 1, 2, 5}, K = 3, the 3 smallest numbers are {1, 2, 3}
```

## 推荐算法

**用大根堆选最小的 k 个数，从后向前填出升序结果**

要留下最小的 k 个数，每次超出容量就应该淘汰当前最大值。大根堆正好能先弹出它。最终出堆次序从大到小，倒着写入数组既满足升序要求，也保留重复值。

k > 0 时，时间 O(n log(k + 1))，含返回数组的额外空间 O(k)。k = 0 时直接返回空数组，时间和空间均为 O(1)。

## 伪代码

```text
若 k = 0，返回空数组
建一个大根堆
依次把每个输入值加入堆：
	只要大小超过 k，就弹出最大的数
准备 k 个位置，从最后一格往前填写：
	取出堆中当前最大的数放入这一格
返回升序数组
```

## Solution

```java
import java.util.*;

class Solution {
	public int[] kSmallest(int[] array, int k) {
		if (k == 0) return new int[0];
		PriorityQueue<Integer> smallest = new PriorityQueue<>(Comparator.reverseOrder());
		for (int x : array) {
			smallest.offer(x);
			if (smallest.size() > k) smallest.poll();
		}
		int[] result = new int[k];
		for (int i = k - 1; i >= 0; i--) result[i] = smallest.remove();
		return result;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] kSmallest(int[] array, int k) {
      // Write your solution here
      PriorityQueue<Integer> pq = new PriorityQueue<>(new Comparator<Integer>(){
        public int compare(Integer a, Integer b){
          return b - a;
        }
      });
  
      for(int i : array){
        pq.offer(i);
  
        if(pq.size() > k){
          pq.poll();
        }
      }

      // pq 转化为 int array
      int[] res = new int[pq.size()];
  
      int i = pq.size() - 1;
      while(!pq.isEmpty()){
        res[i] = pq.poll();
        i --;
      }
  
      return res;
    }
  }
```
