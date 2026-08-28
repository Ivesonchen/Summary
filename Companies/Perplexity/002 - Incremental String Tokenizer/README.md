# Incremental String Tokenizer

| Field | Value |
| --- | --- |
| Company | Perplexity |
| Difficulty | HARD |
| Topics | STRING, SIMULATION |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/perplexity/coding-questions/69e240ff95e80ae213e5d632/practice?questionId=69e2411e95e80ae213e5d633 |

## Problem

Modern NLP systems often represent text as sequences of token IDs rather than raw characters. One such scheme defines later tokens as concatenations of earlier ones.

You are given a string `text` and an ordered array `tokenAlphabet`. Some number of leading entries in `tokenAlphabet` are single-character tokens (one per distinct character); all remaining entries are multi-character tokens that may or may not have a valid split into two previously defined tokens.

Implement `int[] tokenize(String text, String[] tokenAlphabet)` that returns the final token ID sequence produced by the following process:

- **Initialization:** Map each character of `text` to its token ID using the single-character prefix of `tokenAlphabet`. This produces the initial ID sequence. 
* **Merge passes:** For each multi-character token `tokenAlphabet[i]`, processed in increasing index order:

  * Find every valid way to split `tokenAlphabet[i]` into two non-empty parts `left` and `right` such that both parts already appear earlier in `tokenAlphabet`, at indices strictly less than `i`.
  * Each valid split defines one merge rule `(leftId, rightId) -> i`.
  * Perform exactly one left-to-right scan of the current ID sequence:

    * If the current ID and the next ID match any merge rule for token `i`, replace those two IDs with `i`, then continue scanning after the newly created token.
    * Otherwise, keep the current ID and move to the next position.
  * Newly created tokens are not checked again during the same pass.

Return the final token ID sequence after all entries in `tokenAlphabet` have been processed.

**Constraints:**

- 1 ≤ `text.length()` ≤ 10<sup>5</sup>
- 1 ≤ `tokenAlphabet.length` ≤ 10<sup>4</sup>
- The number of single-character tokens at the start of `tokenAlphabet` is between 1 and 256
- All single-character tokens appear contiguously at the beginning of `tokenAlphabet`
- Every character in `text` appears in the single-character prefix of `tokenAlphabet`
- No token in `tokenAlphabet` exceeds 200 characters in length
- `tokenAlphabet` contains no duplicates

**Example 1:**

> **Input:** text = "ababc", tokenAlphabet = ["a", "b", "c", "ab", "abc"]
> **Output:** [3, 4]
> **Explanation:** The first 3 tokens are single-character tokens: `"a" -> 0`, `"b" -> 1`, and `"c" -> 2`.
> - Initialization maps `"ababc"` to `[0, 1, 0, 1, 2]`.
> - Process token `3 = "ab"`. The only valid split is `"a" + "b"`, which gives the merge rule `(0, 1) -> 3`. Scanning `[0, 1, 0, 1, 2]` from left to right, both occurrences of `(0, 1)` are merged. The sequence becomes `[3, 3, 2]`.
> - Process token `4 = "abc"`. The split `"a" + "bc"` is invalid because `"bc"` is not an earlier token. The split `"ab" + "c"` is valid, giving the merge rule `(3, 2) -> 4`. Scanning `[3, 3, 2]` from left to right, `(3, 3)` does not match, but `(3, 2)` matches and merges into `4`.
>
> The final sequence is `[3, 4]`.

**Example 2:**
> **Input:** text = "xyz", tokenAlphabet = ["x", "y", "z", "xz"]
> **Output:** [0, 1, 2]

**Example 3:**
> **Input:** text = "aaa", tokenAlphabet = ["a", "aa"]
> **Output:** [1, 0]

## Signature

```java
public int[] tokenize(String text, String[] tokenAlphabet)
```

## Test cases

**Case 1**

```
Input:    text = "ababc"
Input:    tokenAlphabet = ["a", "b", "c", "ab", "abc"]
Expected: [3, 4]
```

**Case 2**

```
Input:    text = "xyz"
Input:    tokenAlphabet = ["x", "y", "z", "xz"]
Expected: [0, 1, 2]
```

**Case 3**

```
Input:    text = "aaa"
Input:    tokenAlphabet = ["a", "aa"]
Expected: [1, 0]
```

**Case 4**

```
Input:    text = "abc"
Input:    tokenAlphabet = ["a", "b", "c", "ab", "bc", "abc"]
Expected: [5]
```

**Case 5**

```
Input:    text = "aab"
Input:    tokenAlphabet = ["a", "b", "aa", "aab"]
Expected: [3]
```

**Case 6**

```
Input:    text = "abc"
Input:    tokenAlphabet = ["a", "b", "c"]
Expected: [0, 1, 2]
```

**Case 7**

```
Input:    text = "aaaa"
Input:    tokenAlphabet = ["a", "aa"]
Expected: [1, 1]
```

**Case 8**

```
Input:    text = "aba"
Input:    tokenAlphabet = ["a", "b", "ab", "ba", "aba"]
Expected: [4]
```
