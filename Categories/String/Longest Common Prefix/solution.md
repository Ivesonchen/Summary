# Longest Common Prefix

| Field | Value |
| --- | --- |
| Category | String |
| Group | 2 - Medium |

## Problem

Write a function to find the longest common prefix string amongst an array of strings.

Example 1:

```text
Input: strs = ["flower","flow","flight"]
```

Output: "fl"

Example 2:

```text
Input: strs = ["dog","racecar","car"]
```

Output: ""

Explanation: There is no common prefix among the input strings.

## 推荐算法

**以第一个串为参照，逐列比较码点**

公共前缀必须从每个串的开头连续匹配。若某一列出现不同字符，或有串提前结束，前一列就是公共前缀的终点。每次比较完整码点，避免两个不同字符仅因共享一个代理单元就被判为相同。

设有 k 个串，共 L 个字符。时间 O(k + L)，除长度为 r 的返回串占 O(r) 空间外，额外空间 O(1)。

## 伪代码

```text
若数组为 null 或没有字符串，返回空串
从第一个串的开头开始逐个读码点：
    依次检查其他各串的同一位置：
        若该串已经结束或码点不同，返回第一个串在此位置之前的部分
    所有串都匹配，把位置移到下一个码点
若第一个串全部匹配，返回它
```

## Solution

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        String first = strs[0];
        for (int i = 0; i < first.length(); ) {
            int c = first.codePointAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].codePointAt(i) != c) {
                    return first.substring(0, i);
                }
            }
            i += Character.charCount(c);
        }
        return first;
    }
}
```

## 原有笔记与解法

### 原始笔记

关键在于 这个 sort

### 原始代码（仅供对照）

```java
public class Solution {
    public String longestCommonPrefix(String[] strs) {
      // Write your solution here
      if(strs == null || strs.length == 0) return "";
  
      Arrays.sort(strs);
  
      String first = strs[0];
      String last = strs[strs.length -1];
      StringBuilder sb = new StringBuilder();
  
      for(int i = 0; i < first.length(); i++){
  
        if(i < last.length() && first.charAt(i) == last.charAt(i)){
          sb.append(first.charAt(i));
        } else {
          return sb.toString();
        }
      }
      return sb.toString();
    }
}
  

  public String longestCommonPrefix(String[] strs) {
    if(strs == null || strs.length == 0)    return "";
    String pre = strs[0];
    int i = 1;
    while(i < strs.length){
        while(strs[i].indexOf(pre) != 0)
            pre = pre.substring(0,pre.length()-1);
        i++;
    }
    return pre;
}
```
