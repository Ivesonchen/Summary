# Stream to Matrix Row Transformer

| Field | Value |
| --- | --- |
| Company | Jane_street |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/jane_street/coding-questions/69cd701cff3ebde766cee75e/practice?questionId=69cd7029ff3ebde766cee760 |

## Problem

A financial data aggregation service continuously receives market data as a stream of `(timestamp, code, value)` records. Each `code` represents a distinct data source (e.g., a stock symbol), and each `timestamp` marks a discrete time point. The goal is to reconstruct a matrix where each row corresponds to one timestamp and each column corresponds to one of the registered codes in lexicographic order. For this problem, the incoming stream is modeled as records processed one at a time.

Implement the `StreamTransformer` class:

- `StreamTransformer(List<String> codes)`
  Initializes the transformer with a list of distinct codes given in **lexicographic sorted order**.

- `List<Integer> processRecord(int timestamp, String code, int value)`
  Ingests a single `(timestamp, code, value)` record from the stream. Returns the completed row `[timestamp, v0, v1, ..., v(M-1)]` (where `M` is the number of codes) for the **previous** timestamp when a new timestamp begins; otherwise returns an **empty list**. Each `v_i` is the value for `codes[i]` at the returned timestamp, or `-1` if no record existed.

- `List<Integer> flush()`
  Called after all records are processed. Returns the row for the final pending timestamp in the same format `[timestamp, v0, ..., v(M-1)]`, or an **empty list** if no pending row exists.

**Constraints:**
- 1 ≤ number of codes ≤ 10<sup>3</sup>
- 1 ≤ number of distinct timestamps ≤ 10<sup>5</sup>
- Total records across all timestamps ≤ 10<sup>6</sup>
- Each `(timestamp, code)` pair appears at most once in the stream
- Every `code` in the stream is guaranteed to be present in the `codes` list passed to the constructor
- Records arrive sorted in ascending order by `timestamp`; within the same timestamp, records may arrive in any order
- All inputs are non-null

**Example:**

> **Input:**
> ["StreamTransformer", "processRecord", "processRecord", "processRecord", "processRecord", "processRecord", "processRecord", "flush"]
>
> [["A", "B", "C"], [1, "A", 10], [1, "C", 30], [2, "A", 40], [2, "B", 50], [2, "C", 60], [3, "B", 70], []]
>
> **Output:**
> [null, [], [], [1, 10, -1, 30], [], [], [2, 40, 50, 60], [3, -1, 70, -1]]
>
> **Explanation:**
> - `StreamTransformer t = new StreamTransformer(["A", "B", "C"]);` // Registers codes A → column 0, B → column 1, C → column 2.
> - `t.processRecord(1, "A", 10);` // Returns []. Begins buffering timestamp 1, records A=10.
> - `t.processRecord(1, "C", 30);` // Returns []. Still within timestamp 1, records C=30.
> - `t.processRecord(2, "A", 40);` // Returns [1, 10, -1, 30]. Timestamp 2 signals timestamp 1 is complete: A=10, B=missing → -1, C=30.
> - `t.processRecord(2, "B", 50);` // Returns []. Continues buffering timestamp 2.
> - `t.processRecord(2, "C", 60);` // Returns []. Continues buffering timestamp 2.
> - `t.processRecord(3, "B", 70);` // Returns [2, 40, 50, 60]. Timestamp 3 signals timestamp 2 is complete.
> - `t.flush();` // Returns [3, -1, 70, -1]. Emits the final pending row for timestamp 3.

## 推荐算法

**按代码固定列号，在时间戳变化时输出上一行**

记录已按时间戳排序，第一条新时间记录到来时，上一行就不可能再收到数据。只需暂存一行，先复制旧行再清空。用独立标记表示有没有待输出的数据，不能把某个整数时间戳当作空状态。

有 m 个代码。初始化时间 O(m)，同一时间戳内追加平均时间 O(1)，开启新行或输出一行需 O(m) 时间，空 flush 时间 O(1)。常驻空间和单行结果空间都是 O(m)。

## 伪代码

