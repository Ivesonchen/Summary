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
