# Remove Spaces

| Field | Value |
| --- | --- |
| Category | String |
| Group | 1 - Basic |

## Problem

Given a string, remove all leading/trailing/duplicated empty spaces.

**Assumptions**

- The given string is not null.

**Examples**

```text
“  a” --> “a”
“   I     love MTV ” --> “I love MTV”
```

## 推荐算法

**延迟写入空格，等下一个非空格字符出现**

开头的空格可以直接忽略。读过正文后再遇到空格，先记下需要分隔，直到看见下一个非空格才写一个空格。连续空格只留下一个标记，结尾的标记永远不会写出。

串长为 n，结果长为 r。时间 O(n)，含构造缓冲区和输出的空间 O(r + 1)。

## 伪代码

```text
结果 ← 空串，待补空格 ← 假
依次读入每个字符：
    若为空格，把待补空格设为结果是否非空，然后继续
    若有待补空格，写入一个空格并清除标记
    写入当前非空格字符
返回结果，不再补空格
```

## Solution

```java
class Solution {
    public String removeSpaces(String input) {
        StringBuilder result = new StringBuilder();
        boolean pending = false;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == ' ') {
                pending = result.length() > 0;
                continue;
            }
            if (pending) {
                result.append(' ');
                pending = false;
            }
            result.append(c);
        }
        return result.toString();
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String removeSpaces(String input) {
      // Write your solution here
  
      char[] charArray = input.toCharArray();
      int start = 0;
      int i = 0;
      while(i < charArray.length){
        if(start == 0 && charArray[i] == ' '){
          i++;
          continue;
        } // jump through leading space
  
        if(charArray[i] != ' '){
          charArray[start] = charArray[i];
          start++;
          i++;
        } else {
          if(charArray[i - 1] != ' '){    // 遇到第一个空格
            charArray[start] = charArray[i];
            start++;
            i++;
          } else {
            i++;
          }
        }
      }
      
      if(start > 1 && charArray[start - 1] == ' '){    // 结尾是空格
        start --;
      }
  
      char[] res = Arrays.copyOfRange(charArray, 0, start);
  
      return new String(res);
    }

    public String removeSpaces(String input) {
      char[] arr = input.toCharArray();
      int slow = 0;
      int fast = 0;
      int word_count = 0;
  
      while(true){
        while(fast < arr.length && arr[fast] == ' '){
          fast++;                                         //1: skip all leading ' ' in front of each word
        }
  
        if(fast == arr.length){
          break;
        }
        if(word_count > 0){
          arr[slow++] = ' ';                              //2: add ' ' in front of (2nd +) word
        }
  
        while(fast < arr.length && arr[fast] != ' '){
          arr[slow++] = arr[fast++];                      //3. copy a word
        }
        word_count++;
      }
  
      return new String(Arrays.copyOfRange(arr, 0, slow));
    }
  }
```
