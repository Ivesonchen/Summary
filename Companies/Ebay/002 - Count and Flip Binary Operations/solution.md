# Count and Flip Binary Operations

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | STRING, ARRAY |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a18eb3cc81f779dc6a2310e/practice?questionId=6a18ebdbc81f779dc6a23112 |

## Problem

You are given a string `binaryString` consisting only of the characters `'0'` and `'1'`, together with an array `requests` describing operations to apply to it. Each entry of `requests` is one of two forms:

- `"count:<index>"` returns the number of `'1'`s in `binaryString` from position `0` through the given **0-based** `<index>`, **inclusive**.
- `"flip"` flips every character of `binaryString` in place: every `'0'` becomes `'1'` and every `'1'` becomes `'0'`.

Requests are processed from left to right. Every `"flip"` permanently updates the string before any later request observes it, so subsequent `"count"` requests are evaluated against the current (possibly flipped) string.

Return an array `answers`, where `answers[k]` is the answer to the `$$k^{\text{th}}$$` `"count"` request in the order the `"count"` requests appear. `"flip"` requests do not contribute an entry to `answers`.

**Constraints:**
- 1 ≤ `binaryString.length` ≤ 10<sup>5</sup>
- `binaryString[i]` ∈ {`'0'`, `'1'`}
- 1 ≤ `requests.length` ≤ 10<sup>5</sup>
- For each `"count:<index>"` request: 0 ≤ `<index>` < `binaryString.length`

**Example 1:**
> **Input:** binaryString = "0000101", requests = ["count:4", "count:6", "flip", "count:4", "flip", "count:2"]
> **Output:** [1, 2, 4, 0]
> **Explanation:**
> - `"count:4"`: the current string is "0000101", and its prefix through index 4 is "00001", which contains one `'1'`. The answer is 1.
> - `"count:6"`: the current string is still "0000101", and its prefix through index 6 is the full string "0000101", which contains two `'1'`s. The answer is 2.
> - `"flip"`: the string becomes "1111010".
> - `"count:4"`: the prefix of "1111010" through index 4 is "11110", which contains four `'1'`s.
> - `"flip"`: the string becomes "0000101" again.
> - `"count:2"`: the prefix through index 2 is "000", which contains zero `'1'`s.

**Example 2:**
> **Input:** binaryString = "1100110", requests = ["count:6", "flip", "flip", "count:6", "flip", "count:6"]
> **Output:** [4, 4, 3]

**Example 3:**
> **Input:** binaryString = "10110100", requests = ["count:0", "count:3", "flip", "count:3", "count:7", "flip", "count:7"]
> **Output:** [1, 3, 1, 4, 4]

## 推荐算法

**预存原串前缀中 1 的个数，只记录整串翻转的奇偶性**

整串翻转两次等于没有翻转。奇数次翻转后，原来的 0 才是现在的 1，所以用前缀长度减去原有的 1 的个数即可。查询下标包含在范围内，长度要加一。

设串长 n，共 q 条请求，其中 c 条计数。按题设下标位数有界计，总时间 O(n + q)，前缀表空间 O(n)，结果空间 O(c)。

## 伪代码

```text
令前缀表第 0 项为零，逐位累计原串前 i 个字符中 1 的个数
先数出计数请求的条数以分配结果数组，翻转标记初始为假
按请求顺序处理
    遇到 flip 就切换翻转标记，不写入答案
    遇到 count:i 就令长度为 i + 1，查出原前缀的 1 的个数
        未翻转时写入原个数，已翻转时写入长度减原个数
返回按计数请求顺序填写的数组
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[] processBinaryOperations(String binaryString, String[] requests) {
        int n = binaryString.length();
        int[] prefix = new int[n + 1]; // prefix[i+1] is number of '1's in binaryString[0, i]

        for (int i = 0; i < n; i++) {
            int bit = binaryString.charAt(i) == '1' ? 1 : 0;
            prefix[i + 1] = prefix[i] + bit;
        }

        int countRequests = 0;
        for (String req : requests) {
            if (!req.equals("flip")) {
                countRequests = countRequests + 1;
            }
        }

        int[] answers = new int[countRequests];
        int writeIndex = 0;
        int flipParity = 0;

        for (String req : requests) {
            if (req.equals("flip")) {
                flipParity = 1 - flipParity;
            } else {
                int idx = Integer.parseInt(req.substring(6));
                int onesInPrefix = prefix[idx + 1];
                int length = idx + 1;
                int answer = flipParity == 0 ? onesInPrefix : length - onesInPrefix;
                answers[writeIndex] = answer;
                writeIndex = writeIndex + 1;
            }
        }

        return answers;
    }
}
```

## Signature

```java
public int[] processBinaryOperations(String binaryString, String[] requests)
```

## Test cases

**Case 1**

```
Input:    binaryString = "0000101"
Input:    requests = ["count:4", "count:6", "flip", "count:4", "flip", "count:2"]
Expected: [1, 2, 4, 0]
```

**Case 2**

```
Input:    binaryString = "1100110"
Input:    requests = ["count:6", "flip", "flip", "count:6", "flip", "count:6"]
Expected: [4, 4, 3]
```

**Case 3**

```
Input:    binaryString = "10110100"
Input:    requests = ["count:0", "count:3", "flip", "count:3", "count:7", "flip", "count:7"]
Expected: [1, 3, 1, 4, 4]
```

**Case 4**

```
Input:    binaryString = "11001100"
Input:    requests = ["count:0", "count:1", "count:4", "count:7"]
Expected: [1, 2, 3, 4]
```

**Case 5**

```
Input:    binaryString = "001011"
Input:    requests = ["count:2", "flip", "count:2", "count:5"]
Expected: [1, 2, 3]
```

**Case 6**

```
Input:    binaryString = "1010"
Input:    requests = ["flip", "flip", "flip"]
Expected: []
```

**Case 7**

```
Input:    binaryString = "1"
Input:    requests = ["count:0", "flip", "count:0"]
Expected: [1, 0]
```

**Case 8**

```
Input:    binaryString = "000"
Input:    requests = ["count:2", "flip", "count:2"]
Expected: [0, 3]
```

**Case 9**

```
Input:    binaryString = "111"
Input:    requests = ["count:2", "flip", "count:2"]
Expected: [3, 0]
```
