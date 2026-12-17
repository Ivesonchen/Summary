# Merge Intevals

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given a collection of intervals, merge all overlapping intervals.

Example 1:

```text
Input: [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: Since intervals [1,3] and [2,6] overlaps, merge them into [1,6].
```

Example 2:

```text
Input: [[1,4],[4,5]]
Output: [[1,5]]
Explanation: Intervals [1,4] and [4,5] are considered overlapping.
```

## 推荐算法

**按左端点排序，向右扩展最后一个闭区间**

下一个区间从当前右端点或更早的位置开始，就与当前区间相交。取两个右端点的较大值可避免被包含的小区间缩短结果。若中间有空隙，后续区间起点只会更晚，可以另开一段。

时间 O(n log n)，排序副本占 O(n) 额外空间。若合并成 p 段，结果和收集这些段的列表占 O(p) 空间。

## 伪代码

```text
把区间副本按左端点升序排列，结果 ← 空列表
逐个读取区间 [左, 右]：
    如果结果为空，或左严格大于末段右端点：
        将 [左, 右] 的副本作为新的一段
    否则用右和末段右端点的较大值更新末段
将结果转成二维数组并返回
```

## Solution

```java
import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : sorted) {
            if (merged.isEmpty() || interval[0] > merged.get(merged.size() - 1)[1]) {
                merged.add(interval.clone());
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], interval[1]);
            }
        }
        return merged.toArray(int[][]::new);
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public List<Interval> merge(List<Interval> intervals) {
        if(intervals == null || intervals.size() <= 1) return intervals;
        Collections.sort(intervals, (a,b) -> a.start - b.start);//java 8
        int start = intervals.get(0).start;
        int end = intervals.get(0).end;
        
        //两个指针
        List<Interval> res = new ArrayList<>();
        for(Interval interval : intervals) {
            if(interval.start <= end) {//这是有交叉的情况
                end = Math.max(end, interval.end);
            } else {//这是没有交叉的情况 把前一个interval 入res 然后start 和 end 重新赋值
                res.add(new Interval(start, end));
                start = interval.start;
                end = interval.end;  //相当于设置下一轮的 开始
            }
        }
        res.add(new Interval(start, end)); // 最后一轮的 入 res
        return res;
    }
}

class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);
        
        int start = intervals[0][0];
        int end = intervals[0][1];
        
        for(int i = 1; i < intervals.length; i++) {
            int newStart = intervals[i][0];
            int newEnd = intervals[i][1];
            
            if(newStart <= end) {
                // overlap
                start = Math.min(start, newStart);
                end = Math.max(end, newEnd);
            } else {
                res.add(new int[] {start, end});
                
                start = newStart;
                end = newEnd;
            }
        }
        
        res.add(new int[]{start, end});
        
//         int[][] fResult = new int[res.size()][];
        
//         for(int i = 0; i < res.size(); i++) {
//             fResult[i] = res.get(i);
//         }
        
        return res.toArray(new int[res.size()][]);
    }
}
```
