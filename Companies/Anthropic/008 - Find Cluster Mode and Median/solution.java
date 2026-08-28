import java.util.*;

class Worker {
    private final int workerId;
    private final int k;
    private final List<Integer> localData;
    private final Cluster cluster;

    public Worker(int workerId, int k, List<Integer> localData, Cluster cluster) {
        this.workerId = workerId;
        this.k = k;
        this.localData = localData;
        this.cluster = cluster;
    }

    /*
     * Sends a string-represented payload data to the specified worker
     * asynchronously. You should NOT modify this method.
     */
    public void sendAsyncMessage(int targetWorkerId, String payload) {
        cluster.sendAsyncMessage(targetWorkerId, payload);
    }

    /*
     * Receives a string-represented payload data from the worker's mailbox. You
     * should NOT modify this method.
     */
    public String receive() {
        return cluster.receive(workerId);
    }

    public void scatterFreq() {
        Map<Integer, Integer> localFreq = new HashMap<>();
        for (int value : localData) {
            localFreq.put(value, localFreq.getOrDefault(value, 0) + 1);
        }

        // Send each (value, count) to its owner based on hash partition
        for (Map.Entry<Integer, Integer> entry : localFreq.entrySet()) {
            int value = entry.getKey();
            int count = entry.getValue();
            int owner = Math.floorMod(value, k);
            cluster.sendAsyncMessage(owner, "DATA " + value + " " + count);
        }

        // Send DONE to all workers to signal end of scatter
        for (int i = 0; i < k; i++) {
            cluster.sendAsyncMessage(i, "DONE");
        }
    }

    public long[] aggregateFreq() {
        Map<Integer, Long> ownedFreq = new HashMap<>();
        int done = 0;

        while (done < k) {
            String msg = cluster.receive(workerId);
            if (msg.startsWith("DATA")) {
                String[] parts = msg.split(" ");
                int value = Integer.parseInt(parts[1]);
                int count = Integer.parseInt(parts[2]);
                ownedFreq.put(value, ownedFreq.getOrDefault(value, 0L) + count);
            } else if (msg.equals("DONE")) {
                done++;
            }
        }

        if (ownedFreq.isEmpty()) {
            return null;
        }

        // Find local mode among owned values (smaller value wins ties)
        int bestValue = Integer.MAX_VALUE;
        long bestCount = 0;
        for (Map.Entry<Integer, Long> entry : ownedFreq.entrySet()) {
            int value = entry.getKey();
            long count = entry.getValue();
            if (count > bestCount || (count == bestCount && value < bestValue)) {
                bestValue = value;
                bestCount = count;
            }
        }

        return new long[] {bestValue, bestCount};
    }

    public void reportLocal(long[] localMode) {
        if (localMode != null) {
            cluster.sendAsyncMessage(0, "DATA " + (int) localMode[0] + " " + (int) localMode[1]);
        }
        cluster.sendAsyncMessage(0, "DONE");
    }

    public int gatherGlobal(long[] myLocalMode) {
        int bestValue = Integer.MAX_VALUE;
        long bestCount = 0;

        if (myLocalMode != null) {
            bestValue = (int) myLocalMode[0];
            bestCount = myLocalMode[1];
        }

        // Drain all messages sent to worker 0 during the gathering stage
        int done = 0;
        while (done < k - 1) {
            String msg = cluster.receive(workerId);
            if (msg.startsWith("DATA")) {
                String[] parts = msg.split(" ");
                int value = Integer.parseInt(parts[1]);
                long count = Long.parseLong(parts[2]);
                if (count > bestCount || (count == bestCount && value < bestValue)) {
                    bestValue = value;
                    bestCount = count;
                }
            } else if (msg.equals("DONE")) {
                done++;
            }
        }

        return bestValue;
    }
}

public class Cluster {
    private final Map<Integer, List<String>> mailboxes;
    private final Map<Integer, Integer> readIndices;

    private final int k;
    private final List<List<Integer>> shards;
    private final Worker[] workers;

    public Cluster(List<Integer> data, int k) {
        this.k = k;

        this.shards = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            shards.add(new ArrayList<>());
        }

        // Distribute data evenly across workers
        int totalSize = data.size();
        int baseSize = totalSize / k;
        int remainder = totalSize % k;

        int index = 0;
        for (int w = 0; w < k; w++) {
            int chunkSize = baseSize + (w < remainder ? 1 : 0);
            for (int j = 0; j < chunkSize; j++) {
                shards.get(w).add(data.get(index));
                index++;
            }
        }

        this.mailboxes = new HashMap<>();
        this.readIndices = new HashMap<>();
        for (int i = 0; i < k; i++) {
            mailboxes.put(i, new ArrayList<>());
            readIndices.put(i, 0);
        }

        this.workers = new Worker[k];
        for (int i = 0; i < k; i++) {
            workers[i] = new Worker(i, k, shards.get(i), this);
        }
    }

    public void sendAsyncMessage(int targetWorkerId, String payload) {
        mailboxes.get(targetWorkerId).add(payload);
    }

    public String receive(int workerId) {
        List<String> myMailbox = mailboxes.get(workerId);
        int idx = readIndices.get(workerId);
        if (idx < myMailbox.size()) {
            readIndices.put(workerId, idx + 1);
            return myMailbox.get(idx);
        }

        return "";
    }

    public int findMode() {
        // All workers scatter local frequencies to value owners
        for (int i = 0; i < k; i++) {
            workers[i].scatterFreq();
        }

        // All workers aggregate counts for their owned values
        long[][] localModes = new long[k][];
        for (int i = 0; i < k; i++) {
            localModes[i] = workers[i].aggregateFreq();
        }

        // Non-zero workers report their local mode to worker 0
        for (int i = 1; i < k; i++) {
            workers[i].reportLocal(localModes[i]);
        }

        // Worker 0 gathers and returns the global mode
        return workers[0].gatherGlobal(localModes[0]);
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        List<Integer> data = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 4, 4, 4);
        Cluster cluster = new Cluster(data, 3);
        System.out.println(cluster.findMode()); // Expected: 4
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        List<Integer> data = Arrays.asList(1, 2, 3, 1, 2, 3);
        Cluster cluster = new Cluster(data, 2);
        System.out.println(cluster.findMode()); // Expected: 1
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        List<Integer> data = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            data.add(7);
        }
        for (int i = 0; i < 50; i++) {
            data.add(3);
        }
        for (int i = 0; i < 30; i++) {
            data.add(11);
        }
        for (int i = 0; i < 20; i++) {
            data.add(5);
        }
        Cluster cluster = new Cluster(data, 10);
        System.out.println(cluster.findMode()); // Expected: 7
    }
}
