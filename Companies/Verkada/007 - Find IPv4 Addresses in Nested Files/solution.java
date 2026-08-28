import java.util.*;

class Node {
    String name;
    boolean isFile;
    List<String> lines;
    List<Node> children;

    Node(String name, boolean isFile) {
        this.name = name;
        this.isFile = isFile;
        this.lines = new ArrayList<>();
        this.children = new ArrayList<>();
    }
}

class Solution {
    public List<String> findValidIpAddresses(Node root) {
        Set<String> unique = new TreeSet<>();
        collect(root, unique);
        return new ArrayList<>(unique);
    }


    private void collect(Node root, Set<String> unique) {
        if (root == null) {
            return;
        }

        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            Node node = stack.pop();
            if (node == null) {
                continue;
            }

            if (node.isFile) {
                for (String line : node.lines) {
                    scanLine(line, unique);
                }
                continue;
            }

            for (Node child : node.children) {
                stack.push(child);
            }
        }
    }

    private void scanLine(String line, Set<String> unique) {
        for (int i = 0; i < line.length(); i++) {
            if (!Character.isDigit(line.charAt(i))) {
                continue;
            }

            int end = parseIpv4End(line, i);
            if (end == -1) {
                continue;
            }

            if (hasValidBoundary(line, i, end)) {
                unique.add(line.substring(i, end));
                i = end - 1;
            }
        }
    }

    // Returns the exclusive end index of a valid IPv4 starting at start, or -1 if none.
    private int parseIpv4End(String line, int start) {
        int index = start;

        for (int part = 0; part < 4; part++) {
            int partStart = index;
            int value = 0;

            while (index < line.length()
                && Character.isDigit(line.charAt(index))
                && index - partStart < 3) {
                value = value * 10 + (line.charAt(index) - '0');
                index++;
            }

            int len = index - partStart;
            if (len == 0) {
                return -1;
            }

            if (len > 1 && line.charAt(partStart) == '0') {
                return -1;
            }

            if (value > 255) {
                return -1;
            }

            if (part < 3) {
                if (index >= line.length() || line.charAt(index) != '.') {
                    return -1;
                }
                index++;
            }
        }

        return index;
    }

    // Reject matches embedded in a longer numeric-dot run.
    private boolean hasValidBoundary(String line, int start, int end) {
        if (start > 0) {
            char before = line.charAt(start - 1);
            if (Character.isDigit(before) || before == '.') {
                return false;
            }
        }

        if (end < line.length()) {
            char after = line.charAt(end);
            if (Character.isDigit(after) || after == '.') {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
        test8();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        Node root = dir("root",
            file("a.txt",
                "server at 192.168.1.1 is up",
                "backup 10.0.0.1",
                "bad address: 256.1.1.1"
            ),
            dir("sub",
                file("b.txt",
                    "192.168.1.1 again",
                    "10.255.255.255",
                    "incomplete: 1.2.3"
                )
            )
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [10.0.0.1, 10.255.255.255, 192.168.1.1]
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");

        Node root = file("only.txt",
            "Server [10.0.0.1]:8080 reaches 0.0.0.0 and 255.255.255.255, but 256.0.0.1 and 192.168.001.1 are bad",
            "Compare lex order: 9.0.0.1, 2.0.0.1, and 10.0.0.1 again!"
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [0.0.0.0, 10.0.0.1, 2.0.0.1, 255.255.255.255, 9.0.0.1]
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");

        Node root = file("boundary.txt",
            "192.168.1.1.5",
            "999.192.168.1.1",
            "192.168.1.1a",
            "abc192.168.1.1xyz",
            "10.0.0.10",
            "Host: 172.16.0.1 port:8080"
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [10.0.0.10, 172.16.0.1, 192.168.1.1]
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");

        Node root = file("mixed-invalid.txt",
            "bad zeros: 01.2.3.4 1.02.3.4 1.2.003.4 1.2.3.04, but valid zeros: 0.0.0.0 and 10.0.0.1",
            "bad ranges: 256.1.1.1 1.256.1.1 1.1.256.1 1.1.1.256, but valid edge: 255.255.255.255"
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [0.0.0.0, 10.0.0.1, 255.255.255.255]
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");

        Node root = dir("root",
            dir("empty-dir"),
            file("empty-file.txt"),
            file("blank.txt", "", "   ", "\t"),
            file("notes.txt",
                "no addresses here",
                "just text and symbols !@#$",
                "partial 1.2.3"
            )
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: []
    }

    private static void test6() {
        System.out.println("===== Test 6 =====");

        Node root = dir("root",
            dir("logs",
                file("app.log",
                    "client 172.16.0.1 connected",
                    "bad 300.1.1.1"
                )
            ),
            dir("configs",
                file("prod.conf",
                    "dns=8.8.8.8",
                    "backup=8.8.4.4"
                )
            ),
            dir("archive",
                file("old.txt",
                    "no valid ip",
                    "999.999.999.999"
                )
            ),
            file("root.txt",
                "root sees 172.16.0.1 again"
            )
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [172.16.0.1, 8.8.4.4, 8.8.8.8]
    }

    private static void test7() {
        System.out.println("===== Test 7 =====");

        Node root = dir("L1",
            file("top.txt",
                "top has 10.10.10.10 and bad 10.010.10.10"
            ),
            dir("L2",
                file("mid.txt",
                    "mid repeats 10.10.10.10 and adds 172.16.0.1"
                ),
                dir("L3",
                    dir("L4",
                        file("deep.txt",
                            "deep has 8.8.4.4 and invalid 8.8.8.8.8"
                        )
                    )
                )
            )
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [10.10.10.10, 172.16.0.1, 8.8.4.4]
    }

    private static void test8() {
        System.out.println("===== Test 8 =====");

        Node root = file("numeric-dot.txt",
            "bad 1.2.3.4.5 bad",
            "bad 999.1.2.3 bad",
            "bad 1.2.3.999 bad",
            "bad 1111.2.3.4 bad",
            "good x1.2.3.4y good",
            "good 5.6.7.8,"
        );

        Solution sol = new Solution();
        System.out.println(sol.findValidIpAddresses(root));
        // Expected: [1.2.3.4, 5.6.7.8]
    }

    private static Node file(String name, String... lines) {
        Node node = new Node(name, true);
        node.lines = new ArrayList<>(Arrays.asList(lines));
        return node;
    }

    private static Node dir(String name, Node... children) {
        Node node = new Node(name, false);
        node.children = new ArrayList<>(Arrays.asList(children));
        return node;
    }
}
