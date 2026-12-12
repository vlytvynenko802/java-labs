package lab4;

import lab4.controller.JsonManager;
import lab4.controller.UniversityCreator;
import lab4.model.University;

import java.io.IOException;
import java.nio.file.Path;

public class Run {
    public static void main(String[] args) throws IOException {
        Path jsonPath = Path.of(args.length == 0 ? "university.json" : args[0]);
        JsonManager jsonManager = new JsonManager();
        University oldUniversity = createTypycalUniversity();

        jsonManager.writeToFile(oldUniversity, jsonPath);
        University newUniversity = jsonManager.readFromFile(jsonPath);

        System.out.println("Університет: " + newUniversity.name());
        System.out.println("Файл JSON: " + jsonPath);
        System.out.println("oldUniversity.equals(newUniversity) = "
                + oldUniversity.equals(newUniversity));
    }

    public static University createTypycalUniversity() {
        UniversityCreator creator = new UniversityCreator();
        return creator.create("Дніпровська політехніка");
    }
}
