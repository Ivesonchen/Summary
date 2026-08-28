import java.util.*;
import java.math.*;

class PalindromeStream {
    private long forwardHash;
    private long backwardHash;
    private long base;
    private long mod;
    private int length;
    private List<Long> basePowers;  // basePowers[i] = base^i % mod
    
    public PalindromeStream() {
        this.forwardHash = 0;
        this.backwardHash = 0;
        this.base = 31;
        this.mod = 1000000007L;
        this.length = 0;
        this.basePowers = new ArrayList<>();
        this.basePowers.add(1L);  // basePowers[i] = base^i % mod
    }

    public void track(char c) {
        long charVal = (long)(c - 'a') + 1;
        
        // Extend base powers if needed
        if (this.length >= this.basePowers.size()) {
            long lastPower = this.basePowers.get(this.basePowers.size() - 1);
            this.basePowers.add((lastPower * this.base) % this.mod);
        }
        
        // Update forward hash: add new character at the end
        this.forwardHash = (this.forwardHash * this.base + charVal) % this.mod;
        
        // Update backward hash: add new character at the beginning with appropriate weight
        this.backwardHash = (charVal * this.basePowers.get(this.length) + this.backwardHash) % this.mod;
        
        this.length++;
    }

    public boolean isPalindrome() {
        return this.forwardHash == this.backwardHash;
    }
}
