import java.util.*;

class Solution {

    public int[] diskQuery(char[] arr, int[] treeFrom, int[] treeTo, int[] queries) {
        int n = arr.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < treeFrom.length; i++) {
            adj.get(treeFrom[i]).add(treeTo[i]);
            adj.get(treeTo[i]).add(treeFrom[i]);
        }

        int[] prefixMask = new int[n];
        int[] nodeAnswer = new int[n];
        Map<Integer, Integer> maskCount = new HashMap<>();
        maskCount.put(0, 1);

        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{0, -1, 0});

        while (!stack.isEmpty()) {
            int[] frame = stack.pop();
            int node = frame[0];
            int parent = frame[1];
            int state = frame[2];

            if (state == 0) {
                int currentMask = (parent == -1 ? 0 : prefixMask[parent]) ^ (1 << (arr[node] - 'a'));
                prefixMask[node] = currentMask;

                int validCount = maskCount.getOrDefault(currentMask, 0);
                for (int bit = 0; bit < 26; bit++) {
                    validCount += maskCount.getOrDefault(currentMask ^ (1 << bit), 0);
                }
                nodeAnswer[node] = validCount;

                maskCount.put(currentMask, maskCount.getOrDefault(currentMask, 0) + 1);
                stack.push(new int[]{node, parent, 1});

                List<Integer> neighbors = adj.get(node);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    int neighbor = neighbors.get(i);
                    if (neighbor != parent) {
                        stack.push(new int[]{neighbor, node, 0});
                    }
                }
            } else {
                int currentMask = prefixMask[node];
                int remaining = maskCount.get(currentMask) - 1;
                if (remaining == 0) {
                    maskCount.remove(currentMask);
                } else {
                    maskCount.put(currentMask, remaining);
                }
            }
        }

        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            result[i] = nodeAnswer[queries[i]];
        }

        return result;
    }
}
