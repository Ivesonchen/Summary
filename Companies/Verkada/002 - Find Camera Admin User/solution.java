import java.util.*;

class Solution {
    public String findAdminUser(String[][] permissions) {
        Set<String> allCameras = new HashSet<>();
        Map<String, Set<String>> ownedCameras = new HashMap<>();
        Map<String, Set<String>> parentGroups = new HashMap<>();
        Set<String> entities = new HashSet<>();

        for (String[] entry : permissions) {
            String entity = entry[0];
            String relation = entry[1];
            String object = entry[2];
            entities.add(entity);

            if (relation.equals("cameraOwner")) {
                allCameras.add(object);
                addToMap(ownedCameras, entity, object);
            } else if (relation.equals("groupMember")) {
                addToMap(parentGroups, entity, object);
            }
        }

        for (String entity : entities) {
            if (!entity.startsWith("user")) {
                continue;
            }
            if (canAccessAll(entity, allCameras, ownedCameras, parentGroups)) {
                return entity;
            }
        }
        return null;
    }

    private void addToMap(Map<String, Set<String>> map, String key, String value) {
        Set<String> bucket = map.get(key);
        if (bucket == null) {
            bucket = new HashSet<>();
            map.put(key, bucket);
        }
        bucket.add(value);
    }

    private boolean canAccessAll(String user, Set<String> allCameras,
                                 Map<String, Set<String>> ownedCameras,
                                 Map<String, Set<String>> parentGroups) {
        Set<String> reachable = new HashSet<>();
        Set<String> visited = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>();

        queue.add(user);
        visited.add(user);

        while (!queue.isEmpty()) {
            String node = queue.poll();

            Set<String> owned = ownedCameras.get(node);
            if (owned != null) {
                reachable.addAll(owned);
            }

            Set<String> parents = parentGroups.get(node);
            if (parents != null) {
                for (String parent : parents) {
                    if (!visited.contains(parent)) {
                        visited.add(parent);
                        queue.add(parent);
                    }
                }
            }
        }

        return reachable.equals(allCameras);
    }
}
