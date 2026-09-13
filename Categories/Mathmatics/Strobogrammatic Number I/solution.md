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

## Solution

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
