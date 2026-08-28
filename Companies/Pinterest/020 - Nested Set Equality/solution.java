import java.util.*;

/**
 * This is the class that allows for representing nested strings.
 * Each instance of NestedString either holds a single string or a list of NestedString objects.
 */
class NestedString {

    private String str;
    private List<NestedString> list;

    // Constructor initializes a NestedString holding a single string.
    public NestedString(String str) {
        this.str = str;
        this.list = null;
    }

    // Constructor initializes a NestedString holding a nested list of strings.
    public NestedString(List<NestedString> list) {
        this.str = null;
        this.list = list;
    }

    // @return true if this NestedString holds a single string, rather than a nested list.
    public boolean isString() {
        return str != null;
    }

    // @return the string this NestedString holds, if it holds a single string.
    // Return null if this NestedString holds a nested list.
    public String getString() {
        return str;
    }

    // @return the nested list that this NestedString holds, if it holds a nested list.
    // Return null if this NestedString holds a single string.
    public List<NestedString> getList() {
        return list;
    }

    // Factory method to create a NestedString from a mix of strings and NestedString objects.
    // Strings are wrapped into NestedString instances; NestedString elements are added directly.
    public static NestedString createNestedList(Object... elements) {
        List<NestedString> list = new ArrayList<>();
        for (Object elem : elements) {
            if (elem instanceof String) {
                list.add(new NestedString((String) elem));
            } else if (elem instanceof NestedString) {
                list.add((NestedString) elem);
            }
        }
        return new NestedString(list);
    }
}

public class Solution {
    public boolean setEquals(List<NestedString> nestedSet1, List<NestedString> nestedSet2) {
        // Convert both sets to normalized form (sorted sets)
        Set<String> normalizedSet1 = toNormalizedForm(nestedSet1);
        Set<String> normalizedSet2 = toNormalizedForm(nestedSet2);
        
        // Compare normalized forms
        return normalizedSet1.equals(normalizedSet2);
    }
    
    private Set<String> toNormalizedForm(List<NestedString> nestedSet) {
        Set<String> result = new HashSet<>();
        for (NestedString ne : nestedSet) {
            result.add(normalizedize(ne));
        }
        return result;
    }
    
    private String normalizedize(NestedString ne) {
        if (ne.isString()) {
            return "\"" + ne.getString() + "\"";
        } else {
            List<String> childNormalized = new ArrayList<>();
            for (NestedString child : ne.getList()) {
                childNormalized.add(normalizedize(child));
            }
            Collections.sort(childNormalized);
            return "[" + String.join(",", childNormalized) + "]";
        }
    }
    
    // Helper method to print nested list
    private static String printNestedList(List<NestedString> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < list.size(); i++) {
            NestedString ne = list.get(i);
            if (ne.isString()) {
                sb.append("\"").append(ne.getString()).append("\"");
            } else {
                sb.append(printNestedList(ne.getList()));
            }
            if (i < list.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        
        // Test Case 1
        List<NestedString> set1 = Arrays.asList(
            new NestedString("a"),
            NestedString.createNestedList(
                "b", 
                NestedString.createNestedList("c"), 
                "d"
            )
        );
        List<NestedString> set2 = Arrays.asList(
            NestedString.createNestedList(
                "d", 
                "b", 
                NestedString.createNestedList("c")
            ),
            new NestedString("a")
        );
        System.out.println("Test Case 1:");
        System.out.println("List 1: " + printNestedList(set1));
        System.out.println("List 2: " + printNestedList(set2));
        System.out.println("Result: " + sol.setEquals(set1, set2) + "\n");
        
        // Test Case 2
        List<NestedString> set3 = Arrays.asList(
            new NestedString("a"),
            NestedString.createNestedList(
                "b", 
                NestedString.createNestedList("c")
            )
        );
        List<NestedString> set4 = Arrays.asList(
            new NestedString("a"),
            NestedString.createNestedList("b", "c")
        );
        System.out.println("Test Case 2:");
        System.out.println("List 1: " + printNestedList(set3));
        System.out.println("List 2: " + printNestedList(set4));
        System.out.println("Result: " + sol.setEquals(set3, set4) + "\n");
        
        // Test Case 3
        List<NestedString> set5 = new ArrayList<>();
        List<NestedString> set6 = new ArrayList<>();
        System.out.println("Test Case 3:");
        System.out.println("List 1: " + printNestedList(set5));
        System.out.println("List 2: " + printNestedList(set6));
        System.out.println("Result: " + sol.setEquals(set5, set6) + "\n");
        
        // Test Case 4
        List<NestedString> set7 = Arrays.asList(
            new NestedString("x"),
            new NestedString("x"),
            NestedString.createNestedList("y", "z", "z"),
            NestedString.createNestedList(
                NestedString.createNestedList("a")
            )
        );
        List<NestedString> set8 = Arrays.asList(
            NestedString.createNestedList(
                NestedString.createNestedList("a")
            ),
            new NestedString("x"),
            NestedString.createNestedList("z", "y", "z"),
            new NestedString("x")
        );
        System.out.println("Test Case 4:");
        System.out.println("List 1: " + printNestedList(set7));
        System.out.println("List 2: " + printNestedList(set8));
        System.out.println("Result: " + sol.setEquals(set7, set8) + "\n");
        
        // Test Case 5: Same structure but different content
        List<NestedString> set9 = Arrays.asList(
            new NestedString("a"),
            NestedString.createNestedList("b", "c"),
            new NestedString("d")
        );
        List<NestedString> set10 = Arrays.asList(
            new NestedString("a"),
            NestedString.createNestedList("b", "x"),
            new NestedString("d")
        );
        System.out.println("Test Case 5:");
        System.out.println("List 1: " + printNestedList(set9));
        System.out.println("List 2: " + printNestedList(set10));
        System.out.println("Result: " + sol.setEquals(set9, set10) + "\n");
    }
}
