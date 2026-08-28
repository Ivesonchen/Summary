import java.util.*;

class Solution {
    public List<String> processRequests(String[][] requests) {
        // User balances
        Map<String, Integer> balances = new HashMap<>();
        // Pending friend requests by sequence number
        Map<String, String[]> friendRequests = new HashMap<>();
        // Established friendships (stored as "user1-user2")
        Set<String> friendships = new HashSet<>();

        for (String[] requestPair : requests) {
            String sequenceNumber = requestPair[0]; // Extract the sequence number
            String request = requestPair[1]; // Extract the actual request string
            String[] parts = request.split("/");
            String action = parts[1];

            if (action.equals("REGISTER")) {
                String user = parts[2];
                int balance = Integer.parseInt(parts[3]);
                balances.put(user, balance);

            } else if (action.equals("FRIEND_REQUEST")) {
                String from = parts[2];
                String to = parts[3];
                friendRequests.put(sequenceNumber, new String[] {from, to});

            } else if (action.equals("ACCEPT_FRIEND")) {
                String acceptRoute = parts[2];
                String[] users = friendRequests.get(acceptRoute);
                String user1 = users[0];
                String user2 = users[1];
                // Store friendship in sorted order for consistent lookup
                String key = user1.compareTo(user2) < 0 ? user1 + "-" + user2 : user2 + "-" + user1;
                friendships.add(key);

            } else if (action.equals("SEND_MONEY")) {
                String from = parts[2];
                String to = parts[3];
                int amount = Integer.parseInt(parts[4]);

                // Check if they are friends and sender has enough balance
                String key = from.compareTo(to) < 0 ? from + "-" + to : to + "-" + from;
                if (friendships.contains(key) && balances.get(from) >= amount) {
                    balances.put(from, balances.get(from) - amount);
                    balances.put(to, balances.get(to) + amount);
                }
            }
        }

        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : balances.entrySet()) {
            result.add(entry.getKey() + ":" + entry.getValue());
        }
        return result;
    }
}
