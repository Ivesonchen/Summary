# Reverse Only Vowels

| Field | Value |
| --- | --- |
| Category | String |
| Group | 1 - Basic |

## Problem

Only reverse the vowels('a', 'e', 'i', 'o', 'u') in a given string, the other characters should not be moved or changed.

**Assumptions**

- The given string is not null, and only contains lower case letters.

**Examples**

```text
"abbegi" --> "ibbega"
```

## 推荐算法

**双指针跳过辅音，只交换两端元音**

题目限定小写字母，只有 a、e、i、o、u 可以移动。最左元音应当换到最右元音的位置。交换后缩小范围，所有被跳过的辅音都留在原位。

串长为 n。时间 O(n)，可写字符数组和结果各占 O(n) 空间，双指针本身只占 O(1) 空间。

## 伪代码

```text
把输入复制为字符数组，左右指针分别指向两端
当左指针在右指针之前时：
    左指针向右跳过非元音，不越过右指针
    右指针向左跳过非元音，不越过左指针
    若两指针尚未相遇，交换这两个元音，再各向内移动一位
将数组转为字符串返回
```

## Solution

```java
class Solution {
    public String reverse(String input) {
        char[] text = input.toCharArray();
        int left = 0, right = text.length - 1;
        while (left < right) {
            while (left < right && !isVowel(text[left])) left++;
            while (left < right && !isVowel(text[right])) right--;
            if (left < right) {
                char tmp = text[left];
                text[left++] = text[right];
                text[right--] = tmp;
            }
        }
        return new String(text);
    }

    private boolean isVowel(char c) {
        return "aeiou".indexOf(c) >= 0;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String reverse(String input) {
      // Write your solution here
      int len = input.length();
      if(len == 0) return input;
      int l = 0;
      int r = len - 1;
      char[] arr = input.toCharArray();
      Set<Character> set = new HashSet<>();
      set.add('a');
      set.add('e');
      set.add('i');
      set.add('o');
      set.add('u');
  
      while(l < r){
        while(l < r && !set.contains(arr[l]) ){
          l++;
        }
        while(r > l && !set.contains(arr[r]) ){
          r--;
        }
  
        swap(arr, l, r);
        l++;
        r--;
      }
  
      return new String(arr);
    }
  
    public void swap(char[] arr, int left, int right){
      char temp = arr[left];
      arr[left] = arr[right];
      arr[right] = temp;
    }
  }
```