```text
按给定字典序建立代码到列号的表，初始没有待输出的行
收到记录时，先准备空的返回列表
    若已有一行且时间戳发生变化，先用 flush 取出上一行作为返回列表
    若当前没有待输出行，记录新时间戳，把所有数据列填为 -1
    将新记录的值写到代码对应的列，返回之前准备的列表
调用 flush 时，若没有待输出行就返回空列表
    否则依次复制时间戳和各列值，清除待输出标记并返回这一行
```

## Solution

```java
import java.util.*;

class StreamTransformer {
    private final Map<String, Integer> codeToIndex = new HashMap<>();
    private final int[] values;
    private int currentTimestamp;
    private boolean hasData;

    public StreamTransformer(List<String> codes) {
        values = new int[codes.size()];
        for (int i = 0; i < codes.size(); i++) codeToIndex.put(codes.get(i), i);
    }

    public List<Integer> processRecord(int timestamp, String code, int value) {
        List<Integer> result = List.of();
        if (hasData && currentTimestamp != timestamp) result = flush();
        if (!hasData) {
            currentTimestamp = timestamp;
            Arrays.fill(values, -1);
            hasData = true;
        }
        values[codeToIndex.get(code)] = value;
        return result;
    }

    public List<Integer> flush() {
        if (!hasData) return List.of();
        List<Integer> row = new ArrayList<>(values.length + 1);
        row.add(currentTimestamp);
        for (int value : values) row.add(value);
        hasData = false;
        return row;
    }
}
```

## Signature

```java
public List<Integer> processRecord(int timestamp, String code, int value)
public List<Integer> flush()
```

## Test cases

**Case 1**

```
# StreamTransformer
Input:    arg0 = ["A", "B", "C"]
Expected: null
# processRecord
Input:    timestamp = 1
Input:    code = "A"
Input:    value = 10
Expected: []
# processRecord
Input:    timestamp = 1
Input:    code = "C"
Input:    value = 30
Expected: []
# processRecord
Input:    timestamp = 2
Input:    code = "A"
Input:    value = 40
Expected: [1, 10, -1, 30]
# processRecord
Input:    timestamp = 2
Input:    code = "B"
Input:    value = 50
Expected: []
# processRecord
Input:    timestamp = 2
Input:    code = "C"
Input:    value = 60
Expected: []
# processRecord
Input:    timestamp = 3
Input:    code = "B"
Input:    value = 70
Expected: [2, 40, 50, 60]
# flush
Expected: [3, -1, 70, -1]
```

**Case 2**

```
# StreamTransformer
Input:    arg0 = ["X", "Y", "Z"]
Expected: null
# processRecord
Input:    timestamp = 5
Input:    code = "X"
Input:    value = 100
Expected: []
# processRecord
Input:    timestamp = 5
Input:    code = "Y"
Input:    value = 200
Expected: []
# processRecord
Input:    timestamp = 5
Input:    code = "Z"
Input:    value = 300
Expected: []
# processRecord
Input:    timestamp = 10
Input:    code = "Y"
Input:    value = 500
Expected: [5, 100, 200, 300]
# flush
Expected: [10, -1, 500, -1]
```

**Case 3**

```
# StreamTransformer
Input:    arg0 = ["A", "B"]
Expected: null
# flush
Expected: []
```

**Case 4**

```
# StreamTransformer
Input:    arg0 = ["A"]
Expected: null
# processRecord
Input:    timestamp = 1
Input:    code = "A"
Input:    value = 99
Expected: []
# processRecord
Input:    timestamp = 2
Input:    code = "A"
Input:    value = 88
Expected: [1, 99]
# flush
Expected: [2, 88]
```

**Case 5**

```
# StreamTransformer
Input:    arg0 = ["A", "B", "C", "D"]
Expected: null
# processRecord
Input:    timestamp = 1
Input:    code = "B"
Input:    value = 10
Expected: []
# processRecord
Input:    timestamp = 2
Input:    code = "A"
Input:    value = 20
Expected: [1, -1, 10, -1, -1]
# processRecord
Input:    timestamp = 2
Input:    code = "D"
Input:    value = 40
Expected: []
# processRecord
Input:    timestamp = 3
Input:    code = "C"
Input:    value = 50
Expected: [2, 20, -1, -1, 40]
# flush
Expected: [3, -1, -1, 50, -1]
```
