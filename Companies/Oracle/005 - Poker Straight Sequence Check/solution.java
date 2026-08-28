import java.util.*;
import java.math.*;

class Solution {
    public boolean isStraight(String[] cards) {
        int[] values = new int[5];
        for (int i = 0; i < 5; i++) {
            values[i] = mapCard(cards[i], false); // Ace as 1
        }

        if (checkStraight(values)) {
            return true;
        }

        boolean hasAce = false;
        for (String c : cards) {
            if (c.equals("A")) {
                hasAce = true;
            }
        }

        if (hasAce) {
            int[] valuesHighA = new int[5];
            for (int i = 0; i < 5; i++) {
                valuesHighA[i] = mapCard(cards[i], true); // Ace as 14
            }
            if (checkStraight(valuesHighA)) {
                return true;
            }
        }

        return false;
    }

    private int mapCard(String card, boolean aceHigh) {
        if (card.equals("A")) {
            return aceHigh ? 14 : 1;
        }
        if (card.equals("J")) {
            return 11;
        }
        if (card.equals("Q")) {
            return 12;
        }
        if (card.equals("K")) {
            return 13;
        }
        return Integer.parseInt(card);
    }

    private boolean checkStraight(int[] arr) {
        Arrays.sort(arr);
        for (int i = 1; i < 5; i++) {
            int diff = arr[i] - arr[i - 1];
            if (diff != 1) {
                return false;
            }
        }
        return true;
    }
}
