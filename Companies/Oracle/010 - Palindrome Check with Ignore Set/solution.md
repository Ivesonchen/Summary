# Palindrome Check with Ignore Set

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | EASY |
| Topics | TWO_POINTER |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/68ace4f31bf7d2097f647f4f/practice?questionId=68ace5011bf7d2097f647f50 |

## Problem

Given two character arrays, `ignoreArray` and `inputArray`, determine whether `inputArray` forms a palindrome after skipping all characters that appear in `ignoreArray`. A palindrome is a sequence that reads the same forward and backward.

Return `true` if the filtered `inputArray` is a palindrome; otherwise, return `false`.

Note that, assuming the `inputArray` is significantly larger than `ignoreArray`, your solution must be efficient in terms of space complexity.

**Constraints:**
* 1 ≤ `ignoreArray.length` ≤ 100
* 1 ≤ `inputArray.length` ≤ 1000
* Each element in `ignoreArray` and `inputArray` is a single printable ASCII character

**Example 1:**
> **Input:** ignoreArray = ['#', '@', '!', '1', 'c'], inputArray = ['a', 's', '2', '@', 's', '2', 'a']
> **Output:** false
> **Explanation:** After skipping '@', the array becomes ['a', 's', '2', 's', '2', 'a'], which is a palindrome.

**Example 2:**
> **Input:** ignoreArray = ['#', '@'], inputArray = ['a', '#', 'b', 'c', '@', 'b', 'd']
> **Output:** false

**Example 3:**
> **Input:** ignoreArray = ['a', 'b', 'c'], inputArray = ['a', 'b', 'c', 'a', 'c', 'b', 'a']
> **Output:** true

## 推荐算法

**双指针从两端跳过忽略字符，直接比较保留项**

过滤后的首尾就是原数组两端第一个不在忽略集合中的字符。比较后同时向内移动，就能按回文所需的顺序逐对核对，不必复制更长的输入数组。全部被忽略时也算回文。

设输入长度 n，忽略表长度 m。建集合和扫描的平均时间 O(m+n)，额外空间 O(m)，可打印 ASCII 字符数固定。

## 伪代码

```text
把需要忽略的字符放入集合，左右指针分别指向输入首尾
只要左指针仍在右指针左边
    左端命中忽略集合就右移，右端命中就左移，都在相遇时停下
    若仍有一对字符且两者不同，返回假
    两端各向内移动一位
所有保留字符匹配后返回真
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
   public boolean isPalindromeAfterIgnore(char[] ignoreArray, char[] inputArray) {
       Set<Character> ignoreSet = new HashSet<>();
       for (char c : ignoreArray) ignoreSet.add(c);

       int left = 0, right = inputArray.length - 1;
       while (left < right) {
           while (left < right && ignoreSet.contains(inputArray[left])){
                left++;
            }

           while (left < right && ignoreSet.contains(inputArray[right])){
                right--;
            }

           if (left < right && inputArray[left] != inputArray[right]){
                return false;
            }

           left++;
           right--;
       }
       return true;
   }
}
```

## Signature

```java
public boolean isPalindromeAfterIgnore(char[] ignore_array, char[] input_array)
```

## Test cases

**Case 1**

```
Input:    ignore_array = ["#", "@", "!", "1", "c"]
Input:    input_array = ["a", "s", "2", "@", "s", "2", "a"]
Expected: false
```

**Case 2**

```
Input:    ignore_array = ["#", "@"]
Input:    input_array = ["a", "#", "b", "c", "@", "b", "d"]
Expected: false
```

**Case 3**

```
Input:    ignore_array = ["a", "b", "c"]
Input:    input_array = ["a", "b", "c", "a", "c", "b", "a"]
Expected: true
```

**Case 4**

```
Input:    ignore_array = ["1", "3", "5", "7", "9"]
Input:    input_array = ["1", "2", "4", "6", "4", "2", "1"]
Expected: true
```

**Case 5**

```
Input:    ignore_array = ["#", "@"]
Input:    input_array = []
Expected: true
```

**Case 6**

```
Input:    ignore_array = ["z"]
Input:    input_array = ["a"]
Expected: true
```

**Case 7**

```
Input:    ignore_array = []
Input:    input_array = ["r", "a", "c", "e", "c", "a", "r"]
Expected: true
```

**Case 8**

```
Input:    ignore_array = ["a", "b", "c", "d"]
Input:    input_array = ["a", "b", "d", "c", "z", "c", "d", "b", "a"]
Expected: true
```
