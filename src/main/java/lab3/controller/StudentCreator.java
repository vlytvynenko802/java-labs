package lab3.controller;

import lab3.model.Sex;
import lab3.model.Student;

public class StudentCreator {
    public Student create(String firstName, String lastName,
                          String patronymic, Sex sex) {
        return new Student(firstName, lastName, patronymic, sex);
    }
}