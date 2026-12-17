# Design a Buffered File Writer

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/695aed835242f618a4d2fa2e/practice?questionId=695aed975242f618a4d2fa2f |

## Problem

A logging service writes raw bytes to disk through a provided `File` object. Writing many small byte arrays directly can be inefficient, so you will build a buffering layer that batches writes in memory.

Design a class `BufferedFile` that buffers bytes in memory and flushes them to disk when needed.

You are given the `File` API:
```java
/* This is a provided API class. */
class FileSystem {
    /**
     * File operation to write data in the disk
     */
    public void write(byte data)
}
```

Implement the `BufferedFile` class:
* `void BufferedFile(int bufferSize)` Construct the object with one parameter `bufferSize`.
* `void write(byte text)` Append a byte sequence to the buffer, returns the string that was stored in the buffer. If a large write leaves a remainder smaller than `bufferSize`, it will be stored in the buffer.
* `void flush()` Force writing all buffered bytes to disk.

Requirements:
* The in memory buffer must hold **at most** `bufferSize` bytes at any time.
* If the incoming data size is greater than `bufferSize`, flush first, then write it to disk in chunks of size **at most** `bufferSize`.
* If a `write` would exceed capacity, flush existing buffered bytes first, then continue.
* `flush` writes all buffered bytes to disk and clears the buffer.

**Constraints:**

* 1 ≤ `bufferSize` ≤ `$$10^6$$`
* 1 ≤ `text.length` ≤ `$$10^6$$`
* You may assume the text is encoded in UTF-8, where each English letter occupies exactly 1 byte on disk.

**Example 1:**
> **Input:**
> ["BufferedFile", "write", "write", "write", "write", "flush", "write", "flush"]
> [[10], ["abc"], ["defgh"], ["ijk"], ["xxxxxxxxxxxxxxxxxxxxxxxxx"], [], ["lmn"], []]
> **Output:**
> [null, "abc", "abcdefgh", "ijk", "xxxxx", null, "lmn", null]
> **Explanation:**
> - `BufferedFile bf = new BufferedFile(10);` // Initializes the buffer with size of 10 bytes.
> - `bf.write("abc");`  // Returns "abc".
> - `bf.write("defgh");` // Returns "abcdefgh".
> - `bf.write("ijk");` // Returns "ijk". Appending would overflow the buffer, so it first flushes "abcdefgh" to the file and clears the buffer, then writes "ijk" into the buffer.
> - `bf.write("xxxxxxxxxxxxxxxxxxxxxxxxx");` // Returns "xxxxx". There are 25 x's in total, which is large thant buffer size. So first flushes existing buffer "ijk" to file, writes two full chunks of 10 x's directly to file, and remaining 5 x's are stored in buffer.
> - `bf.flush();` // Flushes "xxxxx" to file.
> - `bf.write("lmn");` // Returns "lmn".
> - `bf.flush();` // Flushes "lmn" to file.

## 推荐算法

**小块留在缓冲区，大块先刷旧数据再按容量拆分**

先写出缓冲区里的旧字节，能保证随后直接写出的整块不会排到它们前面。普通写入刚好填满时仍留在缓冲区，下一次写或显式 flush 才清空。超过容量的单次写入则直接交出所有整块，只留下余数。

设容量为 B，写入 n 字节，写前、写后分别缓冲 a、b 字节。含生成返回串，写入时间上界 O(n + a + b)，单独刷新时间 O(a + 1)，缓冲和临时复制空间 O(B)，不计模拟文件保存的字节。

## 伪代码

```text
建立容量 B 的空字节缓冲区和内存中的模拟文件
刷新时把已有字节按顺序交给文件并清空缓冲，空缓冲无需操作
写入前，若缓冲已满或加上这批会超出 B，先刷新
若这批本身超过 B 字节
    从头依次把每个完整的 B 字节块写入文件，只把剩余字节加入缓冲
否则把整批追加到缓冲，恰好填满也保留
把此时缓冲中的字节按 UTF-8 转成字符串返回
```

## Solution

