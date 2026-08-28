import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> searchFiles(List<List<String>> files, String word) {
        List<List<String>> results = new ArrayList<>();
        
        for (List<String> f : files) {
            String fileName = f.get(0);
            List<String> lines = f.subList(1, f.size());  // All elements after filename are lines
            
            int matchCount = 0;
            List<String> matchedLines = new ArrayList<>();
            
            for (String line : lines) {
                int lineMatches = countOccurrences(line.toLowerCase(), word);
                if (lineMatches > 0) {
                    matchCount += lineMatches;
                    matchedLines.add(line);
                }
            }
            
            if (matchCount > 0) {
                List<String> result = new ArrayList<>();
                result.add(fileName);
                result.add(String.valueOf(matchCount));
                result.addAll(matchedLines);
                results.add(result);
            }
        }
        
        results.sort((x, y) -> {
            int countComparison = Integer.compare(Integer.parseInt(y.get(1)), Integer.parseInt(x.get(1)));
            if (countComparison != 0) {
                return countComparison;
            }
            return x.get(0).compareTo(y.get(0));
        });
        
        return results;
    }
    
    private int countOccurrences(String text, String word) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(word, index)) != -1) {
            count++;
            index += word.length();
        }
        return count;
    }
}
