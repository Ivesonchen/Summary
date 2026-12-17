# Reverse Words In A Sentence I

| Field | Value |
| --- | --- |
| Category | String |
| Group | 1 - Basic |

## Problem

Reverse the words in a sentence.

**Assumptions**

- Words are separated by single space

- There are no heading or tailing white spaces

**Examples**

- “I love Google” → “Google love I”

**Corner Cases**

- If the given string is null, we do not need to do anything.

## 推荐算法

**先反转整句，再反转每个单词**

整句反转后，单词的先后顺序已经正确，只有词内字符倒了过来。题目保证单词间恰有一个空格，首尾没有空格。把空格和句尾当作单词边界，再逐词反转即可。

设句长为 n。时间 O(n)，码点数组占 O(n) 额外空间，交换只用 O(1) 空间，返回字符串占 O(n) 空间。

## 伪代码

```text
若句子为 null 或空串，原样返回
把句子转为码点数组，交换首尾并向中间靠拢，反转整个数组
词首 ← 0
从左到右检查每个位置，最后再检查句尾之后的位置：
    若遇到空格或已到句尾：
        把词首到当前位置之前的字符反转
        词首 ← 当前位置 + 1
把数组拼成字符串并返回
```

## Solution

```java
class Solution {
    public String reverseWords(String input) {
        if (input == null || input.isEmpty()) return input;
        int[] text = input.codePoints().toArray();
        reverse(text, 0, text.length - 1);
        int start = 0;
        for (int i = 0; i <= text.length; i++) {
            if (i == text.length || text[i] == ' ') {
                reverse(text, start, i - 1);
                start = i + 1;
            }
        }
        return new String(text, 0, text.length);
    }

    private void reverse(int[] text, int left, int right) {
        while (left < right) {
            int tmp = text[left];
            text[left++] = text[right];
            text[right--] = tmp;
        }
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String reverseWords(String input) {
      // Write your solution here
      int len = input.length();
      if(input == null || len == 0) return input;
  
      char[] arr = input.toCharArray();
  
      int fast = 0;
      int slow = fast;
  
      while(fast < arr.length){
        if(arr[fast] != ' '){
          fast ++;
        } else {
          // 这里就是 找到 单个单词的 情况
          reverse(arr, slow, fast - 1);
  
          fast += 1;
          slow = fast;
        }
      }
      // 翻转最后一个单词
      reverse(arr, slow, fast - 1);
  
      // 翻转整个字符串
      reverse(arr, 0, len - 1);
  
      return new String(arr);
    }
  
    public void reverse(char[] arr, int left, int right){
      while(left < right){
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
      }
    }
  }
```
