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
