# Top Love Message Receivers

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING, ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67f9968855e478de52401ddc/practice?questionId=67f9969355e478de52401ddd |

## Problem

*(This question is a variation of the LeetCode question [
692. Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an array of messages where each element is a triplet: `[<sender>, <receiver>, <message>]`. For each *sender-receiver* pair, if the sender sends multiple messages to the same receiver, they are considered **duplicates (spam)**.

Your task is to find the top `k` receivers who have received the most **unique (non-spam)** messages. In case of a tie (i.e., multiple receivers have the same count), the receivers should be ordered alphabetically.

**Constraints:**
- `k` is not greater than the number of unique receivers.
- Duplicate messages from the same sender to the same receiver should be counted only once.
- If two or more receivers have the same count, the one with a lexicographically smaller name is considered higher ranked.

**Example 1:**
> **Input:** messages = [
>   ["Jack", "Mary", "I love you"],
>   ["Jack", "Mary", "I miss you"],
>   ["Jack", "Rose", "Hello"],
>   ["Alice", "Mary", "Are you available"],
>   ["Bob", "Rose", "Hi there"],
>   ["John", "Lisa", "Hi there"],
>   ["John", "Lisa", "Hi there!"],
>   ["John", "Lisa", "Hi there!!"],
>   ["John", "Lisa", "Hi there!!!"]
> ], k = 2
> **Output:** ["Mary", "Rose"]
> **Explanation:**
> - "Mary" receives unique messages from "Jack" and "Alice" (count = 2).
> - "Rose" receives unique messages from "Jack" and "Bob" (count = 2).
> - "Lisa" only receives messages from "John" (count = 1).
>
> For receivers with equal counts, the one with the lexicographically smaller name ("Mary") comes first.

**Example 2:**
> **Input:** messages = [
>   ["Jack", "Mary", "I love you"],
>   ["Jack", "Rose", "I miss you"],
>   ["Jack", "Alice", "Let's have dinner tonight"],
>   ["Alice", "Mary", "Are you available"]
> ], k = 2
> **Output:** ["Mary", "Alice"]

**Example 3:**
> **Input:** messages = [
>   ["Jack", "Mary", "Hello"],
>   ["Alice", "Rose", "Good morning"],
>   ["Jack", "Mary", "Hi"],
>   ["Alice", "Rose", "Good afternoon"],
>   ["Bob", "Tom", "Hi Tom"],
>   ["Jack", "Mary", "Hey"],
>   ["Charlie", "Tom", "Hello Tom"],
>   ["Charlie", "Jack", "Hello Jack"]
> ], k = 3
> **Output:** ["Tom", "Jack", "Mary"]

## 推荐算法

**按收件人去重发件人，用容量为 k 的堆筛选排名**

同一发件人给同一收件人发多条消息也只贡献一票，正文是否相同无关。用收件人对应的发件人集合直接计票，姓名里的下划线也不必拆解。堆顶放当前最差者，同票时先淘汰名字字典序更大的收件人。

消息数 n，收件人数 r，不同收发组合数 p。姓名长度有界时，平均时间 O(n + r log(k + 1))，空间 O(p + r + k)。

## 伪代码

```text
若没有消息或 k 不为正，返回空列表
逐条按收件人分组，将发件人加入对应的去重集合
遍历每个收件人，取其集合大小作为票数
    将「收件人，票数」放入按票数升序、同票姓名降序排列的堆
    若堆大小超过 k，移除堆顶
依次弹出堆中姓名，此时从低名次到高名次排列
反转列表，返回票数降序、同票姓名升序的前 k 名
```

## Solution

```java
import java.util.*;

class Pair {
    String receiver;
    Integer count;

    public Pair(String receiver, Integer count) {
        this.receiver = receiver;
        this.count = count;
    }
}

class Solution {
    public List<String> getTopKReceivers(String[][] messages, int k) {
        List<String> result = new ArrayList<>();
        if (messages == null || messages.length == 0 || k <= 0) return result;
        Map<String, Set<String>> senders = new HashMap<>();
        for (String[] message : messages) {
            senders.computeIfAbsent(message[1], key -> new HashSet<>()).add(message[0]);
        }
        PriorityQueue<Pair> heap = new PriorityQueue<>(
            Comparator.comparingInt((Pair p) -> p.count)
                      .thenComparing(p -> p.receiver, Comparator.reverseOrder()));
        for (var entry : senders.entrySet()) {
            heap.offer(new Pair(entry.getKey(), entry.getValue().size()));
            if (heap.size() > k) heap.remove();
        }
        while (!heap.isEmpty()) result.add(heap.remove().receiver);
        Collections.reverse(result);
        return result;
    }
}
```

## Signature

```java
public List<String> getTopKReceivers(String[][] messages, int k)
```

## Test cases

**Case 1**

```
Input:    messages = [["Jack", "Mary", "I love you"], ["Jack", "Mary", "I miss you"], ["Jack", "Rose", "Hello"], ["Alice", "Mary", "Are you available"], ["Bob", "Rose", "Hi there"], ["John", "Lisa", "Hi there"], ["John", "Lisa", "Hi there!"], ["John", "Lisa", "Hi there!!"], ["John", "Lisa", "Hi there!!!"]]
Input:    k = 2
Expected: ["Mary", "Rose"]
```

**Case 2**

```
Input:    messages = [["Jack", "Mary", "I love you"], ["Jack", "Rose", "I miss you"], ["Jack", "Alice", "Let's have dinner tonight"], ["Alice", "Mary", "Are you available"]]
Input:    k = 2
Expected: ["Mary", "Alice"]
```

**Case 3**

```
Input:    messages = [["Jack", "Mary", "Hello"], ["Alice", "Rose", "Good morning"], ["Jack", "Mary", "Hi"], ["Alice", "Rose", "Good afternoon"], ["Bob", "Tom", "Hi Tom"], ["Jack", "Mary", "Hey"], ["Charlie", "Tom", "Hello Tom"], ["Charlie", "Jack", "Hello Jack"]]
Input:    k = 3
Expected: ["Tom", "Jack", "Mary"]
```

**Case 4**

```
Input:    messages = [["Alice", "Adam", "Hey Adam!"], ["Bob", "Adam", "What's up Adam?"], ["Bob", "Adam", "How are you doing Adam?"], ["Charlie", "Adam", "Let's catch up Adam!"], ["David", "Charlie", "Hello Charlie!"], ["David", "Charlie", "Are you free today?"], ["David", "Charlie", "Let's meet up!"], ["Eve", "Charlie", "Nice to meet you!"], ["Adam", "Bob", "Hey Bob!"], ["Charlie", "Bob", "Bob, can we talk?"], ["Charlie", "Bob", "Bob, I need your help"], ["David", "Eve", "Hi Eve!"], ["David", "Eve", "Eve, how's it going?"], ["Frank", "David", "David, check this out!"], ["Eve", "Frank", "Frank, happy birthday!"]]
Input:    k = 4
Expected: ["Adam", "Bob", "Charlie", "David"]
```
