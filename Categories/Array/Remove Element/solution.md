# Remove Element

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an array and a value, remove all instances of that value in place and return the new length. The order of elements can be changed. It doesn't matter what you leave beyond the new length.

## 推荐算法

**用有效区的末项覆盖目标值，缩短有效长度**

只要求返回新长度，前缀内部顺序不限，后缀也不用清空。遇到待删元素时把最后一个候选移过来，缩短有效区。新搬来的值还没检查，可能也要删除。

时间 O(n)，额外空间 O(1)。每轮要么确认一个保留值，要么缩短一次有效区。

## 伪代码

```text
有效长度 ← 数组长度，检查位置 ← 0
当检查位置小于有效长度时：
    若当前值等于目标：
        有效长度减一
        用下标为新有效长度的元素覆盖当前值
    否则检查位置向前走一步
返回有效长度
```

## Solution

```java
class Solution {
    public int removeElement(int[] nums, int target) {
        int length = nums.length, i = 0;
        while (i < length) {
            if (nums[i] == target) {
                length--;
                nums[i] = nums[length];
            } else {
                i++;
            }
        }
        return length;
    }
}
```

## 原有笔记与解法

### 原始笔记

Remove Element Time Complexity: O(n), Space Complexity: O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int removeElement(int[] nums, int target) {
        int index = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] != target) {
                nums[index++] = nums[i];
            }
        }
        return index;
    }
};

// Tao-Lu
// 两个指针 都从左边 开始    start  index
// 相关题目    move zero to then end
```
