# Basic Calculater II

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

Input: s = "3+2*2" Output: 7

Input: s = " 3/2" Output: 1

## 推荐算法

**先结算乘除项，再把各项相加**

把没有括号的表达式看成若干带符号的乘除项。保留一个尚未结算的项，乘除直接改变它，遇到下一项的加减号时才把它计入总和。例如 3 + 2 × 2 中，最后两个 2 要先合成 4。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
总和、当前项和正在读取的数字都置 0，前一个运算符先设为加号
逐个读取字符，在末尾补一个加号以结算最后一个数字
    跳过空格，连续数字按十进制拼成一个数
    遇到运算符时，根据前一个运算符处理刚读完的数：
        加减：把旧项加入总和，新项取该数或它的相反数
        乘除：直接更新当前项，整数除法向零截断
    记住新运算符并清空数字
返回总和加上尚未计入的最后一项
```

## Solution

```java
class Solution {
    public int calculate(String s) {
        int sum = 0, term = 0, number = 0;
        char op = '+';
        for (int i = 0; i <= s.length(); i++) {
            char c = i == s.length() ? '+' : s.charAt(i);
            if (c == ' ') continue;
            if (c >= '0' && c <= '9') {
                number = number * 10 + (c - '0');
                continue;
            }
            switch (op) {
                case '+', '-' -> {
                    sum += term;
                    term = op == '+' ? number : -number;
                }
                case '*' -> term *= number;
                case '/' -> term /= number;
                default -> throw new IllegalArgumentException("Invalid operator: " + op);
            }
            op = c;
            number = 0;
        }
        return sum + term;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
  public int calculate(String s) {
      int len;
      if(s==null || (len = s.length())==0) return 0;
      Stack<Integer> stack = new Stack<Integer>();
      int num = 0;
      char sign = '+';
      for(int i = 0; i < len; i++){
          if(Character.isDigit(s.charAt(i))){
              num = num * 10 + s.charAt(i) - '0';
          }
          if((!Character.isDigit(s.charAt(i)) && s.charAt(i)) != ' ' || i == len - 1){
              if(sign == '-'){
                  stack.push(-num);
              }
              if(sign == '+'){
                  stack.push(num);
              }
              if(sign == '*'){
                  stack.push(stack.pop() * num);
              }
              if(sign == '/'){
                  stack.push(stack.pop() / num);
              }
              sign = s.charAt(i);
              num = 0;
          }
      }
  
      int re = 0;
      for(int i:stack){
          re += i;
      }
      return re;
  }
}
```
