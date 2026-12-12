package lab4.model;

import java.util.List;

public record Group(String name, Human head, List<Student> students) {
}
