# Find Median from Data Stream

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

Design a data structure that supports adding integers from a stream and querying the median of all values seen so far.

- `void addNum(int num)` adds `num` to the data structure.
- `double findMedian()` returns the median of all elements added so far. With an even number of elements the median is the average of the two middle values.

**Examples**

```text
addNum(1); addNum(2); findMedian() -> 1.5
addNum(3);            findMedian() -> 2.0
```

## 推荐算法

**双堆维护数据的左右两半**

只需要知道较小一半的最大值和较大一半的最小值。用大顶堆存较小的一半，小顶堆存较大的一半。让左堆与右堆等大或多一个元素，就能直接从堆顶读出中位数。

插入时间 O(log n)，查询时间 O(1)，空间 O(n)。

## 伪代码

```text
准备左大顶堆和右小顶堆
每来一个数：
    先放入左堆，再把左堆最大值移到右堆，确保左侧不大于右侧
    若右堆元素更多，把它的最小值移回左堆
查询非空数据流：
    若左堆多一个元素，返回它的堆顶
    否则用更宽的整数相加，再除以 2 得到两个堆顶的平均数
```

## Solution

```java
import java.util.*;

class MedianFinder {
    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();

    public void addNum(int num) {
        lower.add(num);
        upper.add(lower.remove());
        if (upper.size() > lower.size()) lower.add(upper.remove());
    }

    public double findMedian() {
        if (lower.size() > upper.size()) return lower.element();
        return ((long) lower.element() + upper.element()) / 2.0;
    }
}
```

## 原有笔记与解法

### 原始笔记

Your MedianFinder object will be instantiated and called as such: MedianFinder obj = new MedianFinder(); obj.addNum(num); double param_2 = obj.findMedian();

### 原始代码（仅供对照）

```java
class MedianFinder {
  PriorityQueue<Integer> pq1;// MaxHeap
  PriorityQueue<Integer> pq2;// MinHeap
  
  // 保持两个pq 的 size 差距不超过1  MaxHeap 存 从小到中间的值 MinHeap 存 从中间到大的值
  
  public MedianFinder() {
      pq1 = new PriorityQueue<>(Collections.reverseOrder());
      pq2 = new PriorityQueue<>();
  }
  
  public void addNum(int num) {
      if(pq1.isEmpty() || pq1.peek() > num) {
          pq1.add(num);
      } else {
          pq2.add(num);
      }
      
      if(pq1.size() > pq2.size() + 1) {
          pq2.add(pq1.poll());
      } else if (pq2.size() > pq1.size() + 1) {
          pq1.add(pq2.poll());
      }
  }
  
  public double findMedian() {
      if(pq1.size() == pq2.size()) {
          return (double)(pq1.peek() + pq2.peek()) / 2;
      } else if (pq1.size() > pq2.size()) {
          return (double)pq1.peek();
      } else {
          return (double)pq2.peek();
      }
  }
}

/**
* Your MedianFinder object will be instantiated and called as such:
* MedianFinder obj = new MedianFinder();
* obj.addNum(num);
* double param_2 = obj.findMedian();
*/
```
