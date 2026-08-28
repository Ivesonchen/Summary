import java.util.*;

class Solution {
    public String[] findMatchingSkeletons(String word, String[] skeletons) {
        List<String> result = new ArrayList<>();

        for (String skeleton : skeletons) {
            if (matches(word, skeleton)) {
                result.add(skeleton);
            }
        }

        return result.toArray(new String[0]);
    }

    private boolean matches(String word, String skeleton) {
        // Collect all characters that appear at non-dash positions.
        Set<Character> available = new HashSet<>();
        for (int i = 0; i < skeleton.length(); i++) {
            if (skeleton.charAt(i) != '-') {
                available.add(skeleton.charAt(i));
            }
        }

        for (int i = 0; i < skeleton.length(); i++) {
            char skelChar = skeleton.charAt(i);
            char wordChar = word.charAt(i);
            if (skelChar == '-') {
                if (!available.contains(wordChar)) {
                    return false;
                }
            } else {
                if (skelChar != wordChar) {
                    return false;
                }
            }
        }

        return true;
    }
}
