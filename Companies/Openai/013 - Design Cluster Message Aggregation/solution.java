import java.util.*;

class Node {
    private final int id;
    private final int parentId;
    private final List<Integer> childIds;
    private final Cluster cluster;

    // State for count operation
    private int countInitiator = -1;
    private int subtreeCount;
    private int childCountsReceived;

    // State for topology operation
    private int topologyInitiator = -1;
    private final Map<Integer, String> childToposMap = new HashMap<>();
    private int childToposReceived;

    public Node(int id, int parentId, List<Integer> childIds, Cluster cluster) {
        this.id = id;
        this.parentId = parentId;
        this.childIds = childIds != null ? new ArrayList<>(childIds) : new ArrayList<>();
        this.cluster = cluster;
    }

    // This method is automatically invoked when a message arrives.
    public void receiveMessage(int fromId, String message) {
        if ("count".equals(message)) {
            // Handle "count" request from cluster
            handleCountRequest(fromId);
        } else if ("topology".equals(message)) {
            // Handle "topology" request from cluster
            handleTopologyRequest(fromId);
        } else {
            // Handle message from other nodes
            if (message.startsWith("COUNT:")) {
                int count = Integer.parseInt(message.substring(6));
                handleCountResponse(count);
            } else if (message.startsWith("TOPOLOGY:")) {
                String topology = message.substring(9);
                handleTopologyResponse(fromId, topology);
            } else {
                throw new IllegalArgumentException("Unknown message format: " + message);
            }
        }
    }

    private void handleCountRequest(int fromId) {
        countInitiator = fromId;
        subtreeCount = 0;
        childCountsReceived = 0;

        if (childIds.isEmpty()) {
            // Leaf node
            if (parentId == -1) { // This is a root and also a leaf
                System.out.println("Total nodes: 1");
            } else {
                cluster.sendAsyncMessage(parentId, "COUNT:1", id);
            }
        } else {
            // Internal node
            for (int childId : childIds) {
                cluster.sendAsyncMessage(childId, "count", id);
            }
        }
    }

    private void handleTopologyRequest(int fromId) {
        topologyInitiator = fromId;
        childToposMap.clear();
        childToposReceived = 0;

        if (childIds.isEmpty()) {
            // Leaf node
            if (parentId == -1) { // This is a root and also a leaf
                System.out.println("Cluster topology: " + id);
            } else {
                cluster.sendAsyncMessage(parentId, "TOPOLOGY:" + id, id);
            }
        } else {
            // Internal node
            for (int childId : childIds) {
                cluster.sendAsyncMessage(childId, "topology", id);
            }
        }
    }

    private void handleCountResponse(int count) {
        subtreeCount += count;
        childCountsReceived++;

        if (childCountsReceived == childIds.size()) {
            subtreeCount += 1;
            if (countInitiator == -1) { // This is the root of the entire operation
                System.out.println("Total nodes: " + subtreeCount);
            } else {
                cluster.sendAsyncMessage(countInitiator, "COUNT:" + subtreeCount, id);
            }
            // Reset state for next operation
            countInitiator = -1;
        }
    }

    private void handleTopologyResponse(int fromId, String topology) {
        childToposMap.put(fromId, topology);
        childToposReceived++;

        if (childToposReceived == childIds.size()) {
            String reconstructedTopology = buildTopologyString();
            if (topologyInitiator == -1) { // This is the root
                System.out.println("Cluster topology: " + reconstructedTopology);
            } else {
                cluster.sendAsyncMessage(topologyInitiator, "TOPOLOGY:" + reconstructedTopology, id);
            }
            // Reset state
            topologyInitiator = -1;
        }
    }

    private String buildTopologyString() {
        if (childIds.isEmpty()) {
            return String.valueOf(id);
        }
        // Using childIds to maintain order
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < childIds.size(); i++) {
            if (i > 0)
                sb.append(",");
            sb.append(childToposMap.get(childIds.get(i)));
        }
        return String.format("%s(%s)", id, sb.toString());
    }
}

public class Cluster {
    private final Map<Integer, Node> nodes = new HashMap<>();
    private final int rootId;

    public Cluster(int rootId) {
        this.rootId = rootId;
    }

    public void addNode(int id, int parentId, List<Integer> childIds) {
        nodes.put(id, new Node(id, parentId, childIds, this));
    }

