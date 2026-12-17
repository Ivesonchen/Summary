# Design In-memory Database with Backup

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | HARD |
| Topics | DESIGN |
| Interview stage | OA, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/689505de3a1d9e6d6042d519/practice?questionId=689505e73a1d9e6d6042d51a |

## Problem

Implement a simplified version of an in-memory database to store records. Each record can be accessed with a unique identifier key of string type. A record may contain several field-value pairs, both of which are of string type.

Implement the `InMemoryDB` class:

* `void setData(String key, String field, String value)` Should insert a field-value pair to the record associated with key.
  * If the field in the record already exists, replace the existing value with the specified value.
  - If the record does not exist, create a new one.

* `String getData(String key, String field)` Should return the value contained within the field of the record associated with key.
  - If the record or the field doesn't exist, it should return `""`.

* `boolean deleteData(String key, String field)` Should remove the field from the record associated with key.
  * Returns `true` if the field was successfully deleted, and `false` if the key or the field does not exist in the database.

**Constraints:**

  * Total number of calls to all methods ≤ 10⁵.
  * 1 ≤ `key.length`, `field.length`, `value.length` ≤ 100.
  * All strings contain printable ASCII characters.

**Example**
> **Input:**
> ["InMemoryDB", "setData", "setData", "getData", "getData", "deleteData", "deleteData"]
> [[], ["A", "B", "E"], ["A", "C", "F"], ["A", "B"], ["A", "D"], ["A", "B"], ["A", "D"]]
>
> **Output:**
> [null, null, null, "E", "", true, false]
>
> **Explanation:**
>
> * `InMemoryDB db = new InMemoryDB();`
> * `db.setData("A", "B", "E");`             // Returns null. Database state: {"A": {"B": "E"}}
> * `db.setData("A", "C", "F");`             // Returns null. Database state: {"A": {"C": "F", "B": "E"}}
> * `db.getData("A", "B");`                  // Returns "E".
> * `db.getData("A", "D");`                  // Returns "", since there is no value of field "D".
> * `db.deleteData("A", "B");`                  // Returns true. Database state: {"A": {"C": "F"}}
> * `db.deleteData("A", "D");`                  // Returns false. Database state: {"A": {"c": "F"}}

## 推荐算法

**用两层哈希表按记录键和字段名定位**

同一字段名可以出现在多条记录里。外层按键找到记录，内层只管理这条记录的字段，覆盖或删除某个字段不会影响其他字段。本版给出的接口只涉及读写和删除，不包含备份操作。

记录数 n，字段总数 m。题内字符串长度有上限，写入、查询和删除平均时间均为 O(1)，空间 O(n + m)。

## 伪代码

```text
写入时，若记录键尚不存在，就为它创建一张空字段表
    在该表中把指定字段设成新值，同名旧值被替换
查询时，若记录或字段不存在，返回空字符串，否则返回字段值
删除时，记录或字段不存在就返回假
    移除该字段，若字段表已空，再移除整条记录
    返回真
```

## Solution

```java
import java.util.*;
import java.math.*;

public class InMemoryDB {
    // The main map: key -> (field -> value)
    private final Map<String, Map<String, String>> db;

    public InMemoryDB() {
        db = new HashMap<>();
    }

    public void setData(String key, String field, String value) {
        db.putIfAbsent(key, new HashMap<>());
        db.get(key).put(field, value);
    }

    public String getData(String key, String field) {
        if (!db.containsKey(key))
            return "";

        Map<String, String> fields = db.get(key);
        String value = fields.get(field);
        return value != null ? value : "";
    }

    public boolean deleteData(String key, String field) {
        if (!db.containsKey(key))
            return false;

        Map<String, String> fields = db.get(key);
        if (fields.containsKey(field)) {
            fields.remove(field);

            // If the record is empty after removal, remove the key entirely
            if (fields.isEmpty()) {
                db.remove(key);
            }
            return true;
        }
        return false;
    }

}
```

## Signature

```java
public void setData(String key, String field, String value)
public String getData(String key, String field)
public boolean deleteData(String key, String field)
```

## Test cases

**Case 1**

```
# InMemoryDB
Expected: null
# setData
Input:    key = "A"
Input:    field = "B"
Input:    value = "E"
Expected: null
# setData
Input:    key = "A"
Input:    field = "C"
Input:    value = "F"
Expected: null
# getData
Input:    key = "A"
Input:    field = "B"
Expected: "E"
# getData
Input:    key = "A"
Input:    field = "D"
Expected: ""
# deleteData
Input:    key = "A"
Input:    field = "B"
Expected: true
# deleteData
Input:    key = "A"
Input:    field = "D"
Expected: false
```

**Case 2**

```
# InMemoryDB
Expected: null
# setData
Input:    key = "user1"
Input:    field = "name"
Input:    value = "John"
Expected: null
# setData
Input:    key = "user1"
Input:    field = "age"
Input:    value = "25"
Expected: null
# getData
Input:    key = "user1"
Input:    field = "name"
Expected: "John"
# getData
Input:    key = "user1"
Input:    field = "age"
Expected: "25"
# deleteData
Input:    key = "user1"
Input:    field = "age"
Expected: true
# getData
Input:    key = "user1"
Input:    field = "age"
Expected: ""
# getData
Input:    key = "user1"
Input:    field = "name"
Expected: "John"
```

