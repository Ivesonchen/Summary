# Smallest Range

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 5 |

## Problem

Given k sorted integer arrays, pick k elements (one element from each of sorted arrays), what is the smallest range.

```text
We define the range [a,b] is smaller than range [c,d] if b-a < d-c or a < c if b-a == d-c.
```

**Assumptions**

- k >= 2
- None of the k arrays is null or empty

**Examples**

```text
{ { 1, 4, 6 },

  { 2, 5 },

  { 8, 10, 15} }

pick one element from each of 3 arrays, the smallest range is {5, 8} (pick 6 from the first array, pick 5 from the second array and pick 8 from the third array).
```

## 推荐算法

**用最小堆维护每个数组的一项，只推进最小值的来源**

堆顶和当前最大值构成覆盖所有数组的区间。保留最小值而推进其他数组，只会让右端不变或增大。于是每轮都换掉最小值，并在宽度相同时优先选左端更小的区间。某个数组耗尽后就不能再凑齐 k 项。

设所有数组共有 N 项。时间 O(N log k)，堆和当前候选占 O(k) 额外空间。比较宽度时用 long 做差。

## 伪代码

```text
把每个数组的首项和来源放入最小堆，同时记录最大值
最佳区间 ← [堆顶值, 最大值]
重复以下步骤：
    取出最小项，用它与当前最大值组成候选区间
    若候选更窄，或等宽但左端更小，替换最佳区间
    如果最小项所在数组已无下一项，返回最佳区间
    把该数组的下一项放入堆，并更新最大值
```

## Solution

```java
import java.util.*;

class Solution {
    private record Item(int value, int row, int index) {}

    public int[] smallestRange(int[][] arrays) {
        PriorityQueue<Item> heap = new PriorityQueue<>(Comparator.comparingInt(Item::value));
        int max = Integer.MIN_VALUE;
        for (int r = 0; r < arrays.length; r++) {
            heap.offer(new Item(arrays[r][0], r, 0));
            max = Math.max(max, arrays[r][0]);
        }
        int bestLeft = heap.peek().value(), bestRight = max;
        while (true) {
            Item min = heap.poll();
            long width = (long) max - min.value();
            long bestWidth = (long) bestRight - bestLeft;
            if (width < bestWidth || (width == bestWidth && min.value() < bestLeft)) {
                bestLeft = min.value();
                bestRight = max;
            }
            int[] row = arrays[min.row()];
            int next = min.index() + 1;
            if (next == row.length) return new int[] {bestLeft, bestRight};
            heap.offer(new Item(row[next], min.row(), next));
            max = Math.max(max, row[next]);
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
        1   4   6
        i

        2   5
        j

        8   10  15
        k
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] smallestRange(int[][] arrays) {
      // Write your solution here
  
      int[] pointer = new int[arrays.length];
      int max = Integer.MIN_VALUE;
      int minY = Integer.MAX_VALUE;
      int minX = 0;
      boolean flag = true;
  
      // PriorityQueue<Integer> queue = new PriorityQueue<>((i,j)-> arrays[i][pointer[i]] - arrays[j][pointer[j]]);
  
      PriorityQueue<Integer> queue = new PriorityQueue<>(new Comparator<Integer>(){
        public int compare(Integer i, Integer j){
          return arrays[i][pointer[i]] - arrays[j][pointer[j]];
        }
      });
  
      for(int i = 0; i < arrays.length; i++){
        queue.offer(i);
        max = Math.max(max, arrays[i][0]);
      }
  
      for(int i = 0; i < arrays.length && flag; i ++){
        for(int j = 0; j < arrays[i].length && flag; j++){
          int minTemp = queue.poll();
          if(minY - minX > max - arrays[minTemp][pointer[minTemp]]){
            minX = arrays[minTemp][pointer[minTemp]];
            minY = max;
          }
          pointer[minTemp]++;
          if(pointer[minTemp] == arrays[minTemp].length){
            flag = false;
            break;
          }
          queue.offer(minTemp);
          max = Math.max(max, arrays[minTemp][pointer[minTemp]]);
        }
      }
      return new int[]{minX, minY};
    }
  }
```
