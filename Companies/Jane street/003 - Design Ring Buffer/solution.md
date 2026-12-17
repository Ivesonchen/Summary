# Design Ring Buffer

| Field | Value |
| --- | --- |
| Company | Jane_street |
| Difficulty | HARD |
| Topics | DESIGN |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/jane_street/coding-questions/69d16c4b17b72775cc49bf92/practice?questionId=69d16c6917b72775cc49bf96 |

## Problem

Design a ring buffer (also known as a circular buffer) that supports reading and writing strings. A ring buffer has a fixed capacity in bytes and uses two independent pointers, a write pointer and a read pointer, to manage access to a fixed underlying storage array. The write and read positions advance independently, and write operations may silently overwrite previously written data if the buffer has wrapped around.

Implement the `RingBuffer` class:
- `RingBuffer(int capacity)` Initializes the buffer with a fixed `capacity` in bytes. Both the write and read positions start at `0`.

- `void write(String data)` Writes `data` to the buffer starting at the current write position. After writing, the write position advances by `data.length()`. If writing reaches the end of the buffer, the write position **wraps around** to the beginning.

- `String read(int length)` Reads `length` bytes from the buffer starting at the current read position and returns them as a string. After reading, the read position advances by `length`. If the read reaches the end of the buffer, the read position **wraps around** and continues from position `0`.
  - The buffer does not track write boundaries. Initially, every slot stores the byte value `0`;
  - Reading from an unwritten position returns a special character `'\0'`.

**Constraints:**
- 1 ≤ `capacity` ≤ 10<sup>6</sup>
- 1 ≤ `data.length()` ≤ `capacity`
- 1 ≤ `length` ≤ `capacity`
- All strings contain only ASCII characters (1 byte per character)

**Example:**

> **Input:**
> ["RingBuffer", "write", "write", "write", "read", "read"]
> [[10], ["hello"], ["world"], ["abc"], [5], [5]]
>
> **Output:**
> [null, null, null, null, "abclo", "world"]
>
> **Explanation:**
> - `RingBuffer buffer = new RingBuffer(10);`
> - `buffer.write("hello");` // Writes "h", "e", "l", "l", "o" to positions 0 to 4. Write position is now 5.
> - `buffer.write("world");` // Writes "w", "o", "r", "l", "d" to positions 5 to 9. Write position wraps to 0.
> - `buffer.write("abc");` // Writes "a", "b", "c" to positions 0 to 2, overwriting "h", "e", "l". Write position is now 3. Buffer: ["a", "b", "c", "l", "o", "w", "o", "r", "l", "d"].
> - `buffer.read(5);` // Returns "abclo". Reads 5 bytes from read position 0. Read position advances to 5.
> - `buffer.read(5);` // Returns "world". Reads 5 bytes starting from read position 5. Read position advances to 0.

## 推荐算法

**让读写指针在定长数组上独立循环**

这里没有队列的空满限制。写一整圈可以覆盖尚未读到的数据，读取也不清除原值。题目只含 ASCII，每个字符对应一个槽，因此指针前进一步就等于移动一个字节。

容量为 C，写入 w 个字符，读取 r 个字符。初始化时间 O(C)，写入时间 O(w)，读取时间 O(r)。缓冲区空间 O(C)，一次读取另需 O(r) 空间。

## 伪代码

```text
分配 C 个初值为零字符的槽，把读、写位置都设为 0
写入时逐个字符覆盖写位置上的旧值
    将写位置加一再对 C 取余，不移动读位置
读取时重复指定次数，直接取读位置的字符追加到结果
    没写过的槽也要读出零字符 \0，不在此处停止
    将读位置加一再对 C 取余，不移动写位置
返回拼好的字符串，保留槽内原值
```

## Solution

```java
import java.util.*;

class RingBuffer {
    private final int capacity;
    private final char[] buffer;
    private int writePos;
    private int readPos;

    public RingBuffer(int capacity) {
        this.capacity = capacity;
        this.buffer = new char[capacity];
        Arrays.fill(this.buffer, '\0');
        this.writePos = 0;
        this.readPos = 0;
    }

    public void write(String data) {
        for (int i = 0; i < data.length(); i++) {
            buffer[writePos] = data.charAt(i);
            writePos = (writePos + 1) % capacity;
        }
    }

    public String read(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(buffer[readPos]);
            readPos = (readPos + 1) % capacity;
        }
        return sb.toString();
    }
}
```

## Signature

```java
public void write(String data)
public String read(int length)
```

## Test cases

**Case 1**

```
# RingBuffer
Input:    arg0 = 10
Expected: null
# write
Input:    data = "hello"
Expected: null
# write
Input:    data = "world"
Expected: null
# write
Input:    data = "abc"
Expected: null
# read
Input:    length = 5
Expected: "abclo"
# read
Input:    length = 5
Expected: "world"
```

**Case 2**

```
# RingBuffer
Input:    arg0 = 10
Expected: null
# write
Input:    data = "hi"
Expected: null
# read
Input:    length = 2
Expected: "hi"
# write
Input:    data = "world"
Expected: null
# read
Input:    length = 5
Expected: "world"
```

**Case 3**

```
# RingBuffer
Input:    arg0 = 5
Expected: null
# write
Input:    data = "abcde"
Expected: null
# read
Input:    length = 4
Expected: "abcd"
# read
Input:    length = 3
Expected: "eab"
```

**Case 4**

```
# RingBuffer
Input:    arg0 = 1
Expected: null
# write
Input:    data = "x"
Expected: null
# read
Input:    length = 1
Expected: "x"
# write
Input:    data = "y"
Expected: null
# read
Input:    length = 1
Expected: "y"
```

**Case 5**

```
# RingBuffer
Input:    arg0 = 5
Expected: null
# write
Input:    data = "abcde"
Expected: null
# read
Input:    length = 3
Expected: "abc"
# write
Input:    data = "xyz"
Expected: null
# read
Input:    length = 5
Expected: "dexyz"
```

**Case 6**

```
# RingBuffer
Input:    arg0 = 10
Expected: null
# write
Input:    data = "hello"
Expected: null
# read
Input:    length = 5
Expected: "hello"
# read
Input:    length = 5
Expected: "\u0000\u0000\u0000\u0000\u0000"
```
