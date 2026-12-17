# Design IP Range Iterator

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69a5f7bb3d95612a1782be6a/practice?questionId=69a5fdb73d95612a1782be7b |

## Problem

Every device on the public Internet is identified by an IPv4 address, written in dotted-decimal notation as `"A.B.C.D"`, where `A`, `B`, `C`, and `D` are integers from `0` to `255`. Conceptually, the four octets form a single 32-bit unsigned value.

You are asked to implement a simple, **forward-only** iterator that produces every address from a given starting point up to the absolute upper limit (`255.255.255.255`).

Implement the `IPv4Iterator` class:
- `IPv4Iterator(String startIp)`
  Initializes the iterator with the `startIp`. The first address yielded by the iterator must be exactly `startIp`.

- `boolean hasNext()`
  Returns `true` if there is **at least one** address left to be produced. Otherwise, returns `false`.

- `String next()`
  Returns the current address as a string in dotted-decimal form, then advances the internal cursor to the **next sequential** address.
  - It is guaranteed that `next()` is called only when `hasNext()` returns `true`.
  - The iterator visits addresses in strict ascending order (e.g., after `"x.y.z.255"` comes `"x.y.(z+1).0"`).

**Constraints:**

- `startIp` is a valid IPv4 address string.
- 0 ≤ `startIp` ≤ `255.255.255.255`.
- The number of `next()` calls will not exceed the remaining addresses in the range.

**Example**
> **Input:**
> ["IPv4Iterator", "next", "next", "next", "hasNext"]
> [["255.255.255.253"], [], [], [], []]
>
> **Output:**
> [null, "255.255.255.253", "255.255.255.254", "255.255.255.255", false]
>
> **Explanation:**
> - `IPv4Iterator iterator = new IPv4Iterator("255.255.255.253");`
> - `iterator.next();` // Returns "255.255.255.253".
> - `iterator.next();` // Returns "255.255.255.254".
> - `iterator.next();` // Returns "255.255.255.255".
> - `iterator.hasNext();` // Returns false.

## 推荐算法

**把四段地址当成一个四位的 256 进制数**

四段各占一字节，整体加一就能处理末段从 255 到 0 的进位。用 long 存储游标，既能表示全部 32 位无符号值，也能表示上界再加一的耗尽状态。这只是本地数字与字符串的转换。

每个值固定为四段，初始化、hasNext 和 next 的时间各为 O(1)，迭代器空间 O(1)。

## 伪代码

```text
初始化游标为 0，按点号分出四段
    从左到右把游标乘 256 再加当前段的数值
判断是否还有下一项时，返回游标是否不超过 2³²−1
在仍有下一项时取值
    复制当前数，反复除以 256，从右往左用余数还原四段
    把四段用点号连成字符串，游标加 1，返回刚还原的字符串
```

## Solution

```java
public class IPv4Iterator {
    private static final long MAX_IP = ipToLong("255.255.255.255");
    private long current;

    public IPv4Iterator(String startIp) {
        this.current = ipToLong(startIp);
    }

    public boolean hasNext() {
        return current <= MAX_IP;
    }

    public String next() {
        String ip = longToIp(current);
        current++;
        return ip;
    }

    private static long ipToLong(String ip) {
        String[] parts = ip.split("\\.");
        long result = 0;
        for (String part : parts) {
            result = result * 256 + Long.parseLong(part);
        }
        return result;
    }

    private static String longToIp(long val) {
        long num = val;
        long d = num % 256;
        num = num / 256;
        long c = num % 256;
        num = num / 256;
        long b = num % 256;
        num = num / 256;
        long a = num % 256;
        return a + "." + b + "." + c + "." + d;
    }
}
```

## Signature

```java
public boolean hasNext()
public String next()
```

## Test cases

**Case 1**

```
# IPv4Iterator
Input:    arg0 = "255.255.255.253"
Expected: null
# next
Expected: "255.255.255.253"
# next
Expected: "255.255.255.254"
# next
Expected: "255.255.255.255"
# hasNext
Expected: false
```

**Case 2**

```
# IPv4Iterator
Input:    arg0 = "10.0.0.1"
Expected: null
# next
Expected: "10.0.0.1"
# next
Expected: "10.0.0.2"
# next
Expected: "10.0.0.3"
# hasNext
Expected: true
```

**Case 3**

```
# IPv4Iterator
Input:    arg0 = "192.168.1.254"
Expected: null
# next
Expected: "192.168.1.254"
# next
Expected: "192.168.1.255"
# next
Expected: "192.168.2.0"
# next
Expected: "192.168.2.1"
# hasNext
Expected: true
```

**Case 4**

```
# IPv4Iterator
Input:    arg0 = "10.20.255.253"
Expected: null
# next
Expected: "10.20.255.253"
# next
Expected: "10.20.255.254"
# next
Expected: "10.20.255.255"
# next
Expected: "10.21.0.0"
# hasNext
Expected: true
```

**Case 5**

```
# IPv4Iterator
Input:    arg0 = "0.0.0.0"
Expected: null
# hasNext
Expected: true
# next
Expected: "0.0.0.0"
# next
Expected: "0.0.0.1"
# next
Expected: "0.0.0.2"
# hasNext
Expected: true
```
