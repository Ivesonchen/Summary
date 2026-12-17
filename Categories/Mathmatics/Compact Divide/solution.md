# Compact Divide

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 2 - Medium |

## Problem

Given two integers a and b, return the result of a / b in String with compact format. The repeated decimal part should be identified and enclosed by "()".

**Examples**

- 0 / 2 = "0"

- 4 / 2 = "2"

- 1 / 2 = "0.5"

- -14 / 12 = "-1.1(6)"

- 1 / 11 = "0.(09)"

- 1 / 0 = "NaN"

- -1 / 0 = "NaN"

## 推荐算法

**模拟长除法，记录每个余数第一次生成小数位的位置**

除数固定时，余数唯一决定下一位数字和下一个余数。再次遇到同一个余数，后面的数字就会重复。要在乘 10 之前记位置，这样 1 除以 11 得到的循环节是 09，不会漏掉开头的 0。

设 L 为结果字符串长度。哈希表查询平均耗时 O(1)，只插入一次左括号，总时间平均 O(L)，含结果的额外空间 O(L)。

## 伪代码

```text
若除数为 0，返回 "NaN"；否则被除数为 0 时返回 "0"
两数异号就先写负号，用长整数取两数的绝对值
写入整数商，求余数；若余数为 0，直接返回
写入小数点，准备余数到位置的空表
当余数不为 0 时：
	若余数已经出现，在第一次记录的位置插入左括号，末尾加右括号并停止
	否则记录当前字符串长度，作为这个余数对应的小数位位置
	将余数乘 10，用除数求出下一位商并写入，再更新余数
返回结果字符串
```

## Solution

```java
import java.util.*;

class Solution {
	public String divide(int a, int b) {
		if (b == 0) return "NaN";
		if (a == 0) return "0";
		StringBuilder result = new StringBuilder();
		if ((a < 0) != (b < 0)) result.append('-');
		long numerator = Math.abs((long) a);
		long denominator = Math.abs((long) b);
		result.append(numerator / denominator);
		long remainder = numerator % denominator;
		if (remainder == 0) return result.toString();

		result.append('.');
		Map<Long, Integer> first = new HashMap<>();
		while (remainder != 0) {
			Integer start = first.putIfAbsent(remainder, result.length());
			if (start != null) {
				result.insert(start.intValue(), '(');
				result.append(')');
				break;
			}
			remainder *= 10;
			result.append(remainder / denominator);
			remainder %= denominator;
		}
		return result.toString();
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
整数部分 正常除法    小数部分 利用map 记录重复部分的位置 之后再添加括号
```

### 原始代码（仅供对照）

```java
public class Solution {
    public String divide(int a, int b) {
      // Write your solution here
      if(b == 0) return "NaN";
      StringBuilder res = new StringBuilder();
  
      res.append(((a >= 0) ^ (b >= 0)) ? "-" : "");
  
      long aa = Math.abs((long)a);
      long bb = Math.abs((long)b);
  
      res.append(aa / bb);
      aa %= bb;
      if(aa == 0) return res.toString();
  
      res.append(".");
  
      HashMap<Long, Integer> map = new HashMap<>();
      map.put(aa, res.length());
  
      while(aa != 0){
        aa *= 10;
        res.append(aa / bb);
        aa %= bb;
        if(map.containsKey(aa)){
          int index = map.get(aa);
          res.insert(index, "(");
          res.append(")");
          break;
        } else {
          map.put(aa, res.length());
        }
      }
      return res.toString();
    }
  }
```
