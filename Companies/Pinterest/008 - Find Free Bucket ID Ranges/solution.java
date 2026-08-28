import java.util.*;

class Solution {
    private static final int MIN_ID = 0;
    private static final int MAX_ID = 999;

    public List<List<Integer>> findUnallocatedRanges(List<List<String>> bucketRanges) {
        boolean[] allocated = new boolean[MAX_ID + 1];
        for (List<String> bucketRange : bucketRanges) {
            int startId = Integer.parseInt(bucketRange.get(1));
            int endId = Integer.parseInt(bucketRange.get(2));
            for (int id = startId; id <= endId; id++) {
                allocated[id] = true;
            }
        }

        List<List<Integer>> unallocatedRanges = new ArrayList<>();
        int id = MIN_ID;
        while (id <= MAX_ID) {
            if (allocated[id]) {
                id++;
                continue;
            }

            int startId = id;
            while (id <= MAX_ID && !allocated[id]) {
                id++;
            }
            unallocatedRanges.add(Arrays.asList(startId, id - 1));
        }

        return unallocatedRanges;
    }
}
