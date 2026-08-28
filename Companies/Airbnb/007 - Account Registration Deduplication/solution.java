import java.util.*;

class Solution {
    public List<Integer> detectDuplicates(List<String> names, List<String> emails, List<String> phones) {
        Set<String> registeredEmails = new HashSet<>();
        Set<String> registeredPhones = new HashSet<>();
        List<Integer> duplicates = new ArrayList<>();

        for (int i = 0; i < names.size(); i++) {
            String email = emails.get(i);
            String phone = phones.get(i);

            if (registeredEmails.contains(email) || registeredPhones.contains(phone)) {
                duplicates.add(i);
            } else {
                registeredEmails.add(email);
                registeredPhones.add(phone);
            }
        }

        return duplicates;
    }
}
