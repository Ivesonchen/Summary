import java.util.*;

class Employee {
    String name;
    List<Employee> reports;

    Employee(String name) {
        this.name = name;
        this.reports = new ArrayList<>();
    }
}

public class Company {
    private Employee root;

    public Company(Employee root) {
        this.root = root;

    }

    public Employee findLowestCommonManager(Employee emp1, Employee emp2) {
        return helper(this.root, emp1, emp2);
    }

    public Employee helper(Employee root, Employee emp1, Employee emp2){
        if (root == null)
            return null;
        if (root == emp1 || root == emp2)
            return root;

        int foundCount = 0;
        Employee tempManager = null;

        for (Employee report : root.reports) {
            Employee manager = helper(report, emp1, emp2);
            if (manager != null) {
                foundCount++;
                if (foundCount == 2) {
                    return root;
                }
                tempManager = manager;
            }
        }

        return tempManager;
    }

    public static void main(String[] args) {
        testCase1();
        testCase2();
        testCase3();
    }

    private static void testCase1() {
        //             CEO
        //         /        \
        //        VP1       VP2
        //      /     \
        // Manager1  Manager2
        //    |         |
        //  Lead1      Lead2
        //    |          |
        // Engineer1  Engineer2

        Employee ceo = new Employee("CEO");
        Employee vp1 = new Employee("VP1");
        Employee vp2 = new Employee("VP2");
        Employee manager1 = new Employee("Manager1");
        Employee manager2 = new Employee("Manager2");
        Employee lead1 = new Employee("Lead1");
        Employee lead2 = new Employee("Lead2");
        Employee engineer1 = new Employee("Engineer1");
        Employee engineer2 = new Employee("Engineer2");
        ceo.reports.add(vp1);
        ceo.reports.add(vp2);
        vp1.reports.add(manager1);
        vp1.reports.add(manager2);
        manager1.reports.add(lead1);
        manager2.reports.add(lead2);
        lead1.reports.add(engineer1);
        lead2.reports.add(engineer2);

        System.out.println("========== Test Case 1 ==========");
        Company company = new Company(ceo);
        System.out.println("LCM of Engineer1 and Engineer2: " +
                company.findLowestCommonManager(engineer1, engineer2).name); // Expected output: VP1
        System.out.println("LCM of Engineer1 and Manager2: " +
                company.findLowestCommonManager(engineer1, manager2).name); // Expected output: VP1
        System.out.println("LCM of Lead1 and VP2: " +
                company.findLowestCommonManager(lead1, vp2).name); // Expected output: CEO
    }

    private static void testCase2() {
        /*
                      Director
                    /    |    \
                  PM1   PM2   PM3
                 /  \    |    /  \
               TL1  TL2 TL3  TL4  TL5
              / |   |    |    |   / \
            D1  D2  D3   D4   D5  D6  D7
        */

        Employee director = new Employee("Director");
        Employee pm1 = new Employee("PM1");
        Employee pm2 = new Employee("PM2");
        Employee pm3 = new Employee("PM3");
        Employee tl1 = new Employee("TL1");
        Employee tl2 = new Employee("TL2");
        Employee tl3 = new Employee("TL3");
        Employee tl4 = new Employee("TL4");
        Employee tl5 = new Employee("TL5");
        Employee dev1 = new Employee("Dev1");
        Employee dev2 = new Employee("Dev2");
        Employee dev3 = new Employee("Dev3");
        Employee dev4 = new Employee("Dev4");
        Employee dev5 = new Employee("Dev5");
        Employee dev6 = new Employee("Dev6");
        Employee dev7 = new Employee("Dev7");
        director.reports.add(pm1);
        director.reports.add(pm2);
        director.reports.add(pm3);
        pm1.reports.add(tl1);
        pm1.reports.add(tl2);
        pm2.reports.add(tl3);
        pm3.reports.add(tl4);
        pm3.reports.add(tl5);
        tl1.reports.add(dev1);
        tl1.reports.add(dev2);
        tl2.reports.add(dev3);
        tl3.reports.add(dev4);
        tl4.reports.add(dev5);
        tl5.reports.add(dev6);
        tl5.reports.add(dev7);

        System.out.println("========== Test Case 2 ==========");
        Company company = new Company(director);
        System.out.println("LCM of Dev1 and Dev3: " +
                company.findLowestCommonManager(dev1, dev3).name); // Expected: PM1
        System.out.println("LCM of Dev2 and Dev4: " +
                company.findLowestCommonManager(dev2, dev4).name); // Expected: Director
        System.out.println("LCM of Dev6 and Dev7: " +
                company.findLowestCommonManager(dev6, dev7).name); // Expected: TL5
        System.out.println("LCM of TL1 and PM3: " +
                company.findLowestCommonManager(tl1, pm3).name); // Expected: Director
    }

    private static void testCase3() {
        /*
                        CTO
                        /  \
                      VP1   VP2
                     /     /   \
                    D1    D2    D3
                   / \   / \   / | \
                  A1 A2 B1 B2 C1 C2 C3
                  |      |     \
                 AA1    BB1    CC1
                  |      |       \
                 AAA1   BBB1     CCC1
        */

        Employee cto = new Employee("CTO");
        Employee vp1 = new Employee("VP1");
        Employee vp2 = new Employee("VP2");
        Employee d1 = new Employee("D1");
        Employee d2 = new Employee("D2");
        Employee d3 = new Employee("D3");
        Employee a1 = new Employee("A1");
        Employee a2 = new Employee("A2");
        Employee b1 = new Employee("B1");
        Employee b2 = new Employee("B2");
        Employee c1 = new Employee("C1");
        Employee c2 = new Employee("C2");
        Employee c3 = new Employee("C3");
        Employee aa1 = new Employee("AA1");
        Employee bb1 = new Employee("BB1");
        Employee cc1 = new Employee("CC1");
        Employee aaa1 = new Employee("AAA1");
        Employee bbb1 = new Employee("BBB1");
        Employee ccc1 = new Employee("CCC1");
        cto.reports.add(vp1);
        cto.reports.add(vp2);
        vp1.reports.add(d1);
        vp2.reports.add(d2);
        vp2.reports.add(d3);
        d1.reports.add(a1);
        d1.reports.add(a2);
        d2.reports.add(b1);
        d2.reports.add(b2);
        d3.reports.add(c1);
        d3.reports.add(c2);
        d3.reports.add(c3);
        a1.reports.add(aa1);
        b2.reports.add(bb1);
        c3.reports.add(cc1);
        aa1.reports.add(aaa1);
        bb1.reports.add(bbb1);
        cc1.reports.add(ccc1);

        System.out.println("========== Test Case 3 ==========");
        Company company = new Company(cto);
        System.out.println("LCM of AAA1 and BBB1: " + company.findLowestCommonManager(aaa1, bbb1).name); // Expected:  CTO
        System.out.println("LCM of AAA1 and A2: " + company.findLowestCommonManager(aaa1, a2).name); // Expected: D1
        System.out.println("LCM of BBB1 and CCC1: " + company.findLowestCommonManager(bbb1, ccc1).name); // Expected: VP2
        System.out.println("LCM of C1 and C3: " + company.findLowestCommonManager(c1, c3).name); // Expected: D3
        System.out.println("LCM of D1 and VP2: " + company.findLowestCommonManager(d1, vp2).name); // Expected: CTO
    }
}
