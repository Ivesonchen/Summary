# Design Inverted Index

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | HARD |
| Topics | STRING, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/6779fd08dcf91f8e3c1c3111/practice?questionId=677ae48578175fce2ecdfc0a |

## Problem

Given a list of documents, each with a unique document ID and associated text. Implement a system that allows efficient searching of phrases within these documents. The search is **case-insensitive** and the system should be capable of handling searching over one million documents.

Implement the `DocumentLibrary` class:
- `DocumentLibrary(List<List<String>> documents)` Initialize a document library with a list of document IDs and text.
- `List<String> search(String phrase)` Find all document IDs that contain the phrase (case-insensitive).

**Constraints:**
- Number of documents ≤ 10<sup>6</sup>.
- Length of each document's text ≤ 10<sup>4</sup> characters.
- Number of search queries ≤ 10<sup>5</sup>.
- The length of the search phrase is between  [1, 10<sup>4</sup> ] characters.
- Document text contains only words, spaces, and specific symbols (`"."`, `","`, `"?"`, `"!"`).

**Example**

>**Input:**
> ["DocumentLibrary", "search", "search", "search", "search"]
>
> [
> &emsp;&emsp;[
> &emsp;&emsp;&emsp;&emsp;["1", "Cloud computing is the on-demand availability of computer system resources."],
> &emsp;&emsp;&emsp;&emsp;["2", "One integrated service for metrics uptime cloud monitoring dashboards and alerts reduces time spent navigating between systems."],
> &emsp;&emsp;&emsp;&emsp;["3", "Monitor entire cloud infrastructure, whether in the cloud computing is or in virtualized data centers."]
> &emsp;&emsp;],
> &emsp;&emsp;["cloud"],
> &emsp;&emsp;["cloud monitoring"],
> &emsp;&emsp;["Cloud computing is"],
> &emsp;&emsp;["serverless computing"]
> ]
>
>**Output:**
[null, ["1", "2", "3"], ["2"], ["1", "3"], [ ]]
>
>**Explanation:**
> - `DocumentLibrary library = new DocumentLibrary(documents);`  // Initializes with the given list of documents.
> - `library.search("cloud");` // Return ["1", "2", "3"]. All documents contain the word "cloud".
> - `library.search("cloud monitoring");` // Return ["2"]. Only document 2 matches.
> - `library.search("Cloud computing is");` // Return ["1", "3"].
> - `library.search("serverless computing");` // Return []. No documents match the query.

## 推荐算法

**在倒排索引里记录词的位置，逐词延长连续匹配**

同一文档里出现所有词还不够，它们必须紧挨着且顺序一致。每轮只保留已经匹配的短语前缀能结束的位置。把文档与查询都转成小写，按空白和题中的四种标点分词，避免两边处理不同。

设文档共 L 个字符，查询长 q、含 m 个词，首词共出现 c 次。按平均哈希开销计，建索引时间与空间 O(L)，查询时间 O(q + mc)，查询额外空间 O(q + c)。

## 伪代码

```text
逐篇分词，为每个词登记它出现过的所有「文档编号，词序号」
用相同规则分割查询短语，没有词就返回空列表
把首词的出现位置作为候选终点，首词不存在则候选为空
依次处理后面的每个词
    对候选中的每个位置，在同一篇文档向后移一个词
    仅保留确实出现在当前词索引中的新位置，作为下一轮候选
收集最终候选的文档编号，去重后返回
```

## Solution

```java
import java.util.*;

class DocumentLibrary {
    private record Position(String id, int index) {}
    private final Map<String, Set<Position>> index = new HashMap<>();

    public DocumentLibrary(List<List<String>> documents) {
        for (List<String> doc : documents) {
            String[] words = wordsOf(doc.get(1));
            for (int i = 0; i < words.length; i++) {
                index.computeIfAbsent(words[i], key -> new HashSet<>())
                     .add(new Position(doc.get(0), i));
            }
        }
    }

    private static String[] wordsOf(String text) {
        String normalized = text.toLowerCase(Locale.ROOT).replaceAll("[.,?!]", " ").trim();
        return normalized.isEmpty() ? new String[0] : normalized.split("\\s+");
    }

    public List<String> search(String phrase) {
        if (phrase == null) return new ArrayList<>();
        String[] words = wordsOf(phrase);
        if (words.length == 0) return new ArrayList<>();
        Set<Position> ends = index.getOrDefault(words[0], Set.of());
        for (int i = 1; i < words.length && !ends.isEmpty(); i++) {
            Set<Position> matches = index.getOrDefault(words[i], Set.of());
            Set<Position> next = new HashSet<>();
            for (Position p : ends) {
                Position after = new Position(p.id(), p.index() + 1);
                if (matches.contains(after)) next.add(after);
            }
            ends = next;
        }
        Set<String> ids = new HashSet<>();
        for (Position p : ends) ids.add(p.id());
        return new ArrayList<>(ids);
    }
}
```

## Signature

```java
public List<String> search(String phrase)
```

## Test cases

**Case 1**

```
# DocumentLibrary
Input:    arg0 = [["1", "Cloud computing is the on-demand availability of computer system resources."], ["2", "One integrated service for metrics uptime cloud monitoring dashboards and alerts reduces time spent navigating between systems."], ["3", "Monitor entire cloud infrastructure, whether in the cloud computing is or in virtualized data centers."]]
Expected: null
# search
Input:    phrase = "cloud"
Expected: ["1", "2", "3"]
# search
Input:    phrase = "cloud monitoring"
Expected: ["2"]
# search
Input:    phrase = "Cloud computing is"
Expected: ["1", "3"]
# search
Input:    phrase = "serverless computing"
Expected: []
```

**Case 2**

```
# DocumentLibrary
Input:    arg0 = [["1", "Artificial intelligence is the new electricity."], ["2", "Machine learning provides tools for artificial intelligence."], ["3", "Deep learning is a subset of machine learning."]]
Expected: null
# search
Input:    phrase = "Artificial"
Expected: ["1", "2"]
# search
Input:    phrase = "machine learning"
Expected: ["2", "3"]
# search
Input:    phrase = "Computer vision"
Expected: []
```

**Case 3**

```
# DocumentLibrary
Input:    arg0 = [["A", "The quick brown fox jumps over the lazy dog."], ["B", "A journey of a thousand miles begins with a single step."], ["C", "To be or not to be, that is the question."]]
Expected: null
# search
Input:    phrase = "a"
Expected: ["B"]
# search
Input:    phrase = "The quick brown fox jumps over the lazy dog"
Expected: ["A"]
# search
Input:    phrase = "to"
Expected: ["C"]
```
