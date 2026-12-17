# Contains Duplicate III

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 1 - Basic |

## Problem

Given an array of integers, find out whether there are two distinct indices i and j in the array such that

```text
the absolute difference between nums[i] and nums[j] is at most t
```

and the absolute difference between i and j is at most k.

## 推荐算法

**在最近 k 个值的有序集合中查区间下界**

当前值为 x，搭档必须落在闭区间 [x − t, x + t]。找出不小于左界的最小值即可，连它都超出右界就没有解。用 long 计算边界以免溢出。相等的值一旦相遇就会返回真，因此不必在集合中保留多份。

设 n 为数组长度，w = min(n, k)。时间 O(n log(w + 1))，额外空间 O(w)。

## 伪代码

```text
若数组为 null、k 不为正或 t 为负，返回假
建立空的有序集合，存放之前至多 k 个值
依次考察位置 i 的值 x，用长整数计算：
    找出集合中第一个不小于 x − t 的值 y
    若找到了 y 且 y 不大于 x + t，返回真
    若 i 至少为 k，移走下标 i − k 的值，为下一轮留出位置
    插入 x
返回假
```

## Solution

```java
import java.util.TreeSet;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
        if (nums == null || k <= 0 || t < 0) return false;
        TreeSet<Long> window = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            long x = nums[i];
            Long y = window.ceiling(x - t);
            if (y != null && y <= x + t) return true;
            if (i >= k) window.remove((long) nums[i - k]);
            window.add(x);
        }
        return false;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
      // Write your solution here
  
      if (nums == null || nums.length == 0 || k <= 0 || t < 0) {
          return false;
      }
      TreeSet<Long> treeSet = new TreeSet<>();
      for (int i = 0; i < nums.length; i++) {
          Long target = treeSet.ceiling((long)nums[i] - t);
          if (target != null && target <= (long)nums[i] + t) {
              return true;
          }
          if (i >= k) {
              treeSet.remove((long)nums[i - k]);
          }
          treeSet.add((long)nums[i]);
      }
      return false;
    }
  }
  

 /**
  * #### TreeSet
  - TreeSet还是一个set, 我们用来装已经visit过得item
  - 如果window大小超过K, 那么把nums[i - k - 1] 去掉, 并且加上新的element
  - 这里有个公式推算: (Math.abs(A-B) <= t) =>>>>> (-t <= A - B <= t) =>>>>>> A >= B - t, A <= B + t
  - 也就是说, 如果对于 B = nums[i], 来说, 能找到一个target A, 满足上面的公式, 那么就可以 return true.
  - Time O(nLogk), treeSet的大小不会超过k,  而 treeSet.ceiling(), treeSet.add(), treeSet.remove() 都是 O(logK)
  - Space O(k)

  #### Note
  - 与Contains Duplicate II 类似概念. TreeSet有BST 因此可以直接用, 而不用自己构建BST
  - 简化题目里面的重要条件 Math.abs(A-B) <= t 而推断出 A >= B - t, A <= B + t
  - 并且需要需要用 TreeSet.ceiling(x): return number greater or equal to x. 这个用法要记住吧, 没别的捷径.
*/
```
