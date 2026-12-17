# Encode And Decode

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/68560fd24d16ce2ead6e1758/practice?questionId=685637ce4d16ce2ead6e1769 |

## Problem

Given an array of non-negative integers, design an encoder and decoder that compresses the sequence into a human-readable list of run descriptors and can restore it back to the original array, using two types of runs: **Run-Length Encoding (RLE)** and **Bit-Packing (BP)**.

The encoder outputs a list of strings, each representing a run in one of the following formats:

1. **RLE Run:**
   Consecutive identical values are represented as `"RLE[value, count]"`, where:

   * `value` is the repeated integer.
   * `count` is the number of consecutive occurrences.
   * RLE is used for runs of **8 or more** repeats (except the last RLE run, which may be shorter).

   Example: `[1, 1, 1, 1, 1, 1, 1, 1]` → `"RLE[1,8]"`

2. **BP Run:**
   Groups of up to 8 (non-identical) values are packed as `"BP[v1, v2, ..., vk]"`, where:

   * Exactly 8 values per run (except the last BP run, which may have fewer).
   * `v1, v2, ..., vk` are the sequence values in order.

   Example: `[1, 2, 3, 4, 5, 6, 7, 8]` → `"BP[1,2,3,4,5,6,7,8]"`

**Additional Rules:**

-  **RLE** runs continue as long as the value remains the same.
-  Default to **RLE** when eligible and use **BP** only if the next run of identical values doesn't meet the minimum length requirement of **RLE**.
- The encoder may interleave **RLE** and **BP** runs as needed (e.g., `[RLE, BP, RLE, RLE, BP, ...]`) based on the encoding rules.

Implement the following methods:
- `String[] encode(int[] values)`  Encodes the input array into an array of run descriptor strings.

- `int[] decode(String[] runs)`  Decodes the array of run descriptors back to the original array.

**Constraints:**
- 1 ≤ `values.length` ≤ `$$10^5$$`
- 0 ≤ `values[i]` < `$$10^5$$`
- The total length of the output after decoding must equal the input length.

**Example 1:**
> **Input:** values = [5, 5, 5, 5, 5, 5, 5, 5, 1, 2, 3]
> **Output:** [5, 5, 5, 5, 5, 5, 5, 5, 1, 2, 3]
> **Explanation:** The input should be encoded as ["RLE[5,8]", "BP[1,2,3]"], since the first eight 5s form an RLE run, and the remaining values [1, 2, 3] make up a BP block. The steps are as follows:
> - `encode([5, 5, 5, 5, 5, 5, 5, 5, 1, 2, 3]);` // Returns ["RLE[5,8]","BP[1,2,3]"].
> - `decode(["RLE[5,8]", "BP[1,2,3]"]);` // Returns [5, 5, 5, 5, 5, 5, 5, 5, 1, 2, 3], by expanding the RLE run and unpacking the BP block.
>
> After decoding, the output is the same as the input.

**Example 2:**
> **Input:** values = [1, 1, 1]
> **Output:** [1, 1, 1]
> **Explanation:** All values are encoded as an RLE run since the sequence consists entirely of repeating numbers. Since this is the only RLE run, it is not required to meet the minimum length requirement.
> - `encode([1, 1, 1]);` // Returns ["RLE[1,3]"].
> - `decode(["RLE[1,3]"]);` // Returns [1, 1, 1].

**Example 3:**
> **Input:** values = [1, 1, 1, 1, 2, 3, 4, 5]
> **Output:** [1, 1, 1, 1, 2, 3, 4, 5]
> **Explanation:** All values are encoded as a BP run since they do not meet the minimum length required for RLE. Since this is the only BP run, it is not required to meet the length requirement.
> - `encode([1, 1, 1, 1, 2, 3, 4, 5]);` // Returns ["BP[1,1,1,1,2,3,4,5]"].
> - `decode(["BP[1,1,1,1,2,3,4,5]"]);` // Returns [1, 1, 1, 1, 2, 3, 4, 5].

## 推荐算法

**在每个块的起点优先识别连续段，否则按八个一组打包**

从未编码的第一个数开始计数。连续至少八个相同值才优先用 RLE，若一直重复到末尾则两个起就可以用。其余情况用 BP 收下接下来的至多八个数，块内允许有短重复，解码时按原顺序展开即可。

设原数组长 n、描述串总长 L。编码和解码的时间都是 O(n + L)，编码结果和临时列表空间 O(L)，解码的列表及输出空间 O(n)，数值按题设范围计。

## 伪代码

