import java.util.*;

// ---- Provided API class ----
class FileSystem {
    private Map<String, List<String>> fs;
    private Set<String> dirs;

    public FileSystem(List<String> dirs, List<List<String>> edges, List<String> files) {
        this.fs = new HashMap<>();
        this.dirs = new HashSet<>();

        for (String d : dirs) {
            this.dirs.add(d);
            this.fs.putIfAbsent(d, new ArrayList<>());
        }

        for (String f : files) {
            this.fs.putIfAbsent(f, new ArrayList<>());
        }

        for (List<String> edge : edges) {
            String parent = edge.get(0);
            String child = edge.get(1);
            this.dirs.add(parent);
            this.fs.putIfAbsent(parent, new ArrayList<>());
            this.fs.get(parent).add(child);
            this.fs.putIfAbsent(child, new ArrayList<>());
        }
    }

    public boolean delete(String path) {
        boolean existed = this.fs.containsKey(path) || this.dirs.contains(path);
        if (!existed) {
            return false;
        }

        this.fs.remove(path);
        this.dirs.remove(path);
        return true;
    }

    public boolean isDirectory(String path) {
        return this.dirs.contains(path);
    }

    public List<String> getAllFiles(String path) {
        return this.fs.getOrDefault(path, new ArrayList<>());
    }
}

public class Solution {
    public List<String> deleteAllFilesAndDir(FileSystem fs, String path) {
        List<String> deleted = new ArrayList<>();

        if (fs.isDirectory(path)) {
            // delete children first
            for (String child : fs.getAllFiles(path)) {
                deleted.addAll(deleteAllFilesAndDir(fs, child));
            }

            // delete the directory itself
            if (fs.delete(path)) {
                deleted.add(path);
            }

            return deleted;
        }

        if (fs.delete(path)) {
            deleted.add(path);
        }

        return deleted;
    }

    public static void testCase1() {
        System.out.println("==== Test Case 1 ====");
        FileSystem fs = new FileSystem(
            List.of("/dir"),
            List.of(
                List.of("/dir", "/dir/file1"),
                List.of("/dir", "/dir/file2")
            ),
            List.of()
        );
        Solution sol = new Solution();

        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/dir/file1");

        List<String> out2 = sol.deleteAllFilesAndDir(fs, "/dir/file2");

        List<String> out3 = sol.deleteAllFilesAndDir(fs, "/dir");

        System.out.println(out1); // Expected: ["/dir/file1"]
        System.out.println(out2); // Expected: ["/dir/file2"]
        System.out.println(out3); // Expected: ["/dir"]
    }

    public static void testCase2() {
        System.out.println("==== Test Case 2 ====");
        FileSystem fs = new FileSystem(List.of("/empty"), List.of(), List.of());
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/empty");
        System.out.println(out1); // Expected: ["/empty"]
    }

    public static void testCase3() {
        System.out.println("==== Test Case 3 ====");
        FileSystem fs = new FileSystem(List.of(), List.of(), List.of("/file.txt"));
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/file.txt");
        System.out.println(out1); // Expected: ["/file.txt"]
    }

    public static void testCase4() {
        System.out.println("==== Test Case 4 ====");
        FileSystem fs = new FileSystem(
            List.of("/a", "/a/b"),
            List.of(
                List.of("/a", "/a/b"),
                List.of("/a", "/a/file3"),
                List.of("/a/b", "/a/b/file1")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/a");
        System.out.println(out1); // Expected: ["/a/b/file1", "/a/b", "/a/file3", "/a"]
    }

    public static void testCase5() {
        System.out.println("==== Test Case 5 ====");
        FileSystem fs = new FileSystem(
            List.of("/root", "/root/x", "/root/x/y"),
            List.of(
                List.of("/root", "/root/x"),
                List.of("/root/x", "/root/x/y"),
                List.of("/root/x/y", "/root/x/y/file")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/root");
        System.out.println(out1); // Expected: ["/root/x/y/file", "/root/x/y", "/root/x", "/root"]
    }

    public static void testCase6() {
        System.out.println("==== Test Case 6 ====");
        FileSystem fs = new FileSystem(
            List.of("/mix", "/mix/a"),
            List.of(
                List.of("/mix", "/mix/a"),
                List.of("/mix", "/mix/b.txt"),
                List.of("/mix/a", "/mix/a/c.txt")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/mix");
        System.out.println(out1); // Expected: ["/mix/a/c.txt", "/mix/a", "/mix/b.txt", "/mix"]
    }

    public static void testCase7() {
        System.out.println("==== Test Case 7 ====");
        FileSystem fs = new FileSystem(
            List.of("/top"),
            List.of(
                List.of("/top", "/top/file")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/top/file");
        System.out.println(out1); // Expected: ["/top/file"]
    }

    public static void testCase8() {
        System.out.println("==== Test Case 8 ====");
        FileSystem fs = new FileSystem(
            List.of("/dir"),
            List.of(
                List.of("/dir", "/dir/file1"),
                List.of("/dir", "/dir/file2")
            ),
            List.of()
        );
        Solution sol = new Solution();
        List<String> out1 = sol.deleteAllFilesAndDir(fs, "/dir");
        System.out.println(out1); // Expected: ["/dir/file1", "/dir/file2", "/dir"]
    }

    public static void testCase9() {
        System.out.println("==== Test Case 9 ====");
        FileSystem fs = new FileSystem(List.of("/a"), List.of(), List.of());
        Solution sol = new Solution();
        List<String> out = sol.deleteAllFilesAndDir(fs, "/not_exist");
        System.out.println(out);  // Expected: []
    }

    public static void main(String[] args) {
        testCase1();
        testCase2();
        testCase3();
        testCase4();
        testCase5();
        testCase6();
        testCase7();
        testCase8();
        testCase9();
    }
}
