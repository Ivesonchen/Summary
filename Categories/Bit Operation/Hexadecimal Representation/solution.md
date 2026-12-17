# Hexadecimal Representation

| Field | Value |
| --- | --- |
| Category | Bit Operation |
| Group | 1 - Basic |

## Problem

Generate the hexadecimal representation for a given non-negative integer number as a string. The hex representation should start with "0x".

```text
  There should not be extra zeros on the left side.
```

**Examples**

```text
  0's hex representation is "0x0"
  255's hex representation is "0xFF"
```

## 推荐算法

**每四位二进制换成一位十六进制**

十六进制有 16 个符号，刚好能表示四位二进制。每次从右边取一组，通过字符表得到大写数字。取出顺序与书写顺序相反，最后统一翻转。数字 0 也要生成一位。

设结果有 d 位十六进制数字，时间 O(d)，空间 O(d)。

## 伪代码

```text
准备字符表 0123456789ABCDEF 和空的数字串
至少执行一次：
    用最低四位作为下标，把对应字符接到数字串末尾
    将输入右移四位
    若仍有非零位，继续取下一组
翻转数字串，最前面加上 0x 并返回
```

## Solution

```java
class Solution {
    public String hex(int number) {
        String digits = "0123456789ABCDEF";
        StringBuilder result = new StringBuilder();
        do {
            result.append(digits.charAt(number & 15));
            number >>>= 4;
        } while (number != 0);
        return "0x" + result.reverse();
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public String hex(int number) {
      // Write your solution here
      String res = "";
      String dic = "0123456789ABCDEF";
  
      int count = 0;
  
      while(number != 0 && count++ < 8){
        res = dic.charAt(number & 0xf) + res;
        number = number >> 4;
      }
  
      return res == "" ? "0x0" : "0x" + res;
    }
  }
```
