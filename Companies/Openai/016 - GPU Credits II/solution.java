import java.util.*;
import java.math.*;

class Grant {
    int end;
    int amount;

    Grant(int end, int amount) {
        this.end = end;
        this.amount = amount;
    }
}

class ActiveGrant {
    int end;
    int remaining;

    ActiveGrant(int end, int remaining) {
        this.end = end;
        this.remaining = remaining;
    }
}

class CreditSystem {
    private TreeMap<Integer, List<Grant>> grantsByStart;
    private TreeMap<Integer, Integer> usesByTime;

    public CreditSystem() {
        this.grantsByStart = new TreeMap<>();
        this.usesByTime = new TreeMap<>();
    }

    public void grantCredit(String id, int amount, int startTime, int expirationTime) {
        List<Grant> grants = grantsByStart.get(startTime);
        if (grants == null) {
            grants = new ArrayList<>();
            grantsByStart.put(startTime, grants);
        }
        grants.add(new Grant(expirationTime, amount));
    }

    public void subtract(int amount, int timestamp) {
        Integer current = usesByTime.get(timestamp);
        if (current == null) {
            current = 0;
        }
        usesByTime.put(timestamp, current + amount);
    }

    public int getBalance(int timestamp) {
        // Min-heap ordered by expiration time
        PriorityQueue<ActiveGrant> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.end, b.end));

        // Merge-iterate both maps up to timestamp
        Set<Integer> allTimes = new TreeSet<>();
        for (int time : grantsByStart.keySet()) {
            if (time <= timestamp) {
                allTimes.add(time);
            }
        }
        for (int time : usesByTime.keySet()) {
            if (time <= timestamp) {
                allTimes.add(time);
            }
        }

        for (int time : allTimes) {
            // Remove expired grants
            while (!pq.isEmpty() && pq.peek().end <= time) {
                pq.poll();
            }

            // Add grants starting at this time
            List<Grant> startsNow = grantsByStart.get(time);
            if (startsNow != null) {
                for (Grant g : startsNow) {
                    pq.offer(new ActiveGrant(g.end, g.amount));
                }
            }

            // Process subtract at this time
            Integer subtractAmount = usesByTime.get(time);
            if (subtractAmount != null) {
                int need = subtractAmount;
                List<ActiveGrant> temp = new ArrayList<>();

                while (need > 0 && !pq.isEmpty()) {
                    ActiveGrant ag = pq.poll();
                    int take = Math.min(need, ag.remaining);
                    ag.remaining -= take;
                    need -= take;

                    if (ag.remaining > 0) {
                        temp.add(ag);
                    }
                }

                // Put back grants with remaining credits
                for (ActiveGrant ag : temp) {
                    pq.offer(ag);
                }

                if (need > 0) {
                    return -1;
                }
            }
        }

        int total = 0;

        // Remove grants expired at timestamp
        while (!pq.isEmpty() && pq.peek().end <= timestamp) {
            pq.poll();
        }

        while (!pq.isEmpty()) {
            total += pq.poll().remaining;
        }

        return total;
    }
}
