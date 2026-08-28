import java.util.*;
import java.math.*;

class Pin {
    int id;
    double score;
    
    public Pin(int id, double score) {
        this.id = id;
        this.score = score;
    }
}

class PinSystem {
    // Store pins by type using maps to priority queues (max heaps)
    private Map<String, PriorityQueue<Pin>> typeToPins;
    // Keep track of all pin IDs to prevent duplicates
    private Set<Integer> existingPinIds;
    
    public PinSystem() {
        typeToPins = new HashMap<>();
        existingPinIds = new HashSet<>();
    }
    
    public boolean addPin(int id, double score, String type) {
        // Check if pin ID already exists
        if (existingPinIds.contains(id)) {
            return false;
        }
        
        if (!typeToPins.containsKey(type)) {
            typeToPins.put(type, new PriorityQueue<>((a, b) -> Double.compare(b.score, a.score)));
        }
        
        typeToPins.get(type).offer(new Pin(id, score));
        existingPinIds.add(id);
        return true;
    }
    
    public List<Integer> getTopK(String type, int k) {
        // If type doesn't exist, return empty list
        if (!typeToPins.containsKey(type)) {
            return new ArrayList<>();
        }

        PriorityQueue<Pin> typeHeap = typeToPins.get(type);

        // Get top k pins
        int resultSize = Math.min(k, typeHeap.size());
        List<Pin> polledPins = new ArrayList<>();

        // Poll the top k pins
        for (int i = 0; i < resultSize; i++) {
            Pin pin = typeHeap.poll();
            polledPins.add(pin);
        }

        // Restore the pins back to the original heap
        List<Integer> result = new ArrayList<>();
        for (Pin pin : polledPins) {
            typeHeap.offer(pin);
            result.add(pin.id);
        }

        return result;
    }
}
