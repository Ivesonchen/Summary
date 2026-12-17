# Object Field Offset Manager

| Field | Value |
| --- | --- |
| Company | Jane_street |
| Difficulty | EASY |
| Topics | DESIGN |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/jane_street/coding-questions/69cda510ff3ebde766cee833/practice?questionId=69cda519ff3ebde766cee834 |

## Problem

Design a class that models the byte-level memory layout of a structured object defined by an ordered sequence of named fields. Each field occupies a contiguous range of bytes, and all fields are packed sequentially starting at byte offset `0` with no gaps between them.

For example, given three fields `foo` (3 bytes), `bar` (6 bytes), and `baz` (2 bytes), the layout is:

- `foo` occupies bytes `[0, 3)`, starting at offset `0`
- `bar` occupies bytes `[3, 9)`, starting at offset `3`
- `baz` occupies bytes `[9, 11)`, starting at offset `9`

Implement the `ObjectFieldOffsetManager` class:
- `ObjectFieldOffsetManager(List<String> fieldNames, List<Integer> fieldSizes)`
  Initializes the layout with the given field names and their corresponding byte sizes, in the order provided.

- `int getOffset(String field)`
  Returns the starting byte offset of `field` in the current layout. Must run in *O(1)* time.

- `void insert(String field, int length, int index)`
  Inserts a new field of `length` bytes at position `index` (0-indexed by field order, **not** by byte offset). All fields at positions ≥ `index` are shifted right by `length` bytes. This function must run no worse than *O(N)* time.

**Constraints:**
- 1 ≤ `fieldNames.length` ≤ 10<sup>4</sup>
- `fieldNames.length` == `fieldSizes.length`
- 1 ≤ `fieldSizes[i]` ≤ 10<sup>4</sup>
- All field names are unique, non-empty strings
- `getOffset` will only be called with names of existing fields
- `insert` field name is guaranteed not to be already present
- `insert` index is guaranteed valid: 0 ≤ `index` ≤ current field count
- 1 ≤ `length` ≤ 10<sup>4</sup>

**Example:**

> **Input:**
> ["ObjectFieldOffsetManager", "getOffset", "getOffset", "getOffset", "insert", "getOffset", "getOffset", "getOffset", "getOffset"]
> [[["foo", "bar", "baz"], [3, 6, 2]], ["foo"], ["bar"], ["baz"], ["qux", 2, 1], ["foo"], ["qux"], ["bar"], ["baz"]]
>
> **Output:**
> [null, 0, 3, 9, null, 0, 3, 5, 11]
>
> **Explanation:**
> - `ObjectFieldOffsetManager obj = new ObjectFieldOffsetManager(["foo", "bar", "baz"], [3, 6, 2]);` // Initializes layout as {foo[0,3), bar[3,9), baz[9,11)}.
> - `obj.getOffset("foo");` // Returns 0. "foo" starts at byte offset 0.
> - `obj.getOffset("bar");` // Returns 3. "bar" starts at byte offset 3.
> - `obj.getOffset("baz");` // Returns 9. "baz" starts at byte offset 9.
> - `obj.insert("qux", 2, 1);` // Returns null. "qux" (2 bytes) is inserted at field position 1. "bar" and "baz" each shift right by 2. New layout: {foo[0,3), qux[3,5), bar[5,11), baz[11,13)}.
> - `obj.getOffset("foo");` // Returns 0. "foo" is before the insertion point, unaffected.
> - `obj.getOffset("qux");` // Returns 3. The newly inserted field starts at offset 3.
> - `obj.getOffset("bar");` // Returns 5. "bar" shifted right by 2 bytes.
> - `obj.getOffset("baz");` // Returns 11. "baz" shifted right by 2 bytes.

## 推荐算法

**缓存各字段的起始偏移，插入时只重算受影响的后缀**

无间隙布局中，字段的偏移就是它前面所有字段的字节数之和。插入位置给的是字段序号，不是字节地址。先保存该位置的旧偏移，再把后面的字段统一右移，就能让每次查询只查一次表。

当前有 n 个字段，在下标 i 插入。初始化平均时间 O(n)，查询平均时间 O(1)，插入通常需 O(n − i + 1) 时间，数组扩容时可达 O(n)。总空间 O(n)。

## 伪代码

```text
按输入顺序保存字段名，总字节数从 0 开始
    每个字段的起始偏移先记成当前总数，再把字段长度加入总数
查询偏移时，直接返回该字段名在表中的值
在序号 i 插入新字段时，先取原第 i 个字段的偏移，若为末尾追加就取总字节数
    将原序号不小于 i 的每个字段偏移都加上新字段长度
    把新名称插到序号 i，登记刚才保存的偏移
    增加总字节数，供下次追加使用
```

