# Design Document Layer System

| Field | Value |
| --- | --- |
| Company | Figma |
| Difficulty | MEDIUM |
| Topics | DESIGN, STACK |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/figma/coding-questions/69d16be017b72775cc49bf8b/practice?questionId=69d16c5617b72775cc49bf93 |

## Problem

Design a document editing system that manages layers with properties.

In a design tool, each layer represents a visual element identified by a unique integer `id`. Each layer holds a set of string key-value properties (such as color, shape, or size). Layers are created implicitly the first time a property is applied to a given `id`. The system must support an undo feature that reverts the most recent property change.

Implement the `Document` class:

- `Document()` Initializes an empty document with no layers.

- `void apply(int id, String propertyName, String value)` Sets the property `propertyName` to `value` on the layer with the given `id`. If the layer does not exist, it is **implicitly created**. If the property already exists on that layer, its value is **overwritten**.

- `List<String> getLayer(int id)` Returns all current properties of the layer with the given `id` as a list of `"<key>=<value>"` strings, sorted by key in ascending alphabetical order. Returns an **empty** list if the layer has no properties or does not exist.

- `void undo()` Reverts the most recent `apply` operation. Restores the previous value of the affected property, or **removes** the property entirely if it did not exist before that `apply`.

**Constraints:**
- 1 ≤ `id` ≤ `$$10^5$$`
- `propertyName` and `value` are non-empty strings
- `undo()` is only called when there is at least one operation to undo
- Each `apply` sets exactly one property on one layer

**Example:**

> **Input:**
> ["Document", "apply", "getLayer", "apply", "getLayer", "apply", "getLayer", "undo", "getLayer", "undo", "getLayer", "undo", "getLayer"]
> [[], [1, "color", "green"], [1], [2, "shape", "triangle"], [2], [1, "color", "blue"], [1], [], [1], [], [2], [], [1]]
>
> **Output:**
> [null, null, ["color=green"], null, ["shape=triangle"], null, ["color=blue"], null, ["color=green"], null, [], null, []]
>
> **Explanation:**
> - `Document doc = new Document();` // Initializes an empty document.
> - `doc.apply(1, "color", "green");` // Sets "color" to "green" on layer 1.
> - `doc.getLayer(1);` // Returns ["color=green"]. Layer 1 has one property.
> - `doc.apply(2, "shape", "triangle");` // Sets "shape" to "triangle" on layer 2.
> - `doc.getLayer(2);` // Returns ["shape=triangle"]. Layer 2 has one property.
> - `doc.apply(1, "color", "blue");` // Overwrites "color" on layer 1 from "green" to "blue".
> - `doc.getLayer(1);` // Returns ["color=blue"]. The color property has been updated.
> - `doc.undo();` // Reverts the last apply. Layer 1's "color" is restored to "green".
> - `doc.getLayer(1);` // Returns ["color=green"].
> - `doc.undo();` // Reverts the apply that set "shape" on layer 2. The property is removed.
> - `doc.getLayer(2);` // Returns []. Layer 2 has no properties.
> - `doc.undo();` // Reverts the apply that set "color" on layer 1. The property is removed.
> - `doc.getLayer(1);` // Returns []. Layer 1 has no properties.

## 推荐算法

**用哈希表保存图层属性，用全局栈记录每次修改前的值**

一次操作只改变一个属性，不用复制整个文档。修改前保存图层编号、属性名和旧值，按相反顺序就能撤销。题目保证值非空，所以可以用 null 表示原本不存在，撤销时删掉这个属性。

设累计执行 a 次写入，查询的图层有 p 个属性，格式化结果长 L。按键比较和哈希为常数计，写入及撤销平均摊还时间 O(1)，查询时间 O(1 + p log(p + 1) + L)，状态空间 O(a)，查询临时及输出空间 O(p + L)。

## 伪代码

