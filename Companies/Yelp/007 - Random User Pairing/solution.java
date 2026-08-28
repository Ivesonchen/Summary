import java.util.*;

public class Solution {
    public List<List<String>> randomPairing(String[] users) {
        List<List<String>> result = new ArrayList<>();
        List<String> userList = new ArrayList<>(Arrays.asList(users));
        Random rand = new Random();

        // Keep removing and pairing two random users
        while (userList.size() >= 2) {
            // Pick two distinct random indices
            int i = rand.nextInt(userList.size());
            String first = userList.remove(i);

            int j = rand.nextInt(userList.size());
            String second = userList.remove(j);

            result.add(Arrays.asList(first, second));
        }

        return result;
    }

    // Test cases
    public static void main(String[] args) {
        System.out.println("Test case 1:");
        String[] users1 = {"Mike", "Sarah", "David", "Emma", "Alex"};
        System.out.println((new Solution()).randomPairing(users1));
        System.out.println((new Solution()).randomPairing(users1));
        System.out.println((new Solution()).randomPairing(users1));

        System.out.println("\nTest case 2:");
        String[] users2 = {"Jason", "Sophia", "Ryan", "Olivia", "Chris", "Megan"};
        System.out.println((new Solution()).randomPairing(users2));
        System.out.println((new Solution()).randomPairing(users2));
        System.out.println((new Solution()).randomPairing(users2));
    }
}
