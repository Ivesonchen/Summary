# MultiStream Reader

| Field | Value |
| --- | --- |
| Company | Lyft |
| Difficulty | MEDIUM |
| Topics | DESIGN, STACK |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/lyft/coding-questions/67b2cb8275074948935624c6/practice?questionId=67b36a7975074948935624c7 |

## Problem

*(This question is a variation of the LeetCode question [158. Read N Characters Given read4 II - Call Multiple Times](https://leetcode.com/problems/read-n-characters-given-read4-ii-call-multiple-times/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a set of read-only `Stream` objects where each stream has a `read(int n)` method that returns up to *n* characters from the remaining part of the stream. If *n* is greater than the remaining characters, return all remaining characters. If the remaining is empty, return `""`.

For example, `Stream stream = Stream("01234")`, then
- `stream.read(2)` will return `"01"`
- `stream.read(4)` will return `"234"`
- `stream.read(2)` will return `""`

Implement the class `MultiStream` that manages multiple streams and supports the following operations:
- `MultiStream()` Initialize the class.
- `void add(Stream stream)` Add a new stream to the multistream.
- `void remove(Stream stream)` Remove an existing stream from the multistream. If you remove one stream from` MultiStream` before reading it or while reading it, `read()` will not return any characters from the removed stream.
- `String read(int n)` Read up to *n* characters sequentially from the streams in the order they were added. If the remaining characters are less than *n*, apply the same `read` rule in the Stream class.

**Example:**
> **Input:**
stream1 = Stream("123"), stream2 = Stream("456")
["MultiStream", "add", "add", "read", "remove", "read"]
[[], [stream1], [stream2], [2], [stream2], [2]]
> **Output:**
[null, null, null, "12", null, "3"]
> **Explanation:**
> - `MultiStream multiStream = new MultiStream();`
> - `multiStream.add(stream1);` // Adds `stream1`, which contains "123".
> - `multiStream.add(stream2);` // Adds `stream2`, which contains "456".
> - `multiStream.read(2);` // Returns "12". Reads 2 characters from `multiStream`. Since `stream1` is the first stream, it returns "12", leaving `stream1` with "3".
> - `multiStream.remove(stream2);` // Removes `stream2`.
> - `multiStream.read(2);` // Returns "3". Reads 2 characters from the remaining stream (`stream1`) and only "3" is left.

## 推荐算法

**按加入顺序排队，每条流保留自己的读取位置**

当前流没有读完时，下次必须接着读它。只有读到空串才移走队首，读取中途被移除的流也不再贡献字符。单条流先取请求量和剩余量的较小值再推进位置，这样很大的请求也不会使下标溢出。

队内有 s 条流，一次读取返回 r 个字符并移除 e 条耗尽的流。初始化时间 O(1)，添加均摊时间 O(1)，指定删除时间 O(s)，读取时间 O(r + e + 1)。队列占 O(s) 空间，结果占 O(r) 空间。

## 伪代码

```text
初始化空队列，每条流从自身的第一个未读字符开始
添加时排到队尾，移除时从队列删去指定流，找不到则保持不变
请求 n 个字符时，先准备空结果
    只要还没读够且队列非空，就向队首请求尚缺的字符数
    单条流最多给出剩余字符，并按实际给出的长度推进位置
    若返回空串，移除队首再试下一条流，否则把读到的内容追加到结果
返回已经收集的字符，全部耗尽时允许不足 n 个
```

## Solution

```java
import java.util.*;

class Stream {
    private final String text;
    private int position;

    public Stream(String s) {
        text = s;
    }

    public String read(int n) {
        int count = Math.min(n, text.length() - position);
        if (count <= 0) return "";
        String result = text.substring(position, position + count);
        position += count;
        return result;
    }
}

class MultiStream {
    private final Deque<Stream> streams = new ArrayDeque<>();

    public MultiStream() {}

    public void add(Stream stream) {
        streams.addLast(stream);
    }

    public void remove(Stream stream) {
        streams.removeFirstOccurrence(stream);
    }

    public String read(int n) {
        StringBuilder result = new StringBuilder();
        while (result.length() < n && !streams.isEmpty()) {
            String part = streams.getFirst().read(n - result.length());
            if (part.isEmpty()) streams.removeFirst();
            else result.append(part);
        }
        return result.toString();
    }
}
```
