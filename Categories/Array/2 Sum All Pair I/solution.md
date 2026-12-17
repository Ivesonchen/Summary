# 2 Sum All Pair I

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Find all pairs of elements in a given array that sum to the given target number. Return all the pairs of indices.

**Assumptions**

- The given array is not null and has length of at least 2.

**Examples**

```text
A = {1, 3, 2, 4}, target = 5, return [[0, 3], [1, 2]]

A = {1, 2, 2, 4}, target = 6, return [[1, 3], [2, 3]]
```

## 推荐算法

**按值建立下标队列，列出所有下标对**

每个值的队列按出现顺序保存下标。处理 i 时先移除 i，所有队列就只剩 i 右边的位置。补数队列里的每个 j 都对应一对不同的下标 [i, j]，即使两个数相等也不会自配或重复输出。

设 p 为答案对数。时间平均 O(n + p)，队列和哈希表占 O(n) 空间，输出另占 O(p)。

## 伪代码

```text
从左到右把每个下标加入对应数值的队尾
答案 ← 空列表
按下标 i 从 0 到末尾遍历：
    从当前值的队首移除 i
    补数 ← target − 数组[i]
    对补数队列里剩下的每个 j：
        把 [i, j] 加入答案
返回答案
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> allPairs(int[] array, int target) {
        Map<Long, Deque<Integer>> positions = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            positions.computeIfAbsent((long) array[i], x -> new ArrayDeque<>()).addLast(i);
        }
        List<List<Integer>> pairs = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            positions.get((long) array[i]).removeFirst();
            Deque<Integer> partners = positions.get((long) target - array[i]);
            if (partners == null) continue;
            for (int j : partners) pairs.add(List.of(i, j));
        }
        return pairs;
    }
}
```

## 原有笔记与解法

### 原始笔记

hashmap key 是 complement value是一个list 存 下标 每次检测到 array当前的值 是一个 complement value的时候 把 当前对应的hashmap 中value 中的值取出来达成排列组合

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<Integer>> allPairs(int[] array, int target) {
      // Write your solution here
      List<List<Integer>> res = new ArrayList<>();

      Map<Integer, List<Integer>> map = new HashMap<>();

      for(int i = 0; i < array.length; i++){
        int complement = target - array[i];
        if(map.containsKey(array[i])){
          List<Integer> value = map.get(array[i]);
          for(int j = 0; j < value.size(); j++){
            List<Integer> temp = new ArrayList<>();
            temp.add(value.get(j));
            temp.add(i);
            res.add(temp);
          }
        }
        List<Integer> newValue = map.getOrDefault(complement, new ArrayList<Integer>());
        newValue.add(i);
        map.put(complement, newValue);
      } 

      return res;
    }
  }
```
