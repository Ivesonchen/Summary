# Common Numbers Of Two Sorted Arrays

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 5 |

## Problem

Find all numbers that appear in both of two sorted arrays (the two arrays are all sorted in ascending order).

**Assumptions**

- In each of the two sorted arrays, there could be duplicate numbers.
- Both two arrays are not null.

**Examples**

```text
A = {1, 1, 2, 2, 3}, B = {1, 1, 2, 5, 6}, common numbers are [1, 1, 2]
```

## 推荐算法

**同步遍历两个有序列表，逐份匹配公共元素**

若两个当前值相等，就输出一次并各消耗一份，重复值因此会保留两边次数的较小值。若不等，较小值在对面剩余部分已没有搭档。用迭代器前进，传入链表时也不必按下标反复查找。

设两表长度为 m、n。时间 O(m + n)，迭代器占 O(1) 额外空间，输出 p 项占 O(p) 空间。

## 伪代码

```text
取两个列表的首项作为当前值，空表标记为已读完
答案 ← 空列表
当两表都没读完时：
    如果当前值相等，记录一份，并让两表都前进
    否则只让当前值较小的那一表前进
返回答案
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> common(List<Integer> A, List<Integer> B) {
        Iterator<Integer> a = A.iterator(), b = B.iterator();
        Integer x = next(a), y = next(b);
        List<Integer> result = new ArrayList<>();
        while (x != null && y != null) {
            if (x.equals(y)) {
                result.add(x);
                x = next(a);
                y = next(b);
            } else if (x < y) {
                x = next(a);
            } else {
                y = next(b);
            }
        }
        return result;
    }

    private Integer next(Iterator<Integer> it) {
        return it.hasNext() ? it.next() : null;
    }
}
```

## 原有笔记与解法

### 原始笔记

O(min(m, n))

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> common(List<Integer> A, List<Integer> B) {
      // Write your solution here
      int i = 0, j = 0;
      List<Integer> res = new ArrayList<>();

      //只需要比较 公共部分
      while(i < A.size() && j < B.size()){
        if(A.get(i) < B.get(j)){
          i++;
        } else if (A.get(i) > B.get(j)){
          j++;
        } else {
          res.add(A.get(i));
          i++;
          j++;
        }
      }
  
      return res;
    }
  }
```
