# Palindrome Stream Tracker

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | HARD |
| Topics | DESIGN, MATH |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68d89ae079db2fbcd7d7db14/practice?questionId=68d89bb279db2fbcd7d7db16 |

## Problem

Design a data structure that tracks a stream of incoming characters and can efficiently determine if the entire sequence of characters received so far forms a **palindrome**.

Implement the `PalindromeStream` class:
- `void track(char c)`
  Appends the character `c` to the current stream.
- `boolean isPalindrome()`
  Returns `true` if the cumulative string of characters is a palindrome, otherwise returns `false`.

The `track` and `isPalindrome` methods should have an **amortized time complexity better than linear**. Ideally, each should run in *O(1)* or polylogarithmic time.

**Constraints**

- The total number of characters in the stream can be very large.
- Characters are from the set of lowercase English letters `'a'`-`'z'`.

**Example:**

> **Input:**
> ["PalindromeStream", "track", "isPalindrome", "track", "track", "isPalindrome", "track", "track", "isPalindrome"]
> [[], ["a"], [], ["b"], ["a"], [], ["x"], ["y"], []]
> **Output:**
> [null, null, true, null, null, true, null, null, false]
> **Explanation:**
> - `PalindromeStream ps = new PalindromeStream();` //
> - `ps.track("a");`                             // Stream: "a"
> - `ps.isPalindrome();`                         // Returns true, "a" is a palindrome.
> - `ps.track("b");`                             // Stream: "ab"
> - `ps.track("a");`                             // Stream: "aba"
> - `ps.isPalindrome();`                         // Returns true, "aba" is a palindrome.
> - `ps.track("x");`                             // Stream: "abax"
> - `ps.track("y");`                             // Stream: "abaxy"
> - `ps.isPalindrome();`                         // Returns false, "abaxy" is not a palindrome.

## 推荐算法

**用回文树跟踪最长回文后缀**

整个字符流是回文，当且仅当最长回文后缀的长度等于总长度。加一个字母后，新的回文一定包在旧串某个回文后缀外面。沿着指向更短回文后缀的链接尝试，就能找到最长的那一个，不必依赖可能碰撞的哈希值。

已读字符数 n，字母表固定为 26。每次追加至多新建一个节点，沿后缀链接查找的均摊时间 O(1)，查询时间 O(1)，文本和回文树占空间 O(n + 1)。

## 伪代码

```text
建长度为 0 的空回文和长度为 −1 的虚拟根，初始最长后缀为空回文
追加字符 c 到文本末尾，从上次最长后缀开始
    若这个后缀前面不是 c，就沿链接缩短，直到能向两边扩展
    虚拟根一定能扩展成单个 c
    若当前节点还没有用 c 扩展的记录，就建立长 2 个字符的新节点
        单字符节点的后缀链接指向空回文
        否则从内部回文的较短后缀继续找，把链接指向能用 c 扩展出的最长较短回文
    把用 c 扩展后的节点设为最新的最长回文后缀
查询时，返回该节点长度是否等于文本总长，空串也为真
```

## Solution

```java
class PalindromeStream {
    private static class Palindrome {
        final int length;
        final Palindrome[] extend = new Palindrome[26];
        Palindrome suffix;

        Palindrome(int length) {
            this.length = length;
        }
    }

    private final StringBuilder text = new StringBuilder();
    private final Palindrome empty = new Palindrome(0);
    private Palindrome longest = empty;

    public PalindromeStream() {
        Palindrome oddRoot = new Palindrome(-1);
        oddRoot.suffix = oddRoot;
        empty.suffix = oddRoot;
    }

    private Palindrome canExtend(Palindrome node, char c) {
        int last = text.length() - 1;
        while (true) {
            int left = last - node.length - 1;
            if (left >= 0 && text.charAt(left) == c) return node;
            node = node.suffix;
        }
    }

    public void track(char c) {
        text.append(c);
        int letter = c - 'a';
        Palindrome inside = canExtend(longest, c);
        if (inside.extend[letter] == null) {
            Palindrome created = new Palindrome(inside.length + 2);
            if (created.length == 1) {
                created.suffix = empty;
            } else {
                Palindrome shorter = canExtend(inside.suffix, c);
                created.suffix = shorter.extend[letter];
            }
            inside.extend[letter] = created;
        }
        longest = inside.extend[letter];
    }

    public boolean isPalindrome() {
        return longest.length == text.length();
    }
}
```

## Signature

```java
public void track(char c)
public boolean isPalindrome()
```

## Test cases

**Case 1**

```
# PalindromeStream
Expected: null
# track
Input:    c = "a"
Expected: null
# isPalindrome
Expected: true
# track
Input:    c = "b"
Expected: null
# track
Input:    c = "a"
Expected: null
# isPalindrome
Expected: true
# track
Input:    c = "x"
Expected: null
# track
Input:    c = "y"
Expected: null
# isPalindrome
Expected: false
```

**Case 2**

```
# PalindromeStream
Expected: null
# track
Input:    c = "r"
Expected: null
# track
Input:    c = "a"
Expected: null
# track
Input:    c = "c"
Expected: null
# isPalindrome
Expected: false
# track
Input:    c = "e"
Expected: null
# track
Input:    c = "c"
Expected: null
# track
Input:    c = "a"
Expected: null
# track
Input:    c = "r"
Expected: null
# isPalindrome
Expected: true
# track
Input:    c = "s"
Expected: null
# track
Input:    c = "t"
Expected: null
# isPalindrome
Expected: false
```

**Case 3**

```
# PalindromeStream
Expected: null
# track
Input:    c = "m"
Expected: null
# track
Input:    c = "a"
Expected: null
# track
Input:    c = "d"
Expected: null
# isPalindrome
Expected: false
# track
Input:    c = "a"
Expected: null
# track
Input:    c = "m"
Expected: null
# isPalindrome
Expected: true
# track
Input:    c = "x"
Expected: null
# track
Input:    c = "y"
Expected: null
# track
Input:    c = "z"
Expected: null
# isPalindrome
Expected: false
# track
Input:    c = "a"
Expected: null
# track
Input:    c = "b"
Expected: null
# isPalindrome
Expected: false
```

**Case 4**

```
# PalindromeStream
Expected: null
# isPalindrome
Expected: true
```

**Case 5**

```
# PalindromeStream
Expected: null
# track
Input:    c = "x"
Expected: null
# isPalindrome
Expected: true
```
