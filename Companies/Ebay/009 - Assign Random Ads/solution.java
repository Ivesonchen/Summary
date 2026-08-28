import java.util.*;

class Ad {
    String adId;
    int maxDisplay;

    public Ad(String adId, int maxDisplay) {
        this.adId = adId;
        this.maxDisplay = maxDisplay;
    }

    @Override
    public String toString() {
        return "Ad{" + "adId='" + adId + '\'' + ", maxDisplay=" + maxDisplay + '}';
    }
}

public class Solution {
    private final Random random = new Random();

    public List<String> assignAds(List<String> browserPositions, List<Ad> candidateAds,
            Map<String, Integer> userAdState) {
        List<String> result = new ArrayList<>();
        Set<String> used = new HashSet<>();

        for (String position : browserPositions) {
            List<Ad> unused = new ArrayList<>();
            List<Ad> eligibleAds = new ArrayList<>();

            for (Ad ad : candidateAds) {
                int currentCount = userAdState.getOrDefault(ad.adId, 0);

                if (currentCount < ad.maxDisplay) {
                    eligibleAds.add(ad);

                    if (!used.contains(ad.adId)) {
                        unused.add(ad);
                    }
                }
            }

            if (eligibleAds.isEmpty()) {
                continue;
            }

            // Prefer unused ads first.
            List<Ad> pool = !unused.isEmpty() ? unused : eligibleAds;
            Ad selected = pool.get(random.nextInt(pool.size()));
            result.add(selected.adId + ":" + position);

            userAdState.put(selected.adId, userAdState.getOrDefault(selected.adId, 0) + 1);
            used.add(selected.adId);
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println(" ========= Test 1 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom", "sidebar");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 5), new Ad("ad-2", 5), new Ad("ad-3", 5));
        Map<String, Integer> userAdState = new HashMap<>();
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    private static void test2() {
        System.out.println(" ========= Test 2 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom", "sidebar", "footer");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 3), new Ad("ad-2", 3));
        Map<String, Integer> userAdState = new HashMap<>();
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    private static void test3() {
        System.out.println(" ========= Test 3 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom", "sidebar");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 2), new Ad("ad-2", 3), new Ad("ad-3", 1));
        Map<String, Integer> userAdState = new HashMap<>();
        userAdState.put("ad-1", 1);
        userAdState.put("ad-2", 2);
        userAdState.put("ad-3", 0);
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    private static void test4() {
        System.out.println(" ========= Test 4 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom", "sidebar");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 1), new Ad("ad-2", 2), new Ad("ad-3", 2));

        Map<String, Integer> userAdState = new HashMap<>();
        userAdState.put("ad-1", 1);
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    private static void test5() {
        System.out.println(" ========= Test 5 =========");

        Solution solution = new Solution();
        List<String> positions = List.of("top", "bottom");
        List<Ad> candidateAds = List.of(new Ad("ad-1", 1), new Ad("ad-2", 2));
        Map<String, Integer> userAdState = new HashMap<>();
        userAdState.put("ad-1", 1);
        userAdState.put("ad-2", 2);
        Map<String, Integer> initialUserAdState = new HashMap<>(userAdState);

        List<String> result = solution.assignAds(positions, candidateAds, userAdState);
        validateAnswerAndPrintResult(result, positions, candidateAds, initialUserAdState, userAdState);
    }

    /**
     * Helper function to validate the result and print the result.
     */
    private static void validateAnswerAndPrintResult(List<String> result, List<String> positions, List<Ad> candidateAds,
            Map<String, Integer> initialUserAdState, Map<String, Integer> finalUserAdState) {
        for (String assignment : result) {
            System.out.println(assignment);
        }

        System.out.println("Updated userAdState:");
        System.out.println(finalUserAdState);

        Set<String> validPositions = new HashSet<>(positions);
        Set<String> usedPositions = new HashSet<>();

        Map<String, Integer> maxDisplaysByAdId = new HashMap<>();
        int initiallyEligibleAdCount = 0;

        for (Ad ad : candidateAds) {
            maxDisplaysByAdId.put(ad.adId, ad.maxDisplay);

            if (initialUserAdState.getOrDefault(ad.adId, 0) < ad.maxDisplay) {
                initiallyEligibleAdCount++;
            }
        }

        Map<String, Integer> expectedFinalState = new HashMap<>(initialUserAdState);
        Set<String> usedAds = new HashSet<>();
        int resultIndex = 0;
        boolean isValid = true;

        for (String expectedPosition : positions) {
            Set<String> eligibleAdIds = new HashSet<>();

            for (Ad ad : candidateAds) {
                if (expectedFinalState.getOrDefault(ad.adId, 0) < ad.maxDisplay) {
                    eligibleAdIds.add(ad.adId);
                }
            }

            if (resultIndex >= result.size()) {
                isValid = eligibleAdIds.isEmpty() && expectedFinalState.equals(finalUserAdState);
                break;
            }

            String assignment = result.get(resultIndex);
            String[] parts = assignment.split(":", -1);

            if (parts.length != 2) {
                isValid = false;
                break;
            }

            String adId = parts[0];
            String position = parts[1];

            if (!validPositions.contains(position)) {
                isValid = false;
                break;
            }

            if (!position.equals(expectedPosition)) {
                if (!eligibleAdIds.isEmpty()) {
                    isValid = false;
                    break;
                }

                continue;
            }

            if (!usedPositions.add(position)) {
                isValid = false;
                break;
            }

            if (!eligibleAdIds.contains(adId)) {
                isValid = false;
                break;
            }

            int nextDisplayCount = expectedFinalState.getOrDefault(adId, 0) + 1;

            if (nextDisplayCount > maxDisplaysByAdId.get(adId)) {
                isValid = false;
                break;
            }

            expectedFinalState.put(adId, nextDisplayCount);

            if (initiallyEligibleAdCount >= positions.size() && !usedAds.add(adId)) {
                isValid = false;
                break;
            }

            resultIndex++;
        }

        if (isValid && resultIndex == positions.size()) {
            isValid = resultIndex == result.size() && expectedFinalState.equals(finalUserAdState);
        }

        System.out.println("Valid assignment: " + isValid);
        System.out.println();
    }
}
