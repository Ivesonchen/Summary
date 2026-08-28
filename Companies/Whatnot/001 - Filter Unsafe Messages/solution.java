import java.util.*;

class Solution {
    public List<List<String>> filterMessagesByWords(List<List<String>> messages, List<String> unsafeWords) {
        Set<String> unsafe = new HashSet<>();
        for (String word : unsafeWords) {
            unsafe.add(word.toLowerCase());
        }

        List<List<String>> result = new ArrayList<>();
        for (List<String> message : messages) {
            String[] tokens = message.get(1).split(" ");
            boolean isSafe = true;
            for (String token : tokens) {
                if (unsafe.contains(token.toLowerCase())) {
                    isSafe = false;
                    break;
                }
            }
            if (isSafe) {
                result.add(message);
            }
        }
        return result;
    }
}
