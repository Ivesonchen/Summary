import java.util.*;

class Solution {
    public List<Map<String, Object>> bestMeetingByCountry(Map<String, Object> participants) {
        // country -> date -> list of participant names available on that date
        Map<String, Object> availability = new HashMap<>();

        for (String country : participants.keySet()) {
            Map<String, Object> peopleMap = (Map<String, Object>) participants.get(country);
            for (String name : peopleMap.keySet()) {
                List<String> dates = (List<String>) peopleMap.get(name);
                for (String date : dates) {
                    if (!availability.containsKey(country)) {
                        availability.put(country, new HashMap<String, Object>());
                    }
                    Map<String, Object> dateMap = (Map<String, Object>) availability.get(country);
                    if (!dateMap.containsKey(date)) {
                        dateMap.put(date, new ArrayList<String>());
                    }
                    List<String> nameList = (List<String>) dateMap.get(date);
                    nameList.add(name);
                }
            }
        }

        List<Map<String, Object>> res = new ArrayList<>();

        for (String country : availability.keySet()) {
            Map<String, Object> dateMap = (Map<String, Object>) availability.get(country);

            String bestDate = null;
            int bestCount = 0;

            for (String date : dateMap.keySet()) {
                List<String> names = (List<String>) dateMap.get(date);
                int count = names.size();

                if (count > bestCount) {
                    bestCount = count;
                    bestDate = date;
                } else if (count == bestCount && (bestDate == null || date.compareTo(bestDate) < 0)) {
                    bestDate = date;
                }
            }

            Map<String, Object> result = new HashMap<>();
            result.put("country", country);
            result.put("meetingDate", bestDate);
            result.put("names", dateMap.get(bestDate));
            res.add(result);
        }

        return res;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        Solution solution = new Solution();

        Map<String, Object> participants = new HashMap<>();

        Map<String, Object> usParticipants = new HashMap<>();
        usParticipants.put("Alice", Arrays.asList("2024-01-01", "2024-01-02"));
        usParticipants.put("Bob", Arrays.asList("2024-01-02"));
        participants.put("US", usParticipants);

        Map<String, Object> cnParticipants = new HashMap<>();
        cnParticipants.put("Chen", Arrays.asList("2024-01-01"));
        cnParticipants.put("Li", Arrays.asList("2024-01-01", "2024-01-03"));
        participants.put("CN", cnParticipants);

        System.out.println(solution.bestMeetingByCountry(participants));
        // Expected: [{country=CN, names=[Li, Chen], meetingDate=2024-01-01}, 
        // {country=US, names=[Bob, Alice], meetingDate=2024-01-02}]
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");

        Solution solution = new Solution();

        Map<String, Object> participants = new HashMap<>();

        Map<String, Object> frParticipants = new HashMap<>();
        frParticipants.put("A", Arrays.asList("2024-02-01"));
        frParticipants.put("B", Arrays.asList("2024-02-01"));
        participants.put("FR", frParticipants);

        System.out.println(solution.bestMeetingByCountry(participants));
        // Expected: [{country=FR, names=[A, B], meetingDate=2024-02-01}]
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");

        Solution solution = new Solution();

        Map<String, Object> participants = new HashMap<>();

        Map<String, Object> jpParticipants = new HashMap<>();
        jpParticipants.put("A", Arrays.asList("2024-03-02"));
        jpParticipants.put("B", Arrays.asList("2024-03-01"));
        participants.put("JP", jpParticipants);

        System.out.println(solution.bestMeetingByCountry(participants)); 
        // Expected: [{country=JP, names=[B], meetingDate=2024-03-01}]
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");

        Solution solution = new Solution();

        Map<String, Object> participants = new HashMap<>();

        Map<String, Object> usParticipants = new HashMap<>();
        usParticipants.put("A", Arrays.asList("2024-01-01"));
        participants.put("US", usParticipants);

        Map<String, Object> frParticipants = new HashMap<>();
        frParticipants.put("B", Arrays.asList("2024-01-01"));
        participants.put("FR", frParticipants);

        Map<String, Object> jpParticipants = new HashMap<>();
        jpParticipants.put("C", Arrays.asList("2024-01-01"));
        participants.put("JP", jpParticipants);

        System.out.println(solution.bestMeetingByCountry(participants)); 
        // Expected: [{country=JP, names=[C], meetingDate=2024-01-01}, 
        // {country=FR, names=[B], meetingDate=2024-01-01},
        // {country=US, names=[A], meetingDate=2024-01-01}]
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");

        Solution solution = new Solution();

        Map<String, Object> inPeople = new HashMap<>();
        for (int i = 0; i < 10; i++) {
            inPeople.put("P" + i, Arrays.asList("2024-04-01", "2024-04-02"));
        }
        Map<String, Object> participants = new HashMap<>();
        participants.put("IN", inPeople);

        System.out.println(solution.bestMeetingByCountry(participants)); 
        // Expected: [{country=IN, names=[P0, P1, P2, P3, P4, P5, P6, P7, P8, P9], meetingDate=2024-04-01}]
    }

    private static void test6() {
        System.out.println("===== Test 6 =====");

        Solution solution = new Solution();

        Map<String, Object> participants = new HashMap<>();

        Map<String, Object> ukParticipants = new HashMap<>();
        ukParticipants.put("A", Arrays.asList("2024-06-01", "2024-06-02"));
        ukParticipants.put("B", Arrays.asList("2024-06-01", "2024-06-02"));
        ukParticipants.put("C", Arrays.asList("2024-06-01", "2024-06-02"));
        participants.put("UK", ukParticipants);

        System.out.println(solution.bestMeetingByCountry(participants)); 
        // Expected: [{country=UK, names=[A, B, C], meetingDate=2024-06-01}]
    }
}
