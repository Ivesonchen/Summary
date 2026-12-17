# Additive Number

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 4 - Advanced |

## Problem

Additive number is a string whose digits can form additive sequence.

A valid additive sequence should contain at least three numbers. Except for the first two numbers, each subsequent number in the sequence must be the sum of the preceding two.

For example: "112358" is an additive number because the digits can form an additive sequence: 1, 1, 2, 3, 5, 8.

1 + 1 = 2, 1 + 2 = 3, 2 + 3 = 5, 3 + 5 = 8 "199100199" is also an additive number, the additive sequence is: 1, 99, 100, 199.

1 + 99 = 100, 99 + 100 = 199 Note: Numbers in the additive sequence cannot have leading zeros, so sequence 1, 2, 03 or 1, 02, 3 is invalid.

Given a string containing only digits '0'-'9', write a function to determine if it's an additive number.

## 推荐算法

**只枚举前两个数的切点，之后逐项做十进制加法**

前两项选定后，下一项只能是它们的和，不需要继续猜切点。把和写成没有多余前导零的十进制串，和当前位置逐字匹配。按位加法不会受 long 的位数限制。第二个切点必须在串尾之前，保证至少还要匹配一项。

设数字串长 n。切点组合有 O(n²) 种，每种从头到尾的加法和匹配合计 O(n) 时间，最坏总时间 O(n³)，保留相邻两项及其和的额外空间 O(n)。

## 伪代码

```text
枚举第一项的结束位置，至少给后两项各留一位：
    若第一项以 0 开头且超过一位，停止延长
    枚举第二项的结束位置，至少给第三项留一位：
        若第二项有多余的前导零，停止延长
        令 a、b 为这两段，游标指向第三项开头
        当游标还没到串尾：
            从个位起带进位相加，得到 a+b 的十进制串 t
            若当前后缀不以 t 开头，放弃这对切点
            否则游标越过 t，令 (a,b) ← (b,t)
        若恰好匹配到串尾，返回真
返回假
```

## Solution

```java
class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int i = 1; i <= n - 2; i++) {
            if (i > 1 && num.charAt(0) == '0') break;
            for (int j = i + 1; j < n; j++) {
                if (j > i + 1 && num.charAt(i) == '0') break;
                String a = num.substring(0, i), b = num.substring(i, j);
                int pos = j;
                while (pos < n) {
                    String sum = add(a, b);
                    if (!num.startsWith(sum, pos)) break;
                    pos += sum.length();
                    a = b;
                    b = sum;
                }
                if (pos == n) return true;
            }
        }
        return false;
    }

    private String add(String a, String b) {
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        StringBuilder digits = new StringBuilder();
        while (i >= 0 || j >= 0 || carry != 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            digits.append(sum % 10);
            carry = sum / 10;
        }
        return digits.reverse().toString();
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isAdditiveNumber(String num) {
      // Write your solution here
      int L = num.length();

      // choose the first number A
      for(int i = 1; i <= (L - 1)/2; i++){
        if(num.charAt(0) == '0' && i >= 2) break; // number can't start with '0' if length of number is greater than 2;
        //choose the second number B
        for(int j=i+1; L-j >= j-i && L-j >= i; j++){
          if(num.charAt(i) == '0' && j-i >= 2) break; // number validation
  
          long num1 = Long.parseLong(num.substring(0, i));
          long num2 = Long.parseLong(num.substring(i, j));
          String substr = num.substring(j);
  
          if(isAdditive(substr, num1, num2)) return true;
        }
      }
  
      return false;
    }
    
    public boolean isAdditive(String str, long num1, long num2){
      if(str.equals("")) return true;       // reach the end of string means True
  
      long sum = num1 + num2;
  
      String s = ((Long)sum).toString();
      if(!str.startsWith(s)) return false;      // checking the sum with .startsWith() function
  
      return isAdditive(str.substring(s.length()), num2, sum);   // recursively checking the rest of the string
    }
  }
```
