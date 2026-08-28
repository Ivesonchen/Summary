import java.util.*;
import java.math.*;

class Policy {
    int capacity;
    int refillAmount;
    int refillInterval;

    Policy(int capacity, int refillAmount, int refillInterval) {
        this.capacity = capacity;
        this.refillAmount = refillAmount;
        this.refillInterval = refillInterval;
    }
}

class State {
    int tokens;
    int lastRefillTs;

    State(int tokens, int lastRefillTs) {
        this.tokens = tokens;
        this.lastRefillTs = lastRefillTs;
    }
}

public class TokenLimiter {
    private Map<String, Policy> policies;
    private Map<String, State> buckets;

    public TokenLimiter(List<List<String>> policyInput) {
        policies = new HashMap<>();
        buckets = new HashMap<>();

        for (List<String> policy : policyInput) {
            String name = policy.get(0);
            int capacity = Integer.parseInt(policy.get(1));
            int refillAmount = Integer.parseInt(policy.get(2));
            int refillInterval = Integer.parseInt(policy.get(3));

            policies.put(name, new Policy(capacity, refillAmount, refillInterval));
            buckets.put(name, new State(capacity, -1));
        }
    }

    public boolean allowRequest(String userName, int tokens, int timestamp) {
        if (!policies.containsKey(userName)) {
            return false;
        }

        Policy policy = policies.get(userName);
        State bucket = buckets.get(userName);

        if (bucket.lastRefillTs == -1) {
            bucket.lastRefillTs = timestamp;
        }

        // Refill: keep remainder by advancing only by steps * interval.
        int elapsedTime = timestamp - bucket.lastRefillTs;
        int refillSteps = elapsedTime / policy.refillInterval;
        if (refillSteps > 0) {
            int tokensToAdd = refillSteps * policy.refillAmount;
            bucket.tokens = Math.min(bucket.tokens + tokensToAdd, policy.capacity);
            bucket.lastRefillTs = bucket.lastRefillTs + refillSteps * policy.refillInterval;
        }

        if (bucket.tokens >= tokens) {
            bucket.tokens = bucket.tokens - tokens;
            return true;
        }

        return false;
    }
}
