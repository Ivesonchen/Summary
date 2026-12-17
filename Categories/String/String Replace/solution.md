# String Replace

| Field | Value |
| --- | --- |
| Category | String |
| Group | 3 - Hard |

## Problem

Given an original string input, and two strings S and T, replace all occurrences of S in input with T.

**Assumptions**

- input, S and T are not null, S is not empty string

**Examples**

```text
input = "appledogapple", S = "apple", T = "cat", input becomes "catdogcat"
input = "dodododo", S = "dod", T = "a", input becomes "aoao"
```

## 推荐算法

**用 KMP 找到从左到右互不重叠的匹配，再分段拼接**

前缀表告诉我们，已经匹配的部分有多长的后缀可以当作模式开头重新使用。失配时按表缩短已匹配部分，原串不用回退。完整命中后输出前面的未处理片段和替换串，再把匹配长度清零。这样不会重复使用已替换的位置，也不会扫描新插入的内容。

设原串长 n，非空模式长 m，结果长 r。时间 O(n + m + r)，前缀表占 O(m) 额外空间，缓冲区和输出占 O(r + 1) 空间。

## 伪代码

```text
构造模式的前缀表，首项为 0：
    从第二位起，沿用前一项长度，失配就按表退到更短的前缀
    若能接上当前字符，长度加一
    把当前长度记入表中
待复制起点和已匹配长度均为 0，结果为空
依次读入原串字符：
    失配时按表回退匹配长度，能匹配就把长度加一
    若已匹配整个模式：
        追加待复制起点到命中位置之前的原文，再追加替换串
        待复制起点移到本次命中之后，匹配长度清零
追加剩余原文，返回结果
```

## Solution

```java
class Solution {
    public String replace(String input, String source, String target) {
        int[] prefix = new int[source.length()];
        for (int i = 1, j = 0; i < source.length(); i++) {
            while (j > 0 && source.charAt(i) != source.charAt(j)) j = prefix[j - 1];
            if (source.charAt(i) == source.charAt(j)) j++;
            prefix[i] = j;
        }
        StringBuilder result = new StringBuilder();
        int from = 0, matched = 0;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            while (matched > 0 && c != source.charAt(matched)) matched = prefix[matched - 1];
            if (c == source.charAt(matched)) matched++;
            if (matched == source.length()) {
                int end = i + 1;
                result.append(input, from, end - matched).append(target);
                from = end;
                matched = 0;
            }
        }
        return result.append(input, from, input.length()).toString();
    }
}
```

## 原有笔记与解法

### 原始笔记

Two solutions

1.  Use StringBuilder to avoid overhead
    iterate over the input, whenever there is a match of the source, append the target to the StringBuilder object.
    otherwise, append whatever character it is in the input
    we can utilize String's indexOf() method, but never the replace() method directly

2.  Use char[] array
    source.length() vs. target.length()
    if (source.length() >= target.length())
    Two pointers/sliding window
    if (source.length() < target.length()
    Iterate over the input, count the number of source's appearances to get the number of extra spaces needed for the output
    Populate the output array according to the input

### 原始代码（仅供对照）

```java
public class Solution {
    public String replace(String input, String source, String target) {
      // Write your solution here
      if(input.length()==0) return input;
  
      int fromIndex = 0;
      int matchIndex = input.indexOf(source, fromIndex);
  
      StringBuilder sb = new StringBuilder();
  
      while(matchIndex != -1){
  
        sb.append(input, fromIndex, matchIndex);
        sb.append(target);
  
        fromIndex = matchIndex + source.length();
  
        matchIndex = input.indexOf(source, fromIndex);
      }
  
      sb.append(input, fromIndex, input.length());
  
      return sb.toString();
    }
}
```
