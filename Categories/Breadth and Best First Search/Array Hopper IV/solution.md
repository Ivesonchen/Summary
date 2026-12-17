# Array Hopper IV

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Group | 1 - Basic |

## Problem

Given an array A of non-negative integers, you are initially positioned at an arbitrary index of the array.

```text
A[i] means the maximum jump distance from that position (you can either jump left or jump right).
```

Determine the minimum jumps you need to reach the right end of the array. Return -1 if you can not reach the right end of the array.

**Assumptions**

- The given array is not null and has length of at least 1.

**Examples**

```text
{1, 3, 1, 2, 2}, if the initial position is 2, the minimum jumps needed is 2 (jump to index 1 then to the right end of array)

{3, 3, 1, 0, 0}, if the initial position is 2, the minimum jumps needed is 2 (jump to index 1 then to the right end of array)

{4, 0, 1, 0, 0}, if the initial position is 2, you are not able to reach the right end of array, return -1 in this case.
```

## 推荐算法

**分层 BFS 只扩展已发现区间的两端**

每个下标能跳到左右最大跳距以内的任意位置，这段区间包含它自身。已发现的下标起初只有起点，之后每次并入的区间都与它相交，所以始终连续。两个端点就能代替访问表，只把越过端点的新下标入队。即使必须先往左跳，BFS 层数仍是最少跳数。

每个下标至多入队一次，两个端点各自只向外移动。时间 O(n)，队列额外空间 O(n)。

## 伪代码

```text
起点入队，已发现区间 [左,右] ← [起点,起点]，跳数 ← 0
当队列不空：
    固定本层大小，依次取出本层的下标 i
        如果 i 已是末尾，返回跳数
        求出 i 左右各跳至多 A[i] 格能到达的范围 [a,b]，截到数组边界
        当 左 > a，把左端点减 1，新下标入队
        当 右 < b，把右端点加 1，新下标入队
    跳数加 1
队列耗尽，返回 −1
```

## Solution

```java
import java.util.*;

class Solution {
    public int minJump(int[] array, int index) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(index);
        int left = index, right = index, jumps = 0;
        while (!queue.isEmpty()) {
            for (int size = queue.size(); size > 0; size--) {
                int i = queue.remove();
                if (i == array.length - 1) return jumps;
                int a = Math.max(0, i - array[i]);
                int b = (int) Math.min(array.length - 1L, (long) i + array[i]);
                while (left > a) queue.add(--left);
                while (right < b) queue.add(++right);
            }
            jumps++;
        }
        return -1;
    }
}
```

## 原有笔记与解法

### 原始笔记

将初始化的位置可到达的范围 入 queue

```text
  将 1 ~ 最大可到达的范围 都入 queue (同时进行左右范围检测 && 使用set 来去除重复的可以到达的点)

  每一层BFS counter + 1
  return counter at the end
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int minJump(int[] array, int index) {
      // Write your solution here
      Queue<Integer> queue = new LinkedList<>();
      Set<Integer> set = new HashSet<>();
      queue.offer(index);
      set.add(index);
      int count = 0;
      while(!queue.isEmpty()) {
        int size = queue.size();
        for(int j = 0; j < size; j++){
          int cur = queue.poll();
          if(cur == array.length - 1) return count;
  
          for(int i = 1; i <= array[cur]; i++){
            if(cur + i < array.length && !set.contains(cur + i)){
              queue.offer(cur + i);
              set.add(cur + i);
            }
            if(cur - i >= 0 && !set.contains(cur - i)){
              queue.offer(cur - i);
              set.add(cur - i);
            }
          }
        }
        count ++;
      }
      return -1;
    }
}
```
