package work4;

import java.util.*;

/**
 * Представляє таблицю бази даних. Делегує перевірку зовнішніх ключів класу DatabaseMediator.
 */
public class Table implements Iterable<Map<String, Object>> {

    private final String name;
    private final List<Map<String, Object>> rows = new ArrayList<>();
    private DatabaseMediator mediator;

    public Table(String name) {
        this.name = name;
    }

    public void setMediator(DatabaseMediator mediator) {
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    /** Додає новий рядок після перевірки посередником */
    public void addRecord(Map<String, Object> record) {
        System.out.println("Attempting to add record to " + name + ": " + record);

        if (mediator != null && !mediator.validateInsert(this, record)) {
            System.out.println("Insert rejected by mediator.");
            return;
        }

        rows.add(record);
        System.out.println("Record added to " + name);
    }

    /** Видаляє рядки батьківської таблиці лише якщо це дозволяє посередник */
    public void deleteRecord(Map<String, Object> record) {
        Object keyValue = record.values().iterator().next();
        if (mediator != null && !mediator.validateParentUpdate(this, keyValue)) {
            System.out.println("Delete rejected by mediator.");
            return;
        }

        rows.remove(record);
        System.out.println("Record deleted from " + name);
    }

    /** Допоміжний метод для перевірки зовнішніх ключів */
    public boolean containsValue(String field, Object value) {
        for (Map<String, Object> row : rows) {
            if (Objects.equals(row.get(field), value)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Iterator<Map<String, Object>> iterator() {
        return rows.iterator();
    }
}
