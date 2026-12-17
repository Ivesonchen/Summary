# URL Router Design

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | HARD |
| Topics | TRIE |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68fa76eb0fa32e4d82f4fc1a/practice?questionId=68fa7c5e0fa32e4d82f4fc1f |

## Problem

Design a URL router that maps handler function names to registered URL patterns. The router must support **exact path matching** and also allow using the `'*'` wildcard in any segment of a pattern, where `'*'` matches **any single segment** in a query path.

When handling a query, the router should return the handler function name corresponding to the **most specific matching pattern**:

* Prefer the match with the **fewest wildcards**.
* If no pattern matches, return the empty string `""`.

Implement the `UrlRouter` class:

* `UrlRouter()` Initializes an empty URL router.

* `void put(String pattern, String funcName)` Registers the handler function name `funcName` for the pattern `pattern`.
  * Patterns may use the `'*'` wildcard in any segment.  A pattern can have any number of wildcards.
  * If the same `pattern` is registered again, its handler is updated to the latest `funcName`.

* `String get(String url)` Returns the handler function name for the **most specific** registered pattern matching the input `url`.
  * If multiple patterns match, return the one with the **fewest wildcards**.
  * If no pattern matches, return the empty string `""`.

**Constraints:**

* All `url` and pattern values start with `'/'` and consist of one or more segments separated by `'/'`.
* `funcName` is a non-empty string with at most 20 lowercase English letters, and different patterns can use the same `funcName`.
* 1 ≤ total calls to `put` and `get` ≤ 10<sup>4</sup>.

**Example**

> **Input:**
> ["UrlRouter", "put", "put", "put", "put", "get", "get", "get", "get", "get", "get"]
>
> [[], ["/\*", "oneWildcard"], ["/abc/\*", "abcOneWildcard"], ["/abc/*/\*", "abcTwoWildcards"], ["/abc/bcd", "exactMatch"], ["/abc/bcd"], ["/abc/def"], ["/xyz"], ["/abc/def/ghi"], ["/def/ghi"], ["/abc"]]
>
> **Output:**
> [null, null, null, null, null, "exactMatch", "abcOneWildcard", "oneWildcard", "abcTwoWildcards", "", "oneWildcard"]
>
> **Explanation:**
>
> * `UrlRouter router = new UrlRouter();`
> * `router.put("/*", "oneWildcard");`
> * `router.put("/abc/*", "abcOneWildcard");`
> * `router.put("/abc/*/*", "abcTwoWildcards");`
> * `router.put("/abc/bcd", "exactMatch");`
> * `router.get("/abc/bcd");` // Returns "exactMatch". Exact match takes priority over wildcards.
> * `router.get("/abc/def");` // Returns "abcOneWildcard". Matches both `"'/*"` and `"/abc/*"`, but `"/abc/*"` is more specific (same wildcard count, but longer prefix).
> * `router.get("/xyz");` // Returns "oneWildcard". Only `"/*"` matches.
> * `router.get("/abc/def/ghi");` // Returns "abcTwoWildcards". Only `"/abc/*/*"` matches this three-segment path.
> * `router.get("/def/ghi");` // Returns "".
> * `router.get("/abc");` // Returns "oneWildcard". Only `"/*"` matches.

## 推荐算法

**按路径段建前缀树，比较所有完整匹配的通配符数**

先匹配到一个精确段并不代表整条路径用的通配符更少。例如查询 `/a/b/c` 时，`/*/b/c` 比 `/a/*/*` 更具体。每层的精确分支和星号分支都要试，只有耗尽路径且已登记处理函数的节点才有资格比较。

已存模式总长 P，单条路径长 L，查询递归调用数 V，段数 d。按段比较为常数计，注册平均时间 O(L)，查询平均时间 O(L + V)，V 最坏可达 O(2^d)，树和本次查询共占空间 O(P + L)。

## 伪代码

