import java.util.*;

public class Solution {
    public List<String> generateNFT(Map<String, Object> config, int n) {
        Map<String, List<String>> traits = (Map<String, List<String>>) config.get("traits");
        List<String> result = new ArrayList<>();

        Random random = new Random();

        // Generate num random objects
        while (result.size() < n) {
            Map<String, String> obj = new HashMap<>();
            for (String key : traits.keySet()) {
                List<String> options = traits.get(key);
                String randomValue = options.get(random.nextInt(options.size()));
                obj.put(key, randomValue);
            }
            result.add(obj.toString());
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println(" ========= Test 1  =========");
        Solution solution = new Solution();
        Map<String, Object> config = new HashMap<>();
        config.put("name", "config-1");
        config.put("size", "large");
        config.put("traits", Map.of(
                "nose", List.of("pointy", "tiny", "flat"),
                "mouth", List.of("small", "wide", "thin"),
                "eyes", List.of("blue", "green", "brown")
        ));
        List<String> result = solution.generateNFT(config, 5);
        printResult(result);
    }

    private static void test2() {
        System.out.println(" ========= Test 2  =========");
        Solution solution = new Solution();
        Map<String, Object> config = new HashMap<>();
        config.put("name", "config-2");
        config.put("size", "small");
        config.put("traits", Map.of(
                "color", List.of("red", "blue", "green"),
                "shape", List.of("circle", "square")
        ));
        List<String> result = solution.generateNFT(config, 3);
        printResult(result);
    }

    private static void test3() {
        System.out.println(" ========= Test 3  =========");
        Solution solution = new Solution();
        Map<String, Object> config = new HashMap<>();
        config.put("name", "config-3");
        config.put("size", "large");
        config.put("traits", Map.of(
                "color", List.of("red", "blue", "green", "yellow", "purple"),
                "texture", List.of("smooth", "rough", "grainy"),
                "size", List.of("tiny", "small", "medium", "large")
        ));
        List<String> result = solution.generateNFT(config, 3);
        printResult(result);
    }

    private static void printResult(List<String> result){
        for(String each : result){
            System.out.println(each);
        }
    }
}
