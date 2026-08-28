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
