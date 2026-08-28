import java.util.*;
import java.math.*;

class Node {
    String user;
    List<Node> children;

    public Node(String user) {
        this.user = user;
        this.children = new ArrayList<>();
    }

    public void addChild(Node child) {
        children.add(child);
    }
}

class Solution {
    private Map<String, Node> buildGraph(List<String> referrers, List<String> referrals) {
        Map<String, Node> graph = new HashMap<>();
        for (int i = 0; i < referrers.size() && i < referrals.size(); i++) {
            String referee = referrers.get(i);
            String referral = referrals.get(i);

            Node refereeNode = graph.containsKey(referee) ? graph.get(referee) : new Node(referee);
            graph.put(referee, refereeNode);

            Node referralNode = graph.containsKey(referral) ? graph.get(referral) : new Node(referral);
            graph.put(referral, referralNode);

            refereeNode.addChild(referralNode);
        }
        return graph;
    }

    private int traverseGraph(Node node) {
        if (node.children.isEmpty()) {
            return 0;
        }
        int total = 0;
        for (Node child : node.children) {
            total += traverseGraph(child) + 1;
        }
        return total;
    }

    private static class UserCount {
        String user;
        int refCount;
        public UserCount(String user, int refCount) {
            this.user = user;
            this.refCount = refCount;
        }
    }

    public List<String> empRefProgram(List<String> referrers, List<String> referrals) {
        Map<String, Node> graph = buildGraph(referrers, referrals);
        PriorityQueue<UserCount> heap = new PriorityQueue<>(new Comparator<UserCount>() {
            @Override
            public int compare(UserCount a, UserCount b) {
                if (a.refCount != b.refCount) {
                    return Integer.compare(b.refCount, a.refCount);
                } else {
                    return a.user.compareTo(b.user);
                }
            }
        });

        for (Map.Entry<String, Node> entry : graph.entrySet()) {
            int refCount = traverseGraph(entry.getValue());
            heap.offer(new UserCount(entry.getKey(), refCount));
        }

        List<String> top3 = new ArrayList<>();
        while (!heap.isEmpty() && top3.size() < 3) {
            UserCount current = heap.poll();
            if (current.refCount != 0) {
                top3.add(current.user + " " + current.refCount);
            }
        }
        return top3;
    }
}
