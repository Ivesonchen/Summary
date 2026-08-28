import java.util.*;

public class Solution {
    public Map<String, Object> parseUrl(String url) {
        int idx = url.indexOf('?');
        if (idx == -1 || idx == url.length() - 1) {
            return new HashMap<>();
        }

        String queryString = url.substring(idx + 1);
        Map<String, List<Object>> map = new HashMap<>();

        String[] params = queryString.split("&");
        for (String param : params) {
            if (param.isEmpty())
                continue;

            String key;
            Object value;

            if (param.contains("=")) {
                // Key-value pair
                int equalIndex = param.indexOf('=');
                key = param.substring(0, equalIndex);
                String valueStr = param.substring(equalIndex + 1);

                // Decode special characters
                key = decode(key);
                value = decode(valueStr);
            } else {
                // Key without value
                key = decode(param);
                value = true;
            }

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(value);
        }

        // Convert to final result format
        Map<String, Object> result = new HashMap<>();
        for (Map.Entry<String, List<Object>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<Object> values = entry.getValue();

            if (values.size() == 1) {
                result.put(key, values.get(0));
            } else {
                result.put(key, values);
            }
        }

        return result;
    }

    // Decode special characters
    private String decode(String str) {
        return str.replace("%26", "&").replace("%3D", "=");
    }

    public static void main(String[] args) {
        Map<String, Object> res1 = (new Solution())
                .parseUrl("http://example.com/api?year=100&type=action&type%26view=scifi");
        System.out.println(res1); // Expected: {"type&view": "scifi", "year": "100", "type": "action"}

        Map<String, Object> res2 = (new Solution()).parseUrl("http://example.com/api?book");
        System.out.println(res2); // Expected: {"book": true}

        Map<String, Object> res3 = (new Solution()).parseUrl("http://example.com/api?type=scifi&type=action");
        System.out.println(res3); // Expected: {"type": ["scifi", "action"]}

        Map<String, Object> res4 = (new Solution())
                .parseUrl("http://example.com/api?type%26view=scifi&area%3Dcity=action");
        System.out.println(res4); // Expected: {"type&view": "scifi", "area": "city=action"}

        Map<String, Object> res5 = (new Solution()).parseUrl("http://example.com/api?key&key=value1&key=value2");
        System.out.println(res5); // Expected: {"key": [true, "value1", "value2"]}

        Map<String, Object> res6 = (new Solution()).parseUrl(
                "http://api.example.com/search?q=java%26python&category=tech&q=coding&standalone&category=programming");
        System.out.println(res6); // Expected: {"q": ["java&python", "coding"], "category": ["tech",
                                  // "programming"], "standalone": true}

        Map<String, Object> res7 = (new Solution()).parseUrl("http://example.com/api");
        System.out.println(res7); // Expected: {}

        Map<String, Object> res8 = (new Solution()).parseUrl("http://example.com/api?");
        System.out.println(res8); // Expected: {}
    }
}
