# Strobogrammatic Number I

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 3 - Hard |
| Source | <https://github.com/grandyang/leetcode/issues/246> |

## Problem

A strobogrammatic number is a number that looks the same when rotated 180 degrees (looked at upside down).

Write a function to determine if a number is strobogrammatic. The number is represented as a string.

For example, the numbers "69", "88", and "818" are all strobogrammatic.

https://github.com/grandyang/leetcode/issues/246

## 推荐算法

**两端向中间检查旋转后对应的数字**

旋转 180 度既会颠倒位置，也会改变数字的形状。0、1、8 旋转后不变，6 和 9 互换，其余数字不合法。奇数长度要检查正中间这一位，只有旋转后仍是自身的数字能放在这里。

数字串长 n，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
记下旋转前的 01689 和对应的旋转结果 01986
两个指针分别从数字串首尾出发
当左指针不超过右指针时：
	查找左边数字在旋转前表中的位置，若找不到则返回假
	若同一位置的旋转结果与右边数字不同，返回假
	两指针各向中间移动一位
每一对都匹配，返回真
```

## Solution

```java
class Solution {
	public boolean isStrobogrammatic(String num) {
		String original = "01689";
		String rotated = "01986";
		int left = 0, right = num.length() - 1;
		while (left <= right) {
			int pos = original.indexOf(num.charAt(left));
			if (pos < 0 || rotated.charAt(pos) != num.charAt(right)) return false;
			left++;
			right--;
		}
		return true;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isStrobogrammatic(String num) {
      // Write your solution here
        Map<Character, Character> map = new HashMap<Character, Character>();
        map.put('6', '9');
        map.put('9', '6');
        map.put('0', '0');
        map.put('1', '1');
        map.put('8', '8');
      
        int l = 0, r = num.length() - 1;
        while (l <= r) {
            if (!map.containsKey(num.charAt(l))) return false;
            if (map.get(num.charAt(l)) != num.charAt(r))
                return false;
            l++;
            r--;
        }
        
        return true;
    }
  }
```
