import java.util.*;

class Solution {
    public int[] correctNumBedrooms(String[] descriptions, int[] numBedrooms) {
        int[] result = Arrays.copyOf(numBedrooms, numBedrooms.length);

        for (int i = 0; i < descriptions.length; i++) {
            String[] tokens = toTokens(descriptions[i]);
            boolean hasOneBed = false;
            boolean hasStudio = false;

            for (int j = 0; j < tokens.length; j++) {
                String prev = (j > 0) ? tokens[j - 1] : null;

                if (tokens[j].equals("studio")) {
                    // Valid only if not immediately preceded by an exception word.
                    if (prev == null || !isExcluded(prev)) {
                        hasStudio = true;
                    }
                } else if (tokens[j].equals("1") && j + 1 < tokens.length && tokens[j + 1].equals("bedroom")) {
                    // "1-bedroom" is tokenized as ["1", "bedroom"]
                    if (prev == null || !isExcluded(prev)) {
                        hasOneBed = true;
                    }
                }
            }

            if (hasOneBed) {
                result[i] = 1;
            } else if (hasStudio) {
                result[i] = 0;
            } else {
                result[i] = numBedrooms[i];
            }
        }

        return result;
    }

    private boolean isExcluded(String token) {
        return token.equals("yoga") || token.equals("dance") || token.equals("art");
    }

    private String[] toTokens(String s) {
        if (s == null || s.isEmpty()) {
            return new String[0];
        }

        // Replace every non-alphanumeric character with a space and lowercase the rest.
        StringBuilder normalized = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                normalized.append(Character.toLowerCase(c));
            } else {
                normalized.append(' ');
            }
        }

        String trimmed = normalized.toString().trim();
        if (trimmed.isEmpty()) {
            return new String[0];
        }

        return trimmed.split("\\s+");
    }
}
