# All Unique Characters II

| Field | Value |
| --- | --- |
| Category | Bit Operation |
| Group | 1 - Basic |

## Problem

Determine if the characters of a given string are all unique.

**Assumptions**

```text
    We are using ASCII charset, the value of valid characters are from 0 to 255
    The given string is not null
```

**Examples**

```text
    all the characters in "abA+\8" are unique
    "abA+\a88" contains duplicate characters
```

## 推荐算法

**把 256 个字符分成四组位图**

字符范围扩大到 0 至 255，一个整数无法放下所有标记。用四个 64 位整数，每个字符先按编码除以 64 找到分组，再用余数确定组内位置。这样大小写和标点都有独立标记。

时间 O(n)，额外空间 O(1)，位图固定占 256 位。

## 伪代码

```text
把四个分组的所有位清零
依次读取每个字符的编码 c：
    分组 ← c 整除 64，位号 ← c 对 64 取余
    查看该组的这一位，若已经置位，返回假
    只把这一位置为 1，保留其他标记
遍历结束没有重复，返回真
```

## Solution

```java
class Solution {
    public boolean allUnique(String word) {
        long[] seen = new long[4];
        for (int i = 0; i < word.length(); i++) {
            int code = word.charAt(i);
            int group = code / 64;
            long mask = 1L << (code % 64);
            if ((seen[group] & mask) != 0) return false;
            seen[group] |= mask;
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
        int[] arr = new int[256];

        for(char c : word.toCharArray()){
            if(arr[c] != 0) return false;
            arr[c] += 1;
        }

        return true;
    }
}

public class Solution {
    public boolean allUnique(String word) {
      // Write your solution here
      int[] dic = new int[8];
  
      for(char c : word.toCharArray()){
        int pos = (int) c;
  
        int row = pos / 32;
        int col = pos % 32;
  
        if((dic[row] >> col & 1) == 1){
          return false;
        } else {
          dic[row] = dic[row] | (1 << col);
        }
      }
      return true;
    }
  }
```
