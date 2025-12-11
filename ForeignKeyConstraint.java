package work4;

import java.util.Map;

/**
 * Описує обмеження зовнішнього ключа між двома таблицями.
 * Забезпечує перевірку коректності значень у дочірній таблиці згідно з батьківською.
 */
public class ForeignKeyConstraint {

    private final Table childTable;
    private final String childField;
    private final Table parentTable;
    private final String parentField;

    public ForeignKeyConstraint(Table childTable, String childField,
                                Table parentTable, String parentField) {
        this.childTable = childTable;
        this.childField = childField;
        this.parentTable = parentTable;
        this.parentField = parentField;
    }

    public Table getChildTable() {
        return childTable;
    }

    public Table getParentTable() {
        return parentTable;
    }

    /** Перевіряє, чи є вставка до дочірньої таблиці коректною */
    public boolean isValid(Map<String, Object> childRecord) {
        Object childValue = childRecord.get(childField);
        return parentTable.containsValue(parentField, childValue);
    }

    /** Перевіряє, чи залежить якась дочірня таблиця від цього ключа батьківської */
    public boolean isChildReferencing(Object parentKeyValue) {
        return childTable.containsValue(childField, parentKeyValue);
    }

    @Override
    public String toString() {
        return childTable.getName() + "." + childField + " -> " +
                parentTable.getName() + "." + parentField;
    }
}

