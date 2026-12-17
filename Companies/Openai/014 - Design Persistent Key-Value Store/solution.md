# Design Persistent Key-Value Store

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/691523c93f8671d8f7a56570/practice?questionId=691523d03f8671d8f7a56571 |

## Problem

You are designing a **persistent key-value store** that supports saving and restoring its data using a binary middleware `medium`. The system should store only **string keys** and **string values** and be able to serialize its entire state to a binary blob for durability across restarts.

A storage interface called `Medium` is provided, allowing you to **save** and **retrieve** a single binary blob. The implementation is in `InMemoryMedium`.

```java
// This is a provided API interface.
interface Medium {
    /**
     * Saves a byte array to the storage medium (e.g., file, in-memory).
     * @param data The byte array to persist.
     */
    void saveBlob(byte[] data);

    /**
     * Retrieves the most recently saved byte array from the storage medium.
     * @return The stored byte array, or null if nothing is saved.
     */
    byte[] getBlob();
}
```

You need to implement the `KVStore` class, ensuring that the binary serialization format can **exactly** recover all string keys and values, including those with **Unicode characters** or **empty strings**. Native object serialization (such as direct use of language-specific serialization, or JSON) is **not** allowed. You must construct your own serialization format.

Implement the `KVStore` class:

* `KVStore(Medium medium)`
  Initializes a new, empty key-value store using the provided storage `medium`. The store only interacts with data via this medium.

* `void put(String key, String value)`
  Stores the specified `value` associated with the given `key`. If the key already exists, its value is updated.

* `String get(String key)`
  Returns the value associated with `key`. If the key is not present, it returns the empty string `""`.

* `void shutdown()`
  Serializes the current store into a custom binary format and writes it to the associated medium. After shutdown, the instance becomes **closed**, any subsequent `get` or `put` must fail and throw an error.

* `void restore()`
  Loads the key-value data from the binary blob saved in the medium, completely replacing the in-memory store. If the blob is missing or empty, the store should become empty.

**Constraints:**

* Keys and values are arbitrary strings (may include Unicode and empty strings).
* After calling `shutdown`, the instance is **permanently closed**; further calls to `get` or `put` must fail.
* The `restore` method always **replaces** the in-memory state, discarding any unsaved changes.
* 1 ≤ `number of keys` ≤ 10⁴.
* Total size of all keys and values together ≤ 10⁶ characters.
* Each key and value is a string of length ≤ 10⁴.
* All methods are called in a valid order (e.g., shutdown is not called twice in a row).

**Example:**
>
> **Input:**
> ["InMemoryMedium", "KVStore", "put", "put", "put", "get", "get", "shutdown", "KVStore", "get", "put", "restore", "get", "get", "get", "get"]
> [[], [], ["key1", "value1"], ["key2", "value2_is_longer"], ["key3", "value3"], ["key1"], ["key4"], [], [medium], ["key1"], ["key4", "value4"], [], ["key1"], ["key2"], ["key3"], ["key4"]]
>
> **Output:**
> [null, null, null, null, null, "value1", "", null, null, "", null, null, "value1", "value2_is_longer", "value3", ""]
>
> **Explanation:**
> - `Medium medium = new InMemoryMedium();`
> - `KVStore store1 = new KVStore(medium);` // Initializes a new store backed by medium.
> - `store1.put("key1", "value1");` // Stores "key1" -> "value1".
> - `store1.put("key2", "value2_is_longer");` // Stores "key2" -> "value2_is_longer".
> - `store1.put("key3", "value3");` // Stores "key3" -> "value3".
> - `store1.get("key1");` // Returns "value1".
> - `store1.get("key4");` // Returns "".
> - `store1.shutdown();` // Persists the current store and closes this instance.
> - `KVStore store2 = new KVStore(medium);` // Creates a new store with same medium.
> - `store2.get("key1");` // Returns "", since nothing has been restored yet.
> - `store2.put("key4", "value4");` // Adds "key4" -> "value4" to store2's in-memory map.
> - `store2.restore();` // Loads the blob, replacing all in-memory data with what was persisted by store1.
> - `store2.get("key1");` // Returns "value1", loaded from persisted state.
> - `store2.get("key2");` // Returns "value2_is_longer".
> - `store2.get("key3");` // Returns "value3".
> - `store2.get("key4");` // Returns "", since "key4" was never persisted and was overwritten by restore.

## 推荐算法

**用条目数和 UTF-8 字节长度界定键值，恢复时整体替换**

字符串可以为空，也可能含有任意分隔符。先写实际字节数，读取端就能精确取出多字节字符和空串。新实例不会自动加载，显式恢复应丢弃未保存的更改，即使介质中没有数据也一样。

设键长 K，当前表共 n 项，编码后共 B 字节。读写键平均时间 O(K+1)，关闭保存的时间和临时空间 O(B+1)。恢复 b 字节的时间 O(n+b+1)，新表和解码空间 O(b+1)，按表容量与条目数同阶计。

## 伪代码

```text
新实例从空表开始，关联内存介质，标为开启
读取或写入前检查是否已关闭，若已关闭则抛出 IllegalStateException
    写入按键覆盖，读取缺失键时返回空串
关闭时先写入条目数
    每项先写键再写值，分别写入四字节长度和对应的 UTF-8 字节
    将完整字节数组交给介质保存，再把实例永久标为关闭
恢复时读出介质内容，先清空表，内容缺失或为空就结束
    读取条目数，按每段长度读满并解码，逐对放回表中，恢复不改变关闭标志
```

## Solution

```java
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

interface Medium {
    void saveBlob(byte[] data);
    byte[] getBlob();
}

class InMemoryMedium implements Medium {
    private byte[] storage;
    public void saveBlob(byte[] data) { storage = data; }
    public byte[] getBlob() { return storage; }
}

public class KVStore {
    private final Map<String, String> map = new HashMap<>();
    private final Medium medium;
    private boolean closed;

    public KVStore(Medium medium) {
        this.medium = medium;
    }

    private void checkOpen() {
        if (closed) throw new IllegalStateException("Store is closed after shutdown");
    }

    public void put(String key, String value) {
        checkOpen();
        map.put(key, value);
    }

    public String get(String key) {
        checkOpen();
        return map.getOrDefault(key, "");
    }

    private void writeString(DataOutputStream out, String s) throws IOException {
        byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
        out.writeInt(bytes.length);
        out.write(bytes);
    }

    public void shutdown() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (DataOutputStream out = new DataOutputStream(bytes)) {
            out.writeInt(map.size());
            for (var entry : map.entrySet()) {
                writeString(out, entry.getKey());
                writeString(out, entry.getValue());
            }
            medium.saveBlob(bytes.toByteArray());
            closed = true;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private String readString(DataInputStream in) throws IOException {
        byte[] bytes = new byte[in.readInt()];
        in.readFully(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }

    public void restore() {
        byte[] bytes = medium.getBlob();
        map.clear();
        if (bytes == null || bytes.length == 0) return;
        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytes))) {
            int count = in.readInt();
            for (int i = 0; i < count; i++) {
                String key = readString(in);
                map.put(key, readString(in));
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
```
