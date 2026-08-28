import java.util.*;
import java.nio.charset.StandardCharsets;

// This is a provided API class. 
class File {
    private List<Byte> data;

    public File() {
        this.data = new ArrayList<>();
    }

    public void write(byte[] data) {
        for (byte b : data) {
            this.data.add(b);
        }
    }
}

class BufferedFile {
    private int bufferSize;
    private List<Byte> buffer;
    private File file;

    public BufferedFile(int bufferSize) {
        this.bufferSize = bufferSize;
        this.buffer = new ArrayList<>();
        this.file = new File();
    }

    public void flush() {
        if (buffer.isEmpty()) {
            return;
        }
        byte[] bytes = new byte[buffer.size()];
        for (int i = 0; i < buffer.size(); i++) {
            bytes[i] = buffer.get(i);
        }
        file.write(bytes);
        buffer.clear();
    }

    public String write(byte[] data) {
        if (buffer.size() == bufferSize) {
            flush();
        }

        // If appending would overflow, flush first
        if (!buffer.isEmpty() && buffer.size() + data.length > bufferSize) {
            flush();
        }

        // Large write
        if (data.length > bufferSize) {
            int pos = 0;
            while (pos + bufferSize <= data.length) {
                int end = pos + bufferSize;
                byte[] chunk = Arrays.copyOfRange(data, pos, end);
                file.write(chunk);
                pos = end;
            }

            if (pos < data.length) {
                for (int i = pos; i < data.length; i++) {
                    buffer.add(data[i]);
                }
            }

            if (buffer.size() == bufferSize) {
                flush();
                return "";
            }

            byte[] bufferBytes = new byte[buffer.size()];
            for (int i = 0; i < buffer.size(); i++) {
                bufferBytes[i] = buffer.get(i);
            }
            return new String(bufferBytes, StandardCharsets.UTF_8);
        }

        // Normal write
        for (byte b : data) {
            buffer.add(b);
        }

        byte[] bufferBytes = new byte[buffer.size()];
        for (int i = 0; i < buffer.size(); i++) {
            bufferBytes[i] = buffer.get(i);
        }
        return new String(bufferBytes, StandardCharsets.UTF_8);
    }
}

public class Solution {
    public static List<String> runOps(List<String> ops, List<List<Object>> args) {
        List<String> res = new ArrayList<>();
        BufferedFile bf = null;

        for (int i = 0; i < ops.size(); i++) {
            String op = ops.get(i);

            if (op.equals("BufferedFile")) {
                bf = new BufferedFile((Integer) args.get(i).get(0));
                res.add(null);
            } else if (op.equals("write")) {
                res.add(bf.write((byte[]) args.get(i).get(0)));
            } else if (op.equals("flush")) {
                bf.flush();
                res.add(null);
            } else {
                throw new IllegalArgumentException("Unknown operation");
            }
        }

        return res;
    }

    public static void test1() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(10),
                List.of("abc".getBytes()),
                List.of("defgh".getBytes()),
                List.of("ijk".getBytes()),
                List.of(new String(new char[25]).replace('\0', 'x').getBytes()),
                List.of(),
                List.of("lmn".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test1 ===");
        System.out.println(res + "\n");
        // Expected: [null, "abc", "abcdefgh", "ijk", "xxxxx", null, "lmn", null]
    }

    public static void test2() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(4),
                List.of("ab".getBytes()),
                List.of("cdefg".getBytes()),
                List.of(),
                List.of("zz".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test2 ===");
        System.out.println(res + "\n");
        // Expected: [null, "ab", "g", null, "zz", null]
    }

    public static void test3() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(5),
                List.of("hello".getBytes()),
                List.of("world".getBytes()),
                List.of(),
                List.of("again".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test3 ===");
        System.out.println(res + "\n");
        // Expected: [null, "hello", "world", null, "again", null]
    }

    public static void test4() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "flush",
                "write",
                "flush",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(3),
                List.of(),
                List.of("hi".getBytes()),
                List.of(),
                List.of("a".getBytes()),
                List.of(),
                List.of("xyz".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test4 ===");
        System.out.println(res + "\n");
        // Expected: [null, null, "hi", null, "a", null, "xyz", null]
    }

    public static void test5() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(1),
                List.of("A".getBytes()),
                List.of("B".getBytes()),
                List.of(),
                List.of("C".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test5 ===");
        System.out.println(res + "\n");
        // Expected: [null, "A", "B", null, "C", null]
    }

    public static void test6() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(6),
                List.of("aa".getBytes()),
                List.of("bbbbbbbbbb".getBytes()),
                List.of("cc".getBytes()),
                List.of(),
                List.of("dd".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test6 ===");
        System.out.println(res + "\n");
        // Expected: [null, "aa", "bbbb", "bbbbcc", null, "dd", null]
    }

    public static void test7() {
        List<String> res = runOps(
            List.of(
                "BufferedFile",
                "write",
                "write",
                "flush",
                "write",
                "flush"
            ),
            List.of(
                List.of(8),
                List.of("xxxxxxxxxxxxxxxxxxxx".getBytes()),
                List.of("yyyy".getBytes()),
                List.of(),
                List.of("zzz".getBytes()),
                List.of()
            )
        );
        System.out.println("=== Test7 ===");
        System.out.println(res + "\n");
        // Expected: [null, "xxxx", "xxxxyyyy", null, "zzz", null]
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
    }
}
