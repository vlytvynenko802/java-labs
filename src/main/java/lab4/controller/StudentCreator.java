package lab4.controller;

import lab4.model.Sex;
import lab4.model.Student;

public class StudentCreator {
    public Student create(String firstName, String lastName,
                          String patronymic, Sex sex) {
        return new Student(firstName, lastName, patronymic, sex);
    }
}
