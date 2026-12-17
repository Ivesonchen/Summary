# Majority Number II

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an integer array of length L, find all numbers that occur more than 1/3 * L times if any exist.

**Assumptions**

- The given array is not null

**Examples**

```text
A = {1, 2, 1, 2, 1}, return [1, 2]
A = {1, 2, 1, 2, 3, 3, 1}, return [1]
A = {1, 2, 2, 3, 1, 3}, return []
```

## 推荐算法

**保留两名候选，抵消互异的三元组后再验票**

出现次数严格超过 n 的三分之一的值最多有两个。两个候选都有票时，遇到第三种值就各减一票，相当于删掉三个不同的数。每种值最多被删去 n 的三分之一，所以真正达标的值一定还在，但剩下的候选未必都达标。

时间 O(n)，两次扫描只用 O(1) 额外空间，结果也至多两项。

## 伪代码

```text
取两个不同的候选初值，票数都设为 0
依次读取 x：
    如果与任一候选相同，给对应候选加一票
    否则若有零票位置，把 x 放在那里并记一票
    否则两个候选各减一票
重新遍历原数组，分别统计这两个值的真实次数
只保留真实次数严格大于 n/3 的值
把保留值按升序返回
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> majority(int[] array) {
        int first = 0, second = 1;
        int a = 0, b = 0;
        for (int x : array) {
            if (x == first) a++;
            else if (x == second) b++;
            else if (a == 0) {
                first = x;
                a = 1;
            } else if (b == 0) {
                second = x;
                b = 1;
            } else {
                a--;
                b--;
            }
        }
        a = b = 0;
        for (int x : array) {
            if (x == first) a++;
            else if (x == second) b++;
        }
        List<Integer> result = new ArrayList<>();
        if (a > array.length / 3) result.add(first);
        if (b > array.length / 3) result.add(second);
        result.sort(null);
        return result;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> majority(int[] array) {
      // Write your solution here
      int times = array.length / 3;
      List<Integer> res = new ArrayList<>();
  
      Arrays.sort(array);
  
      int slow = 0;
      int fast = 0;
  
      while(slow < array.length && fast < array.length){
        while(fast < array.length && array[fast] == array[slow]){
          fast ++;
        }
        if(fast - slow > times){
          res.add(array[slow]);
        }
  
        slow = fast;
      }
      return res;
    }
  }
```
