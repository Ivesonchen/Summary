import java.util.*;

class Server {
    long capacity;
    long hits;
    Server(long capacity, long hits) {
        this.capacity = capacity;
        this.hits = hits;
    }
}

class Solution {
    public int bringServersDown(int[] request, int[] health, int k) {
        int n = request.length;
        Server[] servers = new Server[n];

        // Build array of (capacity, requiredHits)
        for (int i = 0; i < n; i++) {
            long hits = (health[i] + k - 1L) / k; // ceil(health[i]/k)
            servers[i] = new Server(request[i], hits);
        }

        // Sort by increasing (hits / capacity) i.e. compare hits_i * cap_j vs hits_j * cap_i
        Arrays.sort(servers, (a, b) -> {
            long lhs = a.hits * b.capacity;
            long rhs = b.hits * a.capacity;
            return Long.compare(lhs, rhs);
        });

        // Accumulate weighted completion times
        long totalRequests = 0;
        long cumHits = 0;
        for (Server s : servers) {
            cumHits += s.hits;
            totalRequests += s.capacity * cumHits;
        }

        // +1 for the final shutdown request
        totalRequests += 1;

        return (int) totalRequests;
    }
}
