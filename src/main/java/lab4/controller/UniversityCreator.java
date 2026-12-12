package lab4.controller;

import lab4.model.Human;
import lab4.model.Sex;
import lab4.model.University;

import java.util.List;

public class UniversityCreator {
    private final FacultyCreator facultyCreator = new FacultyCreator();

    public University create(String name) {
        Human head = new Human("Олександр", "Азюковський", "Олександрович", Sex.MALE);
        return new University(name, head,
                List.of(
                        facultyCreator.create("Інформаційні технології"),
                        facultyCreator.create("Інженерія")));
    }
}
