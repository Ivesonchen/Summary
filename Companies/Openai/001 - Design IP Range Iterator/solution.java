public class IPv4Iterator {
    private static final long MAX_IP = ipToLong("255.255.255.255");
    private long current;

    public IPv4Iterator(String startIp) {
        this.current = ipToLong(startIp);
    }

    public boolean hasNext() {
        return current <= MAX_IP;
    }

    public String next() {
        String ip = longToIp(current);
        current++;
        return ip;
    }

    private static long ipToLong(String ip) {
        String[] parts = ip.split("\\.");
        long result = 0;
        for (String part : parts) {
            result = result * 256 + Long.parseLong(part);
        }
        return result;
    }

    private static String longToIp(long val) {
        long num = val;
        long d = num % 256;
        num = num / 256;
        long c = num % 256;
        num = num / 256;
        long b = num % 256;
        num = num / 256;
        long a = num % 256;
        return a + "." + b + "." + c + "." + d;
    }
}
