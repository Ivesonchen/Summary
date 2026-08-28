import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * The Medium interface allows persisting and retrieving raw binary data.
 */
interface Medium {
    void saveBlob(byte[] data);

    byte[] getBlob();
}

/**
 * An in-memory implementation of the Medium interface for testing purposes.
 */
class InMemoryMedium implements Medium {
    private byte[] storage = null;

    @Override
    public void saveBlob(byte[] data) {
        this.storage = data;
    }

    @Override
    public byte[] getBlob() {
        return this.storage;
    }
}

public class KVStore {
    private Map<String, String> map;
    private final Medium medium;
    private boolean isClosed;

    public KVStore(Medium medium) {
        this.map = new HashMap<>();
        this.medium = medium;
        this.isClosed = false;
    }

    public void put(String key, String value) {
        if (isClosed) {
            throw new IllegalStateException("Store is closed after shutdown");
        }
        map.put(key, value);
    }

    public String get(String key) {
        if (isClosed) {
            throw new IllegalStateException("Store is closed after shutdown");
        }
        String value = map.get(key);
        return value != null ? value : "";
    }

    public void shutdown() {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
                DataOutputStream dos = new DataOutputStream(baos)) {

            // Serialization Format:[num_entries: int] -> [key1_len: int][key1: byte[]][val1_len: int][val1: byte[]]
            dos.writeInt(map.size());

            for (Map.Entry<String, String> entry : map.entrySet()) {
                byte[] keyBytes = entry.getKey().getBytes(StandardCharsets.UTF_8);
                byte[] valueBytes = entry.getValue().getBytes(StandardCharsets.UTF_8);

                dos.writeInt(keyBytes.length);
                dos.write(keyBytes);
                dos.writeInt(valueBytes.length);
                dos.write(valueBytes);
            }

            medium.saveBlob(baos.toByteArray());
            isClosed = true;

        } catch (IOException e) {
            throw new RuntimeException("Serialization failed", e);
        }
    }

    public void restore() {
        byte[] data = medium.getBlob();
        if (data == null || data.length == 0) {
            return;
        }

        try (ByteArrayInputStream bais = new ByteArrayInputStream(data);
                DataInputStream dis = new DataInputStream(bais)) {

            map.clear();
            int entryCount = dis.readInt();

            for (int i = 0; i < entryCount; i = i + 1) {
                int keyLength = dis.readInt();
                byte[] keyBytes = new byte[keyLength];
                dis.readFully(keyBytes);
                String key = new String(keyBytes, StandardCharsets.UTF_8);

                int valueLength = dis.readInt();
                byte[] valueBytes = new byte[valueLength];
                dis.readFully(valueBytes);
                String value = new String(valueBytes, StandardCharsets.UTF_8);

                map.put(key, value);
            }

        } catch (IOException e) {
            throw new RuntimeException("Deserialization failed", e);
        }
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        Medium medium = new InMemoryMedium();
        KVStore store1 = new KVStore(medium);
        store1.put("key1", "value1");
        store1.put("key2", "value2_is_longer");
        store1.put("key3", "value3");
        System.out.println(store1.get("key1")); // Expected: "value1"
        System.out.println(store1.get("key4")); // Expected: ""
        store1.shutdown();

        KVStore store2 = new KVStore(medium);
        System.out.println(store2.get("key1")); // Expected: ""
        store2.put("key4", "value4");

        store2.restore();
        System.out.println(store2.get("key1")); // Expected: "value1"
        System.out.println(store2.get("key2")); // Expected: "value2_is_longer"
        System.out.println(store2.get("key3")); // Expected: "value3"
        System.out.println(store2.get("key4")); // Expected: ""
    }

    private static void test2() {
        System.out.println("\n===== Test 2 =====");

        Medium medium = new InMemoryMedium();
        KVStore store1 = new KVStore(medium);
        store1.put("counter", "1");
        store1.put("status", "active");
        System.out.println(store1.get("counter")); // Expected: "1"
        System.out.println(store1.get("status")); // Expected: "active"
        store1.shutdown();

        KVStore store2 = new KVStore(medium);
        store2.restore();
        store2.put("counter", "2");
        store2.put("status", "inactive");
        store2.put("new_field", "added");
        System.out.println(store2.get("counter")); // Expected: "2"
        System.out.println(store2.get("status")); // Expected: "inactive"
        System.out.println(store2.get("new_field")); // Expected: "added"
        store2.shutdown();

        KVStore store3 = new KVStore(medium);
        store3.restore();
        System.out.println(store3.get("counter")); // Expected: "2"
        System.out.println(store3.get("status")); // Expected: "inactive"
        System.out.println(store3.get("new_field")); // Expected: "added"
    }

    private static void test3() {
        System.out.println("\n===== Test 3 =====");

        Medium medium = new InMemoryMedium();
        KVStore store1 = new KVStore(medium);
        store1.put("emoji_key_😊", "emoji_value_🎉");
        store1.put("unicode_key_中文", "unicode_value_日本語");
        store1.put("empty_value", "");
        System.out.println(store1.get("emoji_key_😊")); // Expected: "emoji_value_🎉"
        System.out.println(store1.get("empty_value")); // Expected: ""
        store1.shutdown();

        KVStore store2 = new KVStore(medium);
        store2.restore();
        System.out.println(store2.get("emoji_key_😊")); // Expected: "emoji_value_🎉"
        System.out.println(store2.get("unicode_key_中文")); // Expected: "unicode_value_日本語"
        System.out.println(store2.get("empty_value")); // Expected: ""
        System.out.println(store2.get("nonexistent_key")); // Expected: ""
    }
}
