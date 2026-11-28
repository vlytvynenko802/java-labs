package lab3;

import lab3.controller.UniversityCreator;
import lab3.model.Department;
import lab3.model.Faculty;
import lab3.model.Group;
import lab3.model.Student;
import lab3.model.University;

public class Run {
    public static void main(String[] args) {
        University university = createTypycalUniversity();

        System.out.println("Університет: " + university.name());
        System.out.println("Ректор: " + university.head().getFullName());

        for (Faculty faculty : university.faculties()) {
            System.out.println("  Факультет: " + faculty.name());

            for (Department department : faculty.departments()) {
                System.out.println("    Кафедра: " + department.name());

                for (Group group : department.groups()) {
                    System.out.println("      Група: " + group.name());

                    for (Student student : group.students()) {
                        System.out.println("        Студент: " + student.getFullName());
                    }
                }
            }
        }
    }

    public static University createTypycalUniversity() {
        UniversityCreator creator = new UniversityCreator();
        return creator.create("Дніпровська політехніка");
    }
}
