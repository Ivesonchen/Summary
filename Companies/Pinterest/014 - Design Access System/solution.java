import java.util.*;
import java.math.*;

class RegionNode {
    String name;
    RegionNode parent;
    Map<String, RegionNode> children;  // child-name → child-node
    
    RegionNode(String name, RegionNode parent) {
        this.name = name;
        this.parent = parent;
        this.children = new HashMap<>();
    }
}

class Permission {
    boolean allow;
    int time;  // timestamp of last grant/revoke
    
    Permission(boolean allow, int time) {
        this.allow = allow;
        this.time = time;
    }
}

class AccessSystem {
    private Map<String, RegionNode> regionMap;  // name → node
    private Map<String, Map<RegionNode, Permission>> advertiserPermissions;
    private int timeCounter;

    public AccessSystem(String[][] edges) {
        regionMap = new HashMap<>();
        advertiserPermissions = new HashMap<>();
        timeCounter = 0;

        // build temporary parent→children lists
        Map<String, List<String>> childrenMap = new HashMap<>();
        Set<String> allNodes = new HashSet<>();
        Set<String> hasParent = new HashSet<>();
        for (String[] e : edges) {
            String p = e[0], c = e[1];
            childrenMap.computeIfAbsent(p, k -> new ArrayList<>()).add(c);
            allNodes.add(p);
            allNodes.add(c);
            hasParent.add(c);
        }

        // find root (node without parent)
        String rootName = null;
        for (String node : allNodes) {
            if (!hasParent.contains(node)) {
                rootName = node;
                break;
            }
        }
        // recursively build RegionNode tree
        buildTree(null, rootName, childrenMap);
    }

    private void buildTree(RegionNode parent, String name, Map<String, List<String>> childrenMap) {
        RegionNode node = new RegionNode(name, parent);
        regionMap.put(name, node);
        // recurse into each child
        List<String> children = childrenMap.get(name);
        if (children != null) {
            for (String child : children) {
                buildTree(node, child, childrenMap);
                node.children.put(child, regionMap.get(child));
            }
        }
    }

    public void grantAccess(String advertiserId, String regionId) {
        RegionNode node = regionMap.get(regionId);
        if (node == null) return;
        // ensure advertiser entry exists
        Map<RegionNode, Permission> advertiserMap =
            advertiserPermissions.computeIfAbsent(advertiserId, k -> new HashMap<>());
        timeCounter++;
        // record grant at this region
        advertiserMap.put(node, new Permission(true, timeCounter));
    }

    public void revokeAccess(String advertiserId, String regionId) {
        RegionNode node = regionMap.get(regionId);
        if (node == null) return;
        Map<RegionNode, Permission> advertiserMap =
            advertiserPermissions.computeIfAbsent(advertiserId, k -> new HashMap<>());
        timeCounter++;
        // record revoke at this region
        advertiserMap.put(node, new Permission(false, timeCounter));
    }

    public boolean checkAccess(String advertiserId, String regionId) {
        RegionNode node = regionMap.get(regionId);
        if (node == null) return false;
        Map<RegionNode, Permission> perms = advertiserPermissions.get(advertiserId);
        if (perms == null) return false;
        Permission effective = null;
        // walk up hierarchy to find the latest grant/revoke
        RegionNode current = node;
        while (current != null) {
            Permission p = perms.get(current);
            if (p != null && (effective == null || p.time > effective.time)) {
                effective = p;
            }
            current = current.parent;
        }
        // allow if the most recent permission was a grant
        return effective != null && effective.allow;
    }
}
