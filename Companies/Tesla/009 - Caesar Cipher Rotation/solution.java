public class Solution {
    public String encrypt(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            // Shift by 4 positions with circular wrapping
            int shifted = ((c - 'A') + 4) % 26;
            result.append((char)('A' + shifted));
        }

        return result.toString();
    }
}
