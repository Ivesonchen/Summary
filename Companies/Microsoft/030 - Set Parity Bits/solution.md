# Set Parity Bits

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | BIT_MANIPULATION |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67cf48deaca6a2fa74a72cfc/practice?questionId=67cf4b1faca6a2fa74a72cfd |

## Problem

Given a byte (8-bit), your task is to make sure there is an **even** number of `"1"`s in it by only modifying its **most significant bit (MSB)**, which is the leftmost bit in the byte and contributes the largest value to the overall number. For example, in the byte `"10101010"`, the MSB is the first digit `"1"` from the left.

Implement a function that takes a byte input and returns a new byte with an even number of `"1"`s. You are required to solve this problem using **Bit Manipulation**.

**Constraints:**
- The input is a string that contains an 8-bit byte.
- You can only modify the MSB; all other bits must remain unchanged.

**Example 1**
> **Input:** inputStr = "01111111"
> **Output:** "11111111"
> **Explanation:** The lower seven bits have seven `"1"`s, which is not an even count. Therefore, the most significant bit changes to `"1"`.

**Example 2**
> **Input:** inputStr = "00000000"
> **Output:** "00000000"

**Example 3**
> **Input:** inputStr = "10000000"
> **Output:** "00000000"

## 推荐算法

**统计低七位的 1，用最高位补成偶数个**

低七位不能改，因此最高位由它们的奇偶性唯一决定。低七位中有奇数个 1 时再补一个，否则清零。逐位取最低位能避开有符号字节右移时补入的符号位。

输入固定为 8 位。解析、计数和输出的时间 O(1)，空间 O(1)。

## 伪代码

```text
将八位二进制字符串读成一个字节
对位置 0 到 6，右移相应位数后与 1 做按位与
    取到 1 就把计数加 1
若计数为奇数，与 10000000 做按位或，否则与 01111111 做按位与
从位置 7 到 0 逐位取出并拼接，返回包含前导零的八位字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String setParityBit(String inputStr) {
        // Convert string to byte
        byte input = (byte) Integer.parseInt(inputStr, 2);

        // Count the number of 1s in the byte, ignoring the first bit (7 bits)
        int countOnes = 0;
        for (int i = 0; i < 7; i++) {
            if (((input >> i) & 1) == 1) {
                countOnes++;
            }
        }

        // If the number of ones is odd, set the first bit to 1; otherwise, set it to 0
        if (countOnes % 2 == 1) {
            input = (byte)(input | 0b10000000);  // Set the first bit to 1
        } else {
            input = (byte)(input & 0b01111111);  // Set the first bit to 0
        }

        StringBuilder binaryString = new StringBuilder();
        for (int i = 7; i >= 0; i--) {
            binaryString.append((input >> i) & 1);
        }

        return binaryString.toString();
    }
}
```

## Signature

```java
public String setParityBit(String inputStr)
```

## Test cases

**Case 1**

```
Input:    inputStr = "01111111"
Expected: "11111111"
```

**Case 2**

```
Input:    inputStr = "00000000"
Expected: "00000000"
```

**Case 3**

```
Input:    inputStr = "10000000"
Expected: "00000000"
```

**Case 4**

```
Input:    inputStr = "01010101"
Expected: "01010101"
```

**Case 5**

```
Input:    inputStr = "11100011"
Expected: "01100011"
```

**Case 6**

```
Input:    inputStr = "01101100"
Expected: "01101100"
```