```java
import java.util.*;
import java.nio.charset.StandardCharsets;

// This is a provided API class.
class File {
    private List<Byte> data;

    public File() {
        this.data = new ArrayList<>();
    }

    public void write(byte[] data) {
        for (byte b : data) {
            this.data.add(b);
        }
    }
}

class BufferedFile {
    private int bufferSize;
    private List<Byte> buffer;
    private File file;

    public BufferedFile(int bufferSize) {
        this.bufferSize = bufferSize;
        this.buffer = new ArrayList<>();
        this.file = new File();
    }

    public void flush() {
        if (buffer.isEmpty()) {
            return;
        }
        byte[] bytes = new byte[buffer.size()];
        for (int i = 0; i < buffer.size(); i++) {
            bytes[i] = buffer.get(i);
        }
        file.write(bytes);
        buffer.clear();
    }

    public String write(byte[] data) {
        if (buffer.size() == bufferSize) {
            flush();
        }

        // If appending would overflow, flush first
        if (!buffer.isEmpty() && buffer.size() + data.length > bufferSize) {
            flush();
        }

        // Large write
        if (data.length > bufferSize) {
            int pos = 0;
            while (pos + bufferSize <= data.length) {
                int end = pos + bufferSize;
                byte[] chunk = Arrays.copyOfRange(data, pos, end);
                file.write(chunk);
                pos = end;
            }

            if (pos < data.length) {
                for (int i = pos; i < data.length; i++) {
                    buffer.add(data[i]);
                }
            }

            if (buffer.size() == bufferSize) {
                flush();
                return "";
            }

            byte[] bufferBytes = new byte[buffer.size()];
            for (int i = 0; i < buffer.size(); i++) {
                bufferBytes[i] = buffer.get(i);
            }
            return new String(bufferBytes, StandardCharsets.UTF_8);
        }

        // Normal write
        for (byte b : data) {
            buffer.add(b);
        }

        byte[] bufferBytes = new byte[buffer.size()];
        for (int i = 0; i < buffer.size(); i++) {
            bufferBytes[i] = buffer.get(i);
        }
        return new String(bufferBytes, StandardCharsets.UTF_8);
    }
}

public class Solution {
    public static List<String> runOps(List<String> ops, List<List<Object>> args) {
        List<String> res = new ArrayList<>();
        BufferedFile bf = null;

        for (int i = 0; i < ops.size(); i++) {
            String op = ops.get(i);

            if (op.equals("BufferedFile")) {
                bf = new BufferedFile((Integer) args.get(i).get(0));
                res.add(null);
            } else if (op.equals("write")) {
                res.add(bf.write((byte[]) args.get(i).get(0)));
            } else if (op.equals("flush")) {
                bf.flush();
                res.add(null);
            } else {
                throw new IllegalArgumentException("Unknown operation");
            }
        }

        return res;
    }

    public static void test1() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(10),
                List.of("abc".getBytes()),
                List.of("defgh".getBytes()),
                List.of("ijk".getBytes()),
                List.of(new String(new char[25]).replace('\0', 'x').getBytes()),
                List.of(),
                List.of("lmn".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test1 ===");
        System.out.println(res + "\n");
        // Expected: [null, "abc", "abcdefgh", "ijk", "xxxxx", null, "lmn", null]
    }

    public static void test2() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(4),
                List.of("ab".getBytes()),
                List.of("cdefg".getBytes()),
                List.of(),
                List.of("zz".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test2 ===");
        System.out.println(res + "\n");
        // Expected: [null, "ab", "g", null, "zz", null]
    }

    public static void test3() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(5),
                List.of("hello".getBytes()),
                List.of("world".getBytes()),
                List.of(),
                List.of("again".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test3 ===");
        System.out.println(res + "\n");
        // Expected: [null, "hello", "world", null, "again", null]
    }

    public static void test4() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "flush",
                "write",
                "flush",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(3),
                List.of(),
                List.of("hi".getBytes()),
                List.of(),
                List.of("a".getBytes()),
                List.of(),
                List.of("xyz".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test4 ===");
        System.out.println(res + "\n");
        // Expected: [null, null, "hi", null, "a", null, "xyz", null]
    }

    public static void test5() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(1),
                List.of("A".getBytes()),
                List.of("B".getBytes()),
                List.of(),
                List.of("C".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test5 ===");
        System.out.println(res + "\n");
        // Expected: [null, "A", "B", null, "C", null]
    }

    public static void test6() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(6),
                List.of("aa".getBytes()),
                List.of("bbbbbbbbbb".getBytes()),
                List.of("cc".getBytes()),
                List.of(),
                List.of("dd".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test6 ===");
        System.out.println(res + "\n");
        // Expected: [null, "aa", "bbbb", "bbbbcc", null, "dd", null]
    }

    public static void test7() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(8),
                List.of("xxxxxxxxxxxxxxxxxxxx".getBytes()),
                List.of("yyyy".getBytes()),
                List.of(),
                List.of("zzz".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test7 ===");
        System.out.println(res + "\n");
        // Expected: [null, "xxxx", "xxxxyyyy", null, "zzz", null]
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
    }
}
```
