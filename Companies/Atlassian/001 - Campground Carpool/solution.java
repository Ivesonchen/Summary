import java.util.*;
import java.math.*;

class PersonPickup {
    String name;
    int pickupTime;

    PersonPickup(String name, int pickupTime) {
        this.name = name;
        this.pickupTime = pickupTime;
    }
}

public class Solution {
    public List<List<String>> carpool(String[][] roads, String[] starts, String[][] people) {
        // For every origin store its successor and travel time 
        Map<String, String> next = new HashMap<>();
        Map<String, Integer> travel = new HashMap<>();
        for (String[] r : roads) {
            next.put(r[0], r[1]);
            travel.put(r[0], Integer.parseInt(r[2]));
        }

        List<Map<String, Integer>> arrivalTimes = new ArrayList<>();
        for (int car = 0; car < 2; car++) {
            Map<String, Integer> times = new HashMap<>();
            String loc = starts[car];
            int t = 0;
            times.put(loc, t); // starting point

            while (next.containsKey(loc)) { // walk the chain
                t += travel.get(loc);
                loc = next.get(loc);
                times.put(loc, t);
            }
            arrivalTimes.add(times);
        }

        // Collect people with their pickup times for each car 
        List<List<PersonPickup>> carPickups = new ArrayList<>();
        carPickups.add(new ArrayList<>()); // car 0
        carPickups.add(new ArrayList<>()); // car 1

        for (String[] p : people) {
            String name = p[0], home = p[1];

            Integer t0 = arrivalTimes.get(0).get(home);
            Integer t1 = arrivalTimes.get(1).get(home);

            if (t0 == null && t1 == null)
                continue;

            if (t1 == null || (t0 != null && t0 <= t1)) {
                carPickups.get(0).add(new PersonPickup(name, t0));
            } else {
                carPickups.get(1).add(new PersonPickup(name, t1));
            }
        }

        // Sort by pickup time and extract names 
        List<List<String>> result = new ArrayList<>();
        for (int car = 0; car < 2; car++) {
            carPickups.get(car).sort((a, b) -> Integer.compare(a.pickupTime, b.pickupTime));
            List<String> names = new ArrayList<>();
            for (PersonPickup pickup : carPickups.get(car)) {
                names.add(pickup.name);
            }
            result.add(names);
        }

        return result;
    }
}
