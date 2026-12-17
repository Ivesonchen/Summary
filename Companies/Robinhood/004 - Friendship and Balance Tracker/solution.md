# Friendship and Balance Tracker

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/68e6bf53605ab8e954684811/practice?questionId=68e6bf5c605ab8e954684812 |

## Problem

A social network app tracks user registration, friendships, and money transfers using a sequence of API request pairs. Each request is represented as a pair `[<sequenceNumber>, <requestString>]`:

* The first value, `sequenceNumber`, is a unique string identifier for that request (such as `"1"`, `"2"`, ...).
* The second value, `requestString`, describes the action and is formatted as one of the following:

  * **`"REGISTER`:**
    `"v1/REGISTER/{user}/{initialBalance}"`
    Registers a new user `user` with an initial balance of `initialBalance`.

  * **`"FRIEND_REQUEST"`:**
    `"v1/FRIEND_REQUEST/{fromUser}/{toUser}"`
    Sends a **pending** friend request from `fromUser` to `toUser`. Store the request using its `sequenceNumber`.

  - **`"ACCEPT_FRIEND"`:**
    `"v1/ACCEPT_FRIEND/{sequenceNumber}"`
    Accepts the friend request previously issued with the sequence number `sequenceNumber`, making those two users friends. Friendships are permanent and undirected.

  * **`"SEND_MONEY"`:**
    `"v1/SEND_MONEY/{fromUser}/{toUser}/{amount}"`
    Transfers `amount` from `fromUser` to `toUser` only if:
    * The users are already friends,
    * and `fromUser` has at least `amount` balance.
      If either condition is not met, the transfer is ignored.

Return the **final balances** of all registered users as a list of strings formatted as `"user:balance"`. You may return the result in any order.

**Constraints:**

* `$$1$$` ≤ `requests.length` ≤ `$$10⁴$$`
* Each user name is a unique string containing only English letters.
* No user is registered more than once.
* `$$0$$` ≤ `initialBalance`, `amount` ≤ `$$10⁹$$`
* All sequence numbers are unique strings.

**Example**

**Example 1:**

