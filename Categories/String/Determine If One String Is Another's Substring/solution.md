# Determine If One String Is Another's Substring

| Field | Value |
| --- | --- |
| Category | String |
| Group | 2 - Medium |

## Problem

Determine if a small string is a substring of another large string.

Return the index of the first occurrence of the small string in the large string.

Return -1 if the small string is not a substring of the large string.

**Assumptions**

- Both large and small are not null
- If small is empty string, return 0

**Examples**

- “ab” is a substring of “bcabc”, return 2
- “bcd” is not a substring of “bcabc”, return -1
- "" is substring of "abc", return 0

## 推荐算法

**固定长度滚动哈希，哈希相同后逐字符确认**

子串要求连续，候选只能是与小串等长的窗口。把每个窗口看作若干位组成的数，右移一位时先扣掉最高位，再乘基数并加入新字符。哈希不同一定不匹配，相同仍可能碰撞，所以要核对原文后才能返回起点。

大串长 n，小串长 m，哈希相同的窗口有 h 个。时间上界 O(n + m + hm)，碰撞少时接近线性，最坏 O(nm)。额外空间 O(1)。

## 伪代码

```text
若小串为空，返回 0，若小串比大串长，返回 −1
按同一基数和模数计算小串、首个窗口的哈希，并算出最高位的权重
按起点从小到大检查每个长度为 m 的窗口：
    若哈希相同且窗口逐字符等于小串，返回当前起点
    若已是最后一个窗口，结束扫描
    从哈希扣去最左字符乘最高位权重的贡献，取非负余数
    将余数乘基数，加上下一个字符并再次取模
返回 −1
```

## Solution

```java
class Solution {
    public int strstr(String large, String small) {
        int n = large.length(), m = small.length();
        if (m == 0) return 0;
        if (m > n) return -1;
        final long base = 65_537, mod = 1_000_000_007;
        long goal = 0, window = 0, power = 1;
        for (int i = 0; i < m; i++) {
            goal = (goal * base + small.charAt(i)) % mod;
            window = (window * base + large.charAt(i)) % mod;
            if (i > 0) power = power * base % mod;
        }
        for (int start = 0; start <= n - m; start++) {
            if (window == goal && large.regionMatches(start, small, 0, m)) return start;
            if (start == n - m) break;
            long outgoing = large.charAt(start) * power % mod;
            window = (window - outgoing + mod) % mod;
            window = (window * base + large.charAt(start + m)) % mod;
        }
        return -1;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
  bcabc
  i

  ab
  j
```

O(m * n)  合适的移动指针就好

### 原始代码（仅供对照）

```java
public class Solution {
    public int strstr(String large, String small) {
      // Write your solution here
      if(small.length() == 0) return 0;
      if(large.length() < small.length()) return -1;
  
      int i = 0;
      int j = 0;
      int start = 0;
  
      while (i < large.length()){
        if(large.charAt(i) != small.charAt(j)){
          if(j != 0){
            // 小字符串 匹配一半
            i = start + 1;
            j = 0;
          } else {
            // 小字符串 开头就不匹配
            i++;
            // j++;
          }
        } else {
          if(j == 0) start = i;
          i++;
          j++;
        }
  
        if(j == small.length()) return start;
      }
  
      return -1;
    }
  }
```
