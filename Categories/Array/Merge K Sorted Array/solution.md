# Merge K Sorted Array

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 5 |

## Problem

Merge K sorted array into one big sorted array in ascending order.

**Assumptions**

- The input arrayOfArrays is not null, none of the arrays is null either.

## 推荐算法

**用最小堆维护每个非空数组的首个未读元素**

每个有序数组只能由当前首项提供全局最小值。堆中同时保存值、数组编号和下标，取出最小值后只补入同一数组的下一项。空数组不入堆，相同的值按出现次数全部输出。

设 k 为数组个数，N 为总元素数。时间 O(k + N log(k + 1))，堆占 O(k) 额外空间，输出占 O(N) 空间。

## 伪代码

```text
最小堆按数值排序，总长度 ← 0
依次查看每个数组：
    累加数组长度，非空时把首项及其来源放入堆
按总长度分配结果数组
当堆不为空时：
    弹出最小项，顺序写入结果
    如果该项所属数组还有下一项，把下一项及其位置放入堆
返回结果数组
```

## Solution

```java
import java.util.*;

class Solution {
    private record Head(int value, int row, int index) {}

    public int[] merge(int[][] arrayOfArrays) {
        PriorityQueue<Head> heap = new PriorityQueue<>(Comparator.comparingInt(Head::value));
        int total = 0;
        for (int r = 0; r < arrayOfArrays.length; r++) {
            int[] row = arrayOfArrays[r];
            total = Math.addExact(total, row.length);
            if (row.length > 0) heap.offer(new Head(row[0], r, 0));
        }
        int[] result = new int[total];
        int write = 0;
        while (!heap.isEmpty()) {
            Head first = heap.poll();
            result[write++] = first.value();
            int[] row = arrayOfArrays[first.row()];
            int next = first.index() + 1;
            if (next < row.length) heap.offer(new Head(row[next], first.row(), next));
        }
        return result;
    }
}
```

## 原有笔记与解法

### 原始笔记

hashmap key存的是 每个array  value 存的是 该拿去代表这个数组排序的 数值的index

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] merge(int[][] arrayOfArrays) {
      // Write your solution here
          // Write your solution here
          Map<int[], Integer> map = new HashMap<>();
          PriorityQueue<int[]> pq = new PriorityQueue<>(new Comparator<int[]>() {
              @Override
              public int compare(int[] o1, int[] o2) {
                  return Integer.valueOf(o1[map.get(o1)]).compareTo(Integer.valueOf(o2[map.get(o2)]));
              }
          });

          PriorityQueue<int[]> pq = new PriorityQueue<>((int[] a, int[] b) -> return a[map.get(a)] - b[map.get(b)]);
          
  
          // PriorityQueue<int[]> pq = new PriorityQueue<>((int[] o1, int[] o2) -> Integer.valueOf(o1[map.get(o1)]).compareTo(Integer.valueOf(o2[map.get(o2)])));
  

          // 计算了总长度   初始化了 map   pq进行排序
          int size = 0;
          for (int[] arr : arrayOfArrays) {
              size += arr.length;
              if (arr.length > 0) {
                map.put(arr, 0);
                pq.add(arr);
              }
          }
  
          int[] ans = new int[size];
          int idx = 0;
  
          while (!pq.isEmpty()) {
              int[] arr = pq.poll();
              ans[idx++] = arr[map.get(arr)];
              if (map.get(arr) < arr.length - 1) {
                map.put(arr, map.get(arr) + 1);
                pq.add(arr);
              }
          }
  
          return ans;
    }
  }
```
