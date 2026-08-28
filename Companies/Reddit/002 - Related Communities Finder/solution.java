import java.util.*;
import java.math.*;

public class Solution {
    public List<String> getRelatedCommunities(List<List<String>> communityToFollowers,
            List<List<String>> followerToCommunities, int communityIdx) {
        if (communityIdx < 0 || communityIdx >= communityToFollowers.size()) {
            return new ArrayList<>();
        }

        List<String> followers = communityToFollowers.get(communityIdx);
        if (followers == null || followers.isEmpty()) {
            return new ArrayList<>();
        }

        Set<String> relatedSet = new HashSet<>();
        String communityId = "C" + communityIdx;

        // For each follower, find all communities they follow
        for (String follower : followers) {
            int followerIdx = followerIdToIndex(follower);
            if (followerIdx >= 0 && followerIdx < followerToCommunities.size()) {
                List<String> communities = followerToCommunities.get(followerIdx);
                if (communities != null) {
                    for (String community : communities) {
                        if (!community.equals(communityId)) {
                            relatedSet.add(community);
                        }
                    }
                }
            }
        }

        return new ArrayList<>(relatedSet);
    }

    private int followerIdToIndex(String followerId) {
        return Integer.parseInt(followerId.substring(1));
    }
}
