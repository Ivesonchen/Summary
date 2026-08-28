import java.util.*;
import java.math.*;

class Table {
    Map<String, Integer> colIndex;
    LinkedHashMap<Integer, List<Object>> rows;
    int nextId;

    Table(List<String> columnNames) {
        this.colIndex = new HashMap<>();
        for (int i = 0; i < columnNames.size(); i++) {
            colIndex.put(columnNames.get(i), i);
        }
        this.rows = new LinkedHashMap<>();
        this.nextId = 0;
    }
}

class SQLManager {
    private Map<String, Table> tables;

    public SQLManager() {
        this.tables = new HashMap<>();
    }

    public void createTable(String tableName, List<String> columnNames) {
        Table table = new Table(columnNames);
        tables.put(tableName, table);
    }

    public void insert(String tableName, List<String> values) {
        Table table = tables.get(tableName);
        List<Object> parsedValues = new ArrayList<>();
        for (String value : values) {
            parsedValues.add(parseValue(value));
        }
        int rowId = table.nextId;
        table.nextId = table.nextId + 1;
        table.rows.put(rowId, parsedValues);
    }

    public List<Integer> select(String tableName, List<List<String>> conditions, List<String> orderBy) {
        Table table = tables.get(tableName);
        List<Integer> matchingIds = new ArrayList<>();

        // Filter rows based on conditions
        for (Map.Entry<Integer, List<Object>> entry : table.rows.entrySet()) {
            int rowId = entry.getKey();
            List<Object> row = entry.getValue();

            boolean matchesAll = true;
            for (List<String> condition : conditions) {
                if (!match(table, row, condition)) {
                    matchesAll = false;
                    break;
                }
            }

            if (matchesAll) {
                matchingIds.add(rowId);
            }
        }

        // Sort if orderBy is specified
        if (!orderBy.isEmpty()) {
            matchingIds.sort((id1, id2) -> {
                List<Object> row1 = table.rows.get(id1);
                List<Object> row2 = table.rows.get(id2);

                for (String colName : orderBy) {
                    int colIdx = table.colIndex.get(colName);
                    Object val1 = row1.get(colIdx);
                    Object val2 = row2.get(colIdx);

                    int cmp = compare(val1, val2);
                    if (cmp != 0) {
                        return cmp;
                    }
                }
                return 0;
            });
        }

        return matchingIds;
    }

    private Object parseValue(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return s;
        }
    }

    private int compare(Object a, Object b) {
        if (a instanceof Integer && b instanceof Integer) {
            return ((Integer) a).compareTo((Integer) b);
        } else if (a instanceof String && b instanceof String) {
            return ((String) a).compareTo((String) b);
        }
        return 0;
    }

    // Check if a row matches a condition
    private boolean match(Table table, List<Object> row, List<String> condition) {
        String colName = condition.get(0);
        String operator = condition.get(1);
        String valueStr = condition.get(2);

        int colIdx = table.colIndex.get(colName);
        Object rowValue = row.get(colIdx);
        Object condValue = parseValue(valueStr);

        int cmp = compare(rowValue, condValue);

        switch (operator) {
        case "=":
            return cmp == 0;
        case ">":
            return cmp > 0;
        case "<":
            return cmp < 0;
        default:
            return false;
        }
    }
}
