import java.util.*;

class Spreadsheet {
    private final Map<String, String> cells;

    public Spreadsheet() {
        this.cells = new HashMap<>();
    }

    public void setCell(String cell, String value) {
        cells.put(cell, value);
    }

    public double getCell(String cell) {
        return dfs(cell, new HashMap<>());
    }

    private double dfs(String cell, Map<String, Double> memo) {
        if (memo.containsKey(cell)) {
            return memo.get(cell);
        }

        String raw = cells.get(cell);
        double value;
        if (raw == null) {
            value = 0.0;
        } else if (raw.charAt(0) != '=') {
            value = Double.parseDouble(raw);
        } else {
            value = evalFormula(raw.substring(1), memo);
        }

        memo.put(cell, value);
        return value;
    }

    private double evalFormula(String expr, Map<String, Double> memo) {
        int opIndex = findOperator(expr);
        String leftTerm = expr.substring(0, opIndex);
        char op = expr.charAt(opIndex);
        String rightTerm = expr.substring(opIndex + 1);

        double leftVal = evalTerm(leftTerm, memo);
        double rightVal = evalTerm(rightTerm, memo);

        if (op == '+') {
            return leftVal + rightVal;
        }
        if (op == '-') {
            return leftVal - rightVal;
        }
        if (op == '*') {
            return leftVal * rightVal;
        }
        return leftVal / rightVal;
    }

    private int findOperator(String expr) {
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                return i;
            }
        }
        return -1;
    }

    private double evalTerm(String term, Map<String, Double> memo) {
        if (isCellRef(term)) {
            return dfs(term, memo);
        }
        return Double.parseDouble(term);
    }

    private boolean isCellRef(String term) {
        if (term.length() < 2) {
            return false;
        }
        char first = term.charAt(0);
        if (first < 'A' || first > 'Z') {
            return false;
        }
        for (int i = 1; i < term.length(); i++) {
            char c = term.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
}
