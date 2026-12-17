# Plus One

| Field | Value |
| --- | --- |
| Category | String |
| Group | 1 - Basic |

## Problem

Given a non-negative number represented as an array of digits, plus one to the number.

```text
Input: [2, 5, 9]

Output: [2, 6, 0]
```

## 推荐算法

**只处理末尾连续的 9 和它左边的第一位**

个位加一，只有遇到 9 才需要继续向高位进位。把末尾连续的 9 原地改成 0，碰到小于 9 的数字加一就能返回。如果全部是 9，结果多一位，最高位为 1，其余位全为 0。

位数为 n。最坏时间 O(n)，除返回数组外额外空间 O(1)，仅在最高位也进位时新建 O(n) 空间的数组。

## 伪代码

```text
从最低位向最高位扫描：
    若当前数字小于 9：
        把这一位加一，返回原数组
    否则把这一位改为 0，继续向高位进位
新建比原来多一位的全零数组
把第一位置为 1，返回新数组
```

## Solution

```java
class Solution {
    public int[] plus(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] expanded = new int[digits.length + 1];
        expanded[0] = 1;
        return expanded;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] plus(int[] digits) {
      // Write your solution here
      int ext = 1;
      for(int i = digits.length - 1; i >= 0; i--){
        int sum = digits[i] + ext;
  
        digits[i] = sum % 10;
        ext = sum / 10;
      } //末位加一  ext 处理进位问题         到这里是结果长度和 原来的长度一样  （没有溢出进位）
  
      // 如果还要往前再进位    ext 放新结果第一位   后面的直接拷贝
      if(ext != 0) {
        int[] newRes = new int[digits.length + 1];
  
        newRes[0] = ext;
        for(int i = 0; i < digits.length; i ++){
          newRes[i + 1] = digits[i];
        }
  
        return newRes;
      }
  
      return digits;
    }
  }
```
