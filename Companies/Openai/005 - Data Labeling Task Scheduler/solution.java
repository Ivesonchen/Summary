import java.util.*;

class Solution {
    public List<List<String>> buildSchedule(int totalTask, int totalModel, int totalHuman, int k) {
        List<List<String>> result = new ArrayList<>();
        
        if (k == 0) {
            return result;
        }
        
        if (totalTask <= 0 || totalModel <= 0 || totalHuman <= 0) {
            return result;
        }
        
        if (k > totalTask) {
            return result;
        }
        
        for (int round = 0; round < k; round++) {
            for (int humanIndex = 1; humanIndex <= totalHuman; humanIndex++) {
                int taskIndex = ((humanIndex - 1 + round) % totalTask) + 1;
                String taskId = "t" + taskIndex;
                String modelId = "m1";
                String humanId = "h" + humanIndex;
                
                List<String> assignment = new ArrayList<>();
                assignment.add(taskId);
                assignment.add(modelId);
                assignment.add(humanId);
                result.add(assignment);
            }
        }
        
        return result;
    }

    /* Helper function to check if the schedule is valid */
    private static boolean isValidSchedule(List<List<String>> result, int totalTask, int totalModel, int totalHuman, int k) {
        if (result == null) {
            return false;
        }

        boolean impossible = k > totalTask;
        if (k > 0 && (totalTask <= 0 || totalModel <= 0 || totalHuman <= 0)) {
            impossible = true;
        }

        if (impossible) {
            return result.isEmpty();
        }

        int[] humanCount = new int[totalHuman + 1];
        Set<String> seenPair = new HashSet<>();

        for (List<String> assignment : result) {
            if (assignment == null || assignment.size() != 3) {
                return false;
            }

            int taskId = parseIdInRange(assignment.get(0), "t", totalTask);
            int modelId = parseIdInRange(assignment.get(1), "m", totalModel);
            int humanId = parseIdInRange(assignment.get(2), "h", totalHuman);
            if (taskId == -1 || modelId == -1 || humanId == -1) {
                return false;
            }

            String pairKey = taskId + "#" + humanId;
            if (!seenPair.add(pairKey)) {
                return false;
            }

            humanCount[humanId] = humanCount[humanId] + 1;
        }

        for (int humanId = 1; humanId <= totalHuman; humanId++) {
            if (humanCount[humanId] < k) {
                return false;
            }
        }

        return true;
    }

    private static int parseIdInRange(String value, String prefix, int maxValue) {
        if (value == null || !value.startsWith(prefix)) {
            return -1;
        }

        String numberPart = value.substring(prefix.length());
        if (numberPart.isEmpty()) {
            return -1;
        }

        for (int i = 0; i < numberPart.length(); i++) {
            if (!Character.isDigit(numberPart.charAt(i))) {
                return -1;
            }
        }

        int id = Integer.parseInt(numberPart);
        if (id < 1 || id > maxValue) {
            return -1;
        }

        return id;
    }
    
    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
    }
    
    private static void test1() {
        System.out.println("===== Test 1 =====");
        List<List<String>> result = new Solution().buildSchedule(3, 1, 2, 2);
        System.out.println(result); 
        // One of the possible outputs: [[t1, m1, h1], [t2, m1, h2], [t2, m1, h1], [t3, m1, h2]]
        System.out.println(isValidSchedule(result, 3, 1, 2, 2));
        // Expected: true
    }
    
    private static void test2() {
        System.out.println("===== Test 2 =====");
        List<List<String>> result = new Solution().buildSchedule(1, 1, 1, 1);
        System.out.println(result);
        // One of the possible outputs: [[t1, m1, h1]]
        System.out.println(isValidSchedule(result, 1, 1, 1, 1));
        // Expected: true
    }
    
    private static void test3() {
        System.out.println("===== Test 3 =====");
        List<List<String>> result = new Solution().buildSchedule(2, 3, 3, 2);
        System.out.println(result);
        // One of the possible outputs: [[t1, m1, h1], [t2, m1, h2], [t1, m1, h3], [t2, m1, h1], [t1, m1, h2], [t2, m1, h3]]
        System.out.println(isValidSchedule(result, 2, 3, 3, 2));
        // Expected: true
    }
    
    private static void test4() {
        System.out.println("===== Test 4 =====");
        List<List<String>> result = new Solution().buildSchedule(4, 2, 2, 4);
        System.out.println(result);
        // One of the possible outputs: [[t1, m1, h1], [t2, m1, h2], [t2, m1, h1], [t3, m1, h2], [t3, m1, h1], [t4, m1, h2], [t4, m1, h1], [t1, m1, h2]]
        System.out.println(isValidSchedule(result, 4, 2, 2, 4));
        // Expected: true
    }
}
