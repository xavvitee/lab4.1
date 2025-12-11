package work4;

import java.util.*;

/**
 * Медіатор, який координує взаємодію між таблицями
 * та перевіряє обмеження зовнішніх ключів.
 */
public class DatabaseMediator {

    private final List<ForeignKeyConstraint> constraints = new ArrayList<>();

    public void registerConstraint(ForeignKeyConstraint fk) {
        constraints.add(fk);
        System.out.println("Registered FK: " + fk);
    }

    /** Викликається, коли таблиця намагається вставити запис */
    public boolean validateInsert(Table table, Map<String, Object> record) {
        for (ForeignKeyConstraint fk : constraints) {
            if (fk.getChildTable() == table) {
                if (!fk.isValid(record)) {
                    System.out.println("ERROR: Insert violates FK: " + fk);
                    return false;
                }
            }
        }
        return true;
    }

    /** Викликається, коли змінюється батьківська таблиця */
    public boolean validateParentUpdate(Table parent, Object parentKeyValue) {
        for (ForeignKeyConstraint fk : constraints) {
            if (fk.getParentTable() == parent) {
                if (fk.isChildReferencing(parentKeyValue)) {
                    System.out.println("ERROR: Cannot update/delete parent record because child references it");
                    return false;
                }
            }
        }
        return true;
    }
}

