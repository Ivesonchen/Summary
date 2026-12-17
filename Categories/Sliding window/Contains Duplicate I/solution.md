# Contains Duplicate I

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 1 - Basic |

## Problem

Given an array of integers, find if the array contains any duplicates. Your function should return true if any value appears at least twice in the array, and it should return false if every element is distinct.

## 推荐算法

**用集合记录整个前缀中出现过的值**

题目没有下标距离限制，再早出现的值也不能丢。集合只接纳新值。若插入失败，当前下标和以前的某个下标就给出了一对重复值。

数组长为 n。时间平均 O(n)，额外空间最坏 O(n)。

## 伪代码

```text
若数组为 null，返回假
已见 ← 空集合
从左到右读每个数 x：
    尝试把 x 加入已见
    若 x 已在集合中，返回真
扫描完仍没有重复，返回假
```

## Solution

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        if (nums == null) return false;
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) return true;
        }
        return false;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
set 去重   O(n)
```

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean containsDuplicate(int[] nums) {
      // Write your solution here
  
      if(nums == null || nums.length == 0) return false;
  
      HashSet<Integer> set = new HashSet<>();
  
      for(int num : nums){
        if(set.contains(num)) return true;
  
        set.add(num);
      }
  
      return false;
    }
  }
```
