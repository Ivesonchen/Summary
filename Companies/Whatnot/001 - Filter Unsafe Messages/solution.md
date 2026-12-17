# Filter Unsafe Messages

| Field | Value |
| --- | --- |
| Company | Whatnot |
| Difficulty | MEDIUM |
| Topics | STRING, TRIE |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/whatnot/coding-questions/6a2194398b879849ebc11fd3/practice?questionId=6a21945a8b879849ebc11fd4 |

## Problem

You are given an array of messages `messages` and an array of unsafe words `unsafeWords`. Each message is an array of exactly two strings `[username, text]`. A message is **unsafe** if its `text` contains **at least one** unsafe word. Return only the safe messages, meaning those whose text contains no unsafe word, preserving the original order.

Word matching follows two rules:
- A word is a maximal sequence of characters delimited by spaces: punctuation is part of the word, not a separator, so `"Nintendo,"` and `"Nintendo"` are distinct words.
- Matching is case-insensitive: `"nintendo"` and `"NINTENDO"` are the same word.

**Constraints:**
- 0 ≤ `messages.size()` ≤ 10<sup>4</sup>
- 0 ≤ `unsafeWords.size()` ≤ 10<sup>4</sup>
- `username` and `text` are non-empty strings.
- `text` contains only printable ASCII characters.
- Words in `text` are separated by single spaces; there are no leading or trailing spaces.
- Each entry in `unsafeWords` is a non-empty string that contains no spaces.

**Example 1:**

> **Input:** messages = [["tom", "i am enjoying the nintendo switch"], ["jerry", "i prefer the wii"], ["tom", "my best friend is sonya"], ["tom", "do you have a usb charger"], ["jerry", "no but i do have a USB-C charger"], ["dan", "dafNintendo-doo is a fun app"]], unsafeWords = ["Nintendo", "Microsoft", "SONY", "usb-C"]
> **Output:** [["jerry", "i prefer the wii"], ["tom", "my best friend is sonya"], ["tom", "do you have a usb charger"], ["dan", "dafNintendo-doo is a fun app"]]
>
> **Explanation:** Each message is checked by comparing its space-delimited tokens against the unsafe words.
> - **tom** ("i am enjoying the nintendo switch"): the token `"nintendo"` matches `"Nintendo"` case-insensitively, so this message is unsafe and excluded.
> - **jerry** ("i prefer the wii"): no token matches any unsafe word, so this message is safe.
> - **tom** ("my best friend is sonya"): `"sonya"` ≠ `"sony"` (different tokens), so this message is safe.
> - **tom** ("do you have a usb charger"): `"usb"` ≠ `"usb-C"` (punctuation makes them distinct), so this message is safe.
> - **jerry** ("no but i do have a USB-C charger"): `"USB-C"` matches `"usb-C"` case-insensitively, so this message is unsafe and excluded.
> - **dan** ("dafNintendo-doo is a fun app"): `"dafNintendo-doo"` ≠ `"Nintendo"` (different token), so this message is safe.

**Example 2:**

> **Input:** messages = [["a", "Nintendo is great"], ["b", "I love my NintendoSwitch"], ["c", "SONY sells TVs"], ["d", "sonya is my friend"], ["e", "Buy usb-c today"], ["f", "I use USB cable"]], unsafeWords = ["Nintendo", "SONY", "usb-C"]
> **Output:** [["b", "I love my NintendoSwitch"], ["d", "sonya is my friend"], ["f", "I use USB cable"]]

**Example 3:**

> **Input:** messages = [["a", "Nintendo, is mentioned"], ["b", "Nintendo is mentioned"], ["c", "I like usb-c."], ["d", "I like usb-c"]], unsafeWords = ["Nintendo", "usb-c"]
> **Output:** [["a", "Nintendo, is mentioned"], ["c", "I like usb-c."]]

## 推荐算法

**按空格分词，用小写词集合过滤整条消息**

比较对象是正文中的完整词，不是子串或用户名。统一大小写后做集合查询即可，标点仍是词的一部分，例如 Nintendo, 不会命中 Nintendo。只保留原消息的引用，正文和顺序都不改变。

禁词表总长 D，正文总长 L，最长正文长 w，保留 r 条消息。平均时间 O(D + L)，含结果空间 O(D + w + r)。

## 伪代码

```text
把每个禁词转为小写后放入哈希集合
按输入次序取出用户名和正文，只检查正文
    按单个空格拆出词，保留词中的标点
    逐词转为小写，若集合命中就丢弃整条消息并停止检查本条
    若所有词均未命中，把原来的二元组加入结果
按原顺序返回保留的消息列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> filterMessagesByWords(List<List<String>> messages, List<String> unsafeWords) {
        Set<String> unsafe = new HashSet<>();
        for (String word : unsafeWords) {
            unsafe.add(word.toLowerCase());
        }

        List<List<String>> result = new ArrayList<>();
        for (List<String> message : messages) {
            String[] tokens = message.get(1).split(" ");
            boolean isSafe = true;
            for (String token : tokens) {
                if (unsafe.contains(token.toLowerCase())) {
                    isSafe = false;
                    break;
                }
            }
            if (isSafe) {
                result.add(message);
            }
        }
        return result;
    }
}
```

## Signature

```java
public List<List<String>> filterMessagesByWords(List<List<String>> messages, List<String> unsafeWords)
```

## Test cases

**Case 1**

```
Input:    messages = [["tom", "i am enjoying the nintendo switch"], ["jerry", "i prefer the wii"], ["tom", "my best friend is sonya"], ["tom", "do you have a usb charger"], ["jerry", "no but i do have a USB-C charger"], ["dan", "dafNintendo-doo is a fun app"]]
Input:    unsafeWords = ["Nintendo", "Microsoft", "SONY", "usb-C"]
Expected: [["jerry", "i prefer the wii"], ["tom", "my best friend is sonya"], ["tom", "do you have a usb charger"], ["dan", "dafNintendo-doo is a fun app"]]
```

**Case 2**

```
Input:    messages = [["a", "Nintendo is great"], ["b", "I love my NintendoSwitch"], ["c", "SONY sells TVs"], ["d", "sonya is my friend"], ["e", "Buy usb-c today"], ["f", "I use USB cable"]]
Input:    unsafeWords = ["Nintendo", "SONY", "usb-C"]
Expected: [["b", "I love my NintendoSwitch"], ["d", "sonya is my friend"], ["f", "I use USB cable"]]
```

**Case 3**

```
Input:    messages = [["a", "Nintendo, is mentioned"], ["b", "Nintendo is mentioned"], ["c", "I like usb-c."], ["d", "I like usb-c"]]
Input:    unsafeWords = ["Nintendo", "usb-c"]
Expected: [["a", "Nintendo, is mentioned"], ["c", "I like usb-c."]]
```

**Case 4**

```
Input:    messages = [["alice", "hello world"], ["bob", "i love programming"]]
Input:    unsafeWords = ["hack", "exploit"]
Expected: [["alice", "hello world"], ["bob", "i love programming"]]
```

**Case 5**

```
Input:    messages = [["a", "nintendo is fun"], ["b", "play NINTENDO daily"]]
Input:    unsafeWords = ["nintendo"]
Expected: []
```

**Case 6**

```
Input:    messages = []
Input:    unsafeWords = ["nintendo"]
Expected: []
```

**Case 7**

```
Input:    messages = [["a", "nintendo sony microsoft"]]
Input:    unsafeWords = []
Expected: [["a", "nintendo sony microsoft"]]
```
