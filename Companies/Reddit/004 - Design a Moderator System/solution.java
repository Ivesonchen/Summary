import java.util.*;
import java.math.*;

class ModSystem {
    private Set<String> currentMods;
    private Map<String, Integer> modTimestamp;

    public ModSystem(List<String> logs) {
        currentMods = new HashSet<>();
        modTimestamp = new HashMap<>();

        for (String log : logs) {
            String[] parts = log.split(",");
            String targetUser = parts[0];
            String action = parts[1];
            int timestamp = Integer.parseInt(parts[3]);

            if (action.equals("added")) {
                currentMods.add(targetUser);
                modTimestamp.put(targetUser, timestamp);
            } else if (action.equals("removed")) {
                currentMods.remove(targetUser);
            }
        }
    }

    public boolean canRemoveMod(String targetUser, String actorUser) {
        if (!currentMods.contains(targetUser) || !currentMods.contains(actorUser)) {
            return false;
        }

        // Cannot remove self
        if (actorUser.equals(targetUser)) {
            return false;
        }

        int actorTime = modTimestamp.get(actorUser);
        int targetTime = modTimestamp.get(targetUser);
        return actorTime < targetTime;
    }

    public List<String> getModRanking() {
        List<String> mods = new ArrayList<>(currentMods);
        // Sort by timestamp: earliest to latest
        mods.sort((a, b) -> Integer.compare(modTimestamp.get(a), modTimestamp.get(b)));
        return mods;
    }
}
