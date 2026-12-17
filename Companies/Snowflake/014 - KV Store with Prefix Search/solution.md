# KV Store with Prefix Search

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | TRIE, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/6809998fcbb5948f87732b53/practice?questionId=68099e1fcbb5948f87732b56 |

## Problem

Design an in-memory key-value store that supports efficient value lookup by key prefix.

Implement the `KVStore` class:
   - `KVStore()` Initialize an in-memory key-value store.
   - `void set(String key, int value)` Insert a new `key-value` pair. Throw an error if the key already exists.
   - `int get(String key)` Return the current value for `key`, or `-1` if absent.
   - `void update(String key, int value)` Overwrite the value for an existing `key`. Throw an error if the key is missing.
   - `void deleteKey(String key)` Remove `key` if it exists.
   - `List<Integer> prefixSearch(String prefix)` Return a list of **all values** whose keys start with given `prefix`.

You may assume there are many prefix search queries, and all your methods must run in amortized *O(1)*.

**Constraints**

- 0 <= `key` <= `$$10^4$$`
- 0 <= `value` <= `$$10^5$$`

**Example 1**
> **Input:**
> ["KVStore", "set", "set", "get", "update", "get", "prefixSearch", "deleteKey", "get", "prefixSearch"]
> [[], ["aaple", 3], ["aap", 2], ["aap"], ["aap", 5], ["aap"], ["aap"], ["aap"], ["aap"], ["aap"], ["aaple"]]
>
> **Output:**
> [null, null, null, 2, null, 5, [5, 3], null, -1, [3]]
>
> **Explanation:**
> - `KVStore store = KVStore();`              // initializes an empty KV store
> - `store.set("apple", 3);`                  // store = {"apple": 3}
> - `store.set("app", 2);`                    // store = {"apple": 3, "app": 2}
> - `store.get("app");`                       // returns 2
> - `store.update("app", 5);`                 // "app" value updated to 5
> - `store.get("app");`                       // returns 5
> - `store.prefixSearch("app");`              // returns [5, 3]
> - `store.deleteKey("app");`                 // removes "app"; store = {"apple": 3}
> - `store.get("app");`                       // returns -1
> - `store.prefixSearch("app");`              // returns [3]

**Example 2**
> **Input:**
> ["KVStore", "set", "set", "set", "prefixSearch", "update", "prefixSearch", "deleteKey", "set", "prefixSearch", "get"]
> [[], ["foo", 1], ["bar", 2], ["foobar", 3], ["foo"], ["foo", 4], ["foo"], ["bar"], ["baz", 5], ["ba"], ["bar"]]
>
> **Output:**
> [null, null, null, null, [1, 3], null, [4, 3], null, null, [5], -1]

## 推荐算法

**用字典树为各前缀索引匹配项，让精确键和前缀共享值**

前缀查询多时，可以在写入时把同一个值对象登记给各个前缀。更新只改这一份值，查询也不必遍历整棵子树。不同键的值可能相同，不能按值去重。返回 r 项至少要写 r 次，题中的常数时间要求不能包含变长输入和输出。

设键长 l、前缀长 p、匹配 r 项、所有键总长为 L，键数为 n。插入和删除平均时间 O(l+1)，精确读和更新哈希定位平均 O(1)，新字符串计算哈希另需 O(l)。前缀查询平均 O(p+r+1)，索引空间 O(L+n)，结果空间 O(r)。

## 伪代码

```text
初始化空的精确键表和前缀树，树根代表空前缀
插入时若键已存在就报错，否则新建一份值并存入精确键表
    沿键逐字符下行，在每个严格前缀下登记「完整键 → 这份值」，终点单独标记完整匹配
精确查询时返回当前值，键缺失返回 −1
更新时若键缺失就报错，否则修改共享的那份值
删除不存在的键不操作，存在时移除精确记录、沿途登记和终点标记，剪去空分支
查询前缀时沿字符定位节点，找不到就返回空列表
    先收下前缀本身的值（若有），再收下所有更长匹配键的当前值，返回列表
```

