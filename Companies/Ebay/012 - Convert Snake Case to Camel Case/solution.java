class Solution {

    public String solution(String src) {
        StringBuilder res = new StringBuilder();
        int n = src.length();
        int i = 0;

        while (i < n) {
            if (!isLower(src.charAt(i)) && src.charAt(i) != '_') {
                res.append(src.charAt(i));
                i++;
                continue;
            }

            int start = i;

            // Consume leading underscores.
            while (i < n && src.charAt(i) == '_') {
                i++;
            }

            int bodyStart = i;
            boolean hasInternalUnderscore = false;
            boolean validBody = false;

            // Consume body: lowercase words joined by single underscores.
            while (i < n && isLower(src.charAt(i))) {
                validBody = true;

                while (i < n && isLower(src.charAt(i))) {
                    i++;
                }

                if (i < n && src.charAt(i) == '_' && i + 1 < n && isLower(src.charAt(i + 1))) {
                    hasInternalUnderscore = true;
                    i++;
                } else {
                    break;
                }
            }

            int bodyEnd = i;

            // Consume trailing underscores.
            while (i < n && src.charAt(i) == '_') {
                i++;
            }

            if (!validBody || !hasInternalUnderscore) {
                res.append(src, start, i);
                continue;
            }

            // Emit leading underscores, converted body, trailing underscores.
            res.append(src, start, bodyStart);

            boolean upperNext = false;
            for (int j = bodyStart; j < bodyEnd; j++) {
                char c = src.charAt(j);
                if (c == '_') {
                    upperNext = true;
                } else if (upperNext) {
                    res.append(Character.toUpperCase(c));
                    upperNext = false;
                } else {
                    res.append(c);
                }
            }

            res.append(src, bodyEnd, i);
        }

        return res.toString();
    }

    private boolean isLower(char c) {
        return c >= 'a' && c <= 'z';
    }
}
