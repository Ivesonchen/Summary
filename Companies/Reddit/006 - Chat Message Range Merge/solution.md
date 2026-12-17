# Chat Message Range Merge

| Field | Value |
| --- | --- |
| Company | Reddit |
| Difficulty | MEDIUM |
| Topics | HEAP, DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/reddit/coding-questions/6945c23f2c048134ada834f1/practice?questionId=6945c50a2c048134ada834f9 |

## Problem

A chat application maintains a history of messages, where each message is identified by a unique, strictly increasing integer `id` and contains a string `content`. The messages are stored in ascending order by `id`.

Each message is represented by a provided data model. You may assume the following structure for a message, and you should treat it as read-only in this problem.

```java
class Message {
    int id;
    String content;
}
```

You are given access to a chat system that allows querying messages around a specific message ID. Given the `getChatMessages` API:

```java
/* This is a provided API class. */
class Chat {
    /**
     * Returns a list of messages centered at the given message ID.
     *
     * @param id The target message ID.
     * @param windowSize The number of messages to include before and after the target ID.
     * @return A list containing the message with the given ID and up to windowSize messages
     *         before and after it. The returned list is sorted by message id in ascending order.
     *         If the given id does not exist, an empty list is returned.
     */
    public List<Message> getChatMessages(int id, int windowSize);
}
```

Implement the `ChatMessageMerger` class:

* `ChatMessageMerger(Chat chat, int windowSize)`
  Initializes the merger with a provided `chat` object and a `windowSize`. All queries will use this `windowSize` to determine how many messages before and after each ID are included.

* `List<Message> mergeMessages(List<Integer> ids)` Retrieves and merges all non-duplicate context messages for the given list of message IDs.
  * For each message ID, its context window includes the message itself and up to `windowSize` messages before and after it.
  * The returned list contains **unique** messages only and must be sorted by message `id` in **ascending order**.

**Note:** Your solution must run in time complexity better than `$$O(M * log M)$$`, where `$$M$$` is the total context message of the input ID list.

**Constraints:**

* `ids` may contain up to `k` elements (`$$1$$` ≤ `k` ≤ `$$10^6$$`).
* Each call to `getChatMessages` returns at most `2 × windowSize + 1` messages.

**Example**

> **Input:**
["ChatMessageMerger", "mergeMessages"]
["Chat([[1, "Hello"], [2, "World"], [3, "How"], [4, "Are"], [5, "You"], [6, "Today"], [7, "Friend"], [8, "Nice"], [9, "Weather"], [10, "Right"]])", 1], [[3, 7]]]
>
> **Output:**
> [null, [[2, "World"], [3, "How"], [4, "Are"], [6, "Today"], [7, "Friend"], [8, "Nice"]]]
>
> **Explanation:**
>
> * `Chat chat = new Chat([[1, "Hello"], [2, "World"], [3, "How"], [4, "Are"], [5, "You"], [6, "Today"], [7, "Friend"], [8, "Nice"], [9, "Weather"], [10, "Right"]]);`
>   // Initializes the chat history with messages sorted by id.
> * `ChatMessageMerger merger = new ChatMessageMerger(chat, 1);`
>   // Creates a merger with windowSize = 1.
> * `merger.mergeMessages([3, 7]);`
>   // Returns [[2, "World"], [3, "How"], [4, "Are"], [6, "Today"], [7, "Friend"], [8, "Nice"]].

## 推荐算法

**对查询编号做基数排序，按窗口从左到右追加新消息**

固定窗口宽度时，中心消息越靠后，窗口的左右端点都不会向前退。先按编号排好查询，随后每个窗口里不大于上次输出编号的部分必已输出。只追加更大的消息即可。编号是 32 位整数，用四趟按字节排序，单条消息的窗口很多时也不需要比较排序。

设有 k 次查询，返回的窗口共含 M 条消息，最大窗口长 w。除接口调用成本外，合并时间 O(k + M)，辅助空间 O(k + w + 256)，另存去重结果。示例接口为 N 条历史建索引需平均 O(N) 时间和 O(N) 空间。

## 伪代码

```text
初始化时保存聊天接口和窗口宽度
合并时若查询为空，直接返回空列表，否则复制查询编号
把编号的符号位翻转后作为排序键，从最低字节到最高字节处理四次
    统计该字节 256 种取值的个数，按前缀和确定各组起点
    按当前顺序把编号写入对应组，保持组内顺序不变
按排好的编号从小到大查询窗口，相同中心只查一次，不存在的中心没有消息
    按原顺序查看窗口内的消息
        若结果为空，或消息编号比结果末尾大，就追加这条消息
返回按编号递增且没有重复消息的列表
```

## Solution

```java
import java.util.*;

class Message {
    int id;
    String content;

    public Message(int id, String content) {
        this.id = id;
        this.content = content;
    }

    @Override
    public String toString() {
        return "[" + id + ": " + content + "]";
    }
}

// In-memory implementation of the supplied API.
class Chat {
    private final List<Message> messages;
    private final Map<Integer, Integer> index = new HashMap<>();

    public Chat(List<Message> messages) {
        this.messages = new ArrayList<>(messages);
        for (int i = 0; i < this.messages.size(); i++) {
            index.put(this.messages.get(i).id, i);
        }
    }

    public List<Message> getChatMessages(int id, int windowSize) {
        Integer position = index.get(id);
        if (position == null) {
            return List.of();
        }
        int left = Math.max(0, position - windowSize);
        int limit = (int) Math.min(messages.size(), (long) position + windowSize + 1);
        return new ArrayList<>(messages.subList(left, limit));
    }
}

public class ChatMessageMerger {
    private final Chat chat;
    private final int windowSize;

    public ChatMessageMerger(Chat chat, int windowSize) {
        this.chat = chat;
        this.windowSize = windowSize;
    }

    public List<Message> mergeMessages(List<Integer> ids) {
        List<Message> result = new ArrayList<>();
        if (ids == null || ids.isEmpty()) {
            return result;
        }
        int[] centers = sortedIds(ids);
        for (int i = 0; i < centers.length; i++) {
            if (i > 0 && centers[i] == centers[i - 1]) {
                continue;
            }
            for (Message message : chat.getChatMessages(centers[i], windowSize)) {
                if (result.isEmpty() || message.id > result.get(result.size() - 1).id) {
                    result.add(message);
                }
            }
        }
        return result;
    }

    private int[] sortedIds(List<Integer> ids) {
        int[] values = new int[ids.size()];
        int n = 0;
        for (int id : ids) {
            values[n++] = id;
        }
        int[] buffer = new int[n];
        for (int shift = 0; shift < 32; shift += 8) {
            int[] next = new int[257];
            for (int id : values) {
                next[digit(id, shift) + 1]++;
            }
            for (int i = 1; i < next.length; i++) {
                next[i] += next[i - 1];
            }
            for (int id : values) {
                buffer[next[digit(id, shift)]++] = id;
            }
            int[] swap = values;
            values = buffer;
            buffer = swap;
        }
        return values;
    }

    private int digit(int id, int shift) {
        return ((id ^ Integer.MIN_VALUE) >>> shift) & 255;
    }
}
```
