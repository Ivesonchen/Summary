# Decompress String I

| Field | Value |
| --- | --- |
| Category | String |
| Group | 3 - Hard |

## Problem

Given a string in compressed form, decompress it to the original string. The adjacent repeated characters in the original string are compressed to have the character followed by the number of repeated occurrences. If the character does not have any adjacent repeated occurrences, it is not compressed.

**Assumptions**

- The string is not null

- The characters used in the original string are guaranteed to be ‘a’ - ‘z’

- There are no adjacent repeated characters with length > 9

**Examples**

- “acb2c4” → “acbbcccc”

## 推荐算法

**读一个字母，再看它后面是否带一位次数**

原文只含小写字母，数字一定属于前一个字母。题目保证每段最长为 9，所以只看紧邻的下一位就够了。没有数字表示只写一次，不能把下一个字母当成次数读掉。

压缩串长为 n，解压后长为 r。时间 O(n + r)，额外指针和计数占 O(1) 空间，缓冲区和输出占 O(r + 1) 空间。

## 伪代码

```text
从压缩串开头开始，准备空结果
当还有未读字符时：
    读走一个字母，默认次数为 1
    若下一位是数字，读走这一位，用它的数值作为次数
    把该字母连续写入结果指定的次数
返回解压后的字符串
```

## Solution

```java
class Solution {
    public String decompress(String input) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < input.length()) {
            char letter = input.charAt(i++);
            int count = 1;
            if (i < input.length() && input.charAt(i) >= '0' && input.charAt(i) <= '9') {
                count = input.charAt(i++) - '0';
            }
            for (int j = 0; j < count; j++) result.append(letter);
        }
        return result.toString();
    }
}
```

## 原有笔记与解法

### 原始笔记

从后往前跑  有数字的话从后往前比较方便计算

### 原始代码（仅供对照）

```java
public class Solution {
    public String decompress(String input) {
      // Write your solution here
      if(input.length() <= 1) return input;
      StringBuilder sb = new StringBuilder();
      char[] arr = input.toCharArray();
  
      int num = 0;
      int pos = 0;
  
      for(int i = arr.length - 1; i >= 0; i--){
        char cur = arr[i];
        if(Character.isDigit(cur)){
          // update num;
          num += (cur - '0') * Math.pow(10, pos); 
        } else {
          if(num == 0){
            sb.append(cur);
          } else {
            for(int j = 0; j < num; j++){
              sb.append(cur);
            }
          }
          num = 0;
          pos = 0;
        }
      }
  
      return sb.reverse().toString();
    }
  }
```
