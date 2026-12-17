# Find Redundant Substring

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | PREFIX_SUM, HASH_TABLE |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/676f9b81366afdc1233e4ff3/practice?questionId=677041e0366afdc1233e4ff4 |

## Problem

A company is developing a tool to identify redundant words in advertisements. A string is considered **redundant** if its length satisfies the equation: `$$|word| = a \times V + b \times C$$`, where:
- `$$V$$` is the number of vowels in the string.
- `$$C$$` is the number of consonants in the string.
- `$$a$$` and `$$b$$` are given integers.

Given a string `word`, and two integers `a` and `b`, determine the number of redundant substrings within `word`.

**Constraints:**
- `$$1 \leq |word| \leq 10^5$$`
- `word` consists of lowercase English letters.
- `$$-10^4 \leq a, b \leq 10^4$$`

**Example 1:**
> **Input:** word = "abbacc", a = -1, b = 2
> **Output:** 5
> **Explanation:** The redundant substrings are "abb", "bba", "bac", "acc", and "abbacc". Each satisfies the equation `$$|word| = -1 \times V + 2 \times C$$`
> | Substring | Vowels | Consonants | Length | Calculation |
> | --- | --- | --- | --- | --- |
> | "abb" | 1 | 2 | 3 | -1 × 1 + 2 × 2 = 3 |
> | "bba" | 1 | 2 | 3 | -1 × 1 + 2 × 2 = 3 |
> | "bac" | 1 | 2 | 3 | -1 × 1 + 2 × 2 = 3 |
> | "acc" | 1 | 2 | 3 | -1 × 1 + 2 × 2 = 3 |
> | "abbacc" | 2 | 4 | 6 | -1 × 2 + 2 × 4 = 6 |

**Example 2:**
> **Input:** word = "akljfs", a = -2, b = 1
**Output:** 15

**Example 3:**
> **Input:** word = "ababababa", a = -2, b = 3
**Output:** 2

## 推荐算法

**将长度移到等式右侧，统计相同的前缀差**

每个字符都贡献 1 个单位的长度。把元音记为 a−1，辅音记为 b−1，原等式就变成子串权值和为 0。两个前缀的权值和相等时，夹在中间的非空子串恰好符合条件。

字符串长 n，哈希统计平均时间 O(n)，空间 O(n)。总数可能达到 n(n+1)/2，用 long 计数，超出 int 时抛出 ArithmeticException。

## 伪代码

```text
把空前缀的和 0 登记一次，当前和与答案都从 0 开始
从左往右读取字符
    字符属于 a、e、i、o、u 就加 a−1，否则加 b−1
    把当前和以前出现的次数加到答案，得到以此处结尾的新子串数
    再给当前和登记一次，避免算入空子串
返回累计的子串数
```

## Solution

```java
import java.util.*;

class Solution {
    public int getRedundantSubstrings(String word, int a, int b) {
        Map<Integer, Integer> frequency = new HashMap<>();
        frequency.put(0, 1);
        int balance = 0;
        long count = 0;
        for (int i = 0; i < word.length(); i++) {
            int weight = "aeiou".indexOf(word.charAt(i)) >= 0 ? a : b;
            balance += weight - 1;
            int earlier = frequency.getOrDefault(balance, 0);
            count += earlier;
            frequency.put(balance, earlier + 1);
        }
        return Math.toIntExact(count);
    }
}
```

## Signature

```java
public int getRedundantSubstrings(String word, int a, int b)
```

## Test cases

**Case 1**

```
Input:    word = "abbacc"
Input:    a = -1
Input:    b = 2
Expected: 5
```

**Case 2**

```
Input:    word = "akljfs"
Input:    a = -2
Input:    b = 1
Expected: 15
```

**Case 3**

```
Input:    word = "ababababa"
Input:    a = -2
Input:    b = 3
Expected: 2
```

**Case 4**

```
Input:    word = "xyz"
Input:    a = 0
Input:    b = 1
Expected: 6
```

**Case 5**

```
Input:    word = "aeiou"
Input:    a = 1
Input:    b = -1
Expected: 15
```
