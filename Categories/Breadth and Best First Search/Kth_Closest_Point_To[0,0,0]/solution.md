# Kth_Closest_Point_To[0,0,0]

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Group | 2 - Medium |

## Problem

Given three arrays sorted in ascending order. Pull one number from each array to form a coordinate <x,y,z> in a 3D space. Find the coordinates of the points that is k-th closest to <0,0,0>.

We are using euclidean distance here.

**Assumptions**

- The three given arrays are not null or empty, containing only non-negative numbers
- K >= 1 and K <= a.length * b.length * c.length
- Return

- a size 3 integer list, the first element should be from the first array, the second element should be from the second array and the third should be from the third array

**Examples**

```text
A = {1, 3, 5}, B = {2, 4}, C = {3, 6}
```

- The closest is <1, 2, 3>, distance is sqrt(1 + 4 + 9)

- The 2nd closest is <3, 2, 3>, distance is sqrt(9 + 4 + 9)

## 推荐算法

**在三维下标网格上用最小堆找第 k 近的点**

三个数组都非负且有序，沿任一轴前进一步，距离平方都不会减小。每个未取出的点都有一条这样的路径从原点下标出发，路径上第一个未取出的点已在堆中。因此每次取堆顶都能得到下一个最近点。按下标三元组去重，不合并等距的不同位置。三个 int 的平方和可能超出有符号 long，但能用无符号 64 位数比较。

哈希操作平均为常数时间时，时间 O(k log(k+1))，额外空间 O(k)。

## 伪代码

```text
把下标 (0,0,0) 标为已发现，放入按距离平方无符号升序排列的最小堆
重复 k−1 次：
    取出堆顶下标 (i,j,h)
    分别尝试把 i、j 或 h 增加 1，另外两维不变
        如果新下标在范围内且尚未发现，标记并入堆
读出现在的堆顶 (i,j,h)，返回 [a[i], b[j], c[h]]
```

## Solution

```java
import java.util.*;

class Solution {
    private record Index(int i, int j, int h) {}

    public List<Integer> closest(int[] a, int[] b, int[] c, int k) {
        PriorityQueue<Index> heap = new PriorityQueue<>((p, q) ->
            Long.compareUnsigned(squared(p, a, b, c), squared(q, a, b, c)));
        Set<Index> seen = new HashSet<>();
        Index start = new Index(0, 0, 0);
        seen.add(start);
        heap.add(start);
        for (int rank = 1; rank < k; rank++) {
            Index p = heap.remove();
            Index[] next = {
                new Index(p.i + 1, p.j, p.h),
                new Index(p.i, p.j + 1, p.h),
                new Index(p.i, p.j, p.h + 1)
            };
            for (Index q : next) {
                if (q.i < a.length && q.j < b.length && q.h < c.length && seen.add(q)) {
                    heap.add(q);
                }
            }
        }
        Index p = heap.element();
        return List.of(a[p.i], b[p.j], c[p.h]);
    }

    private long squared(Index p, int[] a, int[] b, int[] c) {
        long x = a[p.i], y = b[p.j], z = c[p.h];
        return x * x + y * y + z * z;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
hmmmmmm     keep  size = k  max-heap
```

### 原始代码（仅供对照）

```java
public class Solution {
    class Triple implements Comparable<Triple> {
      private int i1, i2, i3;
      public Triple(int x, int y, int z) {
        this.i1 = x;
        this.i2 = y;
        this.i3 = z;
      }
      @Override
      public int compareTo(Triple o) {
        // TODO Auto-generated method stub
        long ea = this.i1*this.i1+this.i2*this.i2+this.i3*this.i3;
        long eb = o.i1*o.i1 + o.i2*o.i2 + o.i3*o.i3;
        return (int)(ea-eb);
      }
    }
  
    public List<Integer> closest(int[] a, int[] b, int[] c, int k) {
      if(a==null || b==null || c==null || a.length<1 || b.length<1 || c.length<1) {
        return null;
      }
  
      Queue<Triple> que = new PriorityQueue<Triple>();
      for(int i=0; i<a.length && i<k; i++) {
        for(int j=0; j<b.length && j<k; j++) {
          for(int m=0; m<c.length && m<k; m++) {
            que.add(new Triple(a[i], b[j], c[m]));
          }
        }
      }
      Triple cur = null;
      List<Integer> res = new ArrayList<>();
      while(!que.isEmpty() && k>0) {
        cur = que.poll();
        k--;
      }
      if(k==0) {
        res.addAll(Arrays.asList(cur.i1, cur.i2, cur.i3));
      }
      return res;
    }
}

public class Solution {
    public List<Integer> closest(int[] a, int[] b, int[] c, int k) {
      // Write your solution here
      PriorityQueue<Pair> pq = new PriorityQueue<>(new Comparator<Pair>(){
        public int compare(Pair a, Pair b){
          return a.arr[a.index] - b.arr[b.index];
        }
      });
  
      pq.add(new Pair(a, 0));
      pq.add(new Pair(b, 0));
      pq.add(new Pair(c, 0));
      List<Integer> res = new ArrayList<>();
      
      while(k-- >= 0){
        Pair cur = pq.poll();
        if(cur == null) break;
        int[] curArr = cur.arr;
        if(cur.index + 1 < curArr.length){
          pq.offer(new Pair(cur.arr, cur.index + 1));
        } else {
          res.add(cur.index);
        }
      }
  
      for(Pair ele : pq){
        res.add(ele.arr[ele.index]);
      }
  
      return res;
    }
  }
  
  class Pair{
    int[] arr;
    int index;
  
    public Pair(int[] arr, int index){
      this.arr = arr;
      this.index = index;
    }
  }
```
