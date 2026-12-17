# Array Deduplication IV

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 3 - Hard |

## Problem

Given an unsorted integer array, remove adjacent duplicate elements repeatedly, from left to right. For each group of elements with the same value do not keep any of them.

Do this in-place, using the left side of the original array. Return the array after deduplication.

**Assumptions**

- The given array is not null

**Examples**

```text
{1, 2, 3, 3, 3, 2, 2} → {1, 2, 2, 2} → {1}, return {1}
```

## 推荐算法

**把原数组前缀当栈，从左向右消除相邻重复段**

删除一段后，两侧原本隔开的元素可能变成邻居。栈顶就是左侧还留下的最后一个值。若它与当前值相同，弹出栈顶并跳过右侧连续的所有同值元素，再用新栈顶判断下一次消除。

时间 O(n)，每个位置最多入栈、出栈各一次。复用原数组只需 O(1) 工作空间，结果副本占 O(m) 空间，m 为剩余长度。

## 伪代码

```text
栈长 ← 0，读指针指向开头
当还有未读元素时：
    x ← 读指针处的值
    如果栈非空且栈顶等于 x：
        栈长减一，移除左边的 x
        读指针跳过从当前位置开始的所有连续 x
    否则把 x 写入栈顶之后，栈长加一，读指针前进
把原数组中仍在栈内的前缀复制出来并返回
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[] dedup(int[] array) {
        int size = 0, read = 0;
        while (read < array.length) {
            int x = array[read];
            if (size > 0 && array[size - 1] == x) {
                size--;
                while (read < array.length && array[read] == x) read++;
            } else {
                array[size++] = x;
                read++;
            }
        }
        return Arrays.copyOf(array, size);
    }
}
```

## 原有笔记与解法

### 原始笔记

(如果 array/string+stack 的题目看见让你用 in-place, 不要慌, 指针可以解决)

structure:

top: pointer top points to top of ‘virtual’ stack. top = -1 meaning empty stack.

leftside of top represents the numbers should be kept (including top).

cur: pointer points to current processing number

```text
如果 array[cur] == stack.top, 那么 cur 往后走, 找到第一个和 top 不一样的数. pop stack.

如果 array[cur] != stack.top, 那么把当前值 push 到 stack 上, cur++;
```

time O(n) space O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] dedup(int[] array){
  
      //edge case 可以加
      if (array.length == 0|| array.length == 1) {
          return array;
      }
  
      int top = -1, cur = 0;
  
      while(cur < array.length){
        if(top == -1 || array[top] != array[cur]){
          top++;
          array[top] = array[cur];
          cur++;
        } else {
          while(cur < array.length && array[cur] == array[top]){
            cur++;
          }
          top--;
        }
      }
  
      return Arrays.copyOfRange(array, 0, top+1);
    }
  }
```
