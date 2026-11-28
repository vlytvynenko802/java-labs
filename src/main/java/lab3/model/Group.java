package lab3.model;

import java.util.List;

public record Group(String name, Human head, List<Student> students) {
}