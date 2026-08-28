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
