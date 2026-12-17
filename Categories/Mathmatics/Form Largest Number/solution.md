# Form Largest Number

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 1 - Basic |

## Problem

Given an array of numbers in string type, sort them in a way that the concatenation of them yields the largest value. Return the largest number in string type.

**Assumptions**

- The given array is not null.
- Each of the strings in the array is not null and they are all numbers.

**Examples**

```text
{“54”, “546”, “648”, “88”}, the arrangement “8864854654” gives the largest value.
```

## 推荐算法

**按两种拼接结果的大小决定排序次序**

直接比较单个数字串会误判前缀相同的情况，例如 54 和 546 应该拼成 54654。对相邻的 a、b，比较 ab 和 ba 即可，两者等长，字典序就是数值顺序。将较大的拼法放在前面，不会改变它们之外的数字。

n 个数字串，最长长度为 L，总长度为 S。时间 O(n log(n + 1) · L + S)，含排序副本和返回值的额外空间 O(n + S)。

## 伪代码

```text
复制输入数组，不改变原来的顺序
对副本排序，每次比较数字串 a 和 b：
	若 a 接 b 比 b 接 a 大，将 a 排在前面
	若较小，将 b 排在前面；若相等，任选一种顺序
按排好的顺序拼接所有数字串
若拼接结果非空且全是零，返回 "0"
否则返回拼接结果，空数组得到空串
```

## Solution

```java
import java.util.Arrays;

class Solution {
	public String largestNumber(String[] input) {
		String[] parts = input.clone();
		Arrays.sort(parts, (a, b) -> (b + a).compareTo(a + b));
		String result = String.join("", parts);
		if (!result.isEmpty() && result.chars().allMatch(c -> c == '0')) return "0";
		return result;
	}
}
```

## 原有笔记与解法

### 原始笔记

Sorting via Custom Comparator

### 原始代码（仅供对照）

```java
public class Solution {
    public String largestNumber(String[] input) {
      // Write your solution here
      PriorityQueue<String> pq = new PriorityQueue<>(new Comparator<String>(){
        public int compare(String s1, String s2){
  
          return (s2 + s1).compareTo(s1 + s2);
        }
      });
  
      for(String str : input){
        pq.offer(str);
      }
  
      StringBuilder sb = new StringBuilder();
  
      while(pq.size() != 0){
        sb.append(pq.poll());
      }
  
      return sb.toString().charAt(0) == '0' ? "0" : sb.toString();
    }
  }
```
