# Restore IP Addresses

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |
| Group | 3 - Hard |

## Problem

Given a string containing only digits, restore it by retiring all possible valid IP address combinations.

Input:  ”25525511135”

```text
Output: [“255.255.11.135”, “255.255.111.35”]
```

## 推荐算法

**用四层回溯决定 IPv4 每段占几位**

每段只能用一到三位，值不能超过 255，首位是 0 时只能单独成段。假如还缺 r 段，剩下的数字必须在 r 到 3r 位之间。先检查长度，能排除段数用完却还剩数字的切法。

固定四段，每层至多 3 个选择，搜索时间上界 O(3^4)，递归和分段数组占 O(4) 额外空间。每个输出最多 15 个字符，U 个结果占 O(U) 空间。

## 伪代码

```text
从第 0 位开始，依次填写四段
填写(起点, 已填段数)：
    r ← 4 − 已填段数；若剩余位数不在 [r,3r] 之间，返回
    若 r 为 0，用点号连接四段，保存并返回
    从起点起逐位累加本段的值，最多取三位：
        若首位为 0 却要取多位，或值超过 255，结束本层循环
        把这段写入当前槽，从下一位递归填写下一段
        返回后下一种长度直接覆盖当前槽
返回所有地址
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> Restore(String ip) {
        List<String> result = new ArrayList<>();
        fill(ip, 0, 0, new String[4], result);
        return result;
    }

    private void fill(String s, int start, int filled, String[] parts, List<String> result) {
        int left = 4 - filled, digits = s.length() - start;
        if (digits < left || digits > 3 * left) return;
        if (left == 0) {
            result.add(String.join(".", parts));
            return;
        }
        int value = 0;
        for (int end = start; end < s.length() && end - start < 3; end++) {
            if (end > start && s.charAt(start) == '0') break;
            value = value * 10 + s.charAt(end) - '0';
            if (value > 255) break;
            parts[filled] = s.substring(start, end + 1);
            fill(s, end + 1, filled + 1, parts, result);
        }
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public List<String> Restore(String ip) {
      // Write your solution here
      List<String> res = new ArrayList<>();
  
      if(ip.length() > 12) return res;
  
      dfs(res, new ArrayList<>(), ip, 0, 0);
  
      return res;
    }
  
    public void dfs(List<String> res, List<String> list, String ip, int start, int len){
      if(list.size() > 4 || len > ip.length()) return;
      if(list.size() == 4 && len == ip.length()){
        res.add(String.join(".", list));
        return;
      }
  
      for(int i = 1; i <= 3; i++){
        if(start + i > ip.length()) break;
        String str = ip.substring(start, start + i);
  
        if(!isValid(str)) continue;
  
        list.add(str);
        dfs(res, list, ip, start + i, len + i);
        list.remove(list.size() - 1);
      }
    }
  
    public boolean isValid(String s){
      if(s.length() > 1 && s.startsWith("0")) return false;
  
      int n = Integer.valueOf(s);
      return n <= 255;
    }
}
```
