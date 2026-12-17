# LFU cache

## Problem

实现 LFUCache。查询没有的键返回 −1。新增键的频次是 1，成功查询或更新都增加一次频次。缓存满时先淘汰使用最少的键，次数相同则淘汰最久未用的键。

## 推荐算法

**按访问次数分桶，同频时淘汰最早使用的键**

先按频次决定从哪个桶删除，再按桶内的访问先后选出牺牲者。每次命中只把一个键从 f 次桶搬到 f + 1 次桶。如果它刚好清空最低频桶，新的最低频一定是 f + 1。新增键则把最低频重置为 1。

读写平均时间 O(1)，空间 O(C)，C 为容量。移空的桶立即删除。

## 伪代码

```text
用两张表分别记录键值和频次，每个频次桶按到达先后存键
访问已有键时：
    从旧桶取走该键；若桶变空则删除，必要时将最低频加一
    将该键的频次加一，追加到新桶末尾
查询时，缺失返回 −1；命中则执行访问步骤并返回值
写入时，零容量直接结束；若键已存在就改值并执行访问步骤
对于新键：
    若缓存已满，从最低频桶删除最早到达的键，同时清理两张表
    保存键值并放入频次 1 的桶末尾，将最低频设为 1
```

## Solution

```java
import java.util.*;

class LFUCache {
    private final int capacity;
    private int minFreq;
    private final Map<Integer, Integer> values = new HashMap<>();
    private final Map<Integer, Integer> freq = new HashMap<>();
    private final Map<Integer, LinkedHashSet<Integer>> buckets = new HashMap<>();

    public LFUCache(int capacity) { this.capacity = capacity; }

    private void addToBucket(int key, int count) {
        freq.put(key, count);
        buckets.computeIfAbsent(count, k -> new LinkedHashSet<>()).add(key);
    }

    private void touch(int key) {
        int count = freq.get(key);
        Set<Integer> old = buckets.get(count);
        old.remove(key);
        if (old.isEmpty()) {
            buckets.remove(count);
            if (count == minFreq) minFreq++;
        }
        addToBucket(key, count + 1);
    }

    public int get(int key) {
        if (!values.containsKey(key)) return -1;
        touch(key);
        return values.get(key);
    }

    public void put(int key, int value) {
        if (capacity == 0) return;
        if (values.containsKey(key)) {
            values.put(key, value);
            touch(key);
            return;
        }
        if (values.size() == capacity) {
            Set<Integer> bucket = buckets.get(minFreq);
            int victim = bucket.iterator().next();
            bucket.remove(victim);
            if (bucket.isEmpty()) buckets.remove(minFreq);
            freq.remove(victim);
            values.remove(victim);
        }
        values.put(key, value);
        addToBucket(key, 1);
        minFreq = 1;
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
