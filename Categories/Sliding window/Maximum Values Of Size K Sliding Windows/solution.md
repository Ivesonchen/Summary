# Maximum Values Of Size K Sliding Windows

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 2 - Medium |
| Source | <https://github.com/grandyang/leetcode/issues/239> |

## Problem

Given an integer array A and a sliding window of size K, find the maximum value of each window as it slides from left to right.

**Assumptions**

```text
    The given array is not null and is not empty

    K >= 1, K <= A.length
```

**Examples**

```text
    A = {1, 2, 3, 2, 4, 2, 1}, K = 3, the windows are {{1,2,3}, {2,3,2}, {3,2,4}, {2,4,2}, {4,2,1}},

    and the maximum values of each K-sized sliding window are [3, 3, 4, 4, 4]

    https://github.com/grandyang/leetcode/issues/239
```

## 推荐算法

**用单调双端队列保存仍可能成为最大值的下标**

先从队首淘汰过期下标。若新值不小于队尾的值，它还会更晚离开窗口，旧队尾就可以删掉。反复删除这样的队尾后再加入新下标。队中下标递增，对应值严格递减，队首就是窗口最大值的位置。

数组长为 n，每个下标只入队一次、至多出队一次。时间 O(n)，队列占 O(k) 额外空间，结果占 O(n − k + 1) 空间。

## 伪代码

```text
若数组为 null 或 k 不在 1 到数组长度之间，返回空数组
准备空双端队列和结果数组
从左向右处理下标 i：
    从队首删掉所有不大于 i − k 的过期下标
    当队尾的值不大于当前值时，删除队尾
    把 i 加到队尾
    若已有 k 个元素可组成窗口，把队首所指的值记入结果
返回结果数组
```

## Solution

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) return new int[0];
        Deque<Integer> candidates = new ArrayDeque<>();
        int[] result = new int[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            while (!candidates.isEmpty() && candidates.peekFirst() <= i - k) {
                candidates.removeFirst();
            }
            while (!candidates.isEmpty() && nums[candidates.peekLast()] <= nums[i]) {
                candidates.removeLast();
            }
            candidates.addLast(i);
            if (i >= k - 1) result[i - k + 1] = nums[candidates.peekFirst()];
        }
        return result;
    }
}
```

## 原有笔记与解法

### 原始笔记

单调栈  monotonic queue

### 原始代码（仅供对照）

```java
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if(nums == null || k <= 0) return new int[0];
        
        int n = nums.length;
        int[] r = new int[n - k + 1];
        int ri = 0;
        
        Deque<Integer> q = new ArrayDeque<>();
        
        for(int i = 0; i < nums.length; i++){
            while(!q.isEmpty() && q.peek() < i - k + 1){
                q.poll();
            }
            
            while(!q.isEmpty() && nums[q.peekLast()] < nums[i]){
                q.pollLast();
            }
            
            q.offer(i);
            
            if(i >= k - 1){
                r[ri++] = nums[q.peek()];
            }
        }
        return r;
    }
}

public class Solution {
    public List<Integer> maxWindows(int[] array, int k) {
      // Write your solution here
      List<Integer> res = new ArrayList<>();
  
      PriorityQueue<Integer> queue = new PriorityQueue<Integer>(new Comparator<Integer>(){
        public int compare(Integer a1, Integer a2){
          return a2 - a1;
        }
      });
  
      for(int i = 0; i < k; i++){
        queue.add(array[i]);
      }
  
      res.add(queue.peek());
  
      for(int i = k; i < array.length; i++){
        queue.add(array[i]);
        queue.remove(array[i - k]);   // 这个问题 remove 可能会移除 多个(不同语言中) 
        res.add(queue.peek());
      }
  
      return res;
    }
  }

  // Max heap 版本 用来替代上面的版本
  public int[] maxSlidingWindow(int[] nums, int k) {
    List<Integer> res = new ArrayList<>();
    int[] rst = new int[nums.length - k + 1];

    PriorityQueue<Pair<Integer, Integer>> queue = new PriorityQueue<Pair<Integer, Integer>>(new Comparator<Pair<Integer, Integer>>(){
      public int compare(Pair a1, Pair a2){
        return (int)a2.getKey() - (int)a1.getKey();
      }
    });
    int index = 0;
      
    for(int i = 0; i < nums.length; i++){
        while(!queue.isEmpty() && queue.peek().getValue() <= i - k) queue.poll();
        queue.offer(new Pair(nums[i], i));
        if(i >= k - 1) rst[index ++] = queue.peek().getKey();
    }
    
    return rst;
  }
```
