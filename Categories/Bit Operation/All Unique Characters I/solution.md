# All Unique Characters I

| Field | Value |
| --- | --- |
| Category | Bit Operation |
| Group | 1 - Basic |

## Problem

Determine if the characters of a given string are all unique.

**Assumptions**

```text
    The only set of possible characters used in the string are 'a' - 'z', the 26 lower case letters.
    The given string is not null.
```

**Examples**

```text
    the characters used in "abcd" are unique
    the characters used in "aba" are not unique
```

## 推荐算法

**用一个整数的 26 个二进制位记录小写字母**

只需知道每个字母是否出现过，不需要出现次数。把 a 到 z 映射到第 0 到 25 位。新字母的标记已经亮起，就说明遇到了重复字符。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
已见标记 ← 0
按顺序读取每个小写字母 c：
    生成一个标记，只把第 c − 'a' 位置为 1
    若该位已在已见标记中，返回假
    否则把这一位合并到已见标记中
所有字母都首次出现，返回真
```

## Solution

```java
class Solution {
    public boolean allUnique(String word) {
        int seen = 0;
        for (int i = 0; i < word.length(); i++) {
            int mask = 1 << (word.charAt(i) - 'a');
            if ((seen & mask) != 0) return false;
            seen |= mask;
        }
        return true;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean allUnique(String word) {
      // Write your solution here
      int[] arr = new int[26];
  
      for(char c : word.toCharArray()){
        if(arr[c - 'a'] != 0) return false;
        arr[c - 'a'] += 1;
      }
  
      return true;
    }
  }

  public class Solution {
    public boolean allUnique(String word) {
        // Write your solution here
        int dic = 0;
        for(char c : word.toCharArray()){
            int pos = c - 'a';

            if((dic >> pos & 1) == 1){
                return false;
            } else {
                dic = dic | (1 << pos);
            }
        }

        return true;
    }
}
```
