# Contains Duplicate II

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 1 - Basic |

## Problem

Given an array of integers and an integer k, find out whether there are two distinct indices i and j in the array

```text
such that nums[i] = nums[j] and the absolute difference between i and j is at most k.
```

## 推荐算法

**用滑动集合限制两个相同值的下标距离**

检查位置 i 时，只允许前面至多 k 个位置参与配对。先移走 i − k − 1，保留距离恰好为 k 的值。若窗口内有重复，算法当场返回，所以移走旧值时不必维护副本数。

设数组长为 n，k 为正。时间平均 O(n)，额外空间 O(min(n, k))。

## 伪代码

```text
若数组为 null 或 k 不为正，返回假
窗口 ← 空集合
依次考察下标 i：
    若 i 大于 k，从窗口删掉位置 i − k − 1 的值
    把当前位置的值加入窗口，若已存在则返回真
所有位置都没有配对，返回假
```

## Solution

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        if (nums == null || k <= 0) return false;
        Set<Integer> window = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (i > k) window.remove(nums[i - k - 1]);
            if (!window.add(nums[i])) return true;
        }
        return false;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
[[1,2,3,4,5,6,7,8,8],1]
```

#### HashSet
    - 很巧妙地根据k range地条件, 把HashSet里面的值控制在[i - k, i]
    - 每次不断地往set里面加新元素, 从set里减去末尾index的元素
    - 而set.add(x)如果遇到重复, 会return false.
    - 一旦在这个length k 的 range里面, 有重复, 就符合条件.
    - Time O(n)

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
      // Write your solution here
      if(nums == null || nums.length == 0 || k <= 0) return false;
      Set<Integer> set = new HashSet<>();
  
      for(int i = 0; i < nums.length; i++){
  
        if(i > k){
          set.remove(nums[i - k - 1]);
        }
  
        if(!set.add(nums[i])) return true;
      }
  
      return false;
    }
  }

/** 
  Thoughts:
  Store in hashmap<value, index>. When there is a duplicate, check against k.
  Though, quite slow: O(n * h), where h is the possible duplicates.
  In the extreme case when n = h, it becomes O(n^2)
 */

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return false;
        }
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                for (int index : map.get(nums[i])) {
                    if (Math.abs(index - i) <= k) {
                        return true;
                    }
                }
            } else {
                map.put(nums[i], new ArrayList<>());
            }
            map.get(nums[i]).add(i);
        }
        return false;
    }
}
```
