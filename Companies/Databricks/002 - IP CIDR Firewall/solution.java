import java.util.*;
import java.math.*;

class Rule {
    final boolean allow;
    final int network; // 32-bit network address
    final int prefixLen; // 0 … 32

    Rule(boolean allow, int network, int prefixLen) {
        this.allow = allow;
        this.network = network;
        this.prefixLen = prefixLen;
    }
}

public class IpFirewall {
    private final List<Rule> rules;

    public IpFirewall(List<List<String>> rules) {
        this.rules = new ArrayList<>();
        for (List<String> r : rules) {
            boolean allow = "ALLOW".equals(r.get(0));
            String cidr = r.get(1);
            String ipPart;
            int prefix;
            if (cidr.contains("/")) {
                String[] p = cidr.split("/");
                ipPart = p[0];
                prefix = Integer.parseInt(p[1]);
            } else { // single host → /32
                ipPart = cidr;
                prefix = 32;
            }
            this.rules.add(new Rule(allow, ipToInt(ipPart), prefix));
        }
    }

    public boolean allowAccess(String ip) {
        int ipInt = ipToInt(ip);
        for (Rule rule : rules) {
            // Check if the IP address matches the network prefix up to prefixLen bits
            if (rule.prefixLen == 0 || ((ipInt ^ rule.network) >>> (32 - rule.prefixLen)) == 0) {
                return rule.allow;
            }
        }
        return false;
    }

    private static int ipToInt(String ip) {
        String[] parts = ip.split("\\.");
        int res = 0;
        for (String part : parts)
            res = (res << 8) | Integer.parseInt(part);
        return res;
    }
}
