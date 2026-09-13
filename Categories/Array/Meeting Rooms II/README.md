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

## Solution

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
