import java.util.*;
import java.math.*;

class Solution {
    public List<String> validateDatasetRows(List<String> data, List<String> forbiddenWords, List<String> ignoreWords) {
        List<String> res = new ArrayList<>();
        if (data == null || data.size() <= 1) {
            return res;
        }

        Set<String> forbiddenSet = new HashSet<>();
        if (forbiddenWords != null) {
            for (String word : forbiddenWords) {
                if (word == null) {
                    continue;
                }
                forbiddenSet.add(word.trim().toLowerCase());
            }
        }

        Set<String> ignoreSet = new HashSet<>();
        if (ignoreWords != null) {
            for (String word : ignoreWords) {
                if (word == null) {
                    continue;
                }
                ignoreSet.add(word.trim().toLowerCase());
            }
        }

        // Skip header (index 0), process data rows
        for (int i = 1; i < data.size(); i = i + 1) {
            String line = data.get(i);
            res.add(validateRow(line, forbiddenSet, ignoreSet));
        }

        return res;
    }

    private String validateRow(String row, Set<String> forbiddenSet, Set<String> ignoreSet) {
        String[] fields = row.split(",", -1); // keep empty fields

        // RULE_1
        if (fields.length != 6) {
            return "INVALID:RULE_1";
        }
        for (int i = 0; i < 6; i = i + 1) {
            if (fields[i].trim().isEmpty()) {
                return "INVALID:RULE_1";
            }
        }

        String col2 = fields[1].trim();
        String col4 = fields[3].trim();
        String col5 = fields[4].trim();

        // RULE_2
        if (col5.length() < 5 || col5.length() > 31) {
            return "INVALID:RULE_2";
        }

        // RULE_3
        String[] col2Parts = col2.toLowerCase().split("\\s+");
        for (int i = 0; i < col2Parts.length; i = i + 1) {
            if (forbiddenSet.contains(col2Parts[i])) {
                return "INVALID:RULE_3";
            }
        }

        // RULE_4
        List<String> col2Words = getFilteredWordsList(col2, ignoreSet);
        if (col2Words.isEmpty()) {
            return "INVALID:RULE_4";
        }

        Set<String> col45Set = new HashSet<>();
        addFilteredWords(col4, ignoreSet, col45Set);
        addFilteredWords(col5, ignoreSet, col45Set);

        int matchCount = 0;
        for (int i = 0; i < col2Words.size(); i = i + 1) {
            if (col45Set.contains(col2Words.get(i))) {
                matchCount = matchCount + 1;
            }
        }

        if (matchCount * 2 >= col2Words.size()) {
            return "VALID";
        }

        return "INVALID:RULE_4";
    }

    private List<String> getFilteredWordsList(String s, Set<String> ignoreSet) {
        List<String> list = new ArrayList<>();
        String t = s.trim().toLowerCase();
        if (t.isEmpty()) {
            return list;
        }

        String[] parts = t.split("\\s+");
        for (int i = 0; i < parts.length; i = i + 1) {
            String w = parts[i];
            if (w.isEmpty()) {
                continue;
            }
            if (ignoreSet.contains(w)) {
                continue;
            }
            list.add(w);
        }
        return list;
    }

    private void addFilteredWords(String s, Set<String> ignoreSet, Set<String> out) {
        String t = s.trim().toLowerCase();
        if (t.isEmpty()) {
            return;
        }
        String[] parts = t.split("\\s+");
        for (int i = 0; i < parts.length; i = i + 1) {
            String w = parts[i];
            if (w.isEmpty()) {
                continue;
            }
            if (ignoreSet.contains(w)) {
                continue;
            }
            out.add(w);
        }
    }
}
