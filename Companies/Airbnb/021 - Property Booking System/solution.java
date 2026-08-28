import java.util.*;
import java.math.*;

class Property {
    String id;
    int capacity;

    Property(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
    }
}

class BookingSystem {
    private Map<String, List<Property>> map;

    public BookingSystem(String[][] properties) {
        map = new HashMap<>();

        for (String[] prop : properties) {
            String id = prop[0];
            String neighborhood = prop[1];
            int capacity = Integer.parseInt(prop[2]);

            map.putIfAbsent(neighborhood, new ArrayList<>());
            map.get(neighborhood).add(new Property(id, capacity));
        }

        // Sort all property lists by capacity descending
        for (List<Property> propertyList : map.values()) {
            propertyList.sort((a, b) -> Integer.compare(b.capacity, a.capacity));
        }
    }

    public List<String> book(String neighborhood, int groupSize) {
        List<Property> properties = map.get(neighborhood);
        if (properties == null || properties.isEmpty()) {
            return new ArrayList<>();
        }

        List<Property> bestCombination = new ArrayList<>();
        int[] bestCapacity = {Integer.MAX_VALUE}; // Use array to allow modification in recursion
        List<Property> currentCombination = new ArrayList<>();

        // Backtracking with prune
        dfs(properties, 0, currentCombination, bestCombination, bestCapacity, groupSize);

        if (bestCombination.isEmpty()) {
            return new ArrayList<>();
        }

        List<String> result = new ArrayList<>();
        for (Property prop : bestCombination) {
            result.add(prop.id);
        }

        return result;
    }

    private void dfs(List<Property> properties, int idx, List<Property> current, List<Property> bestCombination, int[] bestCapacity, int groupSize) {
        int currentCapacity = 0;
        for (Property prop : current) {
            currentCapacity += prop.capacity;
        }

        // If current combination meets requirements, try to update best
        if (currentCapacity >= groupSize) {
            // Update if new combination is better
            if (bestCombination.isEmpty() || currentCapacity < bestCapacity[0] || (currentCapacity == bestCapacity[0] && current.size() < bestCombination.size())) {
                bestCombination.clear();
                bestCombination.addAll(current);
                bestCapacity[0] = currentCapacity;
            }
            return;
        }

        if (currentCapacity >= bestCapacity[0]) {
            return;
        }

        for (int i = idx; i < properties.size(); i++) {
            current.add(properties.get(i));
            dfs(properties, i + 1, current, bestCombination, bestCapacity, groupSize);
            current.remove(current.size() - 1);
        }
    }
}
