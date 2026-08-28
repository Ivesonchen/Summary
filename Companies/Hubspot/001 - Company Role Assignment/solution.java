import java.util.*;

class Solution {
    public List<String> validateAssociations(List<List<String>> existingAssociations, List<List<String>> newAssociations) {
        List<String> res = new ArrayList<>();
        Set<String> existingSet = new HashSet<>();

        for (List<String> assoc : existingAssociations) {
            existingSet.add(getKey(assoc));
        }

        // Track role capacity
        Map<String, Set<String>> roleCapacity = new HashMap<>();
        for (List<String> assoc : existingAssociations) {
            String companyId = assoc.get(0);
            String contactId = assoc.get(1);
            String role = assoc.get(2);

            String key = companyId + "_" + role;
            roleCapacity.putIfAbsent(key, new HashSet<>());
            roleCapacity.get(key).add(contactId);
        }

        // Track contact roles
        Map<String, Set<String>> contactRoles = new HashMap<>();
        for (List<String> assoc : existingAssociations) {
            String companyId = assoc.get(0);
            String contactId = assoc.get(1);
            String role = assoc.get(2);

            String key = companyId + "_" + contactId;
            contactRoles.putIfAbsent(key, new HashSet<>());
            contactRoles.get(key).add(role);
        }

        // Validate new associations sequentially
        for (List<String> assoc : newAssociations) {
            String companyId = assoc.get(0);
            String contactId = assoc.get(1);
            String role = assoc.get(2);

            String assocKey = companyId + "_" + contactId + "_" + role;

            // Duplicate association
            if (existingSet.contains(assocKey)) {
                res.add("ALREADY_EXISTS");
                continue;
            }

            String roleCapKey = companyId + "_" + role;
            String contactRoleKey = companyId + "_" + contactId;

            // Role capacity limit (max 5 contacts)
            Set<String> contacts = roleCapacity.get(roleCapKey);
            if (contacts != null &&
                !contacts.contains(contactId) &&
                contacts.size() >= 5) {

                res.add("WOULD_EXCEED_LIMIT");
                continue;
            }

            // Contact role limit (max 2 roles)
            Set<String> roles = contactRoles.get(contactRoleKey);
            if (roles != null &&
                !roles.contains(role) &&
                roles.size() >= 2) {

                res.add("WOULD_EXCEED_LIMIT");
                continue;
            }

            res.add("VALID");

            existingSet.add(assocKey);

            roleCapacity.putIfAbsent(roleCapKey, new HashSet<>());
            roleCapacity.get(roleCapKey).add(contactId);

            contactRoles.putIfAbsent(contactRoleKey, new HashSet<>());
            contactRoles.get(contactRoleKey).add(role);
        }

        return res;
    }

    private String getKey(List<String> assoc) {
        return assoc.get(0) + "_" + assoc.get(1) + "_" + assoc.get(2);
    }
}
