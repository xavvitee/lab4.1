package work4;

import java.util.*;
/**
 * Демонструє роботу з таблицями та обмеженнями зовнішніх ключів через посередника.
 */

public class Main {

    public static void main(String[] args) {

        DatabaseMediator mediator = new DatabaseMediator();

        Table departments = new Table("Departments");
        Table employees = new Table("Employees");

        departments.setMediator(mediator);
        employees.setMediator(mediator);

        // Створення зовнішнього ключа: Employees.department_id → Departments.id
        ForeignKeyConstraint fk = new ForeignKeyConstraint(
                employees, "department_id",
                departments, "id"
        );

        mediator.registerConstraint(fk);

        // Коректні записи
        Map<String, Object> dep1 = Map.of("id", 10, "name", "IT");
        Map<String, Object> dep2 = Map.of("id", 20, "name", "HR");

        departments.addRecord(new HashMap<>(dep1));
        departments.addRecord(new HashMap<>(dep2));

        employees.addRecord(new HashMap<>(Map.of(
                "id", 1,
                "name", "Chase",
                "department_id", 10
        )));

        // Некоректний запис
        employees.addRecord(new HashMap<>(Map.of(
                "id", 2,
                "name", "Ashley",
                "department_id", 89
        )));
    }
}
