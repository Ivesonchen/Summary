import java.util.*;
import java.math.*;

class Solution {
    public List<String> checkSimilarity(List<String> newPasswords, List<String> oldPasswords) {
        List<String> res = new ArrayList<>();

        for (int i = 0; i < newPasswords.size(); i++) {
            String newPwd = newPasswords.get(i);
            String oldPwd = oldPasswords.get(i);

            if (isTransformable(newPwd, oldPwd)) {
                res.add("YES");
            } else {
                res.add("NO");
            }
        }

        return res;
    }

    private boolean isTransformable(String newPwd, String oldPwd) {
        int idxNew = 0, idxOld = 0;

        while (idxNew < newPwd.length() && idxOld < oldPwd.length()) {
            if (newPwd.charAt(idxNew) == oldPwd.charAt(idxOld) || cyclicNext(newPwd.charAt(idxNew)) == oldPwd.charAt(idxOld)) {
                idxOld++;
            }
            idxNew++;
        }

        return idxOld == oldPwd.length();
    }


    // Get the next character in a cyclic manner
    private char cyclicNext(char ch) {
        return (char) (((ch - 'a' + 1) % 26) + 'a');
    }
}
