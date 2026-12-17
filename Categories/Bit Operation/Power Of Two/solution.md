# Power Of Two

| Field | Value |
| --- | --- |
| Category | Bit Operation |
| Group | 1 - Basic |

## Problem

Determine if a given integer is power of 2.

**Examples**

```text
    16 is power of 2 (2 ^ 4)
    3 is not
    0 is not
    -1 is not
```

## 推荐算法

**清除最低位的 1，检查是否还有剩余**

正整数是 2 的幂，当且仅当二进制中只有一个 1。减一会把最低的 1 变成 0，并把它右边的 0 全部变成 1。与原数按位与后，只有那个最低的 1 被清除。

时间 O(1)，空间 O(1)。

## 伪代码

```text
若 number 不大于 0，返回假
剩余位 ← number 与 (number − 1) 做按位与
若剩余位全为 0，说明原来恰有一个 1，返回真；否则返回假
```

## Solution

```java
class Solution {
    public boolean isPowerOfTwo(int number) {
        return number > 0 && (number & (number - 1)) == 0;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isPowerOfTwo(int number) {
      // Write your solution here
      if(number < 1) return false;
  
      while(number > 1){
        if(number % 2 != 0) return false;       // 如果除不进 就说明不对
        number /= 2;
      }
  
      return true;
    }
  }

/**
 * Power of 2 说明 只有一位是1
  1000000000     x
                 &
  0111111111     x - 1
-----------------------
  0000000000
*/

public class Solution {
    public boolean isPowerOfTwo(int number) {
        // Write your solution here
        if(number <= 0) return false;
        int temp = number & (number - 1);
        return temp == 0;
    }
}
```