> **Input:** requests = [["1", "v1/REGISTER/Alice/100"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "v1/REGISTER/Bob/50"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "v1/REGISTER/Charlie/75"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "v1/FRIEND_REQUEST/Alice/Bob"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["5", "v1/ACCEPT_FRIEND/4"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["6", "v1/SEND_MONEY/Alice/Bob/30"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["7", "v1/SEND_MONEY/Charlie/Alice/25"]]
> **Output:** ["Alice:70", "Bob:80", "Charlie:75"]
> **Explanation:** Alice, Bob, and Charlie are registered. Alice sends a friend request to Bob, which is accepted (referring to sequence "4"). Alice then sends 30 to Bob (they are friends; succeeds). Charlie attempts to send 25 to Alice but they are not friends, so this transfer is ignored.

**Example 2:**

> **Input:** requests = [["1", "v1/REGISTER/Alice/100"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "v1/REGISTER/Bob/50"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "v1/REGISTER/Charlie/75"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["4", "v1/FRIEND_REQUEST/Alice/Bob"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["5", "v1/ACCEPT_FRIEND/4"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["6", "v1/SEND_MONEY/Alice/Bob/20"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["7", "v1/SEND_MONEY/Bob/Alice/10"]]
> **Output:** ["Alice:90", "Bob:60", "Charlie:75"]

**Example 3:**

> **Input:** requests = [["1", "v1/REGISTER/Alice/100"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["2", "v1/REGISTER/Bob/50"],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["3", "v1/SEND_MONEY/Alice/Bob/30"]]
> **Output:** ["Alice:100", "Bob:50"]

## 推荐算法

**按序号保存好友申请，用无序用户对查已确认的关系**

申请尚未被接受时，两人还不是好友。用申请序号找回双方，再按姓名排序组成固定的用户对，反方向转账也能查到同一段关系。转账必须在当时就满足条件，不能事后补算。多人向一人汇款可能超过 32 位整数，余额用长整数。

设请求总字符数为 L，输出共 B 个字符。平均时间 O(L + B)，余额、申请及好友关系占 O(L) 空间，结果占 O(B) 空间。

## 伪代码

```text
准备余额表、按序号查找的申请表和已成为好友的用户对集合
按到达顺序拆解每条请求
    注册时写入初始余额
    申请时将两人按姓名排序组成一对，记在当前请求的序号下
    接受时用请求中引用的序号取出那一对，加入好友集合
    转账时只用排序后的用户对查好友关系，保留原始付款方向
        若不是好友或付款方余额不足，忽略本次转账
        否则付款方扣款，收款方增加相同金额
将所有注册用户写成「用户名:余额」并返回，顺序不限
```

## Solution

```java
import java.util.*;

class Solution {
    private record Pair(String first, String second) {
        static Pair of(String a, String b) {
            return a.compareTo(b) <= 0 ? new Pair(a, b) : new Pair(b, a);
        }
    }

    public List<String> processRequests(String[][] requests) {
        Map<String, Long> balances = new HashMap<>();
        Map<String, Pair> pending = new HashMap<>();
        Set<Pair> friends = new HashSet<>();
        for (String[] request : requests) {
            String[] p = request[1].split("/");
            switch (p[1]) {
                case "REGISTER" -> balances.put(p[2], Long.parseLong(p[3]));
                case "FRIEND_REQUEST" -> pending.put(request[0], Pair.of(p[2], p[3]));
                case "ACCEPT_FRIEND" -> {
                    Pair pair = pending.remove(p[2]);
                    if (pair != null) {
                        friends.add(pair);
                    }
                }
                case "SEND_MONEY" -> {
                    String from = p[2], to = p[3];
                    long amount = Long.parseLong(p[4]);
                    if (friends.contains(Pair.of(from, to)) && balances.get(from) >= amount) {
                        balances.put(from, balances.get(from) - amount);
                        balances.put(to, balances.get(to) + amount);
                    }
                }
            }
        }
        List<String> result = new ArrayList<>();
        balances.forEach((user, amount) -> result.add(user + ":" + amount));
        return result;
    }
}
```

## Signature

```java
public List<String> processRequests(String[][] requests)
```

## Test cases

**Case 1**

```
Input:    requests = [["1", "v1/REGISTER/Alice/100"], ["2", "v1/REGISTER/Bob/50"], ["3", "v1/REGISTER/Charlie/75"], ["4", "v1/FRIEND_REQUEST/Alice/Bob"], ["5", "v1/ACCEPT_FRIEND/4"], ["6", "v1/SEND_MONEY/Alice/Bob/30"], ["7", "v1/SEND_MONEY/Charlie/Alice/25"]]
Expected: ["Alice:70", "Bob:80", "Charlie:75"]
```

**Case 2**

```
Input:    requests = [["1", "v1/REGISTER/Alice/100"], ["2", "v1/REGISTER/Bob/50"], ["3", "v1/REGISTER/Charlie/75"], ["4", "v1/FRIEND_REQUEST/Alice/Bob"], ["5", "v1/ACCEPT_FRIEND/4"], ["6", "v1/SEND_MONEY/Alice/Bob/20"], ["7", "v1/SEND_MONEY/Bob/Alice/10"]]
Expected: ["Alice:90", "Bob:60", "Charlie:75"]
```

**Case 3**

```
Input:    requests = [["1", "v1/REGISTER/Alice/100"], ["2", "v1/REGISTER/Bob/50"], ["3", "v1/SEND_MONEY/Alice/Bob/30"]]
Expected: ["Alice:100", "Bob:50"]
```

**Case 4**

```
Input:    requests = [["1", "v1/REGISTER/Alice/100"], ["2", "v1/REGISTER/Bob/50"], ["3", "v1/FRIEND_REQUEST/Alice/Bob"], ["4", "v1/ACCEPT_FRIEND/3"], ["5", "v1/SEND_MONEY/Alice/Bob/150"]]
Expected: ["Alice:100", "Bob:50"]
```

**Case 5**

```
Input:    requests = [["1", "v1/REGISTER/Alice/200"], ["2", "v1/REGISTER/Bob/100"], ["3", "v1/REGISTER/Charlie/150"], ["4", "v1/REGISTER/David/50"], ["5", "v1/FRIEND_REQUEST/Alice/Bob"], ["6", "v1/FRIEND_REQUEST/Bob/Charlie"], ["7", "v1/FRIEND_REQUEST/Charlie/David"], ["8", "v1/ACCEPT_FRIEND/5"], ["9", "v1/ACCEPT_FRIEND/6"], ["10", "v1/ACCEPT_FRIEND/7"], ["11", "v1/SEND_MONEY/Alice/Bob/50"], ["12", "v1/SEND_MONEY/Bob/Charlie/30"], ["13", "v1/SEND_MONEY/Charlie/David/40"], ["14", "v1/SEND_MONEY/David/Charlie/20"]]
Expected: ["Alice:150", "Bob:120", "Charlie:160", "David:70"]
```

**Case 6**

```
Input:    requests = [["1", "v1/REGISTER/Alice/100"]]
Expected: ["Alice:100"]
```

**Case 7**

```
Input:    requests = [["1", "v1/REGISTER/Alice/100"], ["2", "v1/REGISTER/Bob/50"], ["3", "v1/REGISTER/Charlie/75"], ["4", "v1/FRIEND_REQUEST/Alice/Bob"], ["5", "v1/FRIEND_REQUEST/Alice/Charlie"], ["6", "v1/ACCEPT_FRIEND/4"], ["7", "v1/SEND_MONEY/Alice/Bob/20"], ["8", "v1/SEND_MONEY/Alice/Charlie/10"]]
Expected: ["Alice:80", "Bob:70", "Charlie:75"]
```

**Case 8**

```
Input:    requests = [["1", "v1/REGISTER/Alice/1000"], ["2", "v1/REGISTER/Bob/500"], ["3", "v1/REGISTER/Charlie/300"], ["4", "v1/REGISTER/David/200"], ["5", "v1/FRIEND_REQUEST/Alice/Bob"], ["6", "v1/FRIEND_REQUEST/Bob/Charlie"], ["7", "v1/ACCEPT_FRIEND/5"], ["8", "v1/ACCEPT_FRIEND/6"], ["9", "v1/SEND_MONEY/Alice/Bob/250"], ["10", "v1/SEND_MONEY/Bob/Alice/100"], ["11", "v1/SEND_MONEY/Bob/Charlie/150"], ["12", "v1/SEND_MONEY/Alice/Charlie/50"], ["13", "v1/SEND_MONEY/Charlie/Bob/100"], ["14", "v1/SEND_MONEY/David/Alice/50"]]
Expected: ["Alice:850", "Bob:600", "Charlie:350", "David:200"]
```
