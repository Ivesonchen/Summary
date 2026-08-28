import java.util.*;
import java.math.*;

class Solution {
    // Mapping of digits to corresponding letters
    private static final Map<Integer, String> map = new HashMap<>();

    static {
        map.put(1, "ABC");
        map.put(2, "DEF");
        map.put(3, "GHI");
        map.put(4, "JKL");
        map.put(5, "MNO");
        map.put(6, "PQR");
        map.put(7, "ST");
        map.put(8, "UVW");
        map.put(9, "XY");
        map.put(0, "Z");
    }

    public List<String> generateCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return res;
        }

        backtrack(0, new StringBuilder(), digits, res);
        return res;
    }


    private void backtrack(int start, StringBuilder sb, String digits, List<String> res) {
        if (start == digits.length()) {
            res.add(sb.toString());
        }

        for (int i = start; i < digits.length(); i++) {
            if (i == start || digits.charAt(i) == digits.charAt(i - 1)) {
                int digit = Integer.parseInt(digits.substring(i, i + 1)), index = i - start;
                String letters = map.get(digit);
                if (index >= letters.length()) {
                    break;
                }

                sb.append(letters.charAt(index));
                backtrack(i + 1, sb, digits, res);
                sb.setLength(sb.length() - 1);
            } else {
                break;
            }
        }

    }
}
