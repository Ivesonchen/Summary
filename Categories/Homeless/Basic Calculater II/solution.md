# Basic Calculater II

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

Input: s = "3+2*2" Output: 7

Input: s = " 3/2" Output: 1

## Solution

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