**Case 3**

```
# InMemoryDB
Expected: null
# setData
Input:    key = "record1"
Input:    field = "field1"
Input:    value = "value1_1"
Expected: null
# setData
Input:    key = "record1"
Input:    field = "field2"
Input:    value = "value2_1"
Expected: null
# setData
Input:    key = "record1"
Input:    field = "field3"
Input:    value = "value3_1"
Expected: null
# setData
Input:    key = "record50"
Input:    field = "field1"
Input:    value = "value1_50"
Expected: null
# setData
Input:    key = "record50"
Input:    field = "field2"
Input:    value = "value2_50"
Expected: null
# setData
Input:    key = "record50"
Input:    field = "field3"
Input:    value = "value3_50"
Expected: null
# setData
Input:    key = "record100"
Input:    field = "field1"
Input:    value = "value1_100"
Expected: null
# setData
Input:    key = "record100"
Input:    field = "field2"
Input:    value = "value2_100"
Expected: null
# setData
Input:    key = "record100"
Input:    field = "field3"
Input:    value = "value3_100"
Expected: null
# getData
Input:    key = "record50"
Input:    field = "field2"
Expected: "value2_50"
# getData
Input:    key = "record1"
Input:    field = "field1"
Expected: "value1_1"
# getData
Input:    key = "record100"
Input:    field = "field3"
Expected: "value3_100"
# setData
Input:    key = "record50"
Input:    field = "field2"
Input:    value = "updated_value"
Expected: null
# getData
Input:    key = "record50"
Input:    field = "field2"
Expected: "updated_value"
# deleteData
Input:    key = "record1"
Input:    field = "field1"
Expected: true
# getData
Input:    key = "record1"
Input:    field = "field1"
Expected: ""
# getData
Input:    key = "record1"
Input:    field = "field2"
Expected: "value2_1"
```

**Case 4**

```
# InMemoryDB
Expected: null
# setData
Input:    key = "largeRecord"
Input:    field = "field9"
Input:    value = "initialValue9"
Expected: null
# setData
Input:    key = "largeRecord"
Input:    field = "field10"
Input:    value = "initialValue10"
Expected: null
# setData
Input:    key = "largeRecord"
Input:    field = "field100"
Input:    value = "initialValue100"
Expected: null
# setData
Input:    key = "largeRecord"
Input:    field = "field250"
Input:    value = "initialValue250"
Expected: null
# setData
Input:    key = "largeRecord"
Input:    field = "field750"
Input:    value = "initialValue750"
Expected: null
# setData
Input:    key = "largeRecord"
Input:    field = "field999"
Input:    value = "initialValue999"
Expected: null
# setData
Input:    key = "largeRecord"
Input:    field = "field10"
Input:    value = "overwrittenValue10"
Expected: null
# setData
Input:    key = "largeRecord"
Input:    field = "field100"
Input:    value = "overwrittenValue100"
Expected: null
# getData
Input:    key = "largeRecord"
Input:    field = "field10"
Expected: "overwrittenValue10"
# getData
Input:    key = "largeRecord"
Input:    field = "field9"
Expected: "initialValue9"
# getData
Input:    key = "largeRecord"
Input:    field = "field100"
Expected: "overwrittenValue100"
# getData
Input:    key = "largeRecord"
Input:    field = "field999"
Expected: "initialValue999"
# deleteData
Input:    key = "largeRecord"
Input:    field = "field250"
Expected: true
# deleteData
Input:    key = "largeRecord"
Input:    field = "field750"
Expected: true
# getData
Input:    key = "largeRecord"
Input:    field = "field250"
Expected: ""
# getData
Input:    key = "largeRecord"
Input:    field = "field750"
Expected: ""
```

**Case 5**

```
# InMemoryDB
Expected: null
# getData
Input:    key = "nonExistent"
Input:    field = "field"
Expected: ""
# deleteData
Input:    key = "nonExistent"
Input:    field = "field"
Expected: false
# setData
Input:    key = ""
Input:    field = ""
Input:    value = ""
Expected: null
# getData
Input:    key = ""
Input:    field = ""
Expected: ""
# deleteData
Input:    key = ""
Input:    field = ""
Expected: true
# setData
Input:    key = "testKey"
Input:    field = "nullField"
Input:    value = "null"
Expected: null
# getData
Input:    key = "testKey"
Input:    field = "nullField"
Expected: "null"
# setData
Input:    key = "existingKey"
Input:    field = "field1"
Input:    value = "value1"
Expected: null
# deleteData
Input:    key = "existingKey"
Input:    field = "nonExistentField"
Expected: false
# getData
Input:    key = "existingKey"
Input:    field = "field1"
Expected: "value1"
# deleteData
Input:    key = "existingKey"
Input:    field = "field1"
Expected: true
# getData
Input:    key = "existingKey"
Input:    field = "field1"
Expected: ""
# setData
Input:    key = "key@#$%"
Input:    field = "field!@#"
Input:    value = "value~`"
Expected: null
# getData
Input:    key = "key@#$%"
Input:    field = "field!@#"
Expected: "value~`"
```
