public class Solution {
    public int splitWords(String text, int maxWidth) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String[] words = text.split("\\s+");
        int lines = 1; 
        int currLen = 0;

        for (String w : words) {
            int wl = w.length();
            
            if (currLen == 0) {
                // start of a fresh line
                currLen = wl;
            } else if (currLen + 1 + wl <= maxWidth) {
                // can fit with a preceding space
                currLen += 1 + wl;
            } else {
                // move to next line
                lines++;
                currLen = wl;
            }
        }

        return lines;
    }
}
