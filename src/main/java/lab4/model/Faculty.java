package lab4.model;

import java.util.List;

public record Faculty(String name, Human head, List<Department> departments) {
}
