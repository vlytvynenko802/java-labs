package lab3.controller;

import lab3.model.Department;
import lab3.model.Human;
import lab3.model.Sex;

import java.util.List;

public class DepartmentCreator {
    private final GroupCreator groupCreator = new GroupCreator();

    public Department create(String name) {
        Human head = new Human("Ірина", "Мельник", "Петрівна", Sex.FEMALE);
        return new Department(name, head, List.of(groupCreator.create("124-23-1")));
    }
}
