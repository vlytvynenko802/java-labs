package lab4.controller;

import lab4.model.Department;
import lab4.model.Human;
import lab4.model.Sex;

import java.util.List;

public class DepartmentCreator {
    private final GroupCreator groupCreator = new GroupCreator();

    public Department create(String name) {
        Human head = new Human("Ірина", "Мельник", "Петрівна", Sex.FEMALE);
        return new Department(name, head, List.of(
                groupCreator.create("124-23-1"),
                groupCreator.create("124-23-2")));
    }
}
