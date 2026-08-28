import java.util.*;
import java.math.*;

class Solution {
    public String findMiddleCourse(List<List<String>> pairs) {
        Map<String, String> prereqToCourse = new HashMap<>();
        Set<String> prerequisites = new HashSet<>();
        Set<String> courses = new HashSet<>();

        for (List<String> pair : pairs) {
            String prereq = pair.get(0);
            String course = pair.get(1);
            prereqToCourse.put(prereq, course);
            prerequisites.add(prereq);
            courses.add(course);
        }

        // Find the starting course
        prerequisites.removeAll(courses);
        String startCourse = prerequisites.iterator().next();

        // Reconstruct the chain
        List<String> chain = new ArrayList<>();
        chain.add(startCourse);
        while (prereqToCourse.containsKey(startCourse)) {
            String nextCourse = prereqToCourse.get(startCourse);
            chain.add(nextCourse);
            startCourse = nextCourse;
        }

        // The middle course is at index chain.size() // 2.
        int midIndex = chain.size() / 2;
        return chain.get(midIndex);
    }
}
