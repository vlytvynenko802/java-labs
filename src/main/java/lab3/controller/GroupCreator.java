package lab3.controller;

import lab3.model.Group;
import lab3.model.Sex;
import lab3.model.Student;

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