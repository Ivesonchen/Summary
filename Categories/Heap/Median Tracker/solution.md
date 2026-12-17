# Median Tracker

| Field | Value |
| --- | --- |
| Category | Heap |
| Group | 2 - Medium |

## Problem

Given an unlimited flow of numbers, keep track of the median of all elements seen so far.

You will have to implement the following two methods for the class

read(int value) - read one value from the flow median() - return the median at any time, return null if there is no value read so far

**Examples**

- read(1), median is 1 read(2), median is 1.5 read(3), median is 2 read(10), median is 2.5

```text
......
```

## 推荐算法

**用两个堆分别保存较小和较大的半边**

较小的一半放在大根堆，较大的一半放在小根堆。两个堆顶就是最靠近中间的数。让左堆与右堆等大或多一个数，就能直接回答中位数查询，不用每读一个数就重新排序。

已读 n 个数时，单次读入的均摊时间 O(log(n + 2))，查询时间 O(1)，额外空间 O(n)。

## 伪代码

```text
初始左边是空大根堆，右边是空小根堆
读入一个数时：
	若左堆为空或新数不大于左堆顶，放入左堆，否则放入右堆
	若左堆多出两个数，把左堆顶移到右堆
	若右堆更大，把右堆顶移到左堆
查询中位数时：
	若左堆为空，返回 null
	若左堆多一个数，返回左堆顶的浮点值
	否则把两个堆顶用长整数相加，返回和除以 2.0 的结果
```

## Solution

```java
import java.util.*;

class Solution {
	private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
	private final PriorityQueue<Integer> upper = new PriorityQueue<>();

	public void read(int value) {
		if (lower.isEmpty() || value <= lower.peek()) lower.offer(value);
		else upper.offer(value);

		if (lower.size() - upper.size() > 1) upper.offer(lower.remove());
		else if (upper.size() > lower.size()) lower.offer(upper.remove());
	}

	public Double median() {
		if (lower.isEmpty()) return null;
		if (lower.size() > upper.size()) return lower.peek().doubleValue();
		return ((long) lower.peek() + upper.peek()) / 2.0;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    private List<Integer> list;
  
    public Solution() {
      // add new fields and complete the constructor if necessary.
      this.list = new ArrayList<Integer>();
    }
    
    public void read(int value) {
      // write your implementation here.
      this.list.add(value);
      Collections.sort(list);
    }
    
    public Double median() {
      // write your implementation here.
      int len = list.size();
      if(len == 0) return null;
      if(len % 2 == 0) {
        return (double)(list.get((len - 1)/ 2) + list.get(len / 2)) / 2;
      } else {
        return (double)list.get(len/2);
      }
    }
  }

  // min-heap 存的是top k largest numbers    max-heap 存的是从小到大
  class MedianFinder {

    PriorityQueue<Integer> minHeap = new PriorityQueue<>();//heap is a minimal heap by default
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());//change to a maximum heap

    // Adds a number into the data structure.
    public void addNum(int num) {
        maxHeap.offer(num);
        minHeap.offer(maxHeap.poll()); //通过两个 加入   间接实现排序
        if (maxHeap.size() < minHeap.size())
            maxHeap.offer(minHeap.poll());

        // maxHeap 要多一个一个值  
    }

    // Returns the median of current data stream
    public double findMedian() {
        if (maxHeap.size() == minHeap.size())
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        else
            return maxHeap.peek();
    }
}
```
