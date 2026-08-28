import java.util.*;
import java.math.*;

class ValidSessionFinder {
    public List<String> findValidUserIds(List<String> logs, int maxTime) {
        Map<String, Integer> signMap = new HashMap<>();
        Set<String> good = new HashSet<>();

        for (String log : logs) {
            String[] arr = log.trim().split("\\s+");
            if (arr.length != 3) {
                continue;
            }

            String user = arr[0];
            String act = arr[1];
            int time = Integer.parseInt(arr[2]);

            if (act.equals("signin")) {
                signMap.put(user, time);
            } else {
                if (signMap.containsKey(user)) {
                    int start = signMap.get(user);
                    int dur = time - start;
                    if (dur >= 0 && dur <= maxTime) {
                        good.add(user);
                    }
                    signMap.remove(user);
                }
            }
        }

        return new ArrayList<>(good);
    }
}
