# HashMap

## Problem

不用现成的映射实现整数键值表。put 新增或更新，get 返回已有值或 −1，remove 返回是否删除成功。

## 推荐算法

**数组分桶，链表处理冲突，负载过高时扩容**

哈希值只能缩小查找范围，不能唯一确定键。落在同一个桶的不同键用链表串起来，查找时逐一比较。桶数翻倍后编号规则变化，所以要把旧节点重新分桶。用向下取模保证负键也有合法下标。

在散列均匀时，操作均摊时间 O(1)，极端冲突或扩容时单次 O(n)。空间 O(n + B)，B 为当前桶数。

## 伪代码

```text
创建一组空桶，桶编号取键对桶数的非负余数
查询：只检查目标桶，遇到相同键就返回值，走到末尾则返回 −1
写入：先查同一桶，有相同键就改值；没有就在链头插入新节点
    若条目数超过桶数的四分之三，创建双倍数量的新桶
    对每个旧节点先记下后继，再按新桶数计算位置并重新挂接
删除：在目标桶中同时记录当前节点和前驱
    命中时从链头或前驱处跳过它，减少计数并返回真
    走完整条链还没找到就返回假
```

## Solution

```java
import java.util.*;

class HashMap {
    private static class Entry {
        final int key;
        int value;
        Entry next;

        Entry(int key, int value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Entry[] buckets = new Entry[16];
    private int size;

    private int bucket(int key) {
        return Math.floorMod(key, buckets.length);
    }

    private Entry find(int key) {
        for (Entry e = buckets[bucket(key)]; e != null; e = e.next) {
            if (e.key == key) return e;
        }
        return null;
    }

    public int get(int key) {
        Entry e = find(key);
        return e == null ? -1 : e.value;
    }

    public void put(int key, int value) {
        Entry e = find(key);
        if (e != null) {
            e.value = value;
            return;
        }
        int i = bucket(key);
        buckets[i] = new Entry(key, value, buckets[i]);
        size++;
        if (size > buckets.length / 4 * 3) resize();
    }

    private void resize() {
        Entry[] old = buckets;
        buckets = new Entry[old.length * 2];
        for (Entry head : old) {
            while (head != null) {
                Entry next = head.next;
                int i = bucket(head.key);
                head.next = buckets[i];
                buckets[i] = head;
                head = next;
            }
        }
    }

    public boolean remove(int key) {
        int i = bucket(key);
        Entry prev = null;
        for (Entry e = buckets[i]; e != null; e = e.next) {
            if (e.key == key) {
                if (prev == null) buckets[i] = e.next;
                else prev.next = e.next;
                size--;
                return true;
            }
            prev = e;
        }
        return false;
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
