# Shortest Substring With K Typed Characters

| Field | Value |
| --- | --- |
| Category | Sliding window |
| Group | 2 - Medium |

## Problem

Given a string, return the shortest contiguous substring that contains exactly k type of characters.

Return an empty string if there does not exist such substring.

**Assumptions**

- The given string is not null. k >= 0.

**Examples**

```text
input = "aabcc", k = 3, output = "abc".
input = "aabbbcccc", k = 3, output = "abbbc".
input = "aabcc", k = 4, output = "".
```

## 推荐算法

**一凑齐 k 种就从左边删，直到少掉一种**

每轮结束时窗口都不足 k 种，加入一个字符至多让种类数变成 k。此时要找最短子串，所以只要仍有 k 种就继续收缩。每次先记录再删除，才能保留刚好失去一种之前的最短候选。

串长为 n，答案长为 r。时间平均 O(n)，频次表占 O(min(n, k)) 额外空间，输出空间 O(r)。

## 伪代码

```text
若 k 不为正，返回空串
从空窗口开始，频次表为空，最短长度设为无穷大
依次向右读入每个码点：
    把它的次数和窗口长度各加一
    当频次表中恰有 k 种字符时：
        若当前窗口更短，记住窗口边界和码点数
        从左端移走一个码点，窗口长度减一
        扣掉它的一次计数，次数归零就从表中删除
若找到候选，按边界截取最短子串，否则返回空串
```

## Solution

```java
import java.util.*;

class Solution {
    public String shortest(String input, int k) {
        if (k <= 0) return "";
        Map<Integer, Integer> counts = new HashMap<>();
        int left = 0, size = 0, best = Integer.MAX_VALUE;
        int start = 0, end = 0;
        for (int right = 0; right < input.length(); ) {
            int c = input.codePointAt(right);
            right += Character.charCount(c);
            counts.merge(c, 1, Integer::sum);
            size++;
            while (counts.size() == k) {
                if (size < best) {
                    best = size;
                    start = left;
                    end = right;
                }
                int out = input.codePointAt(left);
                left += Character.charCount(out);
                size--;
                if (counts.merge(out, -1, Integer::sum) == 0) counts.remove(out);
            }
        }
        return input.substring(start, end);
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
sliding window 紧缩start  注意不同的情况下合适的紧缩    map.size > k ? 紧缩是为了删除头上多余的一类字符
                                                       map.size == k ? 紧缩是为了删除头上多余的同类(k type包含)字符
```

### 原始代码（仅供对照）

```java
public class Solution {
    public String shortest(String input, int k) {
      // Write your solution here
        if(k == 0) return "";
        int len = input.length();
        HashMap<Character, Integer> map = new HashMap<>();
        String res = "";
  
        int start = 0, min = Integer.MAX_VALUE;
        for(int i = 0; i < len; i++){
            char c = input.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
            while(map.size() > k){
              int count = map.get(input.charAt(start));
              if(count <= 1){
                map.remove(input.charAt(start));
              } else {
                map.put(input.charAt(start), count - 1);
              }
              start ++;
            }
  
            while(map.size() == k) {
              if(i - start + 1 < min){
                min = i - start + 1;
                res = input.substring(start, i + 1);
              }
              int count = map.get(input.charAt(start));
              if(count <= 1){
                map.remove(input.charAt(start));
              } else {
                map.put(input.charAt(start), count - 1);
              }
              start ++;
            }
        }
  
        return res;
    }
  }
```
