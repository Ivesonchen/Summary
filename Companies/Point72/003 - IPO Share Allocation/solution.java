import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> getResults(List<List<Integer>> bids, int totalShares) {
        Map<Integer, Integer> userAllocations = new HashMap<>();
        Set<Integer> allUsers = new HashSet<>();

        for (List<Integer> bid : bids) {
            int userId = bid.get(0);
            allUsers.add(userId);
            if (!userAllocations.containsKey(userId)) {
                userAllocations.put(userId, 0);
            }
        }

        // Process by highest price first; within same price, round-robin by timestamp.
        bids.sort((a, b) -> Integer.compare(b.get(2), a.get(2)));

        int i = 0;
        int n = bids.size();
        int remainingShares = totalShares;

        while (i < n && remainingShares > 0) {
            int currentPrice = bids.get(i).get(2);
            List<List<Integer>> group = new ArrayList<>();
            while (i < n && bids.get(i).get(2) == currentPrice) {
                group.add(new ArrayList<>(bids.get(i)));
                i++;
            }

            group.sort((a, b) -> Integer.compare(a.get(3), b.get(3)));

            if (group.size() == 1) {
                List<Integer> bid = group.get(0);
                int userId = bid.get(0);
                int requested = bid.get(1);
                int allocate = Math.min(remainingShares, requested);
                userAllocations.put(userId, userAllocations.get(userId) + allocate);
                remainingShares -= allocate;
            } else {
                // Round-robin: bulk cycles then partial pass when shares < bidders.
                while (remainingShares > 0 && group.size() > 0) {
                    int minReq = group.get(0).get(1);
                    for (List<Integer> b : group) {
                        if (b.get(1) < minReq) {
                            minReq = b.get(1);
                        }
                    }

                    int count = group.size();
                    int cycles = remainingShares / count;
                    int runCycles = Math.min(cycles, minReq);

                    if (runCycles > 0) {
                        for (List<Integer> b : group) {
                            b.set(1, b.get(1) - runCycles);
                            userAllocations.put(b.get(0), userAllocations.get(b.get(0)) + runCycles);
                        }
                        remainingShares -= runCycles * count;
                    }

                    if (runCycles == 0) {
                        for (int j = 0; j < group.size(); j++) {
                            if (remainingShares == 0) {
                                break;
                            }
                            List<Integer> bid = group.get(j);
                            if (bid.get(1) > 0) {
                                bid.set(1, bid.get(1) - 1);
                                userAllocations.put(bid.get(0), userAllocations.get(bid.get(0)) + 1);
                                remainingShares -= 1;
                            }
                        }
                    }

                    List<List<Integer>> activeGroup = new ArrayList<>();
                    for (List<Integer> b : group) {
                        if (b.get(1) > 0) {
                            activeGroup.add(b);
                        }
                    }
                    group = activeGroup;
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int userId : allUsers) {
            if (userAllocations.get(userId) == 0) {
                result.add(userId);
            }
        }
        
        Collections.sort(result);
        return result;
    }
}
