# Streaming Stop Token

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a5019e1665efda9311f5902/practice?questionId=6a5019e9665efda9311f5903 |

## Problem

An AI model's output arrives as a stream of text chunks: an ordered list of strings, `stream`. The stream contains a stop token, the literal string `"<END>"`, marking where the meaningful output ends. In this part, the stop token always appears fully inside a single chunk.

Return only the chunks that come before the stop token, following these rules:
- Each input chunk maps to **at most one** output chunk. The original chunk boundaries are preserved.
- Chunks before the stop token are kept as-is, including empty chunks. 
- The chunk that contains the stop token contributes only the text before it. If that text is empty, the chunk is skipped.
- Everything from the stop token onward, and every chunk after it is discarded.
- If the stop token never appears, return all chunks unchanged.

**Constraints:**
- The stop token has length 5.
- 0 ≤ `stream.size()` ≤ `$$10^4$$`
- 0 ≤ `stream.get(i).length()` ≤ `$$10^4$$`
- All strings are non-null.

**Constraints:**
- The stop token is the fixed literal string `<END>` (length 5); matching is case-sensitive.
- 0 ≤ `stream.size()` ≤ `$$10^4$$`
- 0 ≤ `stream.get(i).length()` ≤ `$$10^4$$`
- All strings are non-null.

**Example 1:**
> **Input:** stream = ["hello", "how are you&lt;END&gt;", "HAPPY"]
> **Output:** ["hello", "how are you"]
> **Explanation:** 
> - The first chunk "hello" contains no stop token, so it is emitted unchanged. 
> - The second chunk "how are you&lt;END&gt;" contains the stop token &lt;END&gt;; only the text before it, "how are you", is emitted, and everything from &lt;END&gt; onward is discarded. 
> - The third chunk "HAPPY" comes after the stop token and is dropped entirely.

**Example 2:**
> **Input:** stream = ["", "keep", "&lt;END&gt;drop", "later"]
> **Output:** ["", "keep"]

**Example 3:**
> **Input:** stream = ["alpha", "", "beta"]
> **Output:** ["alpha", "", "beta"]

## Signature

```java
public List<String> extractBeforeStopToken(List<String> stream)
```

## Test cases

**Case 1**

```
Input:    stream = ["hello", "how are you<END>", "HAPPY"]
Expected: ["hello", "how are you"]
```

**Case 2**

```
Input:    stream = ["", "keep", "<END>drop", "later"]
Expected: ["", "keep"]
```

**Case 3**

```
Input:    stream = ["alpha", "", "beta"]
Expected: ["alpha", "", "beta"]
```

**Case 4**

```
Input:    stream = ["keep <E", "not token", "final<END>drop"]
Expected: ["keep <E", "not token", "final"]
```

**Case 5**

```
Input:    stream = ["done<END>ignore"]
Expected: ["done"]
```

**Case 6**

```
Input:    stream = []
Expected: []
```

**Case 7**

```
Input:    stream = ["<END>all discarded", "later"]
Expected: []
```
