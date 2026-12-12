package lab4.controller;

import lab4.Run;
import lab4.model.Department;
import lab4.model.Faculty;
import lab4.model.Group;
import lab4.model.Student;
import lab4.model.University;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JsonManagerTest {
    private final JsonManager jsonManager = new JsonManager();

    @Test
    void restoresEquivalentUniversityFromJsonFile(@TempDir Path tempDir) throws IOException {
        University oldUniversity = Run.createTypycalUniversity();
        assertBinaryHierarchy(oldUniversity);

        Path jsonPath = tempDir.resolve("university.json");
        jsonManager.writeToFile(oldUniversity, jsonPath);
        University newUniversity = jsonManager.readFromFile(jsonPath);

        assertNotSame(oldUniversity, newUniversity);
        assertTrue(newUniversity.equals(oldUniversity));
        assertEquals(oldUniversity.hashCode(), newUniversity.hashCode());
        assertBinaryHierarchy(newUniversity);
    }

    @Test
    void restoresEquivalentUniversityFromJsonString() throws IOException {
        University university = Run.createTypycalUniversity();

        String json = jsonManager.toJson(university);

        assertEquals(university, jsonManager.fromJson(json));
    }

    private void assertBinaryHierarchy(University university) {
        assertEquals(2, university.faculties().size());
        for (Faculty faculty : university.faculties()) {
            assertEquals(2, faculty.departments().size());
            for (Department department : faculty.departments()) {
                assertEquals(2, department.groups().size());
                for (Group group : department.groups()) {
                    assertEquals(2, group.students().size());
                    assertInstanceOf(Student.class, group.head());
                    assertEquals(group.students().getFirst(), group.head());
                }
            }
        }
    }
}
