# Reverse Words In A Sentence II

| Field | Value |
| --- | --- |
| Category | String |
| Group | 1 - Basic |

## Problem

Reverse the words in a sentence and truncate all heading/trailing/duplicate space characters.

**Examples**

- “ I  love  Google  ” → “Google love I”

**Corner Cases**

- If the given string is null, we do not need to do anything.

## 推荐算法

**从句尾找完整单词，只在两个输出词之间放一个空格**

从右往左找词，找到后按原顺序复制整段，单词内部不用反转。跳过原来的所有空格，只在已有输出且又找到一个词时补一个空格。这样首尾空格和连续空格都不会进入结果。

句长为 n，输出长为 r。时间 O(n)，除构造结果的 O(r + 1) 空间外只用 O(1) 额外空间。

## 伪代码

```text
若输入为 null，返回 null
从句尾开始，结果为空
当左边还有未处理的字符时：
    向左跳过所有空格，若已无字符就结束
    记下词尾，再向左找到本词的开头
    若结果非空，追加一个空格
    把词首到词尾的整段按原顺序追加到结果
返回结果
```

## Solution

```java
class Solution {
    public String reverseWords(String input) {
        if (input == null) return null;
        StringBuilder result = new StringBuilder();
        int i = input.length();
        while (i > 0) {
            while (i > 0 && input.charAt(i - 1) == ' ') i--;
            if (i == 0) break;
            int end = i;
            while (i > 0 && input.charAt(i - 1) != ' ') i--;
            if (result.length() > 0) result.append(' ');
            result.append(input, i, end);
        }
        return result.toString();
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
      int end = truncate(arr);
  
      reverse(arr, end - 1);
      
      return new String(Arrays.copyOfRange(arr, 0, end));
    }
  
    public int truncate(char[] arr){
      int fast = 0;
      int slow = 0;
      int len = arr.length;
  
      while(fast < len){
        if(slow == 0 && arr[fast] == ' '){
          fast++;
          continue;
        }
  
        if(arr[fast] != ' '){
          arr[slow++] = arr[fast++];
        } else {
          if(arr[fast - 1] == ' '){
            fast++;
          } else {
            arr[slow++] = arr[fast++];
          }
        }
      }
      if(arr[slow - 1] == ' ') slow--;
  
      return slow;
    }
  
    public void reverse(char[] arr, int end){
      int fast = 0;
      int slow = 0;
  
      while(fast <= end){
        if(arr[fast] == ' '){
          swap(arr, slow, fast - 1);
  
          fast++;
          slow = fast;
        } else {
          fast ++;
        }
      }
  
      swap(arr, slow, fast - 1);
      swap(arr, 0, end);
    }
  
    public void swap(char[] arr, int left, int right){
      while(left < right){
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left ++;
        right --;
      }
    }
  }
```
