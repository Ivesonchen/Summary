# Summary Ranges

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 3 - Hard |

## Problem

Given a sorted integer array without duplicates, return the summary of its ranges.

```text
For example, given [0,1,2,4,5,7], return ["0->2","4->5","7"].
```

## 推荐算法

**顺序扫描，把每段连续的整数合成一个区间**

数组已排序且没有重复值。相邻两数相差 1 就属于同一段，第一次不连续的位置一定是下一段的起点。单个数只写自身，多于一个数才用箭头连接首尾。

时间 O(n)，若有 r 个区间，含结果的额外空间 O(r)，每个 int 的文本长度有固定上限。

## 伪代码

```text
从首个下标开始，准备空的结果列表
只要还有没处理的数：
	记下当前数作为本段起点
	下一个数存在且与当前数的差为 1 时，持续向后走，用长整数求差
	若只经过一个数，写入它的十进制文本
	否则按 "起点->终点" 写入这段范围
	移到下一段的第一个数
按顺序返回字符串数组
```

## Solution

```java
import java.util.*;

class Solution {
	public String[] summaryRanges(int[] nums) {
		List<String> ranges = new ArrayList<>();
		int i = 0;
		while (i < nums.length) {
			int start = nums[i];
			while (i + 1 < nums.length && (long) nums[i + 1] - nums[i] == 1) i++;
			int end = nums[i];
			ranges.add(start == end ? String.valueOf(start) : start + "->" + end);
			i++;
		}
		return ranges.toArray(new String[0]);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String[] summaryRanges(int[] nums) {
      // Write your solution here
      int len = nums.length;
      List<String> list = new ArrayList<>();
      int start = nums[0];
      int end = nums[0];
  
      for(int i = 1; i < len; i++){
        if(nums[i - 1] == nums[i] - 1){
          end = nums[i];
        } else {
          if(start != end){
            list.add(start + "->" + end);
          } else {
            list.add("" + start);
          }
          start = nums[i];
          end = nums[i];
        }
      }
      if(start != end){
        list.add(start + "->" + end);
      } else {
        list.add("" + start);
      }
      String[] res = new String[list.size()];
  
      for(int i = 0; i < list.size(); i++){
        res[i] = list.get(i);
      }
  
      return res;
    }
  }

public List summaryRanges(int[] nums) {
    int start = 0;
    int end = 0;
    List<String> list = new ArrayList<>();
    for(int i = 0; i < nums.length;i++){
        while(i < nums.length - 1 && nums[i] + 1 == nums[i + 1]){
            end++;
            i++;
        }
        if(start == end){
            list.add(String.valueOf(nums[start]));
        }else{
            list.add(nums[start] + "->" + nums[end]);
        }
        end++;
        start = end;

    }
   return list;
}
```
