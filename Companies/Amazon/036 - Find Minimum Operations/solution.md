# Find Minimum Operations

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a25279c5f86173882e3d8e/practice?questionId=67a25626c5f86173882e3d8f |

## Problem

A company stores grayscale images as binary strings, where `'1'` represents a white pixel and `'0'` represents a black pixel. The reverse of an image is simply the binary string read backward. To create a backup, you are allowed to perform the following operation any number of times: remove any character from the string and append it to the end.

Given a binary string `image`, determine the **minimum number of operations** required to transform it into its reverse.

**Example 1:**
> **Input:** image = "0100110"
> **Output:** 3
> **Explanation:** "010<u>0</u>110" => "0<u>1</u>01100" => "0<u>0</u>11001" => "0110010"
> 1. Move the "0" at index "3" to the end:  "0100110" → "0101100"
> 2. Move the "1" at index "1" to the end:  "0101100" → "0011001"
> 3. Move the "0" at index "1" to the end:  "0011001" → "0110010"

**Example 2:**
> **Input:** image = "00110101"
> **Output:** 3
> **Explanation:** "001<u>1</u>0101" => "<u>0</u>0101011" => "<u>0</u>1010110" => "10101100"

**Example 3:**
> **Input:** image = "101011"
> **Output:** 2
> **Explanation:** "1<u>0</u>1011" => "1101<u>1</u>0" => "110101"

## 推荐算法

**找出能原地保留的最长目标前缀**

每次只能把一个字符移到末尾，所以从未移动的字符保持原相对次序，并且必然构成目标串的前缀。贪心地为目标的下一位找最早匹配，就能保留尽可能多的字符。其余字符按目标剩余部分的次序移到尾部即可。

时间 O(n)，额外空间 O(1)，从原串末端反向取字符而不额外构造逆序串。

## 伪代码

```text
目标是原串的逆序，已保留长度先设为 0
从左向右扫描原串，下一位期望字符取自原串倒数第「已保留长度 + 1」位
    若当前字符正是期望字符，就保留它并把已保留长度加一
    否则把它留到后面移动，继续寻找当前期望字符
返回总长度减已保留长度
```

## Solution

```java
class Solution {
    public int findMinimumOperations(String image) {
        int n = image.length(), kept = 0;
        for (int i = 0; i < n; i++) {
            if (image.charAt(i) == image.charAt(n - 1 - kept)) kept++;
        }
        return n - kept;
    }
}
```

## Signature

```java
public int findMinimumOperations(String image)
```

## Test cases

**Case 1**

```
Input:    image = "0100110"
Expected: 3
```

**Case 2**

```
Input:    image = "00110101"
Expected: 3
```

**Case 3**

```
Input:    image = "101011"
Expected: 2
```

**Case 4**

```
Input:    image = "0000000"
Expected: 0
```

**Case 5**

```
Input:    image = "1011001101"
Expected: 0
```

**Case 6**

```
Input:    image = "1101010110"
Expected: 4
```