```text
编码时从头反复处理尚未编码的部分
    统计从当前位置开始连续相等的个数 c
    若 c 至少为 8，或 c 大于 1 且该段直达末尾，写出 RLE[值,c] 并跳过整段
    否则从原起点取至多 8 项，顺序写入 BP[...]，前进实际取出的项数
返回这些描述串
解码时依次读描述串，遇到 RLE 就按次数追加同一个值
    遇到 BP 就按逗号拆出各个数并依次追加
返回还原的整数数组；空输入对应空数组
```

## Solution

```java
import java.util.*;

public class Solution {
    public String[] encode(int[] values) {
        if (values == null || values.length == 0) {
            return new String[0];
        }

        List<String> runs = new ArrayList<>();
        int i = 0;

        while (i < values.length) {
            // Count consecutive identical values
            int runStart = i;
            int value = values[i];
            int count = 1;

            while (i + 1 < values.length && values[i + 1] == value) {
                i++;
                count++;
            }

            // Check if we can use RLE (need at least 8 repeats, or it's the last run)
            if (count >= 8 || (i == values.length - 1 && count > 1)) {
                runs.add("RLE[" + value + "," + count + "]");
                i++;
            } else {
                // Use BP for up to 8 values
                int bpStart = runStart;
                int bpEnd = Math.min(bpStart + 8, values.length);

                StringBuilder bp = new StringBuilder("BP[");
                for (int j = bpStart; j < bpEnd; j++) {
                    if (j > bpStart)
                        bp.append(",");
                    bp.append(values[j]);
                }
                bp.append("]");
                runs.add(bp.toString());

                i = bpEnd;
            }
        }

        return runs.toArray(new String[0]);
    }

    public int[] decode(String[] runs) {
        if (runs == null || runs.length == 0) {
            return new int[0];
        }

        List<Integer> result = new ArrayList<>();

        for (String run : runs) {
            if (run.startsWith("RLE[")) {
                // Parse RLE run
                String content = run.substring(4, run.length() - 1);
                String[] parts = content.split(",");
                int value = Integer.parseInt(parts[0]);
                int count = Integer.parseInt(parts[1]);

                for (int i = 0; i < count; i++) {
                    result.add(value);
                }
            } else if (run.startsWith("BP[")) {
                // Parse BP run
                String content = run.substring(3, run.length() - 1);
                if (!content.isEmpty()) {
                    String[] values = content.split(",");
                    for (String v : values) {
                        result.add(Integer.parseInt(v));
                    }
                }
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
    }

    private static void test1() {
        System.out.println("======== test 1: =========");
        Solution solution = new Solution();

        int[] input = {5, 5, 5, 5, 5, 5, 5, 5, 1, 2, 3};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["RLE[5,8]", "BP[1,2,3]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [5, 5, 5, 5, 5, 5, 5, 5, 1, 2, 3]
    }

    private static void test2() {
        System.out.println("\n======== test 2: =========");
        Solution solution = new Solution();

        int[] input = {1, 1, 1};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["RLE[1,3]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [1, 1, 1]
    }

    private static void test3() {
        System.out.println("\n======== test 3: =========");
        Solution solution = new Solution();

        int[] input = {1, 1, 1, 1, 2, 3, 4, 5};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["BP[1,1,1,1,2,3,4,5]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [1, 1, 1, 1, 2, 3, 4, 5]
    }

    private static void test4() {
        System.out.println("\n======== test 4: =========");
        Solution solution = new Solution();

        int[] input = {1, 1, 1, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["BP[1,1,1,1,2,3,4,5]", "BP[6,7,8,9,10,11,12,13]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [1, 1, 1, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13]
    }

    private static void test5() {
        System.out.println("\n======== test 5: =========");
        Solution solution = new Solution();

        int[] input = {0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 11};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["RLE[0,8]", "BP[1,2,3,4,5,6,7,8]", "RLE[9,10]", "BP[10,11]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9, 9, 9, 9,
        // 9, 9, 9, 9, 10, 11]
    }

    private static void test6() {
        System.out.println("\n======== test 6: =========");
        Solution solution = new Solution();

        int[] input = {0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9};
        String[] encoded = solution.encode(input);
        System.out.println("encoded: " + Arrays.toString(encoded));
        // Expected: ["RLE[0,8]", "BP[1,2,3,4,5,6,7,8]", "RLE[9,3]"]

        int[] decoded = solution.decode(encoded);
        System.out.println("decoded: " + Arrays.toString(decoded));
        // Expected: [0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9]
    }
}
```
