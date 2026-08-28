public class Solution {
    public boolean isValidDate(int a, int b, int c) {
        // Generate all 6 permutations of the three integers
        int[][] permutations = {
                {a, b, c},
                {a, c, b},
                {b, a, c},
                {b, c, a},
                {c, a, b},
                {c, b, a}
        };

        // Iterate through each permutation and check if it forms a valid date
        for (int[] perm : permutations) {
            // Check Format 1: yyyy-MM-dd
            if (isValidDateFormat(perm[0], perm[1], perm[2])) {
                return true;
            }
            // Check Format 2: MM-dd-yyyy
            if (isValidDateFormat(perm[2], perm[0], perm[1])) {
                return true;
            }
            // Check Format 3: dd-MM-yyyy
            if (isValidDateFormat(perm[2], perm[1], perm[0])) {
                return true;
            }
        }

        // If none of the permutations form a valid date, return false
        return false;
    }

    private boolean isValidDateFormat(int year, int month, int day) {
        // Validate year range
        if (year < 1 || year > 9999) {
            return false;
        }

        // Validate month range
        if (month < 1 || month > 12) {
            return false;
        }

        // Determine the number of days in the given month
        int[] daysInMonth = {
                31, // January
                isLeapYear(year) ? 29 : 28, // February
                31, // March
                30, // April
                31, // May
                30, // June
                31, // July
                31, // August
                30, // September
                31, // October
                30, // November
                31  // December
        };

        // Validate day range
        if (day < 1 || day > daysInMonth[month - 1]) {
            return false;
        }

        // All validations passed
        return true;
    }

    private boolean isLeapYear(int year) {
        if (year % 4 != 0) {
            return false;
        } else if (year % 100 != 0) {
            return true;
        } else {
            return (year % 400 == 0);
        }
    }
}
