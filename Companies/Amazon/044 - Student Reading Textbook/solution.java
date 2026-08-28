import java.util.*;
import java.math.*;

class Solution {
    public int minimumPagesPerDay(int[] chapters, int days) {
        int left = 1; // Read 1 page at least per day
        int right = 0;

        // Find the possible max value
        for(int pages: chapters) {
            right = Math.max(right, pages);
        }

        int result = -1;
        while(left <= right) {
            int mid = left + (right - left) / 2;
            if (canComplete(chapters, days, mid)) {
                result = mid; // If possible, try with fewer pages per day
                right = mid - 1;
            } else {
                left = mid + 1; // Increase pages per day
            }
        }
        return result;
    }

    private boolean canComplete(int[] chapters, int days, int pagesPerDay) {
        int daysRequired = 0; // Start with the first day
        int index = 0;
        int restOfCurChapter = chapters[index];

        while(index < chapters.length) {
            if(daysRequired == days) return false; // If we've used up all days, return false
            
            if(pagesPerDay >= restOfCurChapter) {
                index++; // Move to the next chapter
                if (index < chapters.length) {
                    restOfCurChapter = chapters[index]; // Set the pages for the next chapter
                }
            } else {
                // If not, reduce pages for the current chapter and increment days
                restOfCurChapter = restOfCurChapter - pagesPerDay;
            }

            daysRequired++;
        }
        
        return true;
    }
}
