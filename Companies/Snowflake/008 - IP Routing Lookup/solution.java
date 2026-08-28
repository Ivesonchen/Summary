import java.util.*;
import java.math.*;

class TrieNode {
    TrieNode zero; // Following a 0 bit
    TrieNode one; // Following a 1 bit
    String nextHop;
}

public class Solution {
    public List<String> routeLookup(String[][] routes, String[] queries) {
        TrieNode root = new TrieNode();
        // Build trie with given routes
        for (String[] route : routes) {
            String prefix = route[0];
            String hop = route[1];
            String[] sp = prefix.split("/");
            int baseIp = ipToInt(sp[0]);
            int len = Integer.parseInt(sp[1]);
            TrieNode node = root;
            // Insert bits for the prefix length
            for (int i = 31; i >= 32 - len; i--) {
                int bit = (baseIp >> i) & 1;
                if (bit == 0) {
                    if (node.zero == null)
                        node.zero = new TrieNode();
                    node = node.zero;
                } else {
                    if (node.one == null)
                        node.one = new TrieNode();
                    node = node.one;
                }
            }
            // Assign nextHop at the end of the prefix
            node.nextHop = hop;
        }

        List<String> result = new ArrayList<>();
        // Query each IP by traversing trie and keeping track of last matched hop
        for (String q : queries) {
            int ip = ipToInt(q);
            TrieNode node = root;
            String match = "";
            for (int i = 31; i >= 0 && node != null; i--) {
                if (node.nextHop != null) {
                    match = node.nextHop;
                }
                int bit = (ip >> i) & 1;
                node = (bit == 0) ? node.zero : node.one;
            }
            // Check node at end for exact /32 match
            if (node != null && node.nextHop != null) {
                match = node.nextHop;
            }
            result.add(match);
        }
        return result;
    }

    // Convert dotted IPv4 string to 32-bit integer
    private int ipToInt(String ip) {
        String[] parts = ip.split("\\.");
        int res = 0;
        for (String part : parts) {
            res = (res << 8) | Integer.parseInt(part);
        }
        return res;
    }
}
