import java.util.*;

public class Solution {
    public int calculateUsageCost(Map<String, Object> usageReport, Map<String, Object> pricingTable) {
        String region = (String) usageReport.get("region");
        List<Map<String, Object>> services = (List<Map<String, Object>>) usageReport.get("services");

        if (!pricingTable.containsKey(region)) {
            return -1;
        }

        List<Map<String, Object>> regionRates = (List<Map<String, Object>>) pricingTable.get(region);
        Map<String, Integer> serviceRates = new HashMap<>();

        for (Map<String, Object> entry : regionRates) {
            serviceRates.put((String) entry.get("service"), (Integer) entry.get("rate"));
        }

        int totalCost = 0;
        for (Map<String, Object> item : services) {
            String serviceName = (String) item.get("service");
            int hours = (Integer) item.get("hours");

            if (!serviceRates.containsKey(serviceName)) {
                return -1;
            }

            totalCost += hours * serviceRates.get(serviceName);
        }

        return totalCost;
    }

    public static void test1() {
        Solution solution = new Solution();
        Map<String, Object> usage1 = Map.of(
            "region", "us-east-1",
            "services", List.of(
                Map.of("service", "db.t3.micro", "hours", 20),
                Map.of("service", "ec2.m5.large", "hours", 5)
            )
        );

        Map<String, Object> pricing1 = Map.of(
            "us-east-1", List.of(
                Map.of("service", "db.t3.micro", "rate", 550),
                Map.of("service", "ec2.m5.large", "rate", 1000)
            ),
            "ca-central-1", List.of(
                Map.of("service", "db.t3.micro", "rate", 750),
                Map.of("service", "ec2.m5.large", "rate", 1100)
            )
        );

        int res1 = solution.calculateUsageCost(usage1, pricing1);
        System.out.println(res1); // Expected: 16000
    }

    public static void test2() {
        Solution solution = new Solution();
        Map<String, Object> usage2 = Map.of(
            "region", "ca-central-1",
            "services", List.of(
                Map.of("service", "ec2.m5.large", "hours", 3)
            )
        );

        Map<String, Object> pricing2 = Map.of(
            "ca-central-1", List.of(
                Map.of("service", "ec2.m5.large", "rate", 1100)
            )
        );

        int res2 = solution.calculateUsageCost(usage2, pricing2);
        System.out.println(res2); // Expected: 3300
    }

    public static void test3() {
        Solution solution = new Solution();
        Map<String, Object> usage3 = Map.of(
            "region", "us-east-1",
            "services", List.of(
                Map.of("service", "s3.standard", "hours", 10),
                Map.of("service", "rds.gp2", "hours", 8),
                Map.of("service", "lambda.invocations", "hours", 50)
            )
        );

        Map<String, Object> pricing3 = Map.of(
            "us-east-1", List.of(
                Map.of("service", "s3.standard", "rate", 800),
                Map.of("service", "rds.gp2", "rate", 2000),
                Map.of("service", "lambda.invocations", "rate", 100)
            )
        );

        int res3 = solution.calculateUsageCost(usage3, pricing3);
        System.out.println(res3); // Expected: 29000
    }

    public static void test4() {
        Solution solution = new Solution();
        Map<String, Object> usage4 = Map.of(
            "region", "us-east-1",
            "services", List.of(
                Map.of("service", "db.t3.micro", "hours", 0),
                Map.of("service", "ec2.m5.large", "hours", 5)
            )
        );

        Map<String, Object> pricing4 = Map.of(
            "us-east-1", List.of(
                Map.of("service", "db.t3.micro", "rate", 550),
                Map.of("service", "ec2.m5.large", "rate", 1000)
            )
        );

        int res4 = solution.calculateUsageCost(usage4, pricing4);
        System.out.println(res4); // Expected: 5000
    }

    public static void test5() {
        Solution solution = new Solution();
        Map<String, Object> usage5 = Map.of(
            "region", "eu-central-1",
            "services", List.of(
                Map.of("service", "ec2.m5.large", "hours", 2)
            )
        );

        Map<String, Object> pricing5 = Map.of(
            "us-east-1", List.of(
                Map.of("service", "ec2.m5.large", "rate", 1000)
            )
        );

        int res5 = solution.calculateUsageCost(usage5, pricing5);
        System.out.println(res5); // Expected: -1
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }
}
