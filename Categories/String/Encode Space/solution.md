# Encode Space

| Field | Value |
| --- | --- |
| Category | String |
| Group | 3 - Hard |

## Problem

In URL encoding, whenever we see an space " ", we need to replace it with "20%". Provide a method that performs this encoding for a given string.

**Examples**

- "google/q?flo wer market" → "google/q?flo20%wer20%market"

**Corner Cases**

- If the given string is null, we do not need to do anything.

## 推荐算法

**顺序复制，把每个空格替换成题目指定的 20%**

题目示例把空格写成 20%，顺序与常见的 %20 不同。按字符扫描，遇到普通空格就写这三个字符，其他字符原样写出。连续空格需要逐个替换，不能合并。

串长为 n，有 b 个空格。时间 O(n)，缓冲区和返回值各占 O(n + 2b) 空间。

## 伪代码

```text
若输入为 null，返回 null
准备空结果
依次读取原串字符：
    若是普通空格，追加字符串 "20%"
    否则追加当前字符
返回编码后的字符串
```

## Solution

```java
class Solution {
    public String encode(String input) {
        if (input == null) return null;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == ' ') result.append("20%");
            else result.append(c);
        }
        return result.toString();
    }
}
```

## 原有笔记与解法

### 原始笔记

?? not sure

### 原始代码（仅供对照）

```java
public class Solution {
    public String encode(String input) {
      // Write your solution here
      if(input == null || input.length() == 0) return input;
  
      StringBuilder sb = new StringBuilder();
  
      for(int i = 0; i < input.length(); i++){
        char cha = input.charAt(i);
  
        if(cha != ' '){
          sb.append(String.valueOf(cha));
        } else {
          sb.append("20%");
        }
      }
      return sb.toString();
    }
  }
```
