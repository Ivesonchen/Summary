# Compress String

| Field | Value |
| --- | --- |
| Category | String |
| Group | 3 - Hard |

## Problem

Given a string, replace adjacent, repeated characters with the character followed by the number of repeated occurrences. If the character does not has any adjacent, repeated occurrences, it is not changed.

**Assumptions**

- The string is not null

- The characters used in the original string are guaranteed to be ‘a’ - ‘z’

**Examples**

- “abbcccdeee” → “ab2c3de3”

## 推荐算法

**逐段统计相邻的相同字母，单个字母不写次数**

只合并连续的一段，不能把隔开的同一字母合并。找到一段之后只写一次字母，段长大于一才追加十进制次数。本题没有把次数限制在一位数，连续十二个 a 要写成 a12。

输入长为 n，压缩后长为 r。时间 O(n)，扫描只用 O(1) 额外空间，构造和返回结果占 O(r + 1) 空间。

## 伪代码

```text
段首指向第一个字母，结果为空
只要段首还在串内：
    从段首向右找到第一个不同字母或串尾
    写入段首字母
    段长 ← 停下的位置 − 段首
    若段长大于一，追加完整的十进制段长
    把停下的位置设为下一段的段首
返回压缩串
```

## Solution

```java
class Solution {
    public String compress(String input) {
        StringBuilder result = new StringBuilder();
        int start = 0;
        while (start < input.length()) {
            int end = start + 1;
            while (end < input.length() && input.charAt(end) == input.charAt(start)) {
                end++;
            }
            result.append(input.charAt(start));
            int count = end - start;
            if (count > 1) result.append(count);
            start = end;
        }
        return result.toString();
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String compress(String input) {
      // Write your solution here
      if(input.length() <= 1) return input;
      char[] arr = input.toCharArray();
  
      int fast = 0;
      int slow = 0;
      int start = slow;
  
      while(fast <= arr.length){
        if(fast < arr.length && arr[fast] == arr[slow]){
          fast++;
        } else {
          int dis = fast - slow;
          if(dis == 1){
            arr[start] = arr[slow];
            slow = fast;
            start++;
          } else {
            arr[start] = arr[slow];
            start++;
            String disString = String.valueOf(dis);
            for(int i = 0; i < disString.length(); i++){
              arr[start + i] = disString.charAt(i);
            }
            slow = fast;
            start += disString.length();
          }
          if(fast == arr.length) break;
        }
      }
      return new String(Arrays.copyOfRange(arr, 0, start));
    }
  }

  public int compress (char[] chars) {
    int start = 0, index = 0;
    while(index < chars.length) {
        char c = chars[index];
        int counter = 0;
        while(index < chars.length && chars[index] == c) {
            index++;
            counter++;
        }
        
        chars[start++] = c;
        if(counter != 1) {
            for(char cc : Integer.toString(counter).toCharArray())
                chars[start++] = cc;
        }
        
    }
    return start;
}
```
