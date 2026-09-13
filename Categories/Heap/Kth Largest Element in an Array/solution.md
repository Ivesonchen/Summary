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

## Approach

k size Min-heap

## Solution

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
