package lab4.model;

import java.util.List;

public record Department(String name, Human head, List<Group> groups) {
}
