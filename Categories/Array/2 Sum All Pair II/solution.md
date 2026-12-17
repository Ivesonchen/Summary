# 2 Sum All Pair II

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Find all pairs of elements in a given array that sum to the pair the given target number. Return all the distinct pairs of values.

**Assumptions**

- The given array is not null and has length of at least 2
- The order of the values in the pair does not matter

**Examples**

```text
A = {2, 1, 3, 2, 4, 3, 4, 2}, target = 6, return [[2, 4], [3, 3]]
```

## 推荐算法

**用两个集合区分见过的值与输出过的数对**

目标固定后，较小值就能唯一确定一对数。找到补数时，只有较小值还没登记过才输出。先查补数再登记当前值，既允许两个 3 凑成 6，又不会因为第三个 3 再输出一次。

时间平均 O(n)，空间 O(n)，包括两个集合和所有不同的值对。

## 伪代码

```text
已见、已输出的较小值 ← 两个空集合，答案 ← 空列表
依次读取每个 x：
    y ← target − x
    如果 y 已经出现：
        将 x 和 y 按从小到大的顺序组成数对
        若较小值还未登记，登记这个值并把数对加入答案
    把 x 加入已见
返回答案
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> allPairs(int[] array, int target) {
        Set<Long> seen = new HashSet<>();
        Set<Integer> emitted = new HashSet<>();
        List<List<Integer>> pairs = new ArrayList<>();
        for (int x : array) {
            long y = (long) target - x;
            if (seen.contains(y)) {
                int low = Math.min(x, (int) y);
                int high = Math.max(x, (int) y);
                if (emitted.add(low)) pairs.add(List.of(low, high));
            }
            seen.add((long) x);
        }
        return pairs;
    }
}
```

## 原有笔记与解法

### 原始笔记

用 map 和 set 结合 去除可能使用的 重复数字， 从而去除可能重复使用的排列组合

```text
问题是在于 要单独处理 当array[i] * 2 = target 的情况
在这个使用的是 用 halfCheck一个 flag 当出现两次 array[i] * 2 = target 时 halfCheck == 2，
```

然后 需要在进入条件之后， 把halfCheck 这个 flag 设为永久 false （这里把它++变成3）

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<Integer>> allPairs(int[] array, int target) {
      // Write your solution here
  
      List<List<Integer>> res = new ArrayList<>();
  
      Map<Integer, Integer> map = new HashMap<>();
      Set<Integer> set = new HashSet<>();
      int halfCheck = 0;
  
      for(int i = 0; i < array.length; i++){
        int complment = target - array[i];
        if(array[i] * 2 == target) halfCheck ++;
  
        if(map.containsKey(array[i]) && (!set.contains(array[i]) || halfCheck == 2)){
  
          res.add(Arrays.asList(array[i], complment));
          if(array[i] * 2 == target) halfCheck++;
        }
        set.add(array[i]);
        map.put(complment, 1);
      }
  
      return res;
    }
}
```
