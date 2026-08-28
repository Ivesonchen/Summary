import java.util.*;
import java.math.*;

class CacheNode {
    int[] label;
    boolean isEnd;
    Map<Integer, CacheNode> next;

    CacheNode(int[] label) {
        this.label = label;
        this.isEnd = false;
        this.next = new HashMap<>();
    }
}

public class RadixCache {
    private CacheNode root;

    public RadixCache() {
        this.root = new CacheNode(new int[0]);
    }

    public void insert(List<Integer> sequence) {
        if (sequence == null || sequence.isEmpty()) {
            return;
        }

        CacheNode current = root;
        int index = 0;

        while (index < sequence.size()) {
            int firstKey = sequence.get(index);
            CacheNode child = current.next.get(firstKey);

            if (child == null) {
                CacheNode leaf = new CacheNode(getRemainingArray(sequence, index));
                leaf.isEnd = true;
                current.next.put(firstKey, leaf);
                return;
            }

            int lcp = 0; // Longest common prefix
            int remaining = sequence.size() - index;
            while (lcp < child.label.length && lcp < remaining && child.label[lcp] == sequence.get(index + lcp)) {
                lcp = lcp + 1;
            }

            if (lcp == child.label.length) {
                current = child;
                index = index + lcp;
            } else {
                splitNode(current, firstKey, child, lcp, sequence, index);
                return;
            }
        }

        current.isEnd = true;
    }

    // Split node at lcpLen and insert the remaining sequence parts
    private void splitNode(CacheNode parent, int firstKey, CacheNode child, int lcpLen, List<Integer> sequence,
            int seqIndex) {
        int[] oldLabel = child.label;

        int[] commonLabel = Arrays.copyOfRange(oldLabel, 0, lcpLen);
        int[] oldRemainder = Arrays.copyOfRange(oldLabel, lcpLen, oldLabel.length);

        CacheNode split = new CacheNode(commonLabel);
        parent.next.put(firstKey, split);

        child.label = oldRemainder;
        split.next.put(oldRemainder[0], child);

        int newSeqIndex = seqIndex + lcpLen;
        if (newSeqIndex == sequence.size()) {
            split.isEnd = true;
        } else {
            int[] newRemainder = getRemainingArray(sequence, newSeqIndex);
            CacheNode newNode = new CacheNode(newRemainder);
            newNode.isEnd = true;
            split.next.put(newRemainder[0], newNode);
        }
    }

    public boolean exists(List<Integer> sequence) {
        if (sequence == null || sequence.isEmpty()) {
            return false;
        }

        CacheNode current = root;
        int index = 0;

        while (index < sequence.size()) {
            int firstKey = sequence.get(index);

            CacheNode child = current.next.get(firstKey);
            if (child == null) {
                return false;
            }

            // Check if remaining sequence matches child label
            if (sequence.size() - index < child.label.length) {
                return false;
            }
            for (int i = 0; i < child.label.length; i++) {
                if (child.label[i] != sequence.get(index + i)) {
                    return false;
                }
            }

            current = child;
            index = index + child.label.length;
        }

        return current.isEnd;
    }

    private int[] getRemainingArray(List<Integer> sequence, int index) {
        int[] arr = new int[sequence.size() - index];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sequence.get(index + i);
        }
        return arr;
    }
}
