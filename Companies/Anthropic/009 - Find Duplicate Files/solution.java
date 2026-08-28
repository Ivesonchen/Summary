import java.io.*;
import java.security.*;
import java.util.*;

/*
 * Node representing either a directory or file in the simulated file system
 */
class FSNode {
    boolean isDir;
    byte[] content; // stored as bytes (non-human-readable)
    Map<String, FSNode> children;

    FSNode(boolean isDir) {
        this.isDir = isDir;
        if (isDir) {
            this.children = new HashMap<>();
        }
    }

    FSNode(byte[] content) {
        this.isDir = false;
        this.content = content;
    }
}

/*
 * In-memory file system implementation
 */
class FileSystem {
    private FSNode root;

    public FileSystem() {
        root = new FSNode(true);
    }

    // Add a file from string content
    public void addFile(String path, String content) {
        addFileBytes(path, content.getBytes());
    }

    // Add a file from raw bytes
    public void addFileBytes(String path, byte[] content) {
        String[] parts = splitPath(path);
        FSNode curr = root;

        for (int i = 0; i < parts.length - 1; i = i + 1) {
            String part = parts[i];
            if (!curr.children.containsKey(part)) {
                curr.children.put(part, new FSNode(true));
            }
            curr = curr.children.get(part);
        }
        String fileName = parts[parts.length - 1];
        curr.children.put(fileName, new FSNode(content));
    }

    public List<String> listFiles(String path) {
        FSNode node = getNode(path);
        if (node == null || !node.isDir) {
            return new ArrayList<>();
        }
        List<String> result = new ArrayList<>();
        String prefix = path.endsWith("/") ? path : path + "/";
        for (String name : node.children.keySet()) {
            result.add(prefix + name);
        }
        return result;
    }

    public boolean isDirectory(String path) {
        FSNode node = getNode(path);
        return node != null && node.isDir;
    }

    public int getFileSize(String path) {
        FSNode node = getNode(path);
        if (node == null || node.isDir) {
            return 0;
        }
        return node.content.length;
    }

    public InputStream openStream(String path) {
        FSNode node = getNode(path);
        if (node == null || node.isDir) {
            return new ByteArrayInputStream(new byte[0]);
        }
        return new ByteArrayInputStream(node.content);
    }

    private FSNode getNode(String path) {
        if (path.equals("/")) {
            return root;
        }
        String[] parts = splitPath(path);
        FSNode curr = root;
        for (String part : parts) {
            if (curr == null || !curr.isDir || !curr.children.containsKey(part)) {
                return null;
            }
            curr = curr.children.get(part);
        }
        return curr;
    }

    private String[] splitPath(String path) {
        String cleaned = path;
        if (cleaned.startsWith("/")) {
            cleaned = cleaned.substring(1);
        }
        if (cleaned.endsWith("/")) {
            cleaned = cleaned.substring(0, cleaned.length() - 1);
        }
        if (cleaned.isEmpty()) {
            return new String[0];
        }
        return cleaned.split("/");
    }
}

class DuplicateFileFinder {
    private FileSystem fs;

    public DuplicateFileFinder(FileSystem fs) {
        this.fs = fs;
    }

    public List<List<String>> findDuplicateFiles() {
        // Collect all file paths via DFS traversal
        List<String> allFiles = new ArrayList<>();
        collectFiles("/", allFiles);

        // Group files by size (only same-size files can be duplicates)
        Map<Integer, List<String>> sizeMap = new HashMap<>();
        for (String filePath : allFiles) {
            int size = fs.getFileSize(filePath);
            if (!sizeMap.containsKey(size)) {
                sizeMap.put(size, new ArrayList<>());
            }
            sizeMap.get(size).add(filePath);
        }

        // For each size group with 2+ files, compute hash and group by hash
        List<List<String>> result = new ArrayList<>();
        for (List<String> sizeGroup : sizeMap.values()) {
            if (sizeGroup.size() < 2) {
                continue;
            }
            Map<String, List<String>> hashMap = new HashMap<>();
            for (String filePath : sizeGroup) {
                String hash = computeHash(filePath);
                if (!hashMap.containsKey(hash)) {
                    hashMap.put(hash, new ArrayList<>());
                }
                hashMap.get(hash).add(filePath);
            }
            // Collect groups with 2+ files
            for (List<String> group : hashMap.values()) {
                if (group.size() >= 2) {
                    Collections.sort(group);
                    result.add(group);
                }
            }
        }

        return result;
    }

    private void collectFiles(String path, List<String> files) {
        if (!fs.isDirectory(path)) {
            files.add(path);
            return;
        }
        List<String> children = fs.listFiles(path);
        for (String child : children) {
            collectFiles(child, files);
        }
    }

    private String computeHash(String filePath) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            InputStream stream = fs.openStream(filePath);
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = stream.read(buffer)) != -1) {
                md.update(buffer, 0, bytesRead);
            }
            stream.close();
            byte[] digest = md.digest();

            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

public class Solution {
    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        FileSystem fs = new FileSystem();
        fs.addFile("/a/x.txt", "hello world");
        fs.addFile("/c/y.txt", "hello world");
        fs.addFile("/b/z.txt", "unique content");

        DuplicateFileFinder finder = new DuplicateFileFinder(fs);
        System.out.println(finder.findDuplicateFiles());
        // Expected: [["/a/x.txt", "/c/y.txt"]]
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");

        FileSystem fs = new FileSystem();
        fs.addFile("/dir1/a.txt", "content A");
        fs.addFile("/dir2/b.txt", "content A");
        fs.addFile("/dir3/c.txt", "content A");
        String largeContent = "This is a longer piece of content for testing hash computation with more data.";
        fs.addFile("/docs/report.txt", largeContent);
        fs.addFile("/backup/report_copy.txt", largeContent);
        fs.addFile("/unique/file1.txt", "unique 1");
        fs.addFile("/unique/file2.txt", "unique 2");

        DuplicateFileFinder finder = new DuplicateFileFinder(fs);
        System.out.println(finder.findDuplicateFiles());
        // Expected: [["/backup/report_copy.txt", "/docs/report.txt"], ["/dir1/a.txt", "/dir2/b.txt", "/dir3/c.txt"]]
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        FileSystem fs = new FileSystem();
        fs.addFile("/empty/a.txt", "");
        fs.addFile("/empty/b.txt", "");
        fs.addFile("/empty/c.txt", "");
        fs.addFile("/same_size/x.txt", "abc");
        fs.addFile("/same_size/y.txt", "xyz");
        fs.addFile("/solo/only.txt", "I am alone");

        DuplicateFileFinder finder = new DuplicateFileFinder(fs);
        System.out.println(finder.findDuplicateFiles());
        // Expected: [["/empty/a.txt", "/empty/b.txt", "/empty/c.txt"]]
    }
}
