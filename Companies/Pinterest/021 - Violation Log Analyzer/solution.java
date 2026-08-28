import java.util.*;
import java.math.*;

class ViolationEntry {
    String postId;
    String policy;
    String date;
    
    ViolationEntry(String postId, String policy, String date) {
        this.postId = postId;
        this.policy = policy;
        this.date = date;
    }
}
class ViolationLogAnalyzer {
    // Maps for fast lookups
    private List<ViolationEntry> logsList;
    private Map<String, Set<String>> postPolicyMap;   
    private Map<String, Set<String>> policyPostMap;   
    private Map<String, Set<String>> datePinsMap;     

    public ViolationLogAnalyzer(String[][] logs) {
        logsList = new ArrayList<>();
        postPolicyMap = new HashMap<>();
        policyPostMap = new HashMap<>();
        datePinsMap = new HashMap<>();
        
        for (String[] log : logs) {
            String postId = log[0];
            String policy = log[1];
            String date = log[2];
            ViolationEntry entry = new ViolationEntry(postId, policy, date);
            logsList.add(entry);
            
            // Update mapping from postId to policies
            postPolicyMap.putIfAbsent(postId, new HashSet<>());
            postPolicyMap.get(postId).add(policy);
            
            // Update mapping from policy to postIds
            policyPostMap.putIfAbsent(policy, new HashSet<>());
            policyPostMap.get(policy).add(postId);
            
            // Update mapping from date to postIds
            datePinsMap.putIfAbsent(date, new HashSet<>());
            datePinsMap.get(date).add(postId);
        }
    }

    public int countViolationByPost(String postId) {
        Set<String> policies = postPolicyMap.get(postId);
        return policies == null ? 0 : policies.size();
    }

    public int countByPolicy(String policy) {
        Set<String> posts = policyPostMap.get(policy);
        return posts == null ? 0 : posts.size();
    }

    public int countByDate(String date) {
        Set<String> posts = datePinsMap.get(date);
        return posts == null ? 0 : posts.size();
    }

    public List<String> postsInDateRange(String startDate, String endDate) {
        int lb = lowerBound(startDate);
        int ub = upperBound(endDate);
        Set<String> uniquePosts = new HashSet<>();
        for (int i = lb; i < ub; i++) {
            uniquePosts.add(logsList.get(i).postId);
        }
        List<String> result = new ArrayList<>(uniquePosts);
        return result;
    }

    private int lowerBound(String target) {
        int left = 0, right = logsList.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (logsList.get(mid).date.compareTo(target) < 0) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private int upperBound(String target) {
        int left = 0, right = logsList.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (logsList.get(mid).date.compareTo(target) <= 0) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

}
