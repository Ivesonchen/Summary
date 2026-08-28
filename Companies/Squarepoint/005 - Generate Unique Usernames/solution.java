import java.util.*;
import java.math.*;

class Solution {
    public List<String> generateUsernames(List<String> names) {
        Set<String> usedUsernames = new HashSet<>();
        List<String> results = new ArrayList<>();
        
        for (String fullName : names) {
            String[] parts = fullName.split(" ");
            String givenNameRaw = parts[0];
            String familyNameRaw = parts[parts.length - 1];
            
            String givenName = cleanName(givenNameRaw);
            String familyName = cleanName(familyNameRaw);
            
            // Default Rule: first up to 7 letters of family name + as many letters as possible from given name
            int famLen = Math.min(7, familyName.length());
            int givenLen = Math.min(givenName.length(), 8 - famLen);
            
            String username = familyName.substring(0, famLen) + givenName.substring(0, givenLen);
            int defaultLength = username.length();
            
            if (!usedUsernames.contains(username)) {
                usedUsernames.add(username);
                results.add(username);
                continue;
            }
            
            // Adjust letter distribution
            boolean uniqueFound = false;
            int currentFamLen = famLen - 1;
            
            while (currentFamLen >= 1) {
                int currentGivenLen = Math.min(givenName.length(), 8 - currentFamLen);
                String candidate = familyName.substring(0, currentFamLen) + givenName.substring(0, currentGivenLen);
                
                if (candidate.length() < defaultLength) {
                    break;
                }
                
                if (!usedUsernames.contains(candidate)) {
                    usedUsernames.add(candidate);
                    results.add(candidate);
                    uniqueFound = true;
                    break;
                }
                
                currentFamLen--;
            }
            
            if (uniqueFound) {
                continue;
            }
                
            // Append a digit
            int baseFamLen = famLen;
            int baseGivenLen = givenLen;
            String baseUsername = familyName.substring(0, baseFamLen) + givenName.substring(0, baseGivenLen);
            
            if (baseUsername.length() == 8) {
                // Drop one letter from family name
                baseFamLen--;
                baseUsername = familyName.substring(0, baseFamLen) + givenName.substring(0, baseGivenLen);
            }
            
            for (int i = 1; i < 10; i++) {
                String candidate = baseUsername + i;
                if (!usedUsernames.contains(candidate)) {
                    usedUsernames.add(candidate);
                    results.add(candidate);
                    uniqueFound = true;
                    break;
                }
            }
        }
        
        return results;
    }

    private String cleanName(String name) {
        // Lowercase and remove hyphens/apostrophes
        StringBuilder cleaned = new StringBuilder();
        for (char c : name.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }
        return cleaned.toString();
    }
}