```text
注册时按斜杠分段，跳过空段，从根逐段查找或创建子节点
    每遇一个星号就加 1，末节点写入总星号数和最新函数名
查询时也跳过空段，从根和第一个有效段开始搜索
    若路径已用完，仅接受有函数名的当前节点
    先尝试同名子节点，再尝试星号子节点，两者都只消耗一个段
    从成功到达的末节点中选星号较少者，并列时保留先找到的
返回所选函数名，若无完整匹配就返回空字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

class TrieNode {
    Map<String, TrieNode> children;
    String funcName;
    int wildcardCount;

    TrieNode() {
        children = new HashMap<>();
        funcName = "";
        wildcardCount = 0;
    }
}

class Trie {
    private TrieNode root;

    Trie() {
        root = new TrieNode();
    }

    private List<String> split(final String url, char delim) {
        List<String> result = new ArrayList<>();
        StringBuilder segment = new StringBuilder();

        for (int i = 0; i < url.length(); i++) {
            char c = url.charAt(i);
            if (c == delim) {
                result.add(segment.toString());
                segment.setLength(0);
            } else {
                segment.append(c);
            }
        }

        result.add(segment.toString());
        return result;
    }

    private TrieNode findBestMatch(TrieNode node, final List<String> segments, int index) {
        // Skip empty segments
        while (index < segments.size() && segments.get(index).isEmpty()) {
            index++;
        }

        if (index == segments.size()) {
            return !node.funcName.isEmpty() ? node : null;
        }

        String currSegment = segments.get(index);
        TrieNode bestMatch = null;

        // Try exact match first
        TrieNode exactChild = node.children.get(currSegment);
        if (exactChild != null) {
            TrieNode exactMatch = findBestMatch(exactChild, segments, index + 1);
            if (exactMatch != null) {
                bestMatch = exactMatch;
            }
        }

        // Try wildcard match
        if (node.children.containsKey("*")) {
            TrieNode wildcardMatch = findBestMatch(node.children.get("*"), segments, index + 1);
            if (wildcardMatch != null) {
                if (bestMatch == null || wildcardMatch.wildcardCount < bestMatch.wildcardCount) {
                    bestMatch = wildcardMatch;
                }
            }
        }

        return bestMatch;
    }


    void insert(String url, String funcName) {
        List<String> segments = split(url, '/');
        TrieNode curr = root;
        int wildcardCount = 0;

        for (String segment : segments) {
            if (segment.isEmpty()) {
                continue;
            }

            if (segment.equals("*")) {
                wildcardCount++;
            }

            // Avoid double lookup
            TrieNode next;
            TrieNode it = curr.children.get(segment);
            if (it == null) {
                next = new TrieNode();
                curr.children.put(segment, next);
            } else {
                next = it;
            }
            curr = next;
        }

        curr.funcName = funcName;
        curr.wildcardCount = wildcardCount;
    }

    String search(String url) {
        List<String> segments = split(url, '/');
        TrieNode bestMatch = findBestMatch(root, segments, 0);
        return bestMatch != null ? bestMatch.funcName : "";
    }
}

class UrlRouter {
    private Trie trie;

    public UrlRouter() {
        trie = new Trie();
    }

    public void put(String pattern, String funcName) {
        trie.insert(pattern, funcName);
    }

    public String get(String url) {
        return trie.search(url);
    }
}
```

## Signature

```java
public void put(String pattern, String funcName)
public String get(String url)
```

## Test cases

**Case 1**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/*"
Input:    funcName = "oneWildcard"
Expected: null
# put
Input:    pattern = "/abc/*"
Input:    funcName = "abcOneWildcard"
Expected: null
# put
Input:    pattern = "/abc/*/*"
Input:    funcName = "abcTwoWildcards"
Expected: null
# put
Input:    pattern = "/abc/bcd"
Input:    funcName = "exactMatch"
Expected: null
# get
Input:    url = "/abc/bcd"
Expected: "exactMatch"
# get
Input:    url = "/abc/def"
Expected: "abcOneWildcard"
# get
Input:    url = "/xyz"
Expected: "oneWildcard"
# get
Input:    url = "/abc/def/ghi"
Expected: "abcTwoWildcards"
# get
Input:    url = "/def/ghi"
Expected: ""
# get
Input:    url = "/abc"
Expected: "oneWildcard"
```

**Case 2**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/api/*/data"
Input:    funcName = "wildcardFunc"
Expected: null
# put
Input:    pattern = "/api/v1/data"
Input:    funcName = "exactFunc"
Expected: null
# get
Input:    url = "/api/v1/data"
Expected: "exactFunc"
# get
Input:    url = "/api/v2/data"
Expected: "wildcardFunc"
# get
Input:    url = "/api/v1/info"
Expected: ""
```

**Case 3**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/a/*/c/*/e"
Input:    funcName = "twoWildcards"
Expected: null
# put
Input:    pattern = "/a/b/c/*/e"
Input:    funcName = "oneWildcard"
Expected: null
# put
Input:    pattern = "/a/*/c/d/e"
Input:    funcName = "oneWildcardAlt"
Expected: null
# put
Input:    pattern = "/a/b/c/d/e"
Input:    funcName = "exact"
Expected: null
# get
Input:    url = "/a/b/c/d/e"
Expected: "exact"
# get
Input:    url = "/a/b/c/x/e"
Expected: "oneWildcard"
# get
Input:    url = "/a/x/c/d/e"
Expected: "oneWildcardAlt"
# get
Input:    url = "/a/x/c/y/e"
Expected: "twoWildcards"
# get
Input:    url = "/a/b/c/d/f"
Expected: ""
```

**Case 4**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/product/*/details"
Input:    funcName = "wildcardProduct"
Expected: null
# put
Input:    pattern = "/product/123/details"
Input:    funcName = "exactProduct"
Expected: null
# put
Input:    pattern = "/user/*/profile"
Input:    funcName = "userProfile"
Expected: null
# get
Input:    url = "/product/123/details"
Expected: "exactProduct"
# get
Input:    url = "/product/456/details"
Expected: "wildcardProduct"
# get
Input:    url = "/user/alice/profile"
Expected: "userProfile"
```

**Case 5**

```
# UrlRouter
Expected: null
# put
Input:    pattern = "/*"
Input:    funcName = "rootWildcard"
Expected: null
# put
Input:    pattern = "/home"
Input:    funcName = "homeExact"
Expected: null
# put
Input:    pattern = "/*/*"
Input:    funcName = "doubleWildcard"
Expected: null
# put
Input:    pattern = "/api/*"
Input:    funcName = "apiWildcard"
Expected: null
# get
Input:    url = "/home"
Expected: "homeExact"
# get
Input:    url = "/about"
Expected: "rootWildcard"
# get
Input:    url = "/api/v1"
Expected: "apiWildcard"
# get
Input:    url = "/user/profile"
Expected: "doubleWildcard"
```

**Case 6**

```
# UrlRouter
Expected: null
# get
Input:    url = "/any/path"
Expected: ""
```
