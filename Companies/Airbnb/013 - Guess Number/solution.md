# Guess Number

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | ONSITE, SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68cdc7e53735a578b6f27eeb/practice?questionId=68cdc7ec3735a578b6f27eec |

## Problem

You have access to an interactive server that hosts a secret puzzle. Your objective is to guess a **hidden 4-digit number**. The secret number is composed of digits `'0'` through `'9'`, and may have leading zeros.

To solve the puzzle, you interact with a predefined server named `GuessServer`, which exposes a function `guessNumber`. You submit a 4-digit string to this function as your guess, and it returns the number of digits that are correct in **both value and position**.

The definition of `GuessServer` is as follows:

```java
class GuessServer {
    ...
    public int guessNumber(String guess) {...}
}
```

For example, if the secret is `"1211"`:
* `guessNumber("1214")` returns `3`, because the digits `"1"`, `"2"`, and `"1"` are all correct and in the proper positions of the secret.
* `guessNumber("9999")` returns `0`.

Your task is to implement a function that determines the secret number by making multiple calls to `GuessServer`, and find the secret with as **few guesses as possible**.

**Constraints:**

* The secret number is always a 4-digit string.
* Each digit is a character from `'0'` to `'9'`.

**Example**

> **Input:** secret = "1234" (unknown to your function)
> **Output:** "1234"
> **Explanation:** Your function should output the exact secret after as few calls as possible.

## 推荐算法

**先统计谜底中的数字，再逐位确定顺序**

题目里的四位数字游戏只反馈位置正确的个数。先把同一数字放满四格，反馈就等于它的出现次数。找出一个没有出现的数字填空，接着一次只改变一个位置。必须和已经确定的位数比较，不能把前面的得分算到当前位上。

四位十进制游戏的时间与空间均为 O(1)。统计至多问 10 次，定位至多问 4 + 3 + 2 + 1 次。

## 伪代码

```text
依次用四个相同数字询问题给的计分器，按返回次数收集该数字
收集满四个后，选一个从未出现的数字填满四格
从左到右处理每个位置：
    把剩余数字之一临时放到这一格，其他未确定位置仍用填充数字
    如果得分比已确定的位数多一，就固定它，并只移除这个数字的一份
    否则改试下一种剩余数字
按原有四个位置返回字符串，保留开头的零
```

## Solution

```java
import java.util.*;

class GuessServer {
    private final String secret;
    private int calls;

    public GuessServer(String secret) { this.secret = secret; }
    public int getCallCount() { return calls; }

    public int guessNumber(String guess) {
        calls++;
        int matches = 0;
        for (int i = 0; i < 4; i++) {
            if (guess.charAt(i) == secret.charAt(i)) matches++;
        }
        return matches;
    }
}

class Solution {
    private final GuessServer server;
    public Solution(GuessServer server) { this.server = server; }

    public String guessSecret() {
        int[] count = new int[10];
        int found = 0;
        for (int d = 0; d < 10 && found < 4; d++) {
            count[d] = server.guessNumber(Integer.toString(d).repeat(4));
            found += count[d];
        }
        int unused = 0;
        while (count[unused] != 0) unused++;
        char[] answer = new char[4];
        Arrays.fill(answer, (char) ('0' + unused));
        for (int i = 0; i < answer.length; i++) {
            for (int d = 0; d < 10; d++) {
                if (count[d] == 0) continue;
                answer[i] = (char) ('0' + d);
                if (server.guessNumber(new String(answer)) == i + 1) {
                    count[d]--;
                    break;
                }
            }
        }
        return new String(answer);
    }
}
```
