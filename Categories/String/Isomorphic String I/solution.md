# Isomorphic String I

| Field | Value |
| --- | --- |
| Category | String |

## Problem

Two Strings are called isomorphic if the letters in one String can be remapped to get the second String. Remapping a letter means replacing all occurrences of it with another letter. The ordering of the letters remains unchanged. The mapping is two way and no two letters may map to the same letter, but a letter may map to itself. Determine if two given String are isomorphic.

**Assumptions**

- The two given Strings are not null.

**Examples**

- "abca" and "xyzx" are isomorphic since the mapping is

```text
'a' <-> 'x', 'b' <-> 'y', 'c' <-> 'z'.
```

- "abba" and "cccc" are not isomorphic.

## 推荐算法

**同步读两个串，检查字符映射是否一一对应**

同一个源字符必须始终指向同一个目标字符，两个不同的源字符又不能指向同一目标。用映射表检查前者，用已占用的目标集合检查后者。源和目标分开记录，所以字符可以映射到自己，也可以互换。

两串长度为 n、m，已配对的不同字符数为 d。时间平均 O(n + m)，额外空间 O(d)。

## 伪代码

```text
准备空的映射表和已占用集合
当两串都有下一个码点时，同时取出源字符 x 和目标字符 y：
    若 x 已有映射：
        若原来映射的不是 y，返回假
    否则：
        若 y 已被占用，返回假
        记下 x 对应 y，并把 y 标为已占用
返回两串是否同时读完
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean isomorphic(String source, String target) {
        PrimitiveIterator.OfInt a = source.codePoints().iterator();
        PrimitiveIterator.OfInt b = target.codePoints().iterator();
        Map<Integer, Integer> mapping = new HashMap<>();
        Set<Integer> used = new HashSet<>();
        while (a.hasNext() && b.hasNext()) {
            int x = a.nextInt(), y = b.nextInt();
            Integer old = mapping.get(x);
            if (old != null) {
                if (old != y) return false;
            } else {
                if (!used.add(y)) return false;
                mapping.put(x, y);
            }
        }
        return !a.hasNext() && !b.hasNext();
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
要排除 一对多 和 多对一 的情况   f -> g   g -> h   h -> f  这种情况是可以的
```

### 原始代码（仅供对照）

```java
public class Solution {
  public boolean isomorphic(String source, String target) {
    // Write your solution here
    if(source.length() != target.length()) return false;
    Map<Character, Character> map = new HashMap<>();
    Set<Character> set = new HashSet<>();   // set 给 target char 去重

    int i = 0;

    while(i < source.length()){
      char sourceChar = source.charAt(i);
      char targetChar = target.charAt(i);

      if(map.get(sourceChar) != null && targetChar != map.get(sourceChar)//source char 出现过  这次指向了不同的char
        || map.get(sourceChar) == null && set.contains(targetChar)){ //source char 没见过  这次指向了别人指过的target char
        return false;
      }

      map.put(sourceChar, targetChar);
      set.add(targetChar);
      // map.put(targetChar, sourceChar);
      i++;
    }

    return true;
  }
}
```
