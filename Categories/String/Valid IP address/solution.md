# Valid IP address

| Field | Value |
| --- | --- |
| Category | String |

## Problem

Input: IP = "172.16.254.1" Output: "IPv4" Explanation: This is a valid IPv4 address, return "IPv4".

Input: IP = "2001:0db8:85a3:0:0:8A2E:0370:7334" Output: "IPv6" Explanation: This is a valid IPv6 address, return "IPv6".

Input: IP = "2001:0db8:85a3:0:0:8A2E:0370:7334:" Output: "Neither"

Input: IP = "1e1.4.5.6" Output: "Neither"

## 推荐算法

**按分隔符保留空段，逐段检查长度、字符和数值**

题目要求完整的四段 IPv4 或八段 IPv6。切分时保留末尾空段，否则多出的分隔符可能被忽略。IPv4 只允许十进制数字，不能有多余的前导零。IPv6 每段允许一到四个十六进制字符，允许前导零，不接受省略段。

串长为 n。时间 O(n)，切分产生的子串和数组共占 O(n) 额外空间。

## 伪代码

```text
若含点号，按点号切分，否则按冒号切分，保留所有空段
若点分格式不是四段或冒号格式不是八段，返回 "Neither"
逐段检查：
    若是点分格式：
        确认长度在 1 到 3 之间，多位数首位不能为 0
        逐字符确认是 ASCII 数字并累积十进制值，值不能超过 255
    否则检查冒号格式：
        确认长度在 1 到 4 之间，每个字符只能是 0 到 9、a 到 f 或 A 到 F
    任一条件不满足就返回 "Neither"
全部通过时，点分格式返回 "IPv4"，否则返回 "IPv6"
```

## Solution

```java
class Solution {
    public String validIPAddress(String IP) {
        boolean v4 = IP.indexOf('.') >= 0;
        String[] parts = IP.split(v4 ? "\\." : ":", -1);
        if (parts.length != (v4 ? 4 : 8)) return "Neither";
        for (String part : parts) {
            if (v4 ? !decimal(part) : !hexadecimal(part)) return "Neither";
        }
        return v4 ? "IPv4" : "IPv6";
    }

    private boolean decimal(String s) {
        if (s.isEmpty() || s.length() > 3) return false;
        if (s.length() > 1 && s.charAt(0) == '0') return false;
        int value = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') return false;
            value = value * 10 + (c - '0');
        }
        return value <= 255;
    }

    private boolean hexadecimal(String s) {
        if (s.isEmpty() || s.length() > 4) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!(c >= '0' && c <= '9') && !(c >= 'a' && c <= 'f')
                    && !(c >= 'A' && c <= 'F')) return false;
        }
        return true;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
  public String validIPAddress(String IP) {
      if(IP.equals("")) return "Neither";
      if(isIP4(IP)) return "IPv4";
      if(isIP6(IP)) return "IPv6";
      return "Neither";
  }
  
  public boolean isIP4(String IP){
      if(IP.charAt(0)=='.' || IP.charAt(IP.length()-1)=='.')return false;
      String[] temp = IP.split("\\.");
      if(temp.length!=4)return false;
      for(int i=0;i<4;i++){
          try{
              if(temp[i].startsWith("0")&&temp[i].length()>1) return false;
              if(Integer.parseInt(temp[i])>255 || 
              temp[i].charAt(0)=='-' || 
              temp[i].charAt(0)=='+')return false;    
          }
          catch(NumberFormatException e){
              System.out.println("ERROR");
              return false;
          }
      }
      return true;
  }
  
  public boolean isIP6(String IP){
      if(IP.charAt(0)==':' || IP.charAt(IP.length()-1)==':')return false;
      String[] temp = IP.split(":");
      if(temp.length!=8)return false;
      for(int i=0;i<8;i++){
          if(temp[i].length()>4||temp[i].length()==0)return false;
          for(int j=0;j<temp[i].length();j++){
              if((temp[i].charAt(j)>='0' && temp[i].charAt(j)<='9') 
              || (temp[i].charAt(j)>='a' && temp[i].charAt(j)<='f') 
              || (temp[i].charAt(j)>='A' && temp[i].charAt(j)<='F')){}
              else return false;
          }
      }
      return true;   
  }
}
```
