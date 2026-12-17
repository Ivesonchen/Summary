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

## 推荐算法

**用双向链表维护相邻词元，按目标编号和左端位置取出合并机会**

词表编号决定轮次，同一轮必须先合并最左边的一对。新词元只能参与编号更大的规则，因此用小顶堆安排合并与逐轮扫描等价。每次只改变合并点两侧的邻接关系，旧候选留到出堆时再核对即可。

设文本长 n，词表有 m 项，各词长为 Lᵢ，合法拆分共 R 个。含子串复制和哈希的平均时间 O(ΣLᵢ²+n log(n+1))，额外空间 O(m+R+n+max Lᵢ)。

## 伪代码

```text
按词表建立词元到编号的映射，数出开头的单字符词元
对每个多字符词元枚举非空左右拆分，两边编号都更小时，登记这对编号能合成的目标
把原文字符换成编号并按原位置串成双向链表
    把能合并的相邻对放入小顶堆，先比目标编号，再比左节点原位置
堆非空时取出最早的候选
    若左节点已失效、没有有效右邻，或当前相邻对不再指向这个目标，跳过
    将左节点改为目标编号，移除右节点并接好前后指针
    检查合并点左右两对新邻居，把适用的规则加入堆
从首节点沿链表读出仍保留的编号，按顺序返回数组
```

## Solution

```java
import java.util.*;

class TokenEntry {
    int id;
    int origIdx;
    TokenEntry prev;
    TokenEntry next;
    boolean active;

    TokenEntry(int id, int origIdx) {
        this.id = id;
        this.origIdx = origIdx;
        this.active = true;
    }
}

class Solution {

    private int pairBase;

    public int[] tokenize(String text, String[] tokenAlphabet) {
        pairBase = tokenAlphabet.length;

        Map<String, Integer> tokenToId = new HashMap<>();
        for (int i = 0; i < tokenAlphabet.length; i++) {
            tokenToId.put(tokenAlphabet[i], i);
        }

        int K = 0;
        while (K < tokenAlphabet.length && tokenAlphabet[K].length() == 1) {
            K++;
        }

        // A split is valid only if both halves exist at indices < i
        Map<Long, Integer> pairToTokenId = new HashMap<>();
        for (int i = K; i < tokenAlphabet.length; i++) {
            String token = tokenAlphabet[i];
            for (int j = 1; j < token.length(); j++) {
                String leftStr = token.substring(0, j);
                String rightStr = token.substring(j);
                Integer leftId = tokenToId.get(leftStr);
                Integer rightId = tokenToId.get(rightStr);
                if (leftId != null && rightId != null && leftId < i && rightId < i) {
                    pairToTokenId.put(encodeKey(leftId, rightId), i);
                }
            }
        }

        int n = text.length();
        TokenEntry[] nodes = new TokenEntry[n];
        for (int i = 0; i < n; i++) {
            int charId = tokenToId.get(String.valueOf(text.charAt(i)));
            nodes[i] = new TokenEntry(charId, i);
        }
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                nodes[i].prev = nodes[i - 1];
            }
            if (i < n - 1) {
                nodes[i].next = nodes[i + 1];
            }
        }

        // Event: { targetTokenIdx, leftNodeOrigIdx }
        // Secondary sort by position enforces left-to-right within each token's pass
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        for (int i = 0; i < n - 1; i++) {
            Integer tokenIdx = pairToTokenId.get(encodeKey(nodes[i].id, nodes[i + 1].id));
            if (tokenIdx != null) {
                heap.offer(new int[] {tokenIdx, i});
            }
        }

        while (!heap.isEmpty()) {
            int[] event = heap.poll();
            int targetIdx = event[0];
            TokenEntry leftNode = nodes[event[1]];

            // Skip if node was merged away, neighbor gone, or pair reassigned
            if (!leftNode.active) {
                continue;
            }
            TokenEntry rightNode = leftNode.next;
            if (rightNode == null || !rightNode.active) {
                continue;
            }
            Integer mapped = pairToTokenId.get(encodeKey(leftNode.id, rightNode.id));
            if (mapped == null || mapped != targetIdx) {
                continue;
            }

            leftNode.id = targetIdx;
            leftNode.next = rightNode.next;
            if (rightNode.next != null) {
                rightNode.next.prev = leftNode;
            }
            rightNode.active = false;

            if (leftNode.prev != null) {
                Integer newIdx = pairToTokenId.get(encodeKey(leftNode.prev.id, leftNode.id));
                if (newIdx != null) {
                    heap.offer(new int[] {newIdx, leftNode.prev.origIdx});
                }
            }

            if (leftNode.next != null) {
                Integer newIdx = pairToTokenId.get(encodeKey(leftNode.id, leftNode.next.id));
                if (newIdx != null) {
                    heap.offer(new int[] {newIdx, leftNode.origIdx});
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        TokenEntry curr = nodes[0];
        while (curr != null) {
            result.add(curr.id);
            curr = curr.next;
        }

        int[] arr = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            arr[i] = result.get(i);
        }
        return arr;
    }

    private long encodeKey(int leftId, int rightId) {
        return (long) leftId * pairBase + rightId;
    }
}
```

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
