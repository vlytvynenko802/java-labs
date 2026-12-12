package lab4.controller;

import lab4.model.Group;
import lab4.model.Sex;
import lab4.model.Student;

import java.util.List;

public class GroupCreator {
    private final StudentCreator studentCreator = new StudentCreator();

    public Group create(String name) {
        Student firstStudent = studentCreator.create(
                "Олена", "Коваль", "Ігорівна", Sex.FEMALE);
        Student secondStudent = studentCreator.create(
                "Андрій", "Бондар", "Олегович", Sex.MALE);

        return new Group(name, firstStudent, List.of(firstStudent, secondStudent));
    }
}
