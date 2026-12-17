# Pascal Triangle Encryption

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | QUEUE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67ccd7733363b83a81fc9980/practice?questionId=67ccdb573363b83a81fc9983 |

## Problem

In order to ensure maximum security, the developers at a company employ multiple encryption methods to keep user data protected.

In one method, numbers are encrypted using a scheme called *"ascal Triangle"*. When an array of digits is fed to this system, it sums the adjacent digits. It then takes the rightmost digit (least significant digit) of each addition for the next step. Thus, the number of digits in each step is reduced by 1. This procedure is repeated until there are only 2 digits left, and this sequence of 2 digits forms the encrypted number.

Given the initial sequence of the digits of numbers, find the encrypted number. You should return a string of digits representing the encrypted number.

**Constraints:**
- 2 <= `numbers.length` <= `$${10^3}$$`
- 0 <= `numbers[i]` <= 9

**Example 1:**

> **Input:** numbers = [4, 5, 6, 7]
> **Output:** "04"
> **Explanation:** The following steps were applied to obtain the encrypted number "04".
><img src="https://res.cloudinary.com/algro/image/upload/v1742246374/production/post/67ccd7733363b83a81fc9980/ublaswmgtqnatbgiafe6.png" alt="" height="300" width="500" />

**Example 2:**
> **Input:** numbers = [1, 1, 1, 1, 1]
> **Output:** "88"

**Example 3:**
> **Input:** numbers = [0, 0, 0, 0]
> **Output:** "00"

## 推荐算法

**用队列逐层生成相邻数字之和的个位**

下一层的每一位都来自当前层中相邻的两个数字。第一个数用完就可以出队，第二个数稍后还要与它右边的数相加。用本层长度限制计算次数，避免把刚生成的下一层当作旧数据。

每层长度减一，总时间 O(n²)，队列空间 O(n)。

## 伪代码

```text
让所有输入数字按原顺序入队
当本层还有两个以上的数字时，先记下要生成的新层长度
    每次取走队首，与新的队首相加，只保留个位并放入队尾
    生成完本层所有相邻对后，取走剩下的最后一个旧数字
将队列最后两个数字按顺序拼成字符串，保留开头的零
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String pascalTriangleEncryption(int[] numbers) {
        LinkedList<Integer> queue = new LinkedList<>();
        for (int digit : numbers) {
            queue.add(digit);
        }

        int length = queue.size();
        for(int i = length - 1; i > 1; i--) {
            for(int j = 0; j < i; j++) {
                queue.add((queue.poll() + queue.peek()) % 10);
                if(j == i - 1) {
                    queue.poll();
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!queue.isEmpty()) {
            sb.append(queue.poll());
        }
        return sb.toString();
     }
}
```

## Signature

```java
public String pascalTriangleEncryption(int[] numbers)
```

## Test cases

**Case 1**

```
Input:    numbers = [4, 5, 6, 7]
Expected: "04"
```

**Case 2**

```
Input:    numbers = [1, 1, 1, 1, 1]
Expected: "88"
```

**Case 3**

```
Input:    numbers = [0, 0, 0, 0]
Expected: "00"
```

**Case 4**

```
Input:    numbers = [9, 8, 7, 6, 5]
Expected: "02"
```

**Case 5**

```
Input:    numbers = [2, 2]
Expected: "22"
```

**Case 6**

```
Input:    numbers = [9, 1, 9, 1, 9]
Expected: "00"
```
