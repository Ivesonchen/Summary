# Kth Largest Element in an Array

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

#### PriorityQueue, MinHeap
- Need to maintain k large elements, where the smallest will be compared and dropped if applicable:
- Maintain k elements with min value: consider using minHeap
- add k base elements first
- Maintain MinHeap: only allow larger elements (which will squzze out the min value)
- Remove peek() of queue if over size
- O(nlogk)

#### Quick Sort
- 用Quick Sort 里面partion的一部分
- sort结束后是ascending的, 那么 n - k 就是第k大.
- partion的结果是那个low, 去找 low==nums.size() - k， 也就是倒数第K个。
- 没找到继续partion recursively.
- sort的过程是排一个从小到大的list. (同样的代码还可以好xth smallest，mid变成x就好)
- Steps:
- 每个iteration, 找一个pivot,然后从low,和high都和pivot作比较。
- 找到一个low>pivot, high<pivot, 也就可以swap了。
- 得到的low就是当下的partion point了
- Overall O(nlogN), average O(n) for this problem.

## 推荐算法

**用最小堆保留目前最大的 k 个元素**

堆满后，堆顶是这 k 个元素中最小的一个。新数不大于堆顶时，已有至少 k 个数不小于它，可以忽略。否则替换堆顶。相同的值可以占多个名次，最后取到的是第 k 大的值。

时间 O(n log(k + 1))，堆占 O(k) 额外空间，不改变原数组。

## 伪代码

```text
若 k 不在 1 到数组长度之间，报告名次越界
准备一个空的最小堆
依次查看每个数 x：
    如果堆内不足 k 个数，把 x 放入堆
    否则若 x 大于堆顶，弹出堆顶再放入 x
返回堆顶的值
```

## Solution

```java
import java.util.PriorityQueue;

class Solution {
    public int findKthLargest(int[] nums, int k) {
        if (k < 1 || k > nums.length) throw new IllegalArgumentException("Invalid k");
        PriorityQueue<Integer> top = new PriorityQueue<>();
        for (int x : nums) {
            if (top.size() < k) {
                top.offer(x);
            } else if (x > top.peek()) {
                top.poll();
                top.offer(x);
            }
        }
        return top.peek();
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public int findKthLargest(int[] nums, int k) {
        if (nums == null || nums.length == 0) return -1;

        PriorityQueue<Integer> queue = new PriorityQueue<>(); // min-heap
        
        for (int i = 0; i < nums.length; i++) { 
            if (i < k || nums[i] > queue.peek()) queue.offer(nums[i]);
            if (queue.size() > k) queue.poll();
        }
        
        return queue.poll();
    }
}

// Quick sort/ partition
// Partition to return the `low` index, which should match targetIndex.
class Solution {
    public int findKthLargest(int[] nums, int k) {
        if (nums == null || nums.length == 0) return -1;
        int n = nums.length;
        return partition(nums, 0, n - 1, n - k);
    }
    
    private int partition (int[] nums, int start, int end, int targetIndex) {
        // define low/high
        int pivot = end;
        int low = start, high = end, num = nums[pivot];
        
        // move pointer and swap
        while (low < high) {
            while (low < high && nums[low] < num) {
                low++;
            }
            while (low < high && nums[high] >= num) {
                high--;
            }
            swap(nums, low, high);
        }
        swap(nums, low, pivot);

        // compare if low == targetIndex; or recursively partition to find targetIndex
        if (low == targetIndex) {
            return nums[low];
        } else if (low < targetIndex) {
            return partition(nums, low + 1, end, targetIndex);
        } else {
            return partition(nums, start, low - 1, targetIndex);
        }
    }
    
    private void swap(int[] nums, int x, int y) {
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
}
```
