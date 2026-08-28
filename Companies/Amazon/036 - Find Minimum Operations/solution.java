import java.util.*;
import java.math.*;

class Solution {
    public int findMinimumOperations(String image) {
        String rev = "";
        int n = image.length(), ptr = n-1;

        while(ptr >= 0){
            rev = rev + image.charAt(ptr);
            ptr--;
        }

        int longestPrefix = 0;
        for(int i = 0; i < n; i++){
            if(image.charAt(i) == rev.charAt(longestPrefix)){
                longestPrefix++;
            }
        }

        return n - longestPrefix;
     }
}
