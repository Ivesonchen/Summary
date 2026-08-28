import java.util.*;

class Team {
    String uuid;
    List<String> folderIds;
    List<String> fileIds;
    List<String> userIds;

    Team(String uuid, List<String> folderIds, List<String> fileIds, List<String> userIds) {
        this.uuid = uuid;
        this.folderIds = folderIds;
        this.fileIds = fileIds;
        this.userIds = userIds;
    }
}

class Folder {
    String uuid;
    List<String> folderIds;
    List<String> fileIds;
    List<String> userIds;

    Folder(String uuid, List<String> folderIds, List<String> fileIds, List<String> userIds) {
        this.uuid = uuid;
        this.folderIds = folderIds;
        this.fileIds = fileIds;
        this.userIds = userIds;
    }
}

class File {
    String uuid;
    List<String> userIds;

    File(String uuid, List<String> userIds) {
        this.uuid = uuid;
        this.userIds = userIds;
    }
}

class FileSystemPermissions {
    private final Map<String, Set<String>> accessMap;
    private final Map<String, List<String>> childrenMap;
    private final List<String> roots;

    public FileSystemPermissions(List<Team> teams, List<Folder> folders, List<File> files) {
        this.accessMap = new HashMap<>();
        this.childrenMap = new HashMap<>();
        this.roots = buildHierarchy(teams, folders, files);
    }

    private List<String> buildHierarchy(List<Team> teams, List<Folder> folders, List<File> files) {
        Set<String> allIds = new HashSet<>();
        Set<String> childIds = new HashSet<>();

        for (Team team : teams) {
            allIds.add(team.uuid);
            accessMap.put(team.uuid, new HashSet<>(team.userIds));
            List<String> children = new ArrayList<>(team.folderIds);
            children.addAll(team.fileIds);
            childrenMap.put(team.uuid, children);
            childIds.addAll(children);
        }

        for (Folder folder : folders) {
            allIds.add(folder.uuid);
            accessMap.put(folder.uuid, new HashSet<>(folder.userIds));
            List<String> children = new ArrayList<>(folder.folderIds);
            children.addAll(folder.fileIds);
            childrenMap.put(folder.uuid, children);
            childIds.addAll(children);
        }

        for (File file : files) {
            allIds.add(file.uuid);
            accessMap.put(file.uuid, new HashSet<>(file.userIds));
            childrenMap.put(file.uuid, new ArrayList<>());
        }

        List<String> rootsList = new ArrayList<>();
        for (String id : allIds) {
            if (!childIds.contains(id)) {
                rootsList.add(id);
            }
        }

        return rootsList;
    }

    public List<String> getTopmostAccessibleNodes(String userId) {
        List<String> result = new ArrayList<>();

        for (String root : roots) {
            dfs(root, userId, result);
        }

        return result;
    }

    private void dfs(String nodeId, String userId, List<String> result) {
        if (accessMap.get(nodeId).contains(userId)) {
            result.add(nodeId);
            return;
        }

        for (String childId : childrenMap.get(nodeId)) {
            dfs(childId, userId, result);
        }
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        //         Team1
        //        /     \
        //   Folder1    Folder2
        //   /    \        |
        // File1  File2  Folder3
        //
        // Direct access for userA: Folder1, File1, Folder3
        List<Team> teams = List.of(
            new Team("Team1", List.of("Folder1", "Folder2"), List.of(), List.of())
        );
        List<Folder> folders = List.of(
            new Folder("Folder1", List.of(), List.of("File1", "File2"), List.of("userA")),
            new Folder("Folder2", List.of("Folder3"), List.of(), List.of()),
            new Folder("Folder3", List.of(), List.of(), List.of("userA"))
        );
        List<File> files = List.of(
            new File("File1", List.of("userA")),
            new File("File2", List.of())
        );

        FileSystemPermissions fsp = new FileSystemPermissions(teams, folders, files);
        System.out.println(fsp.getTopmostAccessibleNodes("userA")); // Expected: [Folder1, Folder3] (unordered)
        System.out.println(fsp.getTopmostAccessibleNodes("userB")); // Expected: []
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        List<Team> teams = List.of(
            new Team("Team1", List.of("Folder1", "Folder2"), List.of(), List.of("userA"))
        );
        List<Folder> folders = List.of(
            new Folder("Folder1", List.of(), List.of("File1"), List.of("userA")),
            new Folder("Folder2", List.of(), List.of(), List.of())
        );
        List<File> files = List.of(
            new File("File1", List.of("userA"))
        );

        FileSystemPermissions fsp = new FileSystemPermissions(teams, folders, files);
        System.out.println(fsp.getTopmostAccessibleNodes("userA")); // Expected: [Team1]
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        List<Team> teams = List.of(
            new Team("T1", List.of("F1"), List.of(), List.of("admin"))
        );
        List<Folder> folders = List.of(
            new Folder("F1", List.of(), List.of("FileA", "FileB"), List.of("userA"))
        );
        List<File> files = List.of(
            new File("FileA", List.of("userB")),
            new File("FileB", List.of())
        );

        FileSystemPermissions fsp = new FileSystemPermissions(teams, folders, files);
        System.out.println(fsp.getTopmostAccessibleNodes("admin")); // Expected: [T1]
        System.out.println(fsp.getTopmostAccessibleNodes("userA")); // Expected: [F1]
        System.out.println(fsp.getTopmostAccessibleNodes("userB")); // Expected: [FileA]
        System.out.println(fsp.getTopmostAccessibleNodes("nobody")); // Expected: []
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        List<Team> teams = List.of(
            new Team("TeamA", List.of("FA1"), List.of(), List.of()),
            new Team("TeamB", List.of("FB1"), List.of(), List.of())
        );
        List<Folder> folders = List.of(
            new Folder("FA1", List.of(), List.of("FileA1"), List.of("user1")),
            new Folder("FB1", List.of(), List.of("FileB1"), List.of())
        );
        List<File> files = List.of(
            new File("FileA1", List.of()),
            new File("FileB1", List.of("user1"))
        );

        FileSystemPermissions fsp = new FileSystemPermissions(teams, folders, files);
        System.out.println(fsp.getTopmostAccessibleNodes("user1")); // Expected: [FA1, FileB1] (unordered)
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        // T → F1 → F2 → F3 → File1
        List<Team> teams = List.of(
            new Team("T", List.of("F1"), List.of(), List.of())
        );
        List<Folder> folders = List.of(
            new Folder("F1", List.of("F2"), List.of(), List.of()),
            new Folder("F2", List.of("F3"), List.of(), List.of("userX")),
            new Folder("F3", List.of(), List.of("File1"), List.of())
        );
        List<File> files = List.of(
            new File("File1", List.of("userX"))
        );

        FileSystemPermissions fsp = new FileSystemPermissions(teams, folders, files);
        System.out.println(fsp.getTopmostAccessibleNodes("userX")); // Expected: [F2]
    }
}
