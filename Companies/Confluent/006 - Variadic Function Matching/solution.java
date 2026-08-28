import java.util.*;
import java.math.*;

class Function {
    String name;
    List<String> argumentTypes;
    boolean isVariadic;

    Function(String name, List<String> argumentTypes, boolean isVariadic) {
        this.name = name;
        this.argumentTypes = argumentTypes;
        this.isVariadic = isVariadic;
    }
}

class FunctionLibrary {
    private Set<Function> functions = new HashSet<>();

    public FunctionLibrary(List<List<String>> functions) {
        for (List<String> function : functions) {
            String name = function.get(0);
            boolean isVariadic = Boolean.parseBoolean(function.get(1));
            List<String> argumentTypes = function.subList(2, function.size());
            this.functions.add(new Function(name, argumentTypes, isVariadic));
        }
    }

    public List<String> findMatches(List<String> argumentTypes) {
        List<String> result = new ArrayList<>();
        for (Function function : functions) {
            if (isMatch(function, argumentTypes)) {
                result.add(function.name);
            }
        }
        return result;
    }

    private boolean isMatch(Function function, List<String> argumentTypes) {
        if (function.isVariadic) {
            int funcArgsSize = function.argumentTypes.size();
            int fixedArgsSize = funcArgsSize - 1; // Excluding the variadic argument
            if (argumentTypes.size() < fixedArgsSize + 1) {
                return false; // Need at least one variadic argument
            }
            // Check fixed arguments
            for (int i = 0; i < fixedArgsSize; i++) {
                if (i >= argumentTypes.size() || !argumentTypes.get(i).equals(function.argumentTypes.get(i))) {
                    return false;
                }
            }
            // Check variadic arguments
            String variadicType = function.argumentTypes.get(funcArgsSize - 1);
            for (int i = fixedArgsSize; i < argumentTypes.size(); i++) {
                if (!argumentTypes.get(i)
                        .equals(variadicType)) {
                    return false;
                }
            }
            return true;
        } else {
            if (function.argumentTypes.size() != argumentTypes.size()) {
                return false;
            }
            for (int i = 0; i < argumentTypes.size(); i++) {
                if (!argumentTypes.get(i).equals(function.argumentTypes.get(i))) {
                    return false;
                }
            }
            return true;
        }
    }
}
