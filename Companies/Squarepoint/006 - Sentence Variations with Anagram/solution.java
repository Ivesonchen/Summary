import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> countSentences(List<String> wordSet, List<String> sentences) {
        // create a hashmap 
        Map<String, Integer> wordhash = new HashMap<>();

        for (String word : wordSet) {
            int[] count = new int[26];
            for (char s : word.toCharArray()) {
                count[s - 'a']++;
            }
            String key = Arrays.toString(count);
            wordhash.put(key, wordhash.getOrDefault(key, 0) + 1);
        }
        
        // calculate rslt
        List<Integer> rslt = new ArrayList<>();
        for (String sentence : sentences) {
            String[] wordlist = sentence.trim().split("\\s+");
            int count = 1;
            for (String word : wordlist) {
                int[] key = new int[26];
                for (char s : word.toCharArray()) {
                    key[s - 'a']++;
                }
                count *= wordhash.getOrDefault(Arrays.toString(key), 0);
                if (count == 0) {
                    break;
                }
            }
            rslt.add(count);
        }
        return rslt;
    }
}
