import java.util.*;
import java.math.*;

class Solution {
    private Set<Integer> usedDigits;
    private int count;
    private int[] letters;
    
    private void backtrack(int position) {
        // All positions filled, count a valid solution
        if (position == 9) {
            count++;
            return;
        }

        for (int digit = 1; digit <= 9; digit++) {
            if (!usedDigits.contains(digit)) {
                letters[position] = digit;
                usedDigits.add(digit);

                boolean validSoFar = true;

                // Prune early using partial column arithmetic
                if (position == 5) {
                    int iCalc = (letters[2] + letters[5]) % 10;
                    if (iCalc == 0 || usedDigits.contains(iCalc)) {
                        validSoFar = false;
                    }
                }

                if (position == 7 && validSoFar) {
                    int carry1 = (letters[2] + letters[5]) / 10;
                    int hCalc = (letters[1] + letters[4] + carry1) % 10;
                    if (hCalc == 0 || hCalc != letters[7]) {
                        validSoFar = false;
                    }
                }

                // Final full sum validation
                if (position == 8 && validSoFar) {
                    if ((letters[2] + letters[5]) % 10 != letters[8]) {
                        validSoFar = false;
                    } else {
                        int carry1 = (letters[2] + letters[5]) / 10;
                        int carry2 = (letters[1] + letters[4] + carry1) / 10;
                        int gCalc = letters[0] + letters[3] + carry2;
                        if (gCalc != letters[6] || gCalc >= 10) {
                            validSoFar = false;
                        }
                    }
                }

                if (validSoFar) {
                    backtrack(position + 1);
                }

                usedDigits.remove(digit);
            }
        }
    }

    public int pandigitalSum() {
        usedDigits = new HashSet<>();
        count = 0;
        letters = new int[9];
        backtrack(0);
        return count;
    }
}
