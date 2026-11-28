package lab3.controller;

import lab3.model.Faculty;
import lab3.model.Human;
import lab3.model.Sex;

import java.util.List;

public class FacultyCreator {
    private final DepartmentCreator departmentCreator = new DepartmentCreator();

    public Faculty create(String name) {
        Human head = new Human("Олег", "Шевченко", "Іванович", Sex.MALE);
        return new Faculty(name, head,
                List.of(departmentCreator.create("Системний аналіз")));
    }
}