    /**
     * Provided API to simulate the process of sending a message to a target node
     * asynchronously.
     */
    public void sendAsyncMessage(int targetId, String message, int fromId) {
        Node targetNode = nodes.get(targetId);
        if (targetNode != null) {
            targetNode.receiveMessage(fromId, message);
        }
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
    }

    private static void test1() {
        System.out.println("================= Test 1 ===================");
        // Cluster topology:
        //
        //        1
        //      /   \
        //     2     3
        //    /     / \
        //   4     5   6
        //               \
        //                7
        Cluster cluster = new Cluster(1);
        cluster.addNode(1, -1, Arrays.asList(2, 3));
        cluster.addNode(2, 1, Collections.singletonList(4));
        cluster.addNode(3, 1, Arrays.asList(5, 6));
        cluster.addNode(4, 2, Collections.emptyList());
        cluster.addNode(5, 3, Collections.emptyList());
        cluster.addNode(6, 3, Collections.singletonList(7));
        cluster.addNode(7, 6, Collections.emptyList());

        System.out.println("--- Triggering Node Count ---");
        cluster.sendAsyncMessage(cluster.rootId, "count", -1);
        // Expected: 8

        System.out.println("\n--- Triggering Topology Reconstruction ---");
        cluster.sendAsyncMessage(cluster.rootId, "topology", -1);
        // Expected: "1(2(4),3(5,6(7)))"
    }

    private static void test2() {
        System.out.println("\n================= Test 2 ===================");
        // Cluster topology:
        //               1
        //          /    |    \
        //        2      3      4
        //      /  \     |   /  |  \
        //     5    6    7  8   9  10
        //    /          |      |
        //   11          12     13
        //                     /  \
        //                   14    15
        Cluster cluster = new Cluster(1);
        cluster.addNode(1, -1, Arrays.asList(2, 3, 4));
        cluster.addNode(2, 1, Arrays.asList(5, 6));
        cluster.addNode(3, 1, Collections.singletonList(7));
        cluster.addNode(4, 1, Arrays.asList(8, 9, 10));
        cluster.addNode(5, 2, Collections.singletonList(11));
        cluster.addNode(6, 2, Collections.emptyList());
        cluster.addNode(7, 3, Collections.singletonList(12));
        cluster.addNode(8, 4, Collections.emptyList());
        cluster.addNode(9, 4, Collections.singletonList(13));
        cluster.addNode(10, 4, Collections.emptyList());
        cluster.addNode(11, 5, Collections.emptyList());
        cluster.addNode(12, 7, Collections.emptyList());
        cluster.addNode(13, 9, Arrays.asList(14, 15));
        cluster.addNode(14, 13, Collections.emptyList());
        cluster.addNode(15, 13, Collections.emptyList());

        System.out.println("--- Triggering Node Count ---");
        cluster.sendAsyncMessage(cluster.rootId, "count", -1);
        // Expected: 15

        System.out.println("\n--- Triggering Topology Reconstruction ---");
        cluster.sendAsyncMessage(cluster.rootId, "topology", -1);
        // Expected: "1(2(5(11),6),3(7(12)),4(8,9(13(14,15)),10))"
    }

    private static void test3() {
        System.out.println("\n================= Test 3 ===================");
        // Cluster topology: Single node (100)
        Cluster cluster = new Cluster(100);
        cluster.addNode(100, -1, Collections.emptyList());

        System.out.println("--- Triggering Node Count ---");
        cluster.sendAsyncMessage(cluster.rootId, "count", -1);
        // Expected: 1

        System.out.println("\n--- Triggering Topology Reconstruction ---");
        cluster.sendAsyncMessage(cluster.rootId, "topology", -1);
        // Expected: "100"
    }

    private static void test4() {
        System.out.println("\n================= Test 4 ===================");
        // Cluster topology:
        // 10 -> 20 -> 30 -> 40 -> 50
        Cluster cluster = new Cluster(10);
        cluster.addNode(10, -1, Collections.singletonList(20));
        cluster.addNode(20, 10, Collections.singletonList(30));
        cluster.addNode(30, 20, Collections.singletonList(40));
        cluster.addNode(40, 30, Collections.singletonList(50));
        cluster.addNode(50, 40, Collections.emptyList());

        System.out.println("--- Triggering Node Count ---");
        cluster.sendAsyncMessage(cluster.rootId, "count", -1);
        // Expected: 5

        System.out.println("\n--- Triggering Topology Reconstruction ---");
        cluster.sendAsyncMessage(cluster.rootId, "topology", -1);
        // Expected: "10(20(30(40(50))))"
    }
}
