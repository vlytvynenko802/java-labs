package lab3.controller;

import lab3.model.Human;
import lab3.model.Sex;
import lab3.model.University;

import java.util.List;

public class UniversityCreator {
    private final FacultyCreator facultyCreator = new FacultyCreator();

    public University create(String name) {
        Human head = new Human("Олександр", "Азюковський", "Олександрович", Sex.MALE);
        return new University(name, head,
                List.of(facultyCreator.create("Інформаційні технології")));
    }
}