## Solution

```java
import java.util.*;

class KVStore {
    private static class Value {
        int number;

        Value(int number) {
            this.number = number;
        }
    }

    private static class Node {
        final Map<Character, Node> children = new HashMap<>();
        final Map<String, Value> longer = new LinkedHashMap<>();
        Value exact;
    }

    private final Node root = new Node();
    private final Map<String, Value> entries = new HashMap<>();

    public KVStore() {}

    public void set(String key, int value) {
        Value entry = new Value(value);
        if (entries.putIfAbsent(key, entry) != null) {
            throw new IllegalArgumentException("Key '" + key + "' already exists.");
        }
        Node node = root;
        for (int i = 0; i < key.length(); i++) {
            node.longer.put(key, entry);
            node = node.children.computeIfAbsent(key.charAt(i), ch -> new Node());
        }
        node.exact = entry;
    }

    public int get(String key) {
        Value entry = entries.get(key);
        return entry == null ? -1 : entry.number;
    }

    public void update(String key, int value) {
        Value entry = entries.get(key);
        if (entry == null) {
            throw new IllegalArgumentException("Key '" + key + "' not found.");
        }
        entry.number = value;
    }

    public void deleteKey(String key) {
        if (entries.remove(key) == null) {
            return;
        }
        Node[] path = new Node[key.length() + 1];
        path[0] = root;
        for (int i = 0; i < key.length(); i++) {
            path[i].longer.remove(key);
            path[i + 1] = path[i].children.get(key.charAt(i));
        }
        path[key.length()].exact = null;
        for (int i = key.length(); i > 0; i--) {
            if (path[i].exact != null || !path[i].children.isEmpty()) {
                break;
            }
            path[i - 1].children.remove(key.charAt(i - 1));
        }
    }

    public List<Integer> prefixSearch(String prefix) {
        List<Integer> matches = new ArrayList<>();
        Node node = root;
        for (int i = 0; i < prefix.length(); i++) {
            node = node.children.get(prefix.charAt(i));
            if (node == null) {
                return matches;
            }
        }
        if (node.exact != null) {
            matches.add(node.exact.number);
        }
        for (Value entry : node.longer.values()) {
            matches.add(entry.number);
        }
        return matches;
    }
}
```

## Signature

```java
public void set(String key, int value)
public int get(String key)
public void update(String key, int value)
public void deleteKey(String key)
public List<Integer> prefixSearch(String prefix)
```

## Test cases

**Case 1**

```
# KVStore
Expected: null
# set
Input:    key = "aaple"
Input:    value = 3
Expected: null
# set
Input:    key = "aap"
Input:    value = 2
Expected: null
# get
Input:    key = "aap"
Expected: 2
# update
Input:    key = "aap"
Input:    value = 5
Expected: null
# prefixSearch
Input:    prefix = "aap"
Expected: [5, 3]
# deleteKey
Input:    key = "aap"
Expected: null
# get
Input:    key = "aap"
Expected: -1
# prefixSearch
Input:    prefix = "aaple"
Expected: [3]
```

**Case 2**

```
# KVStore
Expected: null
# set
Input:    key = "foo"
Input:    value = 1
Expected: null
# set
Input:    key = "bar"
Input:    value = 2
Expected: null
# set
Input:    key = "foobar"
Input:    value = 3
Expected: null
# prefixSearch
Input:    prefix = "foo"
Expected: [1, 3]
# update
Input:    key = "foo"
Input:    value = 4
Expected: null
# prefixSearch
Input:    prefix = "foo"
Expected: [4, 3]
# deleteKey
Input:    key = "bar"
Expected: null
# set
Input:    key = "baz"
Input:    value = 5
Expected: null
# prefixSearch
Input:    prefix = "ba"
Expected: [5]
# get
Input:    key = "bar"
Expected: -1
```
