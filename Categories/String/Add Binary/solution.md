# Add Binary

| Field | Value |
| --- | --- |
| Category | String |
| Group | 1 - Basic |

## Problem

Given two binary strings, return their sum (also a binary string).

Input: a = “11”

```text
        b = “1”
```

Output: “100”

## 推荐算法

**从最低位开始逐位相加并传递进位**

同一位的两个数字和进位相加，和最多为 3。除以 2 的余数是本位，商是下一位的进位。先写低位，最后反转一次，不必把整串转成有位数限制的整数。

两串长度为 n、m。时间 O(max(n, m))，除 O(max(n, m)) 的缓冲区和输出外，额外空间 O(1)。

## 伪代码

```text
两指针分别从两串末尾开始，进位 ← 0，结果为空
只要任一串还有位数或仍有进位：
    本位和 ← 进位
    若第一串还有数字，加上它的末位并向左移一位
    若第二串还有数字，同样加上末位并向左移一位
    把本位和除以 2 的余数追加到结果
    进位 ← 本位和除以 2 的整数商
反转结果并返回
```

## Solution

```java
class Solution {
    public String addBinary(String a, String b) {
        int i = a.length() - 1, j = b.length() - 1;
        int carry = 0;
        StringBuilder bits = new StringBuilder();
        while (i >= 0 || j >= 0 || carry != 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            bits.append(sum % 2);
            carry = sum / 2;
        }
        return bits.reverse().toString();
    }
}
```

## 原有笔记与解法

### 原始笔记

Tao-Lu  注意这种双指针 while 循环的 合理使用

```text
我们可以 "或" 这种条件 使用sum 来贯穿 数组a 和 b对应数值的加和    来减少代码的冗余
```

### 原始代码（仅供对照）

```java
public class Solution {
  public String addBinary(String a, String b) {
    // Write your solution here
    StringBuilder sb = new StringBuilder();
    char[] arrA = a.toCharArray();
    char[] arrB = b.toCharArray();

    int i = arrA.length - 1;
    int j = arrB.length - 1;
    int c = 0;
    while(i >= 0 || j >= 0){
      int newRes = c;
      if(i >= 0) {
        newRes += Integer.parseInt(String.valueOf(arrA[i]));
        i--;
      }

      if(j >= 0) {
        newRes += Integer.parseInt(String.valueOf(arrB[j]));
        j--;
      }

      sb.append(String.valueOf(newRes % 2));
      c = newRes / 2;
    }

    if(c > 0) {
      sb.append(String.valueOf(c));
    }

    return sb.reverse().toString();
  }
}
```
