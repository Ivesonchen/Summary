# Meeting Rooms II

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an array of meeting time intervals `intervals` where `intervals[i] = [start_i, end_i]`, return the minimum number of conference rooms required to hold all the meetings.

**Assumptions**

- A meeting that ends at time `t` and one that starts at time `t` can share a room.

**Examples**

```text
intervals = [[0,30],[5,10],[15,20]] -> 2
intervals = [[7,10],[2,4]]          -> 1
```

## 推荐算法

**按开会时间排序，用最小堆记录正在占用的房间**

新会议开始前，结束时间不晚于此刻的会议都能腾出房间，包括恰好在此刻结束的会议。清理后再加入新会议，堆大小就是此刻的并发场数。峰值既是必须提供的房间数，也足以容纳全部会议。

时间 O(n log n)，额外空间 O(n)，包括用于排序的外层数组副本和结束时间堆。

## 伪代码

```text
按开始时间升序排列会议副本
结束时间最小堆 ← 空，最多房间数 ← 0
依次处理每场会议：
    当堆非空且最早结束时间 ≤ 本场开始时间时，弹出堆顶
    把本场结束时间放入堆
    用当前堆大小更新最多房间数
返回最多房间数
```

## Solution

```java
import java.util.*;

class Solution {
    public int minMeetingRooms(int[][] intervals) {
        int[][] meetings = intervals.clone();
        Arrays.sort(meetings, Comparator.comparingInt(a -> a[0]));
        PriorityQueue<Integer> ends = new PriorityQueue<>();
        int peak = 0;
        for (int[] meeting : meetings) {
            while (!ends.isEmpty() && ends.peek() <= meeting[0]) ends.poll();
            ends.offer(meeting[1]);
            peak = Math.max(peak, ends.size());
        }
        return peak;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
  public int minMeetingRooms(int[][] intervals) {
      Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
      PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1] - b[1]);
      
      for(int[] interval : intervals) {
          if(!pq.isEmpty() && interval[0] >= pq.peek()[1]) {
              pq.poll();
          }
          
          pq.add(interval);
      }
      
      return pq.size();
  }
}
```
