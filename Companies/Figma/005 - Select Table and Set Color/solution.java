import java.util.*;
import java.math.*;

class Table {
    private final int numRows;
    private final int numColumns;

    private String tableColor;
    private final Map<Integer, String> rowColors;
    private final Map<Integer, Map<Integer, String>> cellColors;

    private static final int NONE = 0;
    private static final int TABLE = 1;
    private static final int ROW = 2;
    private static final int CELL = 3;

    private int selType;
    private int selRow;
    private int selCol;

    public Table(int numRows, int numColumns) {
        this.numRows = numRows;
        this.numColumns = numColumns;
        this.tableColor = "";
        this.rowColors = new HashMap<>();
        this.cellColors = new HashMap<>();

        this.selType = NONE;
        this.selRow = -1;
        this.selCol = -1;
    }

    public void selectTable() {
        selType = TABLE;
    }

    public void selectRow(int rowIndex) {
        selType = ROW;
        selRow = rowIndex;
    }

    public void selectCell(int rowIndex, int columnIndex) {
        selType = CELL;
        selRow = rowIndex;
        selCol = columnIndex;
    }

    // Cascading lookup: cell → row → table
    public String getColor(int rowIndex, int columnIndex) {
        Map<Integer, String> rowCells = cellColors.get(rowIndex);
        if (rowCells != null && rowCells.containsKey(columnIndex)) {
            return rowCells.get(columnIndex);
        }

        if (rowColors.containsKey(rowIndex)) {
            return rowColors.get(rowIndex);
        }

        return tableColor;
    }

    public void setColorOnSelection(String color) {
        if (selType == TABLE) {
            tableColor = color;
            rowColors.clear();
            cellColors.clear();
        } else if (selType == ROW) {
            rowColors.put(selRow, color);
            cellColors.remove(selRow);
        } else if (selType == CELL) {
            if (!cellColors.containsKey(selRow)) {
                cellColors.put(selRow, new HashMap<>());
            }
            cellColors.get(selRow).put(selCol, color);
        }
    }
}
