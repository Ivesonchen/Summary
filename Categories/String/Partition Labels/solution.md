# Partition Labels

| Field | Value |
| --- | --- |
| Category | String |

## Problem

You are given a string s. Partition it into as many parts as possible so that each letter appears in at most one part. Return a list of the part sizes.

```text
Example: s = "ababcbacadefegdehijhklij" -> [9,7,8]
```

## 推荐算法

**记录每个字符最后的位置，到最早能结束的地方就切段**

一段里出现过的每个字符，最后一次出现也必须在这一段里。扫描中取这些末次位置的最大值作为必须到达的右端。到达右端时，没有字符会跨到下一段。此时立刻切分，才能给后面保留尽可能多的切分机会。

按码点计长，串长为 n，不同字符数为 d，共切成 r 段。时间平均 O(n)，末次位置表占 O(d) 额外空间，输出占 O(r) 空间。

## 伪代码

```text
第一次遍历，按码点编号，记下每个字符最后出现的位置
段首和右端从 0 开始，段长列表为空
第二次遍历每个位置 i 的字符 c：
    右端 ← 当前右端与 c 的末次位置中较大的一个
    若 i 已到右端：
        将 i − 段首 + 1 追加到段长列表
        段首 ← i + 1
返回段长列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Integer, Integer> last = new HashMap<>();
        PrimitiveIterator.OfInt chars = s.codePoints().iterator();
        int index = 0;
        while (chars.hasNext()) last.put(chars.nextInt(), index++);

        List<Integer> lengths = new ArrayList<>();
        chars = s.codePoints().iterator();
        int start = 0, end = 0;
        for (int i = 0; chars.hasNext(); i++) {
            int c = chars.nextInt();
            end = Math.max(end, last.get(c));
            if (i == end) {
                lengths.add(i - start + 1);
                start = i + 1;
            }
        }
        return lengths;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：贪心 + 扫描线。 先记录每个字母最后一次出现的下标 lastIndexOf。 再扫一遍字符串，维护当前段必须延伸到的最远边界 segmentEnd =

```text
max(segmentEnd, lastIndexOf[当前字符])。
```

当下标走到 segmentEnd 时，说明这一段内出现过的所有字母都已经用完， 可以在这里切一刀，并开始新的一段。

Time  O(n) - two linear passes. Space O(1) - 26 slots for the last-index table.

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] lastIndexOf = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastIndexOf[s.charAt(i) - 'a'] = i;
        }

        List<Integer> partitionSizes = new ArrayList<>();
        int segmentStart = 0;
        int segmentEnd = 0;

        for (int i = 0; i < s.length(); i++) {
            segmentEnd = Math.max(segmentEnd, lastIndexOf[s.charAt(i) - 'a']);
            if (i == segmentEnd) {
                partitionSizes.add(segmentEnd - segmentStart + 1);
                segmentStart = i + 1;
            }
        }

        return partitionSizes;
    }
}
```
