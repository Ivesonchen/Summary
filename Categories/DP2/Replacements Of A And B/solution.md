# Replacements Of A And B

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 1 - Basic |

## Problem

Given a string with only character 'a' and 'b', replace some of the characters such that the string becomes in the forms of all the 'b's are on the right side of all the 'a's.

Determine what is the minimum number of replacements needed.

**Assumptions**

- The given string is not null.

**Examples**

- "abaab", the minimum number of replacements needed is 1 (replace the first 'b' with 'a' so that the string becomes "aaaab").

## 推荐算法

**移动分界点，统计左右两边放错的字符**

目标串由一段 a 和一段 b 组成，任一段都可以为空。固定分界点后，左边的 b 和右边的 a 必须替换，其他字符都能保留。起初整个串在右边，代价就是 a 的总数。分界点每向右移一步，只改变刚跨过的字符的归属，所以只需调整一次计数。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
统计串中 a 的个数，作为分界点在最左端时的替换次数
最少次数 ← 当前替换次数
从左到右把每个字符移到分界点左侧：
    若是 a，当前替换次数减一
    若是 b，当前替换次数加一
    用当前替换次数更新最少次数
返回最少次数
```

## Solution

```java
class Solution {
	public int minReplacements(String input) {
		int changes = 0;
		for (int i = 0; i < input.length(); i++) {
			if (input.charAt(i) == 'a') changes++;
		}
		int best = changes;
		for (int i = 0; i < input.length(); i++) {
			changes += input.charAt(i) == 'a' ? -1 : 1;
			best = Math.min(best, changes);
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
DP: DP1[len] DP2[len]

从左到右数: 在index = i 的时候, DP1[i] = 如果把0~i全变成'a'需要多少次替换

从右到左数: 在index = i 的时候 DP2[i] = 如果吧i~len-1全变成'b'需要多少次替换.

最后算从0~len-1 , 哪里DP1[i] + DP2[i + 1] 的值最低.
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int minReplacements(String input) {
      // Write your solution here
      int len = input.length();
      if(len == 0) return 0;
      int[] dp1 = new int[len];
      int[] dp2 = new int[len];
  
      dp1[0] = 0;
      for(int i = 1; i < len; i++){
        if(input.charAt(i - 1) == 'b'){
          dp1[i] = dp1[i - 1] + 1;
        } else {
          dp1[i] = dp1[i - 1];
        }
      }
  
      dp2[len - 1] = 0;
      for(int i = len - 2; i >= 0; i--){
        if(input.charAt(i + 1) == 'a'){
          dp2[i] = dp2[i + 1] + 1;
        } else {
          dp2[i] = dp2[i + 1];
        }
      }
  
      int res = Integer.MAX_VALUE;
      for(int i = 0; i < len; i++){
        res = Math.min(res, dp1[i] + dp2[i]);
      }
  
      return res;
    }
  }
```
