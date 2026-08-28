import java.util.*;
import java.math.*;

class Request {
    String serverId;
    int payloadSize;
    String clientId;
    int hour;

    Request(String serverId, int payloadSize, String clientId, int hour) {
        this.serverId = serverId;
        this.payloadSize = payloadSize;
        this.clientId = clientId;
        this.hour = hour;
    }
}

class LoadRule {
    int minPayloadSize;
    int cpuMultiplier;
    int memoryOverhead;
    int bandwidthPenalty;

    LoadRule(int minPayloadSize, int cpuMultiplier, int memoryOverhead, int bandwidthPenalty) {
        this.minPayloadSize = minPayloadSize;
        this.cpuMultiplier = cpuMultiplier;
        this.memoryOverhead = memoryOverhead;
        this.bandwidthPenalty = bandwidthPenalty;
    }
}

class Solution {
    public List<String> serverLoadScoreCheck(List<String> requestsList, List<String> rulesList,
            List<String> serversList) {
        int n = requestsList.size();

        Request[] requests = new Request[n];
        LoadRule[] rules = new LoadRule[n];
        for (int i = 0; i < n; i = i + 1) {
            String[] requestParts = requestsList.get(i).split(",");
            requests[i] = new Request(requestParts[0], Integer.parseInt(requestParts[1]),
                    requestParts[2], Integer.parseInt(requestParts[3]));

            String[] ruleParts = rulesList.get(i).split(",");
            rules[i] = new LoadRule(Integer.parseInt(ruleParts[0]), Integer.parseInt(ruleParts[1]),
                    Integer.parseInt(ruleParts[2]), Integer.parseInt(ruleParts[3]));
        }

        // Initialize server scores
        Map<String, Long> scores = new TreeMap<>();
        for (String server : serversList) {
            String[] parts = server.split(",");
            String serverId = parts[0];
            long baseScore = Long.parseLong(parts[1]);
            scores.put(serverId, baseScore);
        }

        // Heavy Payload Multiplication (payloadSize > minPayloadSize)
        for (int i = 0; i < n; i = i + 1) {
            Request r = requests[i];
            LoadRule rule = rules[i];
            if (r.payloadSize > rule.minPayloadSize) {
                long curScore = scores.get(r.serverId);
                scores.put(r.serverId, curScore * rule.cpuMultiplier);
            }
        }

        // Sticky Session Overhead (3+ requests per server-client pair)
        Map<String, Integer> overheadCount = new HashMap<>();
        Map<String, Long> overheadPending = new HashMap<>();

        for (int i = 0; i < n; i = i + 1) {
            Request req = requests[i];
            LoadRule rule = rules[i];
            String key = req.serverId + ":" + req.clientId;

            int count = 0;
            if (overheadCount.containsKey(key)) {
                count = overheadCount.get(key);
            }
            count = count + 1;
            overheadCount.put(key, count);

            if (count < 3) {
                // Accumulate pending memory overheads
                long pending = 0;
                if (overheadPending.containsKey(key)) {
                    pending = overheadPending.get(key);
                }
                pending = pending + rule.memoryOverhead;
                overheadPending.put(key, pending);
            } else if (count == 3) {
                // Apply retroactively: pending sum + current
                long pending = 0;
                if (overheadPending.containsKey(key)) {
                    pending = overheadPending.get(key);
                }

                long total = pending + rule.memoryOverhead;
                long curScore = scores.get(req.serverId);
                scores.put(req.serverId, curScore + total);
            } else {
                // Apply only current request
                long curScore = scores.get(req.serverId);
                scores.put(req.serverId, curScore + rule.memoryOverhead);
            }
        }

        // Traffic Burst Adjustment
        Map<String, Integer> burstCount = new HashMap<>();
        Map<String, Long> burstPending = new HashMap<>();

        for (int i = 0; i < n; i = i + 1) {
            Request req = requests[i];
            LoadRule rule = rules[i];
            String key = req.serverId + ":" + req.clientId + ":" + req.hour;

            int count = 0;
            if (burstCount.containsKey(key)) {
                count = burstCount.get(key);
            }
            count = count + 1;
            burstCount.put(key, count);

            // Determine penalty effect based on hour
            int effect = getTrafficAdjustmentEffect(req.hour);
            if (effect == 0) {
                continue;
            }

            long adjustmentValue = rule.bandwidthPenalty * effect;

            if (count < 3) {
                // Accumulate pending adjustments
                long pending = 0;
                if (burstPending.containsKey(key)) {
                    pending = burstPending.get(key);
                }
                pending = pending + adjustmentValue;
                burstPending.put(key, pending);
            } else if (count == 3) {
                // Apply pending sum + current
                long pending = 0;
                if (burstPending.containsKey(key)) {
                    pending = burstPending.get(key);
                }

                long total = pending + adjustmentValue;
                long curScore = scores.get(req.serverId);
                scores.put(req.serverId, curScore + total);
            } else {
                // Apply only current request
                long curScore = scores.get(req.serverId);
                scores.put(req.serverId, curScore + adjustmentValue);
            }
        }

        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Long> entry : scores.entrySet()) {
            result.add(entry.getKey() + "," + entry.getValue());
        }
        return result;
    }

    // Returns: 1 for add penalty (peak), -1 for subtract penalty (off-peak), 0 for no-op
    private int getTrafficAdjustmentEffect(int hour) {
        if (hour >= 12 && hour <= 17) {
            return 1;
        } else if ((hour >= 9 && hour <= 11) || (hour >= 18 && hour <= 21)) {
            return -1;
        }
        return 0;
    }
}
