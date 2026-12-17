# Right Shift By N Characters

| Field | Value |
| --- | --- |
| Category | String |
| Group | 1 - Basic |

## Problem

Right shift a given string by n characters.

**Assumptions**

- The given string is not null. n >= 0.

**Examples**

```text
"abc", 4 -> "cab"
```

## 推荐算法

**按字符数取余，把末段移到开头**

右移一整圈后字符串不变。若实际位移是 k，只需把最后 k 个字符整体接到前面，两段内部的顺序都不变。按码点找切分位置，就不会把一个字符从中间切开。

设串长为 L。时间 O(L)，拼接缓冲区和返回串各占 O(L) 空间，位移 n 再大也不增加循环次数。

## 伪代码

```text
计算原串的码点数 L，若为零，返回原串
k ← n 除以 L 的余数
若 k 为零，返回原串
从末尾向前数 k 个码点，记下切分位置
按后段、前段的次序处理这两段：
    把这一段按原顺序追加到结果
返回拼接结果
```

## Solution

```java
class Solution {
    public String rightShift(String input, int n) {
        int length = input.codePointCount(0, input.length());
        if (length == 0) return input;
        int k = n % length;
        if (k == 0) return input;
        int cut = input.offsetByCodePoints(input.length(), -k);
        return new StringBuilder(input.length())
                .append(input, cut, input.length())
                .append(input, 0, cut)
                .toString();
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
    a b c             c a b
    0 1 2
```

Tao-Lu

### 原始代码（仅供对照）

```java
public class Solution {
  public String rightShift(String input, int n) {
    // Write your solution here
    int len = input.length();
    if(len == 0) return input;
    int shift = n % len;

    char[] arr = input.toCharArray();

    reverse(arr, 0, len - 1 - shift);
    reverse(arr, len - shift, len - 1);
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
