# LRU cache

## Problem

实现 LRUCache。get 命中时返回值，否则返回 −1。put 写入或更新键值，超出容量时删除最久未使用的键。成功读取也算一次使用。

## 推荐算法

**哈希索引加访问顺序链表**

缓存需要同时回答“键在哪里”和“谁最久没被访问”。LinkedHashMap 的访问顺序模式把这两件事合在一起：命中或更新都会把条目移到末尾，最前面始终是应该被淘汰的键。

读写平均时间 O(1)，空间 O(C)，C 为缓存容量。

## 伪代码

```text
初始化一个按访问先后排序的映射，记住容量 C
查询 key：
    没有就返回 −1；命中则把它移到最近使用端，返回对应值
写入 key 和 value：
    新增或更新键，并把它移到最近使用端
    若条目数超过 C，删除最久未使用端的第一个键
```

## Solution

```java
import java.util.*;

class LRUCache {
    private final int capacity;
    private final LinkedHashMap<Integer, Integer> data = new LinkedHashMap<>(16, 0.75f, true);

    public LRUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        return data.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        data.put(key, value);
        if (data.size() > capacity) {
            int oldest = data.keySet().iterator().next();
            data.remove(oldest);
        }
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
