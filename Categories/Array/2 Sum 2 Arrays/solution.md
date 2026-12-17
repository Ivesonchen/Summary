# 2 Sum 2 Arrays

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Given two arrays A and B, determine whether or not there exists a pair of elements, one drawn from each array, that sums to the given target number.

**Assumptions**

- The two given arrays are not null and have length of at least 1

**Examples**

```text
A = {3, 1, 5}, B = {2, 8}, target = 7, return true(pick 5 from A and pick 2 from B)

A = {1, 3, 5}, B = {2, 8}, target = 6, return false
```

## 推荐算法

**把较短数组存入集合，在另一数组中找补数**

集合只收一个数组的值，查询只用另一个数组的值。这样两数必定来自不同数组，即使某个数组内部已经有一对数能凑出目标，也不会误判。

两数组长度为 m、n。时间平均 O(m + n)，额外空间 O(min(m, n))。

## 伪代码

```text
比较两数组的长度，选出短数组和长数组
候选 ← 短数组中所有值组成的集合
依次读取长数组里的 x：
    如果 target − x 在候选中，返回真
长数组扫描完仍未命中，返回假
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean existSum(int[] a, int[] b, int target) {
        int[] shorter = a.length <= b.length ? a : b;
        int[] longer = a.length <= b.length ? b : a;
        Set<Long> candidates = new HashSet<>();
        for (int x : shorter) candidates.add((long) x);
        for (int x : longer) {
            if (candidates.contains((long) target - x)) return true;
        }
        return false;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
hmmmmm   size m n      O(m + n)  O(m)
```

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean existSum(int[] a, int[] b, int target) {
      // Write your solution here
  
      Map<Integer, Integer> map = new HashMap<>();
  
      for(int i = 0; i < a.length; i++){
        map.put(a[i], 1);
      }
  
      for(int i = 0; i < b.length; i++){
        int complement = target - b[i];
        if(map.containsKey(complement)) return true;
      }
  
      return false;
    }
}
```
