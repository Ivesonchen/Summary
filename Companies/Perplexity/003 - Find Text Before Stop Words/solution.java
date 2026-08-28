import java.util.*;
import java.math.*;

class Solution {
    public String findTextBeforeStop(String text, List<String> stopWords) {
        int earliest = text.length();

        for (String word : stopWords) {
            int pos = text.indexOf(word);
            if (pos != -1 && pos < earliest) {
                earliest = pos;
            }
        }

        return text.substring(0, earliest);
    }
}
