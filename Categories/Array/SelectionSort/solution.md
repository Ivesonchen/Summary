# SelectionSort

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 1 - Basic |

## Problem

Given an array of integers, sort the elements in the array in ascending order. The selection sort algorithm should be used to solve this problem.

**Examples**

```text
{1} is sorted to {1}
{1, 2, 3} is sorted to {1, 2, 3}
{3, 2, 1} is sorted to {1, 2, 3}
{4, 2, -3, 6, 1} is sorted to {-3, 1, 2, 4, 6}
```

**Corner Cases**

- What if the given array is null? In this case, we do not need to do anything.
- What if the given array is of length zero? In this case, we do not need to do anything.

## 推荐算法

**选择排序，每轮把剩余的最小值交换到最前面**

已排好的前缀存放全数组最小的若干个数。扫描剩余部分时只记住最小值的位置，整轮结束再交换一次。这样每轮都能确定一个最终位置，最后一个数无需再选。

时间 O(n²)，即使数组本来有序也要扫描每个后缀。额外空间 O(1)，最多交换 n − 1 次。

## 伪代码

```text
如果数组为 null 或不足两项，直接返回它
从首项到倒数第二项逐个确定位置 i：
    暂时把 i 记为最小值位置
    扫描 i 右侧所有元素：
        如果发现更小的值，更新最小值位置
    若最小值不在 i，就交换这两个位置的数
返回原数组
```

## Solution

```java
class Solution {
    public int[] solve(int[] array) {
        if (array == null || array.length < 2) return array;
        for (int i = 0; i < array.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[min]) min = j;
            }
            if (min != i) {
                int x = array[i];
                array[i] = array[min];
                array[min] = x;
            }
        }
        return array;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
{4, 2, -1, 0}
```

思想就是 maintain 一个数组的两个部分  前一部分是一个 sort好的array （因为每次添加的都是剩下数组里面的最小值） 后一部分是一个 unsorted的 array 只用来每次找最小值就好

从头index开始 再来一个循环找出包含头在内的 最小值 的index， 保存下来这个index 然后 这个index的值 和 头所在位置 交换 循环完毕

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] solve(int[] array) {
      // Write your solution here
  
      for(int i = 0; i < array.length; i ++){
  
        int smallIndex = i;
        for(int j = smallIndex; j < array.length; j++){
          //find smallest ele
          if(array[j] < array[smallIndex]){
            smallIndex = j;
          }
        }
        int temp = array[i];
        array[i] = array[smallIndex];
        array[smallIndex] = temp;
      }
  
      return array;
    }
  }
  
  //time complixity O(n**2)
  //space complixity O(1)
```
