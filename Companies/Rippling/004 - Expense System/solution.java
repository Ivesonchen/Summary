import java.util.*;
import java.math.*;

class Rule {
    String ruleType;
    String id;
    String field;
    String operator; // "EQ", "GT", "LT", "NOT_ALLOWED"
    String value;
    String conditionalField;
    String conditionalValue;

    public Rule(String ruleType, String id, String field, String operator, String value, String conditionalField,
            String conditionalValue) {
        this.ruleType = ruleType;
        this.id = id;
        this.field = field;
        this.operator = operator;
        this.value = value;
        this.conditionalField = conditionalField;
        this.conditionalValue = conditionalValue;
    }
}

class Expense {
    String id;
    String tripId;
    double amount;
    String expenseType;
    String vendorType;
    String vendorName;

    public Expense(String id, String tripId, double amount, String expenseType, String vendorType, String vendorName) {
        this.id = id;
        this.tripId = tripId;
        this.amount = amount;
        this.expenseType = expenseType;
        this.vendorType = vendorType;
        this.vendorName = vendorName;
    }
}

class Solution {
    public List<String> evaluate(List<List<String>> rulesData, List<List<String>> expensesData) {
        List<Rule> rules = parseRules(rulesData);
        List<Expense> expenses = parseExpenses(expensesData);

        List<String> result = new ArrayList<>();
        for (Expense expense : expenses) {
            List<String> violatedRuleIds = new ArrayList<>();
            for (Rule rule : rules) {
                if (isViolated(expense, rule)) {
                    violatedRuleIds.add(rule.id);
                }
            }
            if (!violatedRuleIds.isEmpty()) {
                result.add(expense.id + ": " + String.join("; ", violatedRuleIds));
            }
        }
        return result;
    }

    private boolean isViolated(Expense expense, Rule rule) {
        // Check conditional field first (if exists)
        if (!rule.conditionalField.isEmpty() && !rule.conditionalValue.isEmpty()) {
            String condVal = getFieldValue(expense, rule.conditionalField);
            if (condVal == null || !condVal.equals(rule.conditionalValue)) {
                return false;
            }
        }

        String expenseVal = getFieldValue(expense, rule.field);
        if (expenseVal == null)
            return false;

        String operator = rule.operator;
        String value = rule.value;

        if (operator.equals("EQ")) {
            return expenseVal.equals(value);
        } else if (operator.equals("GT")) {
            return Double.parseDouble(expenseVal) > Double.parseDouble(value);
        } else if (operator.equals("LT")) {
            return Double.parseDouble(expenseVal) < Double.parseDouble(value);
        } else if (operator.equals("NOT_ALLOWED")) {
            return expenseVal.equals(value);
        }
        return false;
    }

    private String getFieldValue(Expense expense, String field) {
        if (field.equals("id"))
            return expense.id;
        if (field.equals("tripId"))
            return expense.tripId;
        if (field.equals("amount"))
            return String.valueOf(expense.amount);
        if (field.equals("expenseType"))
            return expense.expenseType;
        if (field.equals("vendorType"))
            return expense.vendorType;
        if (field.equals("vendorName"))
            return expense.vendorName;
        return null;
    }

    private List<Rule> parseRules(List<List<String>> rulesData) {
        List<Rule> rules = new ArrayList<>();
        for (List<String> ruleData : rulesData) {

            String ruleType = ruleData.get(0);
            String id = ruleData.get(1);
            String field = ruleData.get(2);
            String operator = ruleData.get(3);
            String value = ruleData.get(4);
            String conditionalField = ruleData.get(5);
            String conditionalValue = ruleData.get(6);
            rules.add(new Rule(ruleType, id, field, operator, value, conditionalField, conditionalValue));
        }
        return rules;
    }

    private List<Expense> parseExpenses(List<List<String>> expensesData) {
        List<Expense> expenses = new ArrayList<>();
        for (List<String> expenseData : expensesData) {
            String id = expenseData.get(0);
            String tripId = expenseData.get(1);
            double amount = Double.parseDouble(expenseData.get(2));
            String expenseType = expenseData.get(3);
            String vendorType = expenseData.get(4);
            String vendorName = expenseData.get(5);
            expenses.add(new Expense(id, tripId, amount, expenseType, vendorType, vendorName));
        }
        return expenses;
    }
}
