import java.util.*;

// ---------- File System Model ----------
abstract class FileEntry {
    String name;
    
    public FileEntry(String name) {
        this.name = name;
    }
}

class File extends FileEntry {
    int size;
    
    public File(String name, int size) {
        super(name);
        this.size = size;
    }
}

class Directory extends FileEntry {
    List<FileEntry> entries;
    
    public Directory(String name, List<FileEntry> entries) {
        super(name);
        this.entries = entries;
    }
}

class FileSystem {
    FileEntry root;
    
    public FileSystem(
        List<String> dirs,
        List<List<Object>> files,
        List<List<String>> edges,
        String root
    ) {
        Map<String, FileEntry> nodes = new HashMap<>();

        // Create directories
        for (String d : dirs) {
            nodes.put(d, new Directory(d, new ArrayList<>()));
        }

        // Create files
        for (List<Object> file : files) {
            String name = (String) file.get(0);
            int size = (Integer) file.get(1);
            nodes.put(name, new File(name, size));
        }

        // Wire edges
        for (List<String> edge : edges) {
            String parentName = edge.get(0);
            String childName = edge.get(1);
            FileEntry parent = nodes.get(parentName);
            FileEntry child = nodes.get(childName);

            if (!(parent instanceof Directory)) {
                throw new IllegalArgumentException("Parent must be directory");
            }

            ((Directory) parent).entries.add(child);
        }

        if (!nodes.containsKey(root)) {
            throw new IllegalArgumentException("Root not found");
        }

        this.root = nodes.get(root);
    }

    public int getTotalSize(String filePath) {
        FileEntry target = findNode(this.root, filePath);
        if (target == null) {
            throw new IllegalArgumentException("Path not found");
        }

        return computeSubtreeSize(target);
    }

    public FileEntry findNode(FileEntry node, String filePath) {
        if (node.name.equals(filePath)) {
            return node;
        }

        if (node instanceof Directory) {
            for (FileEntry child : ((Directory) node).entries) {
                FileEntry found = findNode(child, filePath);
                if (found != null) {
                    return found;
                }
            }
        }

        return null;
    }

    public int computeSubtreeSize(FileEntry node) {
        if (node instanceof File) {
            return ((File) node).size;
        }

        int total = 0;
        Stack<FileEntry> stack = new Stack<>();
        stack.push(node);

        while (!stack.isEmpty()) {
            FileEntry current = stack.pop();

            if (current instanceof Directory) {
                stack.addAll(((Directory) current).entries);
            } else { // File
                total += ((File) current).size;
            }
        }

        return total;
    }
}

// ---------- Tests ----------
public class Solution {
    public static void testCase1() {
        System.out.println("==== Test Case 1 ====");
        FileSystem fs = new FileSystem(
            List.of(),
            List.of(List.of("a.txt", 7)),
            List.of(),
            "a.txt"
        );
        System.out.println(fs.getTotalSize("a.txt"));  // Expected: 7
        System.out.println();
    }

    public static void testCase2() {
        System.out.println("==== Test Case 2 ====");
        FileSystem fs = new FileSystem(
            List.of("root"),
            List.of(List.of("f1", 10), List.of("f2", 20)),
            List.of(List.of("root", "f1"), List.of("root", "f2")),
            "root"
        );
        System.out.println(fs.getTotalSize("root"));  // Expected: 30
        System.out.println();
    }

    public static void testCase3() {
        System.out.println("==== Test Case 3 ====");
        FileSystem fs = new FileSystem(
            List.of("root", "sub"),
            List.of(List.of("a", 5), List.of("b", 15)),
            List.of(List.of("root", "sub"), List.of("sub", "a"), List.of("sub", "b")),
            "root"
        );
        System.out.println(fs.getTotalSize("sub"));   // Expected: 20
        System.out.println();
    }

    public static void testCase4() {
        System.out.println("==== Test Case 4 ====");
        FileSystem fs = new FileSystem(List.of("empty"), List.of(), List.of(), "empty");
        System.out.println(fs.getTotalSize("empty"));  // Expected: 0
        System.out.println();
    }

    public static void testCase5() {
        System.out.println("==== Test Case 5 ====");
        FileSystem fs = new FileSystem(
            List.of("root"),
            List.of(List.of("a", 0), List.of("b", 0)),
            List.of(List.of("root", "a"), List.of("root", "b")),
            "root"
        );
        System.out.println(fs.getTotalSize("root"));  // Expected: 0
        System.out.println();
    }

    public static void testCase6() {
        System.out.println("==== Test Case 6 ====");
        FileSystem fs = new FileSystem(
            List.of("d1", "d2", "d3"),
            List.of(List.of("leaf", 100)),
            List.of(List.of("d1", "d2"), List.of("d2", "d3"), List.of("d3", "leaf")),
            "d1"
        );
        System.out.println(fs.getTotalSize("d1"));  // Expected: 100
        System.out.println();
    }

    public static void testCase7() {
        System.out.println("==== Test Case 7 ====");
        FileSystem fs = new FileSystem(
            List.of("root"),
            List.of(List.of("a", 3), List.of("b", 7)),
            List.of(List.of("root", "a"), List.of("root", "b")),
            "root"
        );
        System.out.println(fs.getTotalSize("a"));  // Expected: 3
        System.out.println();
    }

    public static void testCase8() {
        System.out.println("==== Test Case 8 ====");
        FileSystem fs = new FileSystem(
            List.of("r", "sub1", "sub2"),
            List.of(List.of("f1", 4), List.of("f2", 6), List.of("f3", 10)),
            List.of(
                List.of("r", "sub1"),
                List.of("r", "sub2"),
                List.of("sub1", "f1"),
                List.of("sub1", "f2"),
                List.of("sub2", "f3")
            ),
            "r"
        );
        System.out.println(fs.getTotalSize("sub1"));  // Expected: 10
        System.out.println();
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
    }
}
