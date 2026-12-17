# Sort In Specified Order

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 1 - Basic |

## Problem

Given two integer arrays A1 and A2, sort A1 in such a way that the relative order among the elements will be same as those are in A2.

For the elements that are not in A2, append them in the right end of the A1 in an ascending order.

**Assumptions**

- A1 and A2 are both not null.
- There are no duplicate elements in A2.

**Examples**

```text
A1 = {2, 1, 2, 5, 7, 1, 9, 3}, A2 = {2, 1, 3}, A1 is sorted to {2, 2, 1, 1, 3, 5, 7, 9}
```

## 推荐算法

**按指定顺序消耗有序频次表，再升序写回余项**

先统计 A1 中每个值的份数。按 A2 的次序写出对应的所有副本，并从表里删除这个键。剩下的恰好是 A2 没有指定的值，有序表已经把它们按大小排好了。

设 A1、A2 的长度为 n、m，A1 有 d 个不同值。时间 O((n + m) log(d + 2))，有序表占 O(d) 额外空间，结果写回 A1。

## 伪代码

```text
用按键升序的表统计 A1 中每个值的次数，写入位置 ← 0
按 A2 中的顺序取出 x：
    从频次表中移除 x，取出它的次数
    如果表中原本有 x，就向 A1 连续写入这么多份 x
按键从小到大遍历表中的剩余项：
    在 A1 后续位置按次数写入这个键
返回 A1
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] sortSpecial(int[] A1, int[] A2) {
        Map<Integer, Integer> freq = new TreeMap<>();
        for (int x : A1) freq.merge(x, 1, Integer::sum);
        int write = 0;
        for (int x : A2) {
            Integer count = freq.remove(x);
            if (count == null) continue;
            Arrays.fill(A1, write, write + count, x);
            write += count;
        }
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int count = entry.getValue();
            Arrays.fill(A1, write, write + count, entry.getKey());
            write += count;
        }
        return A1;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
                                     数值    出现次数
```

maintain 一个 ordered map （treemap<Integer, Integer>）

```text
sorted by key   然后生成
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] sortSpecial(int[] A1, int[] A2) {
      // Write your solution here
      TreeMap<Integer, Integer> map = new TreeMap<>();
  
      for(int n : A1){
        map.put(n, map.getOrDefault(n, 0) + 1);
      }
      
      int index = 0;
      for(int n : A2){
        for(int i = 0; i < map.getOrDefault(n, 0); i++){
          A1[index++] = n;
        }
        map.remove(n);
      }
  
      for(int n : map.keySet()){
        for(int i = 0; i < map.get(n); i++){
          A1[index++] = n;
        }
      }
      return A1;
    }
  }
```