```text
初始化空图层表和空撤销栈
写入时若图层尚不存在，先为它建立空属性表
    把图层编号、属性名和原值压栈，原先没有此属性就记录 null
    再把新值写入属性表
撤销时弹出最近一条记录，原值为 null 就删除该属性，否则写回原值
查询时若图层不存在或没有属性，返回空列表
    否则将属性名按字典序升序排列，依次生成 属性名=值 并返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Document {
    private final Map<Integer, Map<String, String>> layers;
    private final Deque<Object[]> undoStack;

    public Document() {
        this.layers = new HashMap<>();
        this.undoStack = new ArrayDeque<>();
    }

    public void apply(int id, String propertyName, String value) {
        if (!layers.containsKey(id)) {
            layers.put(id, new HashMap<>());
        }
        Map<String, String> layer = layers.get(id);

        String prevValue = layer.get(propertyName);
        undoStack.push(new Object[]{id, propertyName, prevValue});

        layer.put(propertyName, value);
    }

    public List<String> getLayer(int id) {
        if (!layers.containsKey(id)) {
            return new ArrayList<>();
        }
        Map<String, String> layer = layers.get(id);
        List<String> result = new ArrayList<>();
        for (String propertyName : new TreeSet<>(layer.keySet())) {
            result.add(propertyName + "=" + layer.get(propertyName));
        }
        return result;
    }

    public void undo() {
        Object[] record = undoStack.pop();
        int id = (int) record[0];
        String propName = (String) record[1];
        String prevValue = (String) record[2];

        if (prevValue == null) {
            layers.get(id).remove(propName);
        } else {
            layers.get(id).put(propName, prevValue);
        }
    }
}
```

## Signature

```java
public void apply(int id, String propertyName, String value)
public List<String> getLayer(int id)
public void undo()
```

## Test cases

**Case 1**

```
# Document
Expected: null
# apply
Input:    id = 1
Input:    propertyName = "color"
Input:    value = "green"
Expected: null
# getLayer
Input:    id = 1
Expected: ["color=green"]
# apply
Input:    id = 2
Input:    propertyName = "shape"
Input:    value = "triangle"
Expected: null
# getLayer
Input:    id = 2
Expected: ["shape=triangle"]
# apply
Input:    id = 1
Input:    propertyName = "color"
Input:    value = "blue"
Expected: null
# getLayer
Input:    id = 1
Expected: ["color=blue"]
# undo
Expected: null
# getLayer
Input:    id = 1
Expected: ["color=green"]
# undo
Expected: null
# getLayer
Input:    id = 2
Expected: []
# undo
Expected: null
# getLayer
Input:    id = 1
Expected: []
```

**Case 2**

```
# Document
Expected: null
# apply
Input:    id = 1
Input:    propertyName = "color"
Input:    value = "red"
Expected: null
# apply
Input:    id = 1
Input:    propertyName = "shape"
Input:    value = "circle"
Expected: null
# apply
Input:    id = 1
Input:    propertyName = "size"
Input:    value = "large"
Expected: null
# getLayer
Input:    id = 1
Expected: ["color=red", "shape=circle", "size=large"]
# undo
Expected: null
# getLayer
Input:    id = 1
Expected: ["color=red", "shape=circle"]
# undo
Expected: null
# getLayer
Input:    id = 1
Expected: ["color=red"]
```

**Case 3**

```
# Document
Expected: null
# apply
Input:    id = 1
Input:    propertyName = "color"
Input:    value = "red"
Expected: null
# apply
Input:    id = 1
Input:    propertyName = "color"
Input:    value = "green"
Expected: null
# apply
Input:    id = 1
Input:    propertyName = "color"
Input:    value = "blue"
Expected: null
# getLayer
Input:    id = 1
Expected: ["color=blue"]
# undo
Expected: null
# getLayer
Input:    id = 1
Expected: ["color=green"]
# undo
Expected: null
# getLayer
Input:    id = 1
Expected: ["color=red"]
# undo
Expected: null
# getLayer
Input:    id = 1
Expected: []
```

**Case 4**

```
# Document
Expected: null
# apply
Input:    id = 1
Input:    propertyName = "color"
Input:    value = "red"
Expected: null
# apply
Input:    id = 2
Input:    propertyName = "color"
Input:    value = "blue"
Expected: null
# apply
Input:    id = 3
Input:    propertyName = "shape"
Input:    value = "square"
Expected: null
# apply
Input:    id = 2
Input:    propertyName = "color"
Input:    value = "green"
Expected: null
# getLayer
Input:    id = 2
Expected: ["color=green"]
# undo
Expected: null
# getLayer
Input:    id = 2
Expected: ["color=blue"]
# undo
Expected: null
# getLayer
Input:    id = 3
Expected: []
```

**Case 5**

```
# Document
Expected: null
# getLayer
Input:    id = 99
Expected: []
# apply
Input:    id = 1
Input:    propertyName = "color"
Input:    value = "red"
Expected: null
# getLayer
Input:    id = 2
Expected: []
# getLayer
Input:    id = 1
Expected: ["color=red"]
```
