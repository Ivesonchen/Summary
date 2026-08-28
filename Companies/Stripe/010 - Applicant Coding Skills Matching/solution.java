import java.util.*;

public class Solution {
    public List<String> matchSkills(String applicantSkills, List<String> requiredSkills) {
        List<String> result = new ArrayList<>();

        // Split by comma and process each skill
        String[] skills = applicantSkills.split(",");
        for (String skill : skills) {
            String trimmedSkill = skill.trim();
            if (requiredSkills.contains(trimmedSkill)) {
                result.add(trimmedSkill);
            }
        }

        return result;
    }
}
