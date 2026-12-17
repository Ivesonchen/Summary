# Insert Delete GetRandom O(1)

## Problem

实现不含重复整数的 RandomizedSet。insert 和 remove 返回集合是否改变。getRandom 在非空集合中等概率返回一个元素。

## 推荐算法

**连续数组配合反向索引，删除时用末尾元素填空**

数组下标等概率就能保证每个值等概率。难点在删除中间的值时不能留下空洞，也不希望平移后面的元素。集合不要求顺序，直接把末尾元素移到空位，只需更新一个下标。

插入、删除、随机取值的平均时间 O(1)，空间 O(n)。

## 伪代码

```text
用数组保存所有元素，再用表记录每个值在数组中的下标
插入：若已存在则返回假，否则登记新下标并追加到数组，返回真
删除：若不存在则返回假，否则记下它的位置和最后一个元素
    将最后一个元素填到待删位置，更新它的下标
    缩短数组，并删除目标值的索引，返回真
随机取值：在所有有效下标中均匀选择一个，返回对应的值
```

## Solution

```java
import java.util.*;

class RandomizedSet {
    private final List<Integer> data = new ArrayList<>();
    private final Map<Integer, Integer> index = new HashMap<>();
    private final Random random = new Random();

    public boolean insert(int val) {
        if (index.containsKey(val)) return false;
        index.put(val, data.size());
        data.add(val);
        return true;
    }

    public boolean remove(int val) {
        Integer pos = index.get(val);
        if (pos == null) return false;
        int last = data.get(data.size() - 1);
        data.set(pos, last);
        index.put(last, pos);
        data.remove(data.size() - 1);
        index.remove(val);
        return true;
    }

    public int getRandom() {
        return data.get(random.nextInt(data.size()));
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
