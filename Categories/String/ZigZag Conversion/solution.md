# ZigZag Conversion

| Field | Value |
| --- | --- |
| Category | String |

## Problem

The string "PAYPALISHIRING" is written in a zigzag pattern on a given number of 3 rows like this:

```text
P       A       H       N
A   P   L   S   I   I   G
Y	    I       R
```

(you may want to display this pattern in a fixed font for better legibility).

And then read line by line: "PAHNAPLSIIGYIR". Write the code that will take a string and make this conversion given a number of rows. convert("PAYPALISHIRING", 3) should return "PAHNAPLSIIGYIR".

## 推荐算法

**在首行和末行改变方向，按行收集字符**

题目最后按行读取，不需要真的画出空白列。字符先往下走，到达末行后改为往上，到达首行后再往下。每行按遇到的顺序保存字符，最后从上到下拼接。只有一行或行数够每个字符独占一行时，顺序不变。

设有 n 个码点。时间 O(n)，分行缓冲区和最终输出各占 O(n) 空间。

## 伪代码

```text
若行数不大于一或不少于字符数，返回原串
为每行准备空缓冲区，当前行设为首行，方向向下
依次读取输入的每个码点：
    追加到当前行
    在首行改为向下，在末行改为向上
    按方向移动一行
从首行到末行拼接各行并返回
```

## Solution

```java
class Solution {
    public String convert(String input, int nRows) {
        if (nRows <= 1 || nRows >= input.codePointCount(0, input.length())) return input;
        StringBuilder[] rows = new StringBuilder[nRows];
        for (int i = 0; i < nRows; i++) rows[i] = new StringBuilder();
        int row = 0, step = 1;
        for (int i = 0; i < input.length(); ) {
            int c = input.codePointAt(i);
            i += Character.charCount(c);
            rows[row].appendCodePoint(c);
            if (row == 0) step = 1;
            else if (row == nRows - 1) step = -1;
            row += step;
        }
        StringBuilder result = new StringBuilder(input.length());
        for (StringBuilder line : rows) result.append(line);
        return result.toString();
    }
}
```

## 原有笔记与解法

### 原始笔记

初始化 n 个 横向的 string bucket

### 原始代码（仅供对照）

```java
public class Solution {
    public String convert(String input, int nRows) {
      // Write your solution here
      char[] arr = input.toCharArray();
  
      StringBuffer[] sb = new StringBuffer[nRows];
  
      for(int i = 0; i < nRows; i++){
        sb[i] = new StringBuffer();
      }
  
      int start = 0;
  
      while(start < arr.length){
        for(int i = 0; i < nRows && start < arr.length; i++){
          //from top to bot
          sb[i].append(arr[start++]);
        }
  
        for(int j = nRows - 2; j > 0 && start < arr.length; j--){
          sb[j].append(arr[start++]);
          //from bot to top    exclude head and tail
        }
      }
  
      for(int i = 1; i < nRows; i++){
        sb[0].append(sb[i]);
        // combine all the stringbuffer to one
      }
  
      return sb[0].toString();
    }
  }
```
