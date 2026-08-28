import java.util.*;

class TokenEntry {
    int id;
    int origIdx;
    TokenEntry prev;
    TokenEntry next;
    boolean active;

    TokenEntry(int id, int origIdx) {
        this.id = id;
        this.origIdx = origIdx;
        this.active = true;
    }
}

class Solution {

    private int pairBase;

    public int[] tokenize(String text, String[] tokenAlphabet) {
        pairBase = tokenAlphabet.length;

        Map<String, Integer> tokenToId = new HashMap<>();
        for (int i = 0; i < tokenAlphabet.length; i++) {
            tokenToId.put(tokenAlphabet[i], i);
        }

        int K = 0;
        while (K < tokenAlphabet.length && tokenAlphabet[K].length() == 1) {
            K++;
        }

        // A split is valid only if both halves exist at indices < i
        Map<Long, Integer> pairToTokenId = new HashMap<>();
        for (int i = K; i < tokenAlphabet.length; i++) {
            String token = tokenAlphabet[i];
            for (int j = 1; j < token.length(); j++) {
                String leftStr = token.substring(0, j);
                String rightStr = token.substring(j);
                Integer leftId = tokenToId.get(leftStr);
                Integer rightId = tokenToId.get(rightStr);
                if (leftId != null && rightId != null && leftId < i && rightId < i) {
                    pairToTokenId.put(encodeKey(leftId, rightId), i);
                }
            }
        }

        int n = text.length();
        TokenEntry[] nodes = new TokenEntry[n];
        for (int i = 0; i < n; i++) {
            int charId = tokenToId.get(String.valueOf(text.charAt(i)));
            nodes[i] = new TokenEntry(charId, i);
        }
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                nodes[i].prev = nodes[i - 1];
            }
            if (i < n - 1) {
                nodes[i].next = nodes[i + 1];
            }
        }

        // Event: { targetTokenIdx, leftNodeOrigIdx }
        // Secondary sort by position enforces left-to-right within each token's pass
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        for (int i = 0; i < n - 1; i++) {
            Integer tokenIdx = pairToTokenId.get(encodeKey(nodes[i].id, nodes[i + 1].id));
            if (tokenIdx != null) {
                heap.offer(new int[] {tokenIdx, i});
            }
        }

        while (!heap.isEmpty()) {
            int[] event = heap.poll();
            int targetIdx = event[0];
            TokenEntry leftNode = nodes[event[1]];

            // Skip if node was merged away, neighbor gone, or pair reassigned
            if (!leftNode.active) {
                continue;
            }
            TokenEntry rightNode = leftNode.next;
            if (rightNode == null || !rightNode.active) {
                continue;
            }
            Integer mapped = pairToTokenId.get(encodeKey(leftNode.id, rightNode.id));
            if (mapped == null || mapped != targetIdx) {
                continue;
            }

            leftNode.id = targetIdx;
            leftNode.next = rightNode.next;
            if (rightNode.next != null) {
                rightNode.next.prev = leftNode;
            }
            rightNode.active = false;

            if (leftNode.prev != null) {
                Integer newIdx = pairToTokenId.get(encodeKey(leftNode.prev.id, leftNode.id));
                if (newIdx != null) {
                    heap.offer(new int[] {newIdx, leftNode.prev.origIdx});
                }
            }

            if (leftNode.next != null) {
                Integer newIdx = pairToTokenId.get(encodeKey(leftNode.id, leftNode.next.id));
                if (newIdx != null) {
                    heap.offer(new int[] {newIdx, leftNode.origIdx});
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        TokenEntry curr = nodes[0];
        while (curr != null) {
            result.add(curr.id);
            curr = curr.next;
        }

        int[] arr = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            arr[i] = result.get(i);
        }
        return arr;
    }

    private long encodeKey(int leftId, int rightId) {
        return (long) leftId * pairBase + rightId;
    }
}