## Solution

```java
import java.util.*;

class ObjectFieldOffsetManager {
    private final List<String> fields;
    private final Map<String, Integer> offsets;
    private int totalSize;

    public ObjectFieldOffsetManager(List<String> fieldNames, List<Integer> fieldSizes) {
        this.fields = new ArrayList<>(fieldNames);
        this.offsets = new HashMap<>();
        this.totalSize = 0;

        initializeOffsets(fieldNames, fieldSizes);
    }

    private void initializeOffsets(List<String> fieldNames, List<Integer> fieldSizes) {
        for (int i = 0; i < fieldNames.size(); i++) {
            offsets.put(fieldNames.get(i), totalSize);
            totalSize += fieldSizes.get(i);
        }
    }

    public int getOffset(String field) {
        return offsets.get(field);
    }

    // shift offsets of all fields at positions >= index
    public void insert(String field, int length, int index) {
        int newOffset = (index < fields.size()) ? offsets.get(fields.get(index)) : totalSize;

        for (int i = index; i < fields.size(); i++) {
            String name = fields.get(i);
            offsets.put(name, offsets.get(name) + length);
        }

        fields.add(index, field);
        offsets.put(field, newOffset);
        totalSize += length;
    }
}
```

## Signature

```java
public int getOffset(String field)
public void insert(String field, int length, int index)
```

## Test cases

**Case 1**

```
# ObjectFieldOffsetManager
Input:    arg0 = ["foo", "bar", "baz"]
Input:    arg1 = [3, 6, 2]
Expected: null
# getOffset
Input:    field = "foo"
Expected: 0
# getOffset
Input:    field = "bar"
Expected: 3
# getOffset
Input:    field = "baz"
Expected: 9
# insert
Input:    field = "qux"
Input:    length = 2
Input:    index = 1
Expected: null
# getOffset
Input:    field = "foo"
Expected: 0
# getOffset
Input:    field = "qux"
Expected: 3
# getOffset
Input:    field = "bar"
Expected: 5
# getOffset
Input:    field = "baz"
Expected: 11
```

**Case 2**

```
# ObjectFieldOffsetManager
Input:    arg0 = ["foo", "bar"]
Input:    arg1 = [4, 3]
Expected: null
# insert
Input:    field = "alpha"
Input:    length = 5
Input:    index = 0
Expected: null
# getOffset
Input:    field = "alpha"
Expected: 0
# getOffset
Input:    field = "foo"
Expected: 5
# getOffset
Input:    field = "bar"
Expected: 9
```

**Case 3**

```
# ObjectFieldOffsetManager
Input:    arg0 = ["a", "b", "c"]
Input:    arg1 = [1, 2, 3]
Expected: null
# getOffset
Input:    field = "c"
Expected: 3
# insert
Input:    field = "x"
Input:    length = 10
Input:    index = 1
Expected: null
# getOffset
Input:    field = "a"
Expected: 0
# getOffset
Input:    field = "x"
Expected: 1
# getOffset
Input:    field = "b"
Expected: 11
# getOffset
Input:    field = "c"
Expected: 13
# insert
Input:    field = "y"
Input:    length = 5
Input:    index = 3
Expected: null
# getOffset
Input:    field = "y"
Expected: 13
# getOffset
Input:    field = "c"
Expected: 18
```

**Case 4**

```
# ObjectFieldOffsetManager
Input:    arg0 = ["only"]
Input:    arg1 = [7]
Expected: null
# getOffset
Input:    field = "only"
Expected: 0
# insert
Input:    field = "appended"
Input:    length = 3
Input:    index = 1
Expected: null
# getOffset
Input:    field = "only"
Expected: 0
# getOffset
Input:    field = "appended"
Expected: 7
# insert
Input:    field = "prepended"
Input:    length = 2
Input:    index = 0
Expected: null
# getOffset
Input:    field = "prepended"
Expected: 0
# getOffset
Input:    field = "only"
Expected: 2
# getOffset
Input:    field = "appended"
Expected: 9
```

**Case 5**

```
# ObjectFieldOffsetManager
Input:    arg0 = ["start", "end"]
Input:    arg1 = [2, 2]
Expected: null
# insert
Input:    field = "m1"
Input:    length = 3
Input:    index = 1
Expected: null
# insert
Input:    field = "m2"
Input:    length = 1
Input:    index = 1
Expected: null
# getOffset
Input:    field = "start"
Expected: 0
# getOffset
Input:    field = "m2"
Expected: 2
# getOffset
Input:    field = "m1"
Expected: 3
# getOffset
Input:    field = "end"
Expected: 6
```
