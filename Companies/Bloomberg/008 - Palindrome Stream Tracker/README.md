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
