import java.util.*;

class Solution {
    public int minOperations(int[] arr) {
        // compress consecutive duplicates
        List<Integer> seq = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (i == 0 || arr[i] != arr[i - 1]) {
                seq.add(arr[i]);
            }
        }

        int n = seq.size();
        Set<Integer> valSet = new HashSet<>(seq);
        List<Integer> vals = new ArrayList<>(valSet);
        int D = vals.size();

        // map each distinct value to a union-find index
        Map<Integer, Integer> valIdx = new HashMap<>();
        for (int i = 0; i < D; i++) {
            valIdx.put(vals.get(i), i);
        }

        int[] parent = new int[D];
        for (int i = 0; i < D; i++) {
            parent[i] = i;
        }

        // union each value with every distinct value between its consecutive occurrences
        Map<Integer, Integer> lastSeen = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int v = seq.get(i);
            if (lastSeen.containsKey(v)) {
                int prev = lastSeen.get(v);
                for (int j = prev + 1; j < i; j++) {
                    union(parent, valIdx.get(v), valIdx.get(seq.get(j)));
                }
            }
            lastSeen.put(v, i);
        }

        Set<Integer> roots = new HashSet<>();
        for (int i = 0; i < D; i++) {
            roots.add(find(parent, i));
        }

        return D - roots.size();
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int a, int b) {
        int ra = find(parent, a);
        int rb = find(parent, b);
        if (ra != rb) {
            parent[ra] = rb;
        }
    }
}
