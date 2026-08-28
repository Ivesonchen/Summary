import java.util.*;

class Solution {
    public String getUserLocation(List<List<String>> flights, int userId, String time) {
        List<List<String>> userFlights = new ArrayList<>();

        for (List<String> flight : flights) {
            int flightUserId = Integer.parseInt(flight.get(4));
            if (flightUserId == userId) {
                userFlights.add(flight);
            }
        }

        if (userFlights.isEmpty()) {
            return "";
        }

        userFlights.sort(Comparator.comparing(f -> f.get(1)));

        List<String> first = userFlights.get(0);
        if (time.compareTo(first.get(1)) < 0) {
            return first.get(0);
        }

        for (int i = 0; i < userFlights.size(); i = i + 1) {
            List<String> flight = userFlights.get(i);
            String depTime = flight.get(1);
            String arrTime = flight.get(3);

            if (time.compareTo(depTime) >= 0 && time.compareTo(arrTime) < 0) {
                return "";
            }

            if (time.compareTo(arrTime) >= 0) {
                if (i == userFlights.size() - 1) {
                    return flight.get(2);
                }
                String nextDep = userFlights.get(i + 1).get(1);
                if (time.compareTo(nextDep) < 0) {
                    return flight.get(2);
                }
            }
        }

        return "";
    }
}
