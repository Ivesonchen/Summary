# Multiply Strings

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 3 - Hard |

## Problem

Given two numbers represented as strings, return multiplication of the numbers as a string. The numbers can be arbitrarily large and are non-negative.

**Example**

- Input: "19", "20"

- Output: "380"

## 推荐算法

**用十进制数组模拟竖式乘法，逐位进位**

m 位数乘 n 位数最多有 m + n 位。下标从左向右、从 0 开始时，第 i 位和第 j 位的乘积从结果的 i + j + 1 位开始累加。每次只保留个位，把十位带到左边，输入再长也不需要转成机器整数。

两串长度为 m、n，时间 O(mn)，含结果的额外空间 O(m + n)。

## 伪代码

```text
为乘积准备 m + n 个初值为 0 的数位
从右向左处理第一个数的每一位 i，进位先清零：
	从右向左处理第二个数的每一位 j：
		把两位的乘积、位置 i + j + 1 已有的值和进位相加
		个位写回该位置，其余部分作为下一次的进位
	把本轮最后的进位写到位置 i
从左到右拼接数位，略过前导零
若所有位都被略过则返回字符串 "0"，否则返回拼好的字符串
```

## Solution

```java
class Solution {
	public String multiply(String num1, String num2) {
		int m = num1.length(), n = num2.length();
		int[] digits = new int[m + n];
		for (int i = m - 1; i >= 0; i--) {
			int x = num1.charAt(i) - '0';
			int carry = 0;
			for (int j = n - 1; j >= 0; j--) {
				int pos = i + j + 1;
				int sum = digits[pos] + x * (num2.charAt(j) - '0') + carry;
				digits[pos] = sum % 10;
				carry = sum / 10;
			}
			digits[i] = carry;
		}
		StringBuilder result = new StringBuilder();
		for (int digit : digits) {
			if (result.length() > 0 || digit != 0) result.append(digit);
		}
		return result.length() == 0 ? "0" : result.toString();
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
            需要画一画 理解 i 和 j 所指的位置
                1 2
                    1 3
                  -------
                    3 6
                  1 2
```

### 原始代码（仅供对照）

```java
public class Solution {
    public String multiply(String num1, String num2) {
      // Write your solution here
      int len1 = num1.length();
      int len2 = num2.length();
      StringBuilder sb = new StringBuilder();
  
      int[] values = new int[len1 + len2];
  
      for(int i = len1 - 1; i >= 0; i--){
        for(int j = len2 - 1; j >= 0; j--){
          int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
          int p1 = i + j, p2 = i + j + 1, sum = mul + values[p2];       // p2 代表着 后一位
          values[p1] += sum / 10;
          values[p2] = sum % 10;
        }
      }
  
      for(int val : values){
         if(sb.length() == 0 && val == 0) continue;  // 跳过leading ‘0’
         sb.append("" + val);
      }
  
      return sb.length() == 0 ? "0" : sb.toString();
    }
  }
```
