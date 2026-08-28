import java.util.*;

public class SocialNetwork {
    // Each directed edge is encoded as "followerId,followeeId".
    private Map<String, List<Integer>> edgeSnaps;
    private Map<String, List<Boolean>> edgeVals;
    private int nextSnapId;

    public SocialNetwork() {
            edgeSnaps = new HashMap<>();
            edgeVals = new HashMap<>();
            nextSnapId = 0;
        }

    public void follow(int followerId, int followeeId) {
        recordChange(followerId, followeeId, true);
    }

    public void unfollow(int followerId, int followeeId) {
        recordChange(followerId, followeeId, false);
    }

    public int createSnapshot() {
        int snapId = nextSnapId;
        nextSnapId = nextSnapId + 1;
        return snapId;
    }

    public boolean isFollowing(int followerId, int followeeId, int snapId) {
        String key = edgeKey(followerId, followeeId);

        if (!edgeSnaps.containsKey(key)) {
            return false;
        }

        List<Integer> snaps = edgeSnaps.get(key);

        // Binary search for the rightmost version
        int lo = 0;
        int hi = snaps.size() - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (snaps.get(mid) <= snapId) {
                found = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        if (found == -1) {
            return false;
        }
        List<Boolean> vals = edgeVals.get(key);
        return vals.get(found);
    }

    private String edgeKey(int followerId, int followeeId) {
        return followerId + "," + followeeId;
    }

    private void recordChange(int followerId, int followeeId, boolean isFollowing) {
        String key = edgeKey(followerId, followeeId);

        if (!edgeSnaps.containsKey(key)) {
            edgeSnaps.put(key, new ArrayList<>());
            edgeVals.put(key, new ArrayList<>());
        }

        List<Integer> snaps = edgeSnaps.get(key);
        List<Boolean> vals = edgeVals.get(key);

        // If the last recorded change is already in the current working version,
        // overwrite it so only the final state within this version is kept.
        if (!snaps.isEmpty() && snaps.get(snaps.size() - 1) == nextSnapId) {
            vals.set(vals.size() - 1, isFollowing);
        } else {
            snaps.add(nextSnapId);
            vals.add(isFollowing);
        }

    }
}
