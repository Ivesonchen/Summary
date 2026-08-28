import java.util.*;

public class Solution {
    public boolean isValidHand(List<String> hand) {
        if (hand.size() != 5) {
            return false;
        }

        List<Integer> ranks = new ArrayList<>();
        List<String> suits = new ArrayList<>();

        for (String card : hand) {
            String[] parts = card.split(" of ");
            ranks.add(getRankValue(parts[0]));
            suits.add(parts[1]);
        }

        // Check patterns
        boolean isFlush = checkFlush(suits);
        boolean isStraight = checkStraight(ranks);
        Map<Integer, Integer> rankCount = getRankCount(ranks);

        // Straight
        if (isStraight) {
            // If it's a straight, check if it's also a special flush case
            if (isFlush) {
                // Royal Flush: flush + straight with Ace and 10
                if (ranks.contains(14) && ranks.contains(10)) {
                    return true;
                }
                // Straight Flush: flush + straight
                return true;
            }
            return true;
        }

        // Flush
        if (isFlush) {
            return true;
        }

        // Full House
        if (rankCount.containsValue(3) && rankCount.containsValue(2)) {
            return true;
        }

        // Four of a Kind
        if (rankCount.containsValue(4)) {
            return true;
        }

        return false;
    }

    private int getRankValue(String rank) {
        switch (rank) {
        case "A":
            return 14;
        case "K":
            return 13;
        case "Q":
            return 12;
        case "J":
            return 11;
        default:
            return Integer.parseInt(rank);
        }
    }

    private boolean checkFlush(List<String> suits) {
        String firstSuit = suits.get(0);
        for (String suit : suits) {
            if (!suit.equals(firstSuit)) {
                return false;
            }
        }
        return true;
    }

    private boolean checkStraight(List<Integer> ranks) {
        List<Integer> sorted = new ArrayList<>(ranks);
        Collections.sort(sorted);

        // Check normal consecutive sequence
        boolean isConsecutive = true;
        for (int i = 1; i < sorted.size(); i++) {
            if (sorted.get(i) != sorted.get(i - 1) + 1) {
                isConsecutive = false;
                break;
            }
        }

        if (isConsecutive) {
            return true;
        }

        // Check for A-2-3-4-5 (wheel straight)
        if (sorted.equals(Arrays.asList(2, 3, 4, 5, 14))) {
            return true;
        }

        return false;
    }

    private Map<Integer, Integer> getRankCount(List<Integer> ranks) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int rank : ranks) {
            if (!count.containsKey(rank)) {
                count.put(rank, 0);
            }
            count.put(rank, count.get(rank) + 1);
        }
        return count;
    }
}
