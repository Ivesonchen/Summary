# Majority Number III

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an integer array of length L, find all numbers that occur more than 1/K * L times if any exist.

**Assumptions**

- The given array is not null or empty
- K >= 2

**Examples**

```text
A = {1, 2, 1, 2, 1}, K = 3, return [1, 2]
A = {1, 2, 1, 2, 3, 3, 1}, K = 4, return [1, 2, 3]
A = {2, 1}, K = 2, return []
```

## 推荐算法

**用至多 k − 1 个计数器筛选候选，再核对真实次数**

候选表满时又遇到新值，就将它和表中每个值各抵消一份。每次消耗 k 个不同的元素，最多发生 ⌊n/k⌋ 次，所以出现次数严格超过 n/k 的值不可能被全部抵消。最后只对候选重新计数。

设答案有 p 个值。抵消总共处理 O(n) 项，连同结果排序，时间平均 O(n + p log(p + 1))。候选表和输出共占 O(min(n, k)) 空间。

## 伪代码

```text
候选表 ← 空表
逐个读取 x：
    若表中有 x，票数加一
    否则若候选不足 k − 1 个，加入 x 并记一票
    否则遍历候选，全部减一票并移除归零的项
清零剩余候选的票数，保留它们的键
再扫原数组，只累计候选值的真实次数
选出次数严格大于 n/k 的候选，升序返回
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> majority(int[] array, int k) {
        Map<Integer, Integer> votes = new LinkedHashMap<>();
        for (int x : array) {
            if (votes.containsKey(x) || votes.size() < k - 1) {
                votes.merge(x, 1, Integer::sum);
            } else {
                Iterator<Map.Entry<Integer, Integer>> it = votes.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, Integer> entry = it.next();
                    int count = entry.getValue();
                    if (count == 1) it.remove();
                    else entry.setValue(count - 1);
                }
            }
        }
        votes.replaceAll((key, count) -> 0);
        for (int x : array) votes.computeIfPresent(x, (key, count) -> count + 1);
        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : votes.entrySet()) {
            if (entry.getValue() > array.length / k) result.add(entry.getKey());
        }
        result.sort(null);
        return result;
    }
}
```

## 原有笔记与解法

### 原始笔记

Tao-Lu 找 deduplication 的方法

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> majority(int[] array, int k) {
      // Write your solution here
      Arrays.sort(array);
      List<Integer> res = new ArrayList<>();
      int times = array.length / k;
  
      int slow = 0;
      int fast = slow;
  
      while(slow < array.length && fast < array.length){
        while(fast < array.length && array[fast] == array[slow]){
          fast++;
        }
  
        if(fast - slow > times){
          res.add(array[slow]);
        }
  
        slow = fast;
      }
      return res;
    }
}
```
