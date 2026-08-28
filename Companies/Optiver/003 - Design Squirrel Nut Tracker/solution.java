import java.util.*;
import java.math.*;

class NutEntry implements Comparable<NutEntry> {
    double negativeWeight;
    String nutId;
    double expiry;
    double nutWeight;
    
    public NutEntry(double negativeWeight, String nutId, double expiry, double nutWeight) {
        this.negativeWeight = negativeWeight;
        this.nutId = nutId;
        this.expiry = expiry;
        this.nutWeight = nutWeight;
    }
    
    @Override
    public int compareTo(NutEntry other) {
        int cmp = Double.compare(this.negativeWeight, other.negativeWeight);
        if (cmp != 0) return cmp;
        
        cmp = this.nutId.compareTo(other.nutId);
        if (cmp != 0) return cmp;
        
        cmp = Double.compare(this.expiry, other.expiry);
        if (cmp != 0) return cmp;
        
        return Double.compare(this.nutWeight, other.nutWeight);
    }
}

class SquirrelResearch {
    private List<Integer> fib;
    private Map<String, List<List<NutEntry>>> locations;
    private Set<String> activeNuts;
    
    public SquirrelResearch(List<String> locationIds, List<Integer> locationLevels) {
        this.fib = new ArrayList<>();
        this.fib.add(0);
        this.fib.add(1);
        for (int i = 0; i < 40; i++) {
            this.fib.add(this.fib.get(this.fib.size() - 1) + this.fib.get(this.fib.size() - 2));
        }
        
        this.locations = new HashMap<>();
        this.activeNuts = new HashSet<>();
        for (int i = 0; i < locationIds.size(); i++) {
            String locId = locationIds.get(i);
            int numLevels = locationLevels.get(i);
            List<List<NutEntry>> levels = new ArrayList<>();
            for (int j = 0; j < numLevels; j++) {
                levels.add(new ArrayList<>());
            }
            this.locations.put(locId, levels);
        }
    }

    private int getCapacity(int levelIndex) {
        return this.fib.get(levelIndex + 2);
    }

    public boolean HideNut(double timestamp, String locationId, String nutId, double nutWeight, double timeToExpire) {
        if (!this.locations.containsKey(locationId)) {
            return false;
        }
        
        if (this.activeNuts.contains(nutId)) {
            return false;
        }
            
        List<List<NutEntry>> levels = this.locations.get(locationId);
        double expiry = timestamp + timeToExpire;
        
        int targetLevelIdx = -1;
        for (int i = 0; i < levels.size(); i++) {
            if (levels.get(i).size() < getCapacity(i)) {
                targetLevelIdx = i;
                break;
            }
        }
        
        if (targetLevelIdx == -1) {
            return false;
        }
            
        NutEntry entry = new NutEntry(-nutWeight, nutId, expiry, nutWeight);
        List<NutEntry> targetLevel = levels.get(targetLevelIdx);
        int insertPos = Collections.binarySearch(targetLevel, entry);
        if (insertPos < 0) {
            insertPos = -insertPos - 1;
        }
        targetLevel.add(insertPos, entry);
        this.activeNuts.add(nutId);
        
        return true;
    }

    public List<String> RetrieveNuts(double timestamp, String locationId, int maxCapacity) {
        if (!this.locations.containsKey(locationId)) {
            return new ArrayList<>();
        }
            
        List<List<NutEntry>> levels = this.locations.get(locationId);
        
        int totalNuts = 0;
        for (List<NutEntry> lvl : levels) {
            totalNuts += lvl.size();
        }
        if (totalNuts == 0) {
            return new ArrayList<>();
        }
            
        List<String> retrieved = new ArrayList<>();
        
        while (retrieved.size() < maxCapacity) {
            int topIdx = -1;
            for (int i = levels.size() - 1; i >= 0; i--) {
                if (levels.get(i).size() > 0) {
                    topIdx = i;
                    break;
                }
            }
            
            if (topIdx == -1) {
                break;
            }
                
            List<Integer> candidateIndices = new ArrayList<>();
            candidateIndices.add(topIdx);
            
            int cap = getCapacity(topIdx);
            int count = levels.get(topIdx).size();
            if (count * 2 < cap && topIdx > 0) {
                if (levels.get(topIdx - 1).size() > 0) {
                    NutEntry topBest = levels.get(topIdx).get(0);
                    NutEntry lowerBest = levels.get(topIdx - 1).get(0);
                    
                    if (lowerBest.compareTo(topBest) < 0) {
                        candidateIndices.add(topIdx - 1);

                        if (lowerBest.nutWeight <= topBest.nutWeight) {
                            candidateIndices = new ArrayList<>();
                            candidateIndices.add(topIdx);
                        }
                    } else {
                        candidateIndices = new ArrayList<>();
                        candidateIndices.add(topIdx);
                    }
                }
            }

            int bestLevelIdx = candidateIndices.get(0);
            if (candidateIndices.size() > 1) {
                bestLevelIdx = candidateIndices.get(1);
            }
                
            NutEntry nutTuple = levels.get(bestLevelIdx).remove(0);
            String nutId = nutTuple.nutId;
            double nutExpiry = nutTuple.expiry;
            
            this.activeNuts.remove(nutId);
            
            if (nutExpiry > timestamp) {
                retrieved.add(nutId);
            }
                
            if (bestLevelIdx < topIdx) {
                int aboveIdx = bestLevelIdx + 1;
                if (levels.get(aboveIdx).size() > 0) {
                    NutEntry lightest = levels.get(aboveIdx).remove(levels.get(aboveIdx).size() - 1);
                    List<NutEntry> bestLevel = levels.get(bestLevelIdx);
                    int insertPos = Collections.binarySearch(bestLevel, lightest);
                    if (insertPos < 0) {
                        insertPos = -insertPos - 1;
                    }
                    bestLevel.add(insertPos, lightest);
                }
            }
        }

        return retrieved;
    }
}